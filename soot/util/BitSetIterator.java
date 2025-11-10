// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSetIterator.java

package soot.util;

import java.util.NoSuchElementException;

public class BitSetIterator
{

    BitSetIterator(long bits[])
    {
        save = 0L;
        this.bits = bits;
        for(index = 0; index < bits.length && bits[index] == 0L; index++);
        if(index < bits.length)
            save = bits[index];
    }

    public boolean hasNext()
    {
        return index < bits.length;
    }

    public int next()
    {
        if(index >= bits.length)
            throw new NoSuchElementException();
        long k = save & save - 1L;
        long diff = save ^ k;
        save = k;
        int result = diff >= 0L ? 64 * index + lookup[(int)(diff % 67L)] : 64 * index + 63;
        if(save == 0L)
        {
            for(index++; index < bits.length && bits[index] == 0L; index++);
            if(index < bits.length)
                save = bits[index];
        }
        return result;
    }

    long bits[];
    int index;
    long save;
    static final int lookup[] = {
        -1, 0, 1, 39, 2, 15, 40, 23, 3, 12, 
        16, 59, 41, 19, 24, 54, 4, -1, 13, 10, 
        17, 62, 60, 28, 42, 30, 20, 51, 25, 44, 
        55, 47, 5, 32, -1, 38, 14, 22, 11, 58, 
        18, 53, -1, 9, 61, 27, 29, 50, 43, 46, 
        31, 37, 21, 57, 52, 8, 26, 49, 45, 36, 
        56, 7, 48, 35, 6, 34, 33
    };

}
