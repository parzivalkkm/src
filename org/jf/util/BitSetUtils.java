// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSetUtils.java

package org.jf.util;

import java.util.BitSet;

public class BitSetUtils
{

    public BitSetUtils()
    {
    }

    public static transient BitSet bitSetOfIndexes(int indexes[])
    {
        BitSet bitSet = new BitSet();
        int ai[] = indexes;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int index = ai[j];
            bitSet.set(index);
        }

        return bitSet;
    }
}
