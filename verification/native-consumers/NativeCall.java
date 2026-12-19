// SPDX-License-Identifier: Apache-2.0
package verification;

import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;

public class NativeCall {
    public static void main(String[] args) {
        if (!Platform.isLinux() || !Platform.is64Bit() || !System.getProperty("os.arch").equals("amd64")) {
            throw new UnsupportedOperationException("This fixture requires Linux x86-64");
        }
        try (var libc = NativeLibrary.getInstance(Platform.C_LIBRARY_NAME)) {
            var pid = libc.getFunction("getpid").invokeInt(new Object[0]);
            if (pid != ProcessHandle.current().pid()) throw new AssertionError("getpid mismatch");
        }
        System.out.println("jna OK");
    }
}
