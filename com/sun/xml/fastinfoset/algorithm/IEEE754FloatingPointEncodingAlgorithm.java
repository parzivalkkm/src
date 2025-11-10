// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IEEE754FloatingPointEncodingAlgorithm.java

package com.sun.xml.fastinfoset.algorithm;


// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            BuiltInEncodingAlgorithm

public abstract class IEEE754FloatingPointEncodingAlgorithm extends BuiltInEncodingAlgorithm
{

    public IEEE754FloatingPointEncodingAlgorithm()
    {
    }

    public static final int FLOAT_SIZE = 4;
    public static final int DOUBLE_SIZE = 8;
    public static final int FLOAT_MAX_CHARACTER_SIZE = 14;
    public static final int DOUBLE_MAX_CHARACTER_SIZE = 24;
}
