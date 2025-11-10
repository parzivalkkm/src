// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Incrementor.java

package org.apache.commons.math3.util;

import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.exception.NullArgumentException;

public class Incrementor
{
    public static interface MaxCountExceededCallback
    {

        public abstract void trigger(int i)
            throws MaxCountExceededException;
    }


    public Incrementor()
    {
        this(0);
    }

    public Incrementor(int max)
    {
        this(max, new MaxCountExceededCallback() {

            public void trigger(int max)
                throws MaxCountExceededException
            {
                throw new MaxCountExceededException(Integer.valueOf(max));
            }

        }
);
    }

    public Incrementor(int max, MaxCountExceededCallback cb)
        throws NullArgumentException
    {
        count = 0;
        if(cb == null)
        {
            throw new NullArgumentException();
        } else
        {
            maximalCount = max;
            maxCountCallback = cb;
            return;
        }
    }

    public void setMaximalCount(int max)
    {
        maximalCount = max;
    }

    public int getMaximalCount()
    {
        return maximalCount;
    }

    public int getCount()
    {
        return count;
    }

    public boolean canIncrement()
    {
        return count < maximalCount;
    }

    public void incrementCount(int value)
        throws MaxCountExceededException
    {
        for(int i = 0; i < value; i++)
            incrementCount();

    }

    public void incrementCount()
        throws MaxCountExceededException
    {
        if(++count > maximalCount)
            maxCountCallback.trigger(maximalCount);
    }

    public void resetCount()
    {
        count = 0;
    }

    private int maximalCount;
    private int count;
    private final MaxCountExceededCallback maxCountCallback;
}
