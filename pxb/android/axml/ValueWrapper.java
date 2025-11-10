// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueWrapper.java

package pxb.android.axml;


public class ValueWrapper
{

    private ValueWrapper(int type, int ref, String raw)
    {
        this.type = type;
        this.raw = raw;
        this.ref = ref;
    }

    public ValueWrapper replaceRaw(String raw)
    {
        return new ValueWrapper(type, ref, raw);
    }

    public static ValueWrapper wrapId(int ref, String raw)
    {
        return new ValueWrapper(1, ref, raw);
    }

    public static ValueWrapper wrapStyle(int ref, String raw)
    {
        return new ValueWrapper(2, ref, raw);
    }

    public static ValueWrapper wrapClass(int ref, String raw)
    {
        return new ValueWrapper(3, ref, raw);
    }

    public static final int ID = 1;
    public static final int STYLE = 2;
    public static final int CLASS = 3;
    public final int type;
    public final String raw;
    public final int ref;
}
