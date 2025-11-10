// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Striped64.java

package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.*;
import java.util.Random;
import sun.misc.Unsafe;

abstract class Striped64 extends Number
{
    static final class Cell
    {

        final boolean cas(long cmp, long val)
        {
            return UNSAFE.compareAndSwapLong(this, valueOffset, cmp, val);
        }

        volatile long p0;
        volatile long p1;
        volatile long p2;
        volatile long p3;
        volatile long p4;
        volatile long p5;
        volatile long p6;
        volatile long value;
        volatile long q0;
        volatile long q1;
        volatile long q2;
        volatile long q3;
        volatile long q4;
        volatile long q5;
        volatile long q6;
        private static final Unsafe UNSAFE;
        private static final long valueOffset;

        static 
        {
            try
            {
                UNSAFE = Striped64.getUnsafe();
                Class ak = com/google/common/cache/Striped64$Cell;
                valueOffset = UNSAFE.objectFieldOffset(ak.getDeclaredField("value"));
            }
            catch(Exception e)
            {
                throw new Error(e);
            }
        }

        Cell(long x)
        {
            value = x;
        }
    }


    Striped64()
    {
    }

    final boolean casBase(long cmp, long val)
    {
        return UNSAFE.compareAndSwapLong(this, baseOffset, cmp, val);
    }

    final boolean casBusy()
    {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    abstract long fn(long l, long l1);

    final void retryUpdate(long x, int hc[], boolean wasUncontended)
    {
        int h;
        boolean collide;
        if(hc == null)
        {
            threadHashCode.set(hc = new int[1]);
            int r = rng.nextInt();
            h = hc[0] = r != 0 ? r : 1;
        } else
        {
            h = hc[0];
        }
        collide = false;
_L2:
        Cell as[];
        Cell a;
        int n;
        Cell r;
        boolean created;
        if((as = cells) == null || (n = as.length) <= 0)
            break; /* Loop/switch isn't completed */
        if((a = as[n - 1 & h]) != null)
            break MISSING_BLOCK_LABEL_197;
        if(busy != 0)
            break MISSING_BLOCK_LABEL_191;
        r = new Cell(x);
        if(busy != 0 || !casBusy())
            break MISSING_BLOCK_LABEL_191;
        created = false;
        Cell rs[];
        int m;
        int j;
        if((rs = cells) != null && (m = rs.length) > 0 && rs[j = m - 1 & h] == null)
        {
            rs[j] = r;
            created = true;
        }
        busy = 0;
        break MISSING_BLOCK_LABEL_183;
        Exception exception;
        exception;
        busy = 0;
        throw exception;
        if(created)
            break; /* Loop/switch isn't completed */
        continue; /* Loop/switch isn't completed */
        collide = false;
        break MISSING_BLOCK_LABEL_356;
        long v;
        if(!wasUncontended)
        {
            wasUncontended = true;
            break MISSING_BLOCK_LABEL_356;
        }
        if(a.cas(v = a.value, fn(v, x)))
            break; /* Loop/switch isn't completed */
        if(n >= NCPU || cells != as)
        {
            collide = false;
            break MISSING_BLOCK_LABEL_356;
        }
        if(!collide)
        {
            collide = true;
            break MISSING_BLOCK_LABEL_356;
        }
        if(busy != 0 || !casBusy())
            break MISSING_BLOCK_LABEL_356;
        if(cells == as)
        {
            Cell rs[] = new Cell[n << 1];
            for(int i = 0; i < n; i++)
                rs[i] = as[i];

            cells = rs;
        }
        busy = 0;
        break MISSING_BLOCK_LABEL_350;
        Exception exception1;
        exception1;
        busy = 0;
        throw exception1;
        collide = false;
        continue; /* Loop/switch isn't completed */
        h ^= h << 13;
        h ^= h >>> 17;
        h ^= h << 5;
        hc[0] = h;
        if(true) goto _L2; else goto _L1
_L1:
        boolean init;
        if(busy != 0 || cells != as || !casBusy())
            continue; /* Loop/switch isn't completed */
        init = false;
        if(cells == as)
        {
            Cell rs[] = new Cell[2];
            rs[h & 1] = new Cell(x);
            cells = rs;
            init = true;
        }
        busy = 0;
        continue; /* Loop/switch isn't completed */
        Exception exception2;
        exception2;
        busy = 0;
        throw exception2;
        if(!init) goto _L2; else goto _L3
_L3:
        break; /* Loop/switch isn't completed */
        if(!casBase(v = base, fn(v, x))) goto _L2; else goto _L4
_L4:
    }

    final void internalReset(long initialValue)
    {
        Cell as[] = cells;
        base = initialValue;
        if(as != null)
        {
            int n = as.length;
            for(int i = 0; i < n; i++)
            {
                Cell a = as[i];
                if(a != null)
                    a.value = initialValue;
            }

        }
    }

    private static Unsafe getUnsafe()
    {
        try
        {
            return Unsafe.getUnsafe();
        }
        catch(SecurityException securityexception) { }
        try
        {
            return (Unsafe)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                public Unsafe run()
                    throws Exception
                {
                    Class k = sun/misc/Unsafe;
                    Field afield[] = k.getDeclaredFields();
                    int i = afield.length;
                    for(int j = 0; j < i; j++)
                    {
                        Field f = afield[j];
                        f.setAccessible(true);
                        Object x = f.get(null);
                        if(k.isInstance(x))
                            return (Unsafe)k.cast(x);
                    }

                    throw new NoSuchFieldError("the Unsafe");
                }

                public volatile Object run()
                    throws Exception
                {
                    return run();
                }

            }
);
        }
        catch(PrivilegedActionException e)
        {
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }
    }

    static final ThreadLocal threadHashCode = new ThreadLocal();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();
    volatile transient Cell cells[];
    volatile transient long base;
    volatile transient int busy;
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;

    static 
    {
        try
        {
            UNSAFE = getUnsafe();
            Class sk = com/google/common/cache/Striped64;
            baseOffset = UNSAFE.objectFieldOffset(sk.getDeclaredField("base"));
            busyOffset = UNSAFE.objectFieldOffset(sk.getDeclaredField("busy"));
        }
        catch(Exception e)
        {
            throw new Error(e);
        }
    }

}
