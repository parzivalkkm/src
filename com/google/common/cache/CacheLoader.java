// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CacheLoader.java

package com.google.common.cache;

import com.google.common.base.*;
import com.google.common.util.concurrent.*;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public abstract class CacheLoader
{
    public static final class InvalidCacheLoadException extends RuntimeException
    {

        public InvalidCacheLoadException(String message)
        {
            super(message);
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException
    {

        UnsupportedLoadingOperationException()
        {
        }
    }

    private static final class SupplierToCacheLoader extends CacheLoader
        implements Serializable
    {

        public Object load(Object key)
        {
            Preconditions.checkNotNull(key);
            return computingSupplier.get();
        }

        private final Supplier computingSupplier;
        private static final long serialVersionUID = 0L;

        public SupplierToCacheLoader(Supplier computingSupplier)
        {
            this.computingSupplier = (Supplier)Preconditions.checkNotNull(computingSupplier);
        }
    }

    private static final class FunctionToCacheLoader extends CacheLoader
        implements Serializable
    {

        public Object load(Object key)
        {
            return computingFunction.apply(Preconditions.checkNotNull(key));
        }

        private final Function computingFunction;
        private static final long serialVersionUID = 0L;

        public FunctionToCacheLoader(Function computingFunction)
        {
            this.computingFunction = (Function)Preconditions.checkNotNull(computingFunction);
        }
    }


    protected CacheLoader()
    {
    }

    public abstract Object load(Object obj)
        throws Exception;

    public ListenableFuture reload(Object key, Object oldValue)
        throws Exception
    {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(oldValue);
        return Futures.immediateFuture(load(key));
    }

    public Map loadAll(Iterable keys)
        throws Exception
    {
        throw new UnsupportedLoadingOperationException();
    }

    public static CacheLoader from(Function function)
    {
        return new FunctionToCacheLoader(function);
    }

    public static CacheLoader from(Supplier supplier)
    {
        return new SupplierToCacheLoader(supplier);
    }

    public static CacheLoader asyncReloading(CacheLoader loader, Executor executor)
    {
        Preconditions.checkNotNull(loader);
        Preconditions.checkNotNull(executor);
        return new CacheLoader(loader, executor) {

            public Object load(Object key)
                throws Exception
            {
                return loader.load(key);
            }

            public ListenableFuture reload(final Object key, final Object oldValue)
                throws Exception
            {
                ListenableFutureTask task = ListenableFutureTask.create(new Callable() {

                    public Object call()
                        throws Exception
                    {
                        return loader.reload(key, oldValue).get();
                    }

                    final Object val$key;
                    final Object val$oldValue;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        key = obj;
                        oldValue = obj1;
                        super();
                    }
                }
);
                executor.execute(task);
                return task;
            }

            public Map loadAll(Iterable keys)
                throws Exception
            {
                return loader.loadAll(keys);
            }

            final CacheLoader val$loader;
            final Executor val$executor;

            
            {
                loader = cacheloader;
                executor = executor1;
                super();
            }
        }
;
    }
}
