// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Count.java

package com.google.common.collect;

import java.io.Serializable;

final class Count
    implements Serializable
{

    Count(int value)
    {
        this.value = value;
    }

    public int get()
    {
        return value;
    }

    public void add(int delta)
    {
        value += delta;
    }

    public int addAndGet(int delta)
    {
        return value += delta;
    }

    public void set(int newValue)
    {
        value = newValue;
    }

    public int getAndSet(int newValue)
    {
        int result = value;
        value = newValue;
        return result;
    }

    public int hashCode()
    {
        return value;
    }

    public boolean equals(Object obj)
    {
        return (obj instanceof Count) && ((Count)obj).value == value;
    }

    public String toString()
    {
        return Integer.toString(value);
    }

    private int value;
}
