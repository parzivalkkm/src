// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AtomicDouble.java

package com.google.common.util.concurrent;

import java.io.*;
import java.util.concurrent.atomic.AtomicLong;

public class AtomicDouble extends Number
    implements Serializable
{

    public AtomicDouble(double initialValue)
    {
        value = new AtomicLong(Double.doubleToRawLongBits(initialValue));
    }

    public AtomicDouble()
    {
        this(0.0D);
    }

    public final double get()
    {
        return Double.longBitsToDouble(value.get());
    }

    public final void set(double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        value.set(next);
    }

    public final void lazySet(double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        value.lazySet(next);
    }

    public final double getAndSet(double newValue)
    {
        long next = Double.doubleToRawLongBits(newValue);
        return Double.longBitsToDouble(value.getAndSet(next));
    }

    public final boolean compareAndSet(double expect, double update)
    {
        return value.compareAndSet(Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final boolean weakCompareAndSet(double expect, double update)
    {
        return value.weakCompareAndSet(Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double getAndAdd(double delta)
    {
        long current;
        double currentVal;
        long next;
        do
        {
            current = value.get();
            currentVal = Double.longBitsToDouble(current);
            double nextVal = currentVal + delta;
            next = Double.doubleToRawLongBits(nextVal);
        } while(!value.compareAndSet(current, next));
        return currentVal;
    }

    public final double addAndGet(double delta)
    {
        long current;
        double nextVal;
        long next;
        do
        {
            current = value.get();
            double currentVal = Double.longBitsToDouble(current);
            nextVal = currentVal + delta;
            next = Double.doubleToRawLongBits(nextVal);
        } while(!value.compareAndSet(current, next));
        return nextVal;
    }

    public String toString()
    {
        return Double.toString(get());
    }

    public int intValue()
    {
        return (int)get();
    }

    public long longValue()
    {
        return (long)get();
    }

    public float floatValue()
    {
        return (float)get();
    }

    public double doubleValue()
    {
        return get();
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        s.defaultWriteObject();
        s.writeDouble(get());
    }

    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException
    {
        s.defaultReadObject();
        value = new AtomicLong();
        set(s.readDouble());
    }

    private static final long serialVersionUID = 0L;
    private transient AtomicLong value;
}
