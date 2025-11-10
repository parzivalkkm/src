// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingCheckedFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ForwardingListenableFuture, CheckedFuture, ListenableFuture

/**
 * @deprecated Class ForwardingCheckedFuture is deprecated
 */

public abstract class ForwardingCheckedFuture extends ForwardingListenableFuture
    implements CheckedFuture
{
    /**
     * @deprecated Class SimpleForwardingCheckedFuture is deprecated
     */

    public static abstract class SimpleForwardingCheckedFuture extends ForwardingCheckedFuture
    {

        protected final CheckedFuture _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile ListenableFuture _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Future _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final CheckedFuture _flddelegate;

        protected SimpleForwardingCheckedFuture(CheckedFuture delegate)
        {
            _flddelegate = (CheckedFuture)Preconditions.checkNotNull(delegate);
        }
    }


    public ForwardingCheckedFuture()
    {
    }

    public Object checkedGet()
        throws Exception
    {
        return _mthdelegate().checkedGet();
    }

    public Object checkedGet(long timeout, TimeUnit unit)
        throws TimeoutException, Exception
    {
        return _mthdelegate().checkedGet(timeout, unit);
    }

    protected abstract CheckedFuture _mthdelegate();

    protected volatile ListenableFuture _mthdelegate()
    {
        return _mthdelegate();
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
