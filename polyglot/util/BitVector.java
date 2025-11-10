// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitVector.java

package polyglot.util;


public class BitVector
{

    public BitVector()
    {
        this(32);
    }

    public BitVector(int initialSize)
    {
        size = initialSize;
        bits = new boolean[size];
    }

    public final void setBit(int which, boolean value)
    {
        if(which >= size)
        {
            size += 32;
            boolean newBits[] = new boolean[size];
            for(int i = 0; i < bits.length; i++)
                newBits[i] = bits[i];

            bits = newBits;
        }
        bits[which] = value;
    }

    public final boolean getBit(int which)
    {
        if(which >= size)
            return false;
        else
            return bits[which];
    }

    private int size;
    private boolean bits[];
}
