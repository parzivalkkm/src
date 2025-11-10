// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongAdder.java

package com.google.common.cache;

import java.io.*;

// Referenced classes of package com.google.common.cache:
//            Striped64, LongAddable

final class LongAdder extends Striped64
    implements Serializable, LongAddable
{

    final long fn(long v, long x)
    {
        return v + x;
    }

    public LongAdder()
    {
    }

    public void add(long x)
    {
        Striped64.Cell as[];
        long b;
        if((as = cells) != null || !casBase(b = base, b + x))
        {
            boolean uncontended = true;
            long v;
            int hc[];
            Striped64.Cell a;
            int n;
            if((hc = (int[])threadHashCode.get()) == null || as == null || (n = as.length) < 1 || (a = as[n - 1 & hc[0]]) == null || !(uncontended = a.cas(v = a.value, v + x)))
                retryUpdate(x, hc, uncontended);
        }
    }

    public void increment()
    {
        add(1L);
    }

    public void decrement()
    {
        add(-1L);
    }

    public long sum()
    {
        long sum = base;
        Striped64.Cell as[] = cells;
        if(as != null)
        {
            int n = as.length;
            for(int i = 0; i < n; i++)
            {
                Striped64.Cell a = as[i];
                if(a != null)
                    sum += a.value;
            }

        }
        return sum;
    }

    public void reset()
    {
        internalReset(0L);
    }

    public long sumThenReset()
    {
        long sum = base;
        Striped64.Cell as[] = cells;
        base = 0L;
        if(as != null)
        {
            int n = as.length;
            for(int i = 0; i < n; i++)
            {
                Striped64.Cell a = as[i];
                if(a != null)
                {
                    sum += a.value;
                    a.value = 0L;
                }
            }

        }
        return sum;
    }

    public String toString()
    {
        return Long.toString(sum());
    }

    public long longValue()
    {
        return sum();
    }

    public int intValue()
    {
        return (int)sum();
    }

    public float floatValue()
    {
        return (float)sum();
    }

    public double doubleValue()
    {
        return (double)sum();
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        s.defaultWriteObject();
        s.writeLong(sum());
    }

    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException
    {
        s.defaultReadObject();
        busy = 0;
        cells = null;
        base = s.readLong();
    }

    private static final long serialVersionUID = 0x6499de12a37d0a3dL;
}
