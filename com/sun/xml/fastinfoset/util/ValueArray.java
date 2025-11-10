// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueArray.java

package com.sun.xml.fastinfoset.util;


public abstract class ValueArray
{

    public ValueArray()
    {
    }

    public int getSize()
    {
        return _size;
    }

    public int getMaximumCapacity()
    {
        return _maximumCapacity;
    }

    public void setMaximumCapacity(int maximumCapacity)
    {
        _maximumCapacity = maximumCapacity;
    }

    public abstract void setReadOnlyArray(ValueArray valuearray, boolean flag);

    public abstract void clear();

    public static final int DEFAULT_CAPACITY = 10;
    public static final int MAXIMUM_CAPACITY = 0x7fffffff;
    protected int _size;
    protected int _readOnlyArraySize;
    protected int _maximumCapacity;
}
