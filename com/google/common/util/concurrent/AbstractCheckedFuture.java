// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCheckedFuture.java

package com.google.common.util.concurrent;

import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            CheckedFuture, ForwardingListenableFuture, ListenableFuture

/**
 * @deprecated Class AbstractCheckedFuture is deprecated
 */

public abstract class AbstractCheckedFuture extends ForwardingListenableFuture.SimpleForwardingListenableFuture
    implements CheckedFuture
{

    protected AbstractCheckedFuture(ListenableFuture delegate)
    {
        super(delegate);
    }

    protected abstract Exception mapException(Exception exception);

    public Object checkedGet()
        throws Exception
    {
        try
        {
            return get();
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw mapException(e);
        }
        catch(Exception e)
        {
            throw mapException(e);
        }
    }

    public Object checkedGet(long timeout, TimeUnit unit)
        throws TimeoutException, Exception
    {
        try
        {
            return get(timeout, unit);
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw mapException(e);
        }
        catch(Exception e)
        {
            throw mapException(e);
        }
    }
}
