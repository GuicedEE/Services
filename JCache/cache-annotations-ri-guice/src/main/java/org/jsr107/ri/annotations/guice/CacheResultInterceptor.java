/**
 * Copyright 2011-2013 Terracotta, Inc.
 * Copyright 2011-2013 Oracle America Incorporated
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jsr107.ri.annotations.guice;

import com.google.inject.*;
import org.aopalliance.intercept.*;
import org.jsr107.ri.annotations.*;

import java.util.Objects;
import java.util.function.Supplier;
import java.util.logging.*;

/**
 * @author Michael Stachel
 * @version $Revision$
 */
public class CacheResultInterceptor extends AbstractCacheResultInterceptor<MethodInvocation>
        implements CacheMethodInterceptor {
    private static final Logger log = Logger.getLogger(CacheResultInterceptor.class.getCanonicalName());
    private Supplier<CacheContextSource<MethodInvocation>> cacheContextSource = () -> {
        throw new IllegalStateException("Cache context source must be configured");
    };

    public CacheResultInterceptor() {}

    public CacheResultInterceptor(Supplier<CacheContextSource<MethodInvocation>> cacheContextSource) {
        this.cacheContextSource = Objects.requireNonNull(cacheContextSource);
    }

    /**
     * @param cacheContextSource the CacheContextSource to use
     */
    @Inject
    public void setCacheContextSource(CacheContextSource<MethodInvocation> cacheContextSource) {
        Objects.requireNonNull(cacheContextSource);
        this.cacheContextSource = () -> cacheContextSource;
    }

    @Override
    public InterceptorType getInterceptorType() {
        return InterceptorType.CACHE_RESULT;
    }

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        try {
            if (CacheResultBypass.matches(invocation.getArguments())) return invocation.proceed();
            return this.cacheResult(cacheContextSource.get(), invocation);
        } catch (Throwable T) {
            log.log(Level.SEVERE, "Error reported from caching interceptor-ri-guice", T);
            throw T;
        }
    }

    @Override
    protected Object proceed(MethodInvocation invocation) throws Throwable {
        return invocation.proceed();
    }

    @Override
    protected Class<?> getReturnType(MethodInvocation invocation) {
        return invocation.getMethod().getReturnType();
    }
}
