// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckedFuture.java

package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture

/**
 * @deprecated Interface CheckedFuture is deprecated
 */

public interface CheckedFuture
    extends ListenableFuture
{

    public abstract Object checkedGet()
        throws Exception;

    public abstract Object checkedGet(long l, TimeUnit timeunit)
        throws TimeoutException, Exception;
}
