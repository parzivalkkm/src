// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SettableFuture.java

package com.google.common.util.concurrent;


// Referenced classes of package com.google.common.util.concurrent:
//            AbstractFuture, ListenableFuture

public final class SettableFuture extends AbstractFuture.TrustedFuture
{

    public static SettableFuture create()
    {
        return new SettableFuture();
    }

    public boolean set(Object value)
    {
        return super.set(value);
    }

    public boolean setException(Throwable throwable)
    {
        return super.setException(throwable);
    }

    public boolean setFuture(ListenableFuture future)
    {
        return super.setFuture(future);
    }

    private SettableFuture()
    {
    }
}
