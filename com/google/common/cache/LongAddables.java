// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongAddables.java

package com.google.common.cache;

import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicLong;

// Referenced classes of package com.google.common.cache:
//            LongAddable, LongAdder

final class LongAddables
{
    private static final class PureJavaLongAddable extends AtomicLong
        implements LongAddable
    {

        public void increment()
        {
            getAndIncrement();
        }

        public void add(long x)
        {
            getAndAdd(x);
        }

        public long sum()
        {
            return get();
        }

        private PureJavaLongAddable()
        {
        }

    }


    LongAddables()
    {
    }

    public static LongAddable create()
    {
        return (LongAddable)SUPPLIER.get();
    }

    private static final Supplier SUPPLIER;

    static 
    {
        Supplier supplier;
        try
        {
            new LongAdder();
            supplier = new Supplier() {

                public LongAddable get()
                {
                    return new LongAdder();
                }

                public volatile Object get()
                {
                    return get();
                }

            }
;
        }
        catch(Throwable t)
        {
            supplier = new Supplier() {

                public LongAddable get()
                {
                    return new PureJavaLongAddable();
                }

                public volatile Object get()
                {
                    return get();
                }

            }
;
        }
        SUPPLIER = supplier;
    }
}
