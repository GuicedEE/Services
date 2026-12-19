// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.IGuiceContext;
import org.hibernate.boot.scan.spi.Scanner;
import org.hibernate.boot.scan.spi.ScanningProvider;
import org.hibernate.boot.scan.spi.ScanningContext;

/**
 * Supplies the Guiced Hibernate scanner for SPI and ClassGraph discovery modes.
 */
public final class ClassGraphScannerFactory implements ScanningProvider {
    @Override
    public Scanner builderScanner(ScanningContext context) {
        return new ClassGraphScanner(IGuiceContext.instance());
    }
}
