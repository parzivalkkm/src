// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;


// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            BuiltInEncodingAlgorithm

public abstract class IntegerEncodingAlgorithm extends BuiltInEncodingAlgorithm
{

    public IntegerEncodingAlgorithm()
    {
    }

    public static final int SHORT_SIZE = 2;
    public static final int INT_SIZE = 4;
    public static final int LONG_SIZE = 8;
    public static final int SHORT_MAX_CHARACTER_SIZE = 6;
    public static final int INT_MAX_CHARACTER_SIZE = 11;
    public static final int LONG_MAX_CHARACTER_SIZE = 20;
}
