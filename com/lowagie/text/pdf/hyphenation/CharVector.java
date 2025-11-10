// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import java.io.Serializable;

public class CharVector
    implements Cloneable, Serializable
{

    public CharVector()
    {
        this(2048);
    }

    public CharVector(int i)
    {
        if(i > 0)
            blockSize = i;
        else
            blockSize = 2048;
        array = new char[blockSize];
        n = 0;
    }

    public CharVector(char ac[])
    {
        blockSize = 2048;
        array = ac;
        n = ac.length;
    }

    public CharVector(char ac[], int i)
    {
        if(i > 0)
            blockSize = i;
        else
            blockSize = 2048;
        array = ac;
        n = ac.length;
    }

    public void clear()
    {
        n = 0;
    }

    public Object clone()
    {
        CharVector charvector = new CharVector((char[])array.clone(), blockSize);
        charvector.n = n;
        return charvector;
    }

    public char[] getArray()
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

    public void put(int i, char c)
    {
        array[i] = c;
    }

    public char get(int i)
    {
        return array[i];
    }

    public int alloc(int i)
    {
        int j = n;
        int k = array.length;
        if(n + i >= k)
        {
            char ac[] = new char[k + blockSize];
            System.arraycopy(array, 0, ac, 0, k);
            array = ac;
        }
        n += i;
        return j;
    }

    public void trimToSize()
    {
        if(n < array.length)
        {
            char ac[] = new char[n];
            System.arraycopy(array, 0, ac, 0, n);
            array = ac;
        }
    }

    private static final long serialVersionUID = 0xbc55ca90cc381ae8L;
    private static final int DEFAULT_BLOCK_SIZE = 2048;
    private int blockSize;
    private char array[];
    private int n;
}
