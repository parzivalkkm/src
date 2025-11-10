// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Atomics.java

package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class Atomics
{

    private Atomics()
    {
    }

    public static AtomicReference newReference()
    {
        return new AtomicReference();
    }

    public static AtomicReference newReference(Object initialValue)
    {
        return new AtomicReference(initialValue);
    }

    public static AtomicReferenceArray newReferenceArray(int length)
    {
        return new AtomicReferenceArray(length);
    }

    public static AtomicReferenceArray newReferenceArray(Object array[])
    {
        return new AtomicReferenceArray(array);
    }
}
