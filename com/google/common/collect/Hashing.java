// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hashing.java

package com.google.common.collect;

import com.google.common.primitives.Ints;

final class Hashing
{

    private Hashing()
    {
    }

    static int smear(int hashCode)
    {
        return (int)(0x1b873593L * (long)Integer.rotateLeft((int)((long)hashCode * 0xffffffffcc9e2d51L), 15));
    }

    static int smearedHash(Object o)
    {
        return smear(o != null ? o.hashCode() : 0);
    }

    static int closedTableSize(int expectedEntries, double loadFactor)
    {
        expectedEntries = Math.max(expectedEntries, 2);
        int tableSize = Integer.highestOneBit(expectedEntries);
        if(expectedEntries > (int)(loadFactor * (double)tableSize))
        {
            tableSize <<= 1;
            return tableSize <= 0 ? 0x40000000 : tableSize;
        } else
        {
            return tableSize;
        }
    }

    static boolean needsResizing(int size, int tableSize, double loadFactor)
    {
        return (double)size > loadFactor * (double)tableSize && tableSize < 0x40000000;
    }

    private static final long C1 = 0xffffffffcc9e2d51L;
    private static final long C2 = 0x1b873593L;
    private static final int MAX_TABLE_SIZE = 0x40000000;
}
