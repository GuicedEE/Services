package net.sf.uadetector.service;

import net.sf.uadetector.UserAgentStringParser;
import net.sf.uadetector.resources.ResourceFinder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Same-process reset evidence for the user-agent detector wrapper (GuicedEE/Services#172).
 * <p>
 * The updating parser owns a scheduler thread and a cache-file backed data store. Generation A configures one set of
 * data locations and shuts its parser down; generation B configures different locations and must get a parser of its
 * own, running on its own data, rather than A's stopped instance from the factory's static holder. Data comes from
 * disposable local files, so no network is used.
 */
class UADetectorLifecycleResetTest {
    @TempDir
    Path directory;

    private static final String CHROME = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) "
            + "Chrome/41.0.2272.101 Safari/537.36";

    /**
     * The caching store keeps the newest data it has seen in a JVM-wide cache file and only imports newer data, so each
     * published generation uses a higher data version than every earlier one in this JVM.
     */
    private static final java.util.concurrent.atomic.AtomicInteger NEXT_VERSION =
            new java.util.concurrent.atomic.AtomicInteger(1);

    private static String nextVersion() {
        return String.format("2099%04d-01", NEXT_VERSION.getAndIncrement());
    }

    private URL[] publish(String generation, String version) throws Exception {
        var folder = Files.createDirectories(directory.resolve(generation));
        String data;
        try (var stream = ResourceFinder.class.getResourceAsStream("uas.xml")) {
            data = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
        var dataFile = folder.resolve("uas.xml");
        Files.writeString(dataFile, data.replace("<version>20141024-01</version>", "<version>" + version + "</version>"));
        var versionFile = folder.resolve("uas.version");
        Files.writeString(versionFile, version);
        return new URL[] {dataFile.toUri().toURL(), versionFile.toUri().toURL()};
    }

    private static void awaitVersion(UserAgentStringParser parser, String version) throws Exception {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(30);
        while (!version.equals(parser.getDataVersion())) {
            if (System.nanoTime() > deadline)
                fail("Parser never reached data version " + version + ", has " + parser.getDataVersion());
            Thread.sleep(50);
        }
    }

    private static long schedulerThreads() {
        return Thread.getAllStackTraces().keySet().stream()
                .filter(Thread::isAlive)
                .filter(thread -> thread.getName().startsWith("update-scheduler")
                        || thread.getName().startsWith("update-operation"))
                .count();
    }

    private static void awaitThreads(long expected) throws Exception {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10);
        while (schedulerThreads() > expected && System.nanoTime() < deadline) Thread.sleep(50);
        assertEquals(expected, schedulerThreads(), "leaked updater threads");
    }

    @Test
    void generationBGetsItsOwnParserAndDataAfterAIsShutDown() throws Exception {
        long baseline = schedulerThreads();
        var versionA = nextVersion();
        var versionB = nextVersion();
        var a = publish("a", versionA);
        var b = publish("b", versionB);

        var parserA = UADetectorServiceFactory.getCachingAndUpdatingParser(a[0], a[1]);
        try {
            awaitVersion(parserA, versionA);
            assertEquals("Chrome", parserA.parse(CHROME).getName());
            assertSame(parserA, UADetectorServiceFactory.getCachingAndUpdatingParser(a[0], a[1]),
                    "the same locations share the generation's parser");
        } finally {
            parserA.shutdown();
        }
        awaitThreads(baseline);

        var parserB = UADetectorServiceFactory.getCachingAndUpdatingParser(b[0], b[1]);
        try {
            assertNotSame(parserA, parserB, "B must not be handed A's stopped parser");
            awaitVersion(parserB, versionB);
            assertEquals("Chrome", parserB.parse(CHROME).getName());
            assertTrue(schedulerThreads() > baseline, "B runs its own updater");
        } finally {
            parserB.shutdown();
        }
        awaitThreads(baseline);

        // A later generation after B was stopped is not served B's stopped parser either.
        var parserC = UADetectorServiceFactory.getCachingAndUpdatingParser(b[0], b[1]);
        try {
            assertNotSame(parserB, parserC);
            awaitVersion(parserC, versionB);
        } finally {
            parserC.shutdown();
        }
        awaitThreads(baseline);
    }

    @Test
    void parserForChangedLocationsIsReplacedEvenWhileTheOldOneIsStillOwnedByItsCaller() throws Exception {
        long baseline = schedulerThreads();
        var versionA2 = nextVersion();
        var versionB2 = nextVersion();
        var a = publish("a2", versionA2);
        var b = publish("b2", versionB2);
        var parserA = UADetectorServiceFactory.getCachingAndUpdatingParser(a[0], a[1]);
        UserAgentStringParser parserB = null;
        try {
            awaitVersion(parserA, versionA2);
            parserB = UADetectorServiceFactory.getCachingAndUpdatingParser(b[0], b[1]);
            assertNotSame(parserA, parserB, "changed data locations select a new parser");
            awaitVersion(parserB, versionB2);
        } finally {
            parserA.shutdown();
            if (parserB != null) parserB.shutdown();
        }
        awaitThreads(baseline);
    }
}
