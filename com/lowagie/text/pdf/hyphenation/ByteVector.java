// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import java.io.Serializable;

public class ByteVector
    implements Serializable
{

    public ByteVector()
    {
        this(2048);
    }

    public ByteVector(int i)
    {
        if(i > 0)
            blockSize = i;
        else
            blockSize = 2048;
        array = new byte[blockSize];
        n = 0;
    }

    public ByteVector(byte abyte0[])
    {
        blockSize = 2048;
        array = abyte0;
        n = 0;
    }

    public ByteVector(byte abyte0[], int i)
    {
        if(i > 0)
            blockSize = i;
        else
            blockSize = 2048;
        array = abyte0;
        n = 0;
    }

    public byte[] getArray()
    {
        return array;
    }

    public int length()
    {
        return n;
    }

    public int capacity()
    {
        return array.length;
    }

    public void put(int i, byte byte0)
    {
        array[i] = byte0;
    }

    public byte get(int i)
    {
        return array[i];
    }

    public int alloc(int i)
    {
        int j = n;
        int k = array.length;
        if(n + i >= k)
        {
            byte abyte0[] = new byte[k + blockSize];
            System.arraycopy(array, 0, abyte0, 0, k);
            array = abyte0;
        }
        n += i;
        return j;
    }

    public void trimToSize()
    {
        if(n < array.length)
        {
            byte abyte0[] = new byte[n];
            System.arraycopy(array, 0, abyte0, 0, n);
            array = abyte0;
        }
    }

    private static final long serialVersionUID = 0xf0c927e15ee1b7a1L;
    private static final int DEFAULT_BLOCK_SIZE = 2048;
    private int blockSize;
    private byte array[];
    private int n;
}
