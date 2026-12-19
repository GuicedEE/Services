// SPDX-License-Identifier: Apache-2.0
package com.guicedee.modules.services.hibernate.scan;

import com.guicedee.client.services.IGuiceDiscovery;

import java.util.Collection;
import java.util.List;

/** Inert unless a lifecycle-reset test selects a generation; then it registers that generation's model. */
public class ResetDiscoveryIndex implements IGuiceDiscovery<ResetDiscoveryIndex> {
    static volatile Class<?> generationModel;

    @Override
    public Collection<Class<?>> classes() {
        var model = generationModel;
        return model == null ? List.of() : List.of(model);
    }
}
