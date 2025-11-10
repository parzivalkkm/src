// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NibbleUtils.java

package org.jf.util;


public abstract class NibbleUtils
{

    public NibbleUtils()
    {
    }

    public static int extractHighSignedNibble(int value)
    {
        return (value << 24) >> 28;
    }

    public static int extractLowSignedNibble(int value)
    {
        return (value << 28) >> 28;
    }

    public static int extractHighUnsignedNibble(int value)
    {
        return (value & 0xf0) >>> 4;
    }

    public static int extractLowUnsignedNibble(int value)
    {
        return value & 0xf;
    }
}
