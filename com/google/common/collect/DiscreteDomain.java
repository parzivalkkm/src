// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiscreteDomain.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

// Referenced classes of package com.google.common.collect:
//            CollectPreconditions

public abstract class DiscreteDomain
{
    private static final class BigIntegerDomain extends DiscreteDomain
        implements Serializable
    {

        public BigInteger next(BigInteger value)
        {
            return value.add(BigInteger.ONE);
        }

        public BigInteger previous(BigInteger value)
        {
            return value.subtract(BigInteger.ONE);
        }

        BigInteger offset(BigInteger origin, long distance)
        {
            CollectPreconditions.checkNonnegative(distance, "distance");
            return origin.add(BigInteger.valueOf(distance));
        }

        public long distance(BigInteger start, BigInteger end)
        {
            return end.subtract(start).max(MIN_LONG).min(MAX_LONG).longValue();
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public String toString()
        {
            return "DiscreteDomain.bigIntegers()";
        }

        public volatile long distance(Comparable comparable, Comparable comparable1)
        {
            return distance((BigInteger)comparable, (BigInteger)comparable1);
        }

        public volatile Comparable previous(Comparable comparable)
        {
            return previous((BigInteger)comparable);
        }

        public volatile Comparable next(Comparable comparable)
        {
            return next((BigInteger)comparable);
        }

        volatile Comparable offset(Comparable comparable, long l)
        {
            return offset((BigInteger)comparable, l);
        }

        private static final BigIntegerDomain INSTANCE = new BigIntegerDomain();
        private static final BigInteger MIN_LONG = BigInteger.valueOf(0x8000000000000000L);
        private static final BigInteger MAX_LONG = BigInteger.valueOf(0x7fffffffffffffffL);
        private static final long serialVersionUID = 0L;



        BigIntegerDomain()
        {
            super(true, null);
        }
    }

    private static final class LongDomain extends DiscreteDomain
        implements Serializable
    {

        public Long next(Long value)
        {
            long l = value.longValue();
            return l != 0x7fffffffffffffffL ? Long.valueOf(l + 1L) : null;
        }

        public Long previous(Long value)
        {
            long l = value.longValue();
            return l != 0x8000000000000000L ? Long.valueOf(l - 1L) : null;
        }

        Long offset(Long origin, long distance)
        {
            CollectPreconditions.checkNonnegative(distance, "distance");
            long result = origin.longValue() + distance;
            if(result < 0L)
                Preconditions.checkArgument(origin.longValue() < 0L, "overflow");
            return Long.valueOf(result);
        }

        public long distance(Long start, Long end)
        {
            long result = end.longValue() - start.longValue();
            if(end.longValue() > start.longValue() && result < 0L)
                return 0x7fffffffffffffffL;
            if(end.longValue() < start.longValue() && result > 0L)
                return 0x8000000000000000L;
            else
                return result;
        }

        public Long minValue()
        {
            return Long.valueOf(0x8000000000000000L);
        }

        public Long maxValue()
        {
            return Long.valueOf(0x7fffffffffffffffL);
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public String toString()
        {
            return "DiscreteDomain.longs()";
        }

        public volatile Comparable maxValue()
        {
            return maxValue();
        }

        public volatile Comparable minValue()
        {
            return minValue();
        }

        public volatile long distance(Comparable comparable, Comparable comparable1)
        {
            return distance((Long)comparable, (Long)comparable1);
        }

        public volatile Comparable previous(Comparable comparable)
        {
            return previous((Long)comparable);
        }

        public volatile Comparable next(Comparable comparable)
        {
            return next((Long)comparable);
        }

        volatile Comparable offset(Comparable comparable, long l)
        {
            return offset((Long)comparable, l);
        }

        private static final LongDomain INSTANCE = new LongDomain();
        private static final long serialVersionUID = 0L;



        LongDomain()
        {
            super(true, null);
        }
    }

    private static final class IntegerDomain extends DiscreteDomain
        implements Serializable
    {

        public Integer next(Integer value)
        {
            int i = value.intValue();
            return i != 0x7fffffff ? Integer.valueOf(i + 1) : null;
        }

        public Integer previous(Integer value)
        {
            int i = value.intValue();
            return i != 0x80000000 ? Integer.valueOf(i - 1) : null;
        }

        Integer offset(Integer origin, long distance)
        {
            CollectPreconditions.checkNonnegative(distance, "distance");
            return Integer.valueOf(Ints.checkedCast(origin.longValue() + distance));
        }

        public long distance(Integer start, Integer end)
        {
            return (long)end.intValue() - (long)start.intValue();
        }

        public Integer minValue()
        {
            return Integer.valueOf(0x80000000);
        }

        public Integer maxValue()
        {
            return Integer.valueOf(0x7fffffff);
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public String toString()
        {
            return "DiscreteDomain.integers()";
        }

        public volatile Comparable maxValue()
        {
            return maxValue();
        }

        public volatile Comparable minValue()
        {
            return minValue();
        }

        public volatile long distance(Comparable comparable, Comparable comparable1)
        {
            return distance((Integer)comparable, (Integer)comparable1);
        }

        public volatile Comparable previous(Comparable comparable)
        {
            return previous((Integer)comparable);
        }

        public volatile Comparable next(Comparable comparable)
        {
            return next((Integer)comparable);
        }

        volatile Comparable offset(Comparable comparable, long l)
        {
            return offset((Integer)comparable, l);
        }

        private static final IntegerDomain INSTANCE = new IntegerDomain();
        private static final long serialVersionUID = 0L;



        IntegerDomain()
        {
            super(true, null);
        }
    }


    public static DiscreteDomain integers()
    {
        return IntegerDomain.INSTANCE;
    }

    public static DiscreteDomain longs()
    {
        return LongDomain.INSTANCE;
    }

    public static DiscreteDomain bigIntegers()
    {
        return BigIntegerDomain.INSTANCE;
    }

    protected DiscreteDomain()
    {
        this(false);
    }

    private DiscreteDomain(boolean supportsFastOffset)
    {
        this.supportsFastOffset = supportsFastOffset;
    }

    Comparable offset(Comparable origin, long distance)
    {
        CollectPreconditions.checkNonnegative(distance, "distance");
        for(long i = 0L; i < distance; i++)
            origin = next(origin);

        return origin;
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable previous(Comparable comparable);

    public abstract long distance(Comparable comparable, Comparable comparable1);

    public Comparable minValue()
    {
        throw new NoSuchElementException();
    }

    public Comparable maxValue()
    {
        throw new NoSuchElementException();
    }


    final boolean supportsFastOffset;
}
