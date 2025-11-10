// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AtomicBitSet.java

package soot.jimple.infoflow.collect;

import java.util.concurrent.atomic.AtomicIntegerArray;

public class AtomicBitSet
{

    public AtomicBitSet(int length)
    {
        int intLength = (length + 31) / 32;
        array = new AtomicIntegerArray(intLength);
    }

    public boolean set(long n)
    {
        int bit = 1 << (int)n;
        int idx = (int)(n >>> 5);
        int num;
        int num2;
        do
        {
            num = array.get(idx);
            num2 = num | bit;
            if(num == num2)
                return false;
        } while(!array.compareAndSet(idx, num, num2));
        return true;
    }

    public int size()
    {
        return array.length();
    }

    public boolean get(long n)
    {
        int bit = 1 << (int)n;
        int idx = (int)(n >>> 5);
        int num = array.get(idx);
        return (num & bit) != 0;
    }

    private final AtomicIntegerArray array;
}
