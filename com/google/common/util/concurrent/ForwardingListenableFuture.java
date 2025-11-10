// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingListenableFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

// Referenced classes of package com.google.common.util.concurrent:
//            ForwardingFuture, ListenableFuture

public abstract class ForwardingListenableFuture extends ForwardingFuture
    implements ListenableFuture
{
    public static abstract class SimpleForwardingListenableFuture extends ForwardingListenableFuture
    {

        protected final ListenableFuture _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile Future _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final ListenableFuture _flddelegate;

        protected SimpleForwardingListenableFuture(ListenableFuture delegate)
        {
            _flddelegate = (ListenableFuture)Preconditions.checkNotNull(delegate);
        }
    }


    protected ForwardingListenableFuture()
    {
    }

    protected abstract ListenableFuture _mthdelegate();

    public void addListener(Runnable listener, Executor exec)
    {
        _mthdelegate().addListener(listener, exec);
    }

    protected volatile Future _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
