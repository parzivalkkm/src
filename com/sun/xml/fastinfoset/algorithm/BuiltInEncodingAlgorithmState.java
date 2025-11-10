// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuiltInEncodingAlgorithmState.java

package com.sun.xml.fastinfoset.algorithm;


public class BuiltInEncodingAlgorithmState
{

    public BuiltInEncodingAlgorithmState()
    {
        booleanArray = new boolean[8];
        shortArray = new short[8];
        intArray = new int[8];
        longArray = new long[8];
        floatArray = new float[8];
        doubleArray = new double[8];
    }

    public static final int INITIAL_LENGTH = 8;
    public boolean booleanArray[];
    public short shortArray[];
    public int intArray[];
    public long longArray[];
    public float floatArray[];
    public double doubleArray[];
}
