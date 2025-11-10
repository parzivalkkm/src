// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectPreconditions.java

package com.google.common.collect;

import com.google.common.base.Preconditions;

final class CollectPreconditions
{

    CollectPreconditions()
    {
    }

    static void checkEntryNotNull(Object key, Object value)
    {
        if(key == null)
            throw new NullPointerException((new StringBuilder()).append("null key in entry: null=").append(value).toString());
        if(value == null)
            throw new NullPointerException((new StringBuilder()).append("null value in entry: ").append(key).append("=null").toString());
        else
            return;
    }

    static int checkNonnegative(int value, String name)
    {
        if(value < 0)
            throw new IllegalArgumentException((new StringBuilder()).append(name).append(" cannot be negative but was: ").append(value).toString());
        else
            return value;
    }

    static long checkNonnegative(long value, String name)
    {
        if(value < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append(name).append(" cannot be negative but was: ").append(value).toString());
        else
            return value;
    }

    static void checkPositive(int value, String name)
    {
        if(value <= 0)
            throw new IllegalArgumentException((new StringBuilder()).append(name).append(" must be positive but was: ").append(value).toString());
        else
            return;
    }

    static void checkRemove(boolean canRemove)
    {
        Preconditions.checkState(canRemove, "no calls to next() since the last call to remove()");
    }
}
