// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmallCharMatcher.java

package com.google.common.base;

import java.util.BitSet;

// Referenced classes of package com.google.common.base:
//            CharMatcher

final class SmallCharMatcher extends CharMatcher.NamedFastMatcher
{

    private SmallCharMatcher(char table[], long filter, boolean containsZero, String description)
    {
        super(description);
        this.table = table;
        this.filter = filter;
        this.containsZero = containsZero;
    }

    static int smear(int hashCode)
    {
        return 0x1b873593 * Integer.rotateLeft(hashCode * 0xcc9e2d51, 15);
    }

    private boolean checkFilter(int c)
    {
        return 1L == (1L & filter >> c);
    }

    static int chooseTableSize(int setSize)
    {
        if(setSize == 1)
            return 2;
        int tableSize;
        for(tableSize = Integer.highestOneBit(setSize - 1) << 1; (double)tableSize * 0.5D < (double)setSize; tableSize <<= 1);
        return tableSize;
    }

    static CharMatcher from(BitSet chars, String description)
    {
        long filter = 0L;
        int size = chars.cardinality();
        boolean containsZero = chars.get(0);
        char table[] = new char[chooseTableSize(size)];
        int mask = table.length - 1;
label0:
        for(int c = chars.nextSetBit(0); c != -1; c = chars.nextSetBit(c + 1))
        {
            filter |= 1L << c;
            int index = smear(c) & mask;
            do
            {
                if(table[index] == 0)
                {
                    table[index] = (char)c;
                    continue label0;
                }
                index = index + 1 & mask;
            } while(true);
        }

        return new SmallCharMatcher(table, filter, containsZero, description);
    }

    public boolean matches(char c)
    {
        if(c == 0)
            return containsZero;
        if(!checkFilter(c))
            return false;
        int mask = table.length - 1;
        int startingIndex = smear(c) & mask;
        int index = startingIndex;
        do
        {
            if(table[index] == 0)
                return false;
            if(table[index] == c)
                return true;
            index = index + 1 & mask;
        } while(index != startingIndex);
        return false;
    }

    void setBits(BitSet table)
    {
        if(containsZero)
            table.set(0);
        char ac[] = this.table;
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            if(c != 0)
                table.set(c);
        }

    }

    static final int MAX_SIZE = 1023;
    private final char table[];
    private final boolean containsZero;
    private final long filter;
    private static final int C1 = 0xcc9e2d51;
    private static final int C2 = 0x1b873593;
    private static final double DESIRED_LOAD_FACTOR = 0.5D;
}
