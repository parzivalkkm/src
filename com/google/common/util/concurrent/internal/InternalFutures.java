// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternalFutures.java

package com.google.common.util.concurrent.internal;


// Referenced classes of package com.google.common.util.concurrent.internal:
//            InternalFutureFailureAccess

public final class InternalFutures
{

    public static Throwable tryInternalFastPathGetFailure(InternalFutureFailureAccess future)
    {
        return future.tryInternalFastPathGetFailure();
    }

    private InternalFutures()
    {
    }
}
