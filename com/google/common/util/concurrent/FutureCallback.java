// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FutureCallback.java

package com.google.common.util.concurrent;


public interface FutureCallback
{

    public abstract void onSuccess(Object obj);

    public abstract void onFailure(Throwable throwable);
}
