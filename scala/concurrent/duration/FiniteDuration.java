// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Duration.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.*;
import scala.collection.immutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.math.*;
import scala.runtime.*;

// Referenced classes of package scala.concurrent.duration:
//            Duration, FiniteDuration$, Deadline$, Deadline, 
//            Duration$

public final class FiniteDuration extends Duration
{
    public static class FiniteDurationIsOrdered.
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return scala.math.Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return scala.math.Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return scala.math.Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return scala.math.Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return scala.math.Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return scala.math.Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return scala.math.Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return scala.math.Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return scala.math.Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return scala.math.Ordering.class.on(this, f);
        }

        public scala.math.Ordering.Ops mkOrderingOps(Object lhs)
        {
            return scala.math.Ordering.class.mkOrderingOps(this, lhs);
        }

        public int compare(FiniteDuration a, FiniteDuration b)
        {
            return a.compare(b);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((FiniteDuration)x, (FiniteDuration)y);
        }

        public static final FiniteDurationIsOrdered. MODULE$ = this;

        static 
        {
            new FiniteDurationIsOrdered.();
        }

        public FiniteDurationIsOrdered.()
        {
            scala.math.PartialOrdering.class.$init$(this);
            scala.math.Ordering.class.$init$(this);
        }
    }


    public static FiniteDuration apply(long l, String s)
    {
        return FiniteDuration$.MODULE$.apply(l, s);
    }

    public static FiniteDuration apply(long l, TimeUnit timeunit)
    {
        return FiniteDuration$.MODULE$.apply(l, timeunit);
    }

    public long length()
    {
        return length;
    }

    public TimeUnit unit()
    {
        return unit;
    }

    private boolean bounded(long max)
    {
        return -max <= length() && length() <= max;
    }

    public long toNanos()
    {
        return unit().toNanos(length());
    }

    public long toMicros()
    {
        return unit().toMicros(length());
    }

    public long toMillis()
    {
        return unit().toMillis(length());
    }

    public long toSeconds()
    {
        return unit().toSeconds(length());
    }

    public long toMinutes()
    {
        return unit().toMinutes(length());
    }

    public long toHours()
    {
        return unit().toHours(length());
    }

    public long toDays()
    {
        return unit().toDays(length());
    }

    public double toUnit(TimeUnit u)
    {
        return (double)toNanos() / (double)TimeUnit.NANOSECONDS.convert(1L, u);
    }

    public Deadline fromNow()
    {
        return Deadline$.MODULE$.now().$plus(this);
    }

    private String unitString()
    {
        return (new StringBuilder()).append((String)Duration$.MODULE$.timeUnitName().apply(unit())).append(length() != 1L ? "s" : "").toString();
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(BoxesRunTime.boxToLong(length())).append(" ").append(unitString()).toString();
    }

    public int compare(Duration other)
    {
        int i;
        if(other instanceof FiniteDuration)
        {
            FiniteDuration finiteduration = (FiniteDuration)other;
            long l = toNanos();
            Predef$ predef$ = Predef$.MODULE$;
            i = (new RichLong(l)).compare(BoxesRunTime.boxToLong(finiteduration.toNanos()));
        } else
        {
            i = -other.compare(this);
        }
        return i;
    }

    private long safeAdd(long a, long b)
    {
        if(b > 0L && a > 0x7fffffffffffffffL - b || b < 0L && a < 0x8000000000000000L - b)
            throw new IllegalArgumentException("integer overflow");
        else
            return a + b;
    }

    private FiniteDuration add(long otherLength, TimeUnit otherUnit)
    {
        TimeUnit commonUnit = otherUnit.convert(1L, unit()) != 0L ? otherUnit : unit();
        long totalLength = safeAdd(commonUnit.convert(length(), unit()), commonUnit.convert(otherLength, otherUnit));
        return new FiniteDuration(totalLength, commonUnit);
    }

    public Duration $plus(Duration other)
    {
        Object obj;
        if(other instanceof FiniteDuration)
        {
            FiniteDuration finiteduration = (FiniteDuration)other;
            obj = add(finiteduration.length(), finiteduration.unit());
        } else
        {
            obj = other;
        }
        return ((Duration) (obj));
    }

    public Duration $minus(Duration other)
    {
        Object obj;
        if(other instanceof FiniteDuration)
        {
            FiniteDuration finiteduration = (FiniteDuration)other;
            obj = add(-finiteduration.length(), finiteduration.unit());
        } else
        {
            obj = other;
        }
        return ((Duration) (obj));
    }

    public Duration $times(double factor)
    {
        return ((Duration) (Predef$.MODULE$.double2Double(factor).isInfinite() ? Predef$.MODULE$.double2Double(factor).isNaN() ? Duration$.MODULE$.Undefined() : (factor > (double)0) ^ $less(Duration$.MODULE$.Zero()) ? Duration$.MODULE$.Inf() : Duration$.MODULE$.MinusInf() : Duration$.MODULE$.fromNanos((double)toNanos() * factor)));
    }

    public Duration $div(double divisor)
    {
        return ((Duration) (Predef$.MODULE$.double2Double(divisor).isInfinite() ? Predef$.MODULE$.double2Double(divisor).isNaN() ? Duration$.MODULE$.Undefined() : Duration$.MODULE$.Zero() : Duration$.MODULE$.fromNanos((double)toNanos() / divisor)));
    }

    private double minusZero()
    {
        return -0D;
    }

    public double $div(Duration divisor)
    {
        return divisor.isFinite() ? (double)toNanos() / (double)divisor.toNanos() : divisor != Duration$.MODULE$.Undefined() ? (length() < 0L) ^ divisor.$greater(Duration$.MODULE$.Zero()) ? 0.0D : minusZero() : (0.0D / 0.0D);
    }

    public FiniteDuration $plus(FiniteDuration other)
    {
        return add(other.length(), other.unit());
    }

    public FiniteDuration $minus(FiniteDuration other)
    {
        return add(-other.length(), other.unit());
    }

    public FiniteDuration plus(FiniteDuration other)
    {
        return $plus(other);
    }

    public FiniteDuration minus(FiniteDuration other)
    {
        return $minus(other);
    }

    public FiniteDuration min(FiniteDuration other)
    {
        return $less(other) ? this : other;
    }

    public FiniteDuration max(FiniteDuration other)
    {
        return $greater(other) ? this : other;
    }

    public FiniteDuration $div(long divisor)
    {
        return Duration$.MODULE$.fromNanos(toNanos() / divisor);
    }

    public FiniteDuration $times(long factor)
    {
        return new FiniteDuration(safeMul(length(), factor), unit());
    }

    private long safeMul(long _a, long _b)
    {
        long a = package$.MODULE$.abs(_a);
        long b = package$.MODULE$.abs(_b);
        if(Long.numberOfLeadingZeros(a) + Long.numberOfLeadingZeros(b) < 64)
            throw new IllegalArgumentException("multiplication overflow");
        long product = a * b;
        if(product < 0L)
            throw new IllegalArgumentException("multiplication overflow");
        else
            return (a == _a) ^ (b == _b) ? -product : product;
    }

    public FiniteDuration div(long divisor)
    {
        return $div(divisor);
    }

    public FiniteDuration mul(long factor)
    {
        return $times(factor);
    }

    public FiniteDuration unary_$minus()
    {
        return Duration$.MODULE$.apply(-length(), unit());
    }

    public final boolean isFinite()
    {
        return true;
    }

    public boolean equals(Object other)
    {
        boolean flag;
        if(other instanceof FiniteDuration)
        {
            FiniteDuration finiteduration = (FiniteDuration)other;
            flag = toNanos() == finiteduration.toNanos();
        } else
        {
            flag = super.equals(other);
        }
        return flag;
    }

    public int hashCode()
    {
        return (int)toNanos();
    }

    public volatile Duration unary_$minus()
    {
        return unary_$minus();
    }

    public volatile int compare(Object that)
    {
        return compare((Duration)that);
    }

    public FiniteDuration(long length, TimeUnit unit)
    {
        this.length = length;
        this.unit = unit;
        super();
        Predef$.MODULE$;
        TimeUnit.NANOSECONDS;
        if(TimeUnit.NANOSECONDS != null)
            break MISSING_BLOCK_LABEL_32;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_51;
        break MISSING_BLOCK_LABEL_39;
        unit;
        equals();
        JVM INSTR ifeq 51;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_39;
_L2:
        break MISSING_BLOCK_LABEL_51;
        boolean flag;
        flag = bounded(0x7fffffffffffffffL);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.MICROSECONDS;
        if(TimeUnit.MICROSECONDS != null)
            break MISSING_BLOCK_LABEL_66;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_85;
        break MISSING_BLOCK_LABEL_73;
        unit;
        equals();
        JVM INSTR ifeq 85;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_73;
_L4:
        break MISSING_BLOCK_LABEL_85;
        flag = bounded(0x20c49ba5e353f7L);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.MILLISECONDS;
        if(TimeUnit.MILLISECONDS != null)
            break MISSING_BLOCK_LABEL_100;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_119;
        break MISSING_BLOCK_LABEL_107;
        unit;
        equals();
        JVM INSTR ifeq 119;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_107;
_L6:
        break MISSING_BLOCK_LABEL_119;
        flag = bounded(0x8637bd05af6L);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.SECONDS;
        if(TimeUnit.SECONDS != null)
            break MISSING_BLOCK_LABEL_134;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_153;
        break MISSING_BLOCK_LABEL_141;
        unit;
        equals();
        JVM INSTR ifeq 153;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_141;
_L8:
        break MISSING_BLOCK_LABEL_153;
        flag = bounded(0x225c17d04L);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.MINUTES;
        if(TimeUnit.MINUTES != null)
            break MISSING_BLOCK_LABEL_168;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_187;
        break MISSING_BLOCK_LABEL_175;
        unit;
        equals();
        JVM INSTR ifeq 187;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_175;
_L10:
        break MISSING_BLOCK_LABEL_187;
        flag = bounded(0x9299ff3L);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.HOURS;
        if(TimeUnit.HOURS != null)
            break MISSING_BLOCK_LABEL_202;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_221;
        break MISSING_BLOCK_LABEL_209;
        unit;
        equals();
        JVM INSTR ifeq 221;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_209;
_L12:
        break MISSING_BLOCK_LABEL_221;
        flag = bounded(0x2717ffL);
        break MISSING_BLOCK_LABEL_291;
        TimeUnit.DAYS;
        if(TimeUnit.DAYS != null)
            break MISSING_BLOCK_LABEL_236;
        JVM INSTR pop ;
        if(unit != null)
            break MISSING_BLOCK_LABEL_255;
        break MISSING_BLOCK_LABEL_243;
        unit;
        equals();
        JVM INSTR ifeq 255;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_243;
_L14:
        break MISSING_BLOCK_LABEL_255;
        flag = bounded(0x1a0ffL);
        break MISSING_BLOCK_LABEL_291;
        long v = TimeUnit.DAYS.convert(length, unit);
        flag = -0x1a0ffL <= v && v <= 0x1a0ffL;
        Predef$ predef$;
        predef$;
        if(flag)
            return;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("Duration is limited to +-(2^63-1)ns (ca. 292 years)").toString());
    }

    private final long length;
    private final TimeUnit unit;
}
