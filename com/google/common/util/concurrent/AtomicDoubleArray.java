// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AtomicDoubleArray.java

package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import java.io.*;
import java.util.concurrent.atomic.AtomicLongArray;

public class AtomicDoubleArray
    implements Serializable
{

    public AtomicDoubleArray(int length)
    {
        longs = new AtomicLongArray(length);
    }

    public AtomicDoubleArray(double array[])
    {
        int len = array.length;
        long longArray[] = new long[len];
        for(int i = 0; i < len; i++)
            longArray[i] = Double.doubleToRawLongBits(array[i]);

        longs = new AtomicLongArray(longArray);
    }

    public final int length()
    {
        return longs.length();
    }

    public final double get(int i)
    {
        return Double.longBitsToDouble(longs.get(i));
    }

    public final void set(int i, double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        longs.set(i, next);
    }

    public final void lazySet(int i, double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        longs.lazySet(i, next);
    }

    public final double getAndSet(int i, double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        return Double.longBitsToDouble(longs.getAndSet(i, next));
    }

    public final boolean compareAndSet(int i, double expect, double update)
    {
        return longs.compareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final boolean weakCompareAndSet(int i, double expect, double update)
    {
        return longs.weakCompareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double getAndAdd(int i, double delta)
    {
        long current;
        double currentVal;
        long next;
        do
        {
            current = longs.get(i);
            currentVal = Double.longBitsToDouble(current);
            double nextVal = currentVal + delta;
            next = Double.doubleToRawLongBits(nextVal);
        } while(!longs.compareAndSet(i, current, next));
        return currentVal;
    }

    public double addAndGet(int i, double delta)
    {
        long current;
        double nextVal;
        long next;
        do
        {
            current = longs.get(i);
            double currentVal = Double.longBitsToDouble(current);
            nextVal = currentVal + delta;
            next = Double.doubleToRawLongBits(nextVal);
        } while(!longs.compareAndSet(i, current, next));
        return nextVal;
    }

    public String toString()
    {
        int iMax = length() - 1;
        if(iMax == -1)
            return "[]";
        StringBuilder b = new StringBuilder(19 * (iMax + 1));
        b.append('[');
        int i = 0;
        do
        {
            b.append(Double.longBitsToDouble(longs.get(i)));
            if(i == iMax)
                return b.append(']').toString();
            b.append(',').append(' ');
            i++;
        } while(true);
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        s.defaultWriteObject();
        int length = length();
        s.writeInt(length);
        for(int i = 0; i < length; i++)
            s.writeDouble(get(i));

    }

    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException
    {
        s.defaultReadObject();
        int length = s.readInt();
        com.google.common.primitives.ImmutableLongArray.Builder builder = ImmutableLongArray.builder();
        for(int i = 0; i < length; i++)
            builder.add(Double.doubleToRawLongBits(s.readDouble()));

        longs = new AtomicLongArray(builder.build().toArray());
    }

    private static final long serialVersionUID = 0L;
    private transient AtomicLongArray longs;
}
