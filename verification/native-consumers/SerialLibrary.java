// SPDX-License-Identifier: Apache-2.0
package verification;

import gnu.io.RXTXVersion;
import java.util.Locale;

public class SerialLibrary {
    public static void main(String[] args) {
        if (!"Linux".equals(System.getProperty("os.name")) || !"amd64".equals(System.getProperty("os.arch"))) {
            throw new UnsupportedOperationException("The qualified serial library is Linux x86-64");
        }
        String nativeVersion = RXTXVersion.nativeGetVersion();
        if (nativeVersion == null || !nativeVersion.toLowerCase(Locale.ROOT).contains("rxtx")) {
            throw new AssertionError("Unexpected version from the native library: " + nativeVersion);
        }
        System.out.println("Native serial library returned " + nativeVersion);
        System.out.println("serial OK");
    }
}
