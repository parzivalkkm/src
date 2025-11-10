// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.Tuple2;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.concurrent.duration:
//            package$, Duration, FiniteDuration, DurationConversions, 
//            Duration$

public final class package
{
    public static class span.
    {

        public static final span. MODULE$ = this;

        static 
        {
            new span.();
        }

        public span.()
        {
        }
    }

    public static class fromNow.
    {

        public static final fromNow. MODULE$ = this;

        static 
        {
            new fromNow.();
        }

        public fromNow.()
        {
        }
    }

    public static class IntMult
    {

        public int i()
        {
            return i;
        }

        public Duration $times(Duration d)
        {
            return .MODULE..extension0(i(), d);
        }

        public FiniteDuration $times(FiniteDuration d)
        {
            return .MODULE..extension1(i(), d);
        }

        public int hashCode()
        {
            return .MODULE..extension(i());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(i(), x$1);
        }

        private final int i;

        public IntMult(int i)
        {
            this.i = i;
            super();
        }
    }

    public static class IntMult.
    {

        public final Duration $times$extension0(int $this, Duration d)
        {
            return d.$times($this);
        }

        public final FiniteDuration $times$extension1(int $this, FiniteDuration d)
        {
            return d.$times($this);
        }

        public final int hashCode$extension(int $this)
        {
            return BoxesRunTime.boxToInteger($this).hashCode();
        }

        public final boolean equals$extension(int $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof IntMult)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            int i = ((IntMult)x$1).i();
            if($this != i) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final IntMult. MODULE$ = this;

        static 
        {
            new IntMult.();
        }

        public IntMult.()
        {
        }
    }

    public static class LongMult
    {

        public long i()
        {
            return i;
        }

        public Duration $times(Duration d)
        {
            return .MODULE..extension0(i(), d);
        }

        public FiniteDuration $times(FiniteDuration d)
        {
            return .MODULE..extension1(i(), d);
        }

        public int hashCode()
        {
            return .MODULE..extension(i());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(i(), x$1);
        }

        private final long i;

        public LongMult(long i)
        {
            this.i = i;
            super();
        }
    }

    public static class LongMult.
    {

        public final Duration $times$extension0(long $this, Duration d)
        {
            return d.$times($this);
        }

        public final FiniteDuration $times$extension1(long $this, FiniteDuration d)
        {
            return d.$times($this);
        }

        public final int hashCode$extension(long $this)
        {
            return BoxesRunTime.boxToLong($this).hashCode();
        }

        public final boolean equals$extension(long $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof LongMult)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            long l = ((LongMult)x$1).i();
            if($this != l) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final LongMult. MODULE$ = this;

        static 
        {
            new LongMult.();
        }

        public LongMult.()
        {
        }
    }

    public static class DoubleMult
    {

        public double f()
        {
            return f;
        }

        public Duration $times(Duration d)
        {
            return .MODULE..extension(f(), d);
        }

        public int hashCode()
        {
            return .MODULE..extension(f());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(f(), x$1);
        }

        private final double f;

        public DoubleMult(double f)
        {
            this.f = f;
            super();
        }
    }

    public static class DoubleMult.
    {

        public final Duration $times$extension(double $this, Duration d)
        {
            return d.$times($this);
        }

        public final int hashCode$extension(double $this)
        {
            return BoxesRunTime.boxToDouble($this).hashCode();
        }

        public final boolean equals$extension(double $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof DoubleMult)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            double d = ((DoubleMult)x$1).f();
            if($this != d) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final DoubleMult. MODULE$ = this;

        static 
        {
            new DoubleMult.();
        }

        public DoubleMult.()
        {
        }
    }

    public static class DurationInt
        implements DurationConversions
    {

        public FiniteDuration nanoseconds()
        {
            return DurationConversions.class.nanoseconds(this);
        }

        public FiniteDuration nanos()
        {
            return DurationConversions.class.nanos(this);
        }

        public FiniteDuration nanosecond()
        {
            return DurationConversions.class.nanosecond(this);
        }

        public FiniteDuration nano()
        {
            return DurationConversions.class.nano(this);
        }

        public FiniteDuration microseconds()
        {
            return DurationConversions.class.microseconds(this);
        }

        public FiniteDuration micros()
        {
            return DurationConversions.class.micros(this);
        }

        public FiniteDuration microsecond()
        {
            return DurationConversions.class.microsecond(this);
        }

        public FiniteDuration micro()
        {
            return DurationConversions.class.micro(this);
        }

        public FiniteDuration milliseconds()
        {
            return DurationConversions.class.milliseconds(this);
        }

        public FiniteDuration millis()
        {
            return DurationConversions.class.millis(this);
        }

        public FiniteDuration millisecond()
        {
            return DurationConversions.class.millisecond(this);
        }

        public FiniteDuration milli()
        {
            return DurationConversions.class.milli(this);
        }

        public FiniteDuration seconds()
        {
            return DurationConversions.class.seconds(this);
        }

        public FiniteDuration second()
        {
            return DurationConversions.class.second(this);
        }

        public FiniteDuration minutes()
        {
            return DurationConversions.class.minutes(this);
        }

        public FiniteDuration minute()
        {
            return DurationConversions.class.minute(this);
        }

        public FiniteDuration hours()
        {
            return DurationConversions.class.hours(this);
        }

        public FiniteDuration hour()
        {
            return DurationConversions.class.hour(this);
        }

        public FiniteDuration days()
        {
            return DurationConversions.class.days(this);
        }

        public FiniteDuration day()
        {
            return DurationConversions.class.day(this);
        }

        public Object nanoseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanoseconds(this, c, ev);
        }

        public Object nanos(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanos(this, c, ev);
        }

        public Object nanosecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanosecond(this, c, ev);
        }

        public Object nano(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nano(this, c, ev);
        }

        public Object microseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microseconds(this, c, ev);
        }

        public Object micros(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micros(this, c, ev);
        }

        public Object microsecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microsecond(this, c, ev);
        }

        public Object micro(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micro(this, c, ev);
        }

        public Object milliseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milliseconds(this, c, ev);
        }

        public Object millis(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millis(this, c, ev);
        }

        public Object millisecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millisecond(this, c, ev);
        }

        public Object milli(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milli(this, c, ev);
        }

        public Object seconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.seconds(this, c, ev);
        }

        public Object second(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.second(this, c, ev);
        }

        public Object minutes(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minutes(this, c, ev);
        }

        public Object minute(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minute(this, c, ev);
        }

        public Object hours(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hours(this, c, ev);
        }

        public Object hour(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hour(this, c, ev);
        }

        public Object days(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.days(this, c, ev);
        }

        public Object day(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.day(this, c, ev);
        }

        public int n()
        {
            return n;
        }

        public FiniteDuration durationIn(TimeUnit unit)
        {
            return .MODULE..extension(n(), unit);
        }

        public int hashCode()
        {
            return .MODULE..extension(n());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(n(), x$1);
        }

        private final int n;

        public DurationInt(int n)
        {
            this.n = n;
            super();
            DurationConversions.class.$init$(this);
        }
    }

    public static class DurationInt.
    {

        public final FiniteDuration durationIn$extension(int $this, TimeUnit unit)
        {
            return Duration$.MODULE$.apply($this, unit);
        }

        public final int hashCode$extension(int $this)
        {
            return BoxesRunTime.boxToInteger($this).hashCode();
        }

        public final boolean equals$extension(int $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof DurationInt)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            int i = ((DurationInt)x$1).n();
            if($this != i) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final DurationInt. MODULE$ = this;

        static 
        {
            new DurationInt.();
        }

        public DurationInt.()
        {
        }
    }

    public static class DurationLong
        implements DurationConversions
    {

        public FiniteDuration nanoseconds()
        {
            return DurationConversions.class.nanoseconds(this);
        }

        public FiniteDuration nanos()
        {
            return DurationConversions.class.nanos(this);
        }

        public FiniteDuration nanosecond()
        {
            return DurationConversions.class.nanosecond(this);
        }

        public FiniteDuration nano()
        {
            return DurationConversions.class.nano(this);
        }

        public FiniteDuration microseconds()
        {
            return DurationConversions.class.microseconds(this);
        }

        public FiniteDuration micros()
        {
            return DurationConversions.class.micros(this);
        }

        public FiniteDuration microsecond()
        {
            return DurationConversions.class.microsecond(this);
        }

        public FiniteDuration micro()
        {
            return DurationConversions.class.micro(this);
        }

        public FiniteDuration milliseconds()
        {
            return DurationConversions.class.milliseconds(this);
        }

        public FiniteDuration millis()
        {
            return DurationConversions.class.millis(this);
        }

        public FiniteDuration millisecond()
        {
            return DurationConversions.class.millisecond(this);
        }

        public FiniteDuration milli()
        {
            return DurationConversions.class.milli(this);
        }

        public FiniteDuration seconds()
        {
            return DurationConversions.class.seconds(this);
        }

        public FiniteDuration second()
        {
            return DurationConversions.class.second(this);
        }

        public FiniteDuration minutes()
        {
            return DurationConversions.class.minutes(this);
        }

        public FiniteDuration minute()
        {
            return DurationConversions.class.minute(this);
        }

        public FiniteDuration hours()
        {
            return DurationConversions.class.hours(this);
        }

        public FiniteDuration hour()
        {
            return DurationConversions.class.hour(this);
        }

        public FiniteDuration days()
        {
            return DurationConversions.class.days(this);
        }

        public FiniteDuration day()
        {
            return DurationConversions.class.day(this);
        }

        public Object nanoseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanoseconds(this, c, ev);
        }

        public Object nanos(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanos(this, c, ev);
        }

        public Object nanosecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanosecond(this, c, ev);
        }

        public Object nano(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nano(this, c, ev);
        }

        public Object microseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microseconds(this, c, ev);
        }

        public Object micros(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micros(this, c, ev);
        }

        public Object microsecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microsecond(this, c, ev);
        }

        public Object micro(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micro(this, c, ev);
        }

        public Object milliseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milliseconds(this, c, ev);
        }

        public Object millis(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millis(this, c, ev);
        }

        public Object millisecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millisecond(this, c, ev);
        }

        public Object milli(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milli(this, c, ev);
        }

        public Object seconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.seconds(this, c, ev);
        }

        public Object second(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.second(this, c, ev);
        }

        public Object minutes(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minutes(this, c, ev);
        }

        public Object minute(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minute(this, c, ev);
        }

        public Object hours(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hours(this, c, ev);
        }

        public Object hour(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hour(this, c, ev);
        }

        public Object days(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.days(this, c, ev);
        }

        public Object day(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.day(this, c, ev);
        }

        public long n()
        {
            return n;
        }

        public FiniteDuration durationIn(TimeUnit unit)
        {
            return .MODULE..extension(n(), unit);
        }

        public int hashCode()
        {
            return .MODULE..extension(n());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(n(), x$1);
        }

        private final long n;

        public DurationLong(long n)
        {
            this.n = n;
            super();
            DurationConversions.class.$init$(this);
        }
    }

    public static class DurationLong.
    {

        public final FiniteDuration durationIn$extension(long $this, TimeUnit unit)
        {
            return Duration$.MODULE$.apply($this, unit);
        }

        public final int hashCode$extension(long $this)
        {
            return BoxesRunTime.boxToLong($this).hashCode();
        }

        public final boolean equals$extension(long $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof DurationLong)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            long l = ((DurationLong)x$1).n();
            if($this != l) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final DurationLong. MODULE$ = this;

        static 
        {
            new DurationLong.();
        }

        public DurationLong.()
        {
        }
    }

    public static class DurationDouble
        implements DurationConversions
    {

        public FiniteDuration nanoseconds()
        {
            return DurationConversions.class.nanoseconds(this);
        }

        public FiniteDuration nanos()
        {
            return DurationConversions.class.nanos(this);
        }

        public FiniteDuration nanosecond()
        {
            return DurationConversions.class.nanosecond(this);
        }

        public FiniteDuration nano()
        {
            return DurationConversions.class.nano(this);
        }

        public FiniteDuration microseconds()
        {
            return DurationConversions.class.microseconds(this);
        }

        public FiniteDuration micros()
        {
            return DurationConversions.class.micros(this);
        }

        public FiniteDuration microsecond()
        {
            return DurationConversions.class.microsecond(this);
        }

        public FiniteDuration micro()
        {
            return DurationConversions.class.micro(this);
        }

        public FiniteDuration milliseconds()
        {
            return DurationConversions.class.milliseconds(this);
        }

        public FiniteDuration millis()
        {
            return DurationConversions.class.millis(this);
        }

        public FiniteDuration millisecond()
        {
            return DurationConversions.class.millisecond(this);
        }

        public FiniteDuration milli()
        {
            return DurationConversions.class.milli(this);
        }

        public FiniteDuration seconds()
        {
            return DurationConversions.class.seconds(this);
        }

        public FiniteDuration second()
        {
            return DurationConversions.class.second(this);
        }

        public FiniteDuration minutes()
        {
            return DurationConversions.class.minutes(this);
        }

        public FiniteDuration minute()
        {
            return DurationConversions.class.minute(this);
        }

        public FiniteDuration hours()
        {
            return DurationConversions.class.hours(this);
        }

        public FiniteDuration hour()
        {
            return DurationConversions.class.hour(this);
        }

        public FiniteDuration days()
        {
            return DurationConversions.class.days(this);
        }

        public FiniteDuration day()
        {
            return DurationConversions.class.day(this);
        }

        public Object nanoseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanoseconds(this, c, ev);
        }

        public Object nanos(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanos(this, c, ev);
        }

        public Object nanosecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nanosecond(this, c, ev);
        }

        public Object nano(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.nano(this, c, ev);
        }

        public Object microseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microseconds(this, c, ev);
        }

        public Object micros(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micros(this, c, ev);
        }

        public Object microsecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.microsecond(this, c, ev);
        }

        public Object micro(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.micro(this, c, ev);
        }

        public Object milliseconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milliseconds(this, c, ev);
        }

        public Object millis(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millis(this, c, ev);
        }

        public Object millisecond(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.millisecond(this, c, ev);
        }

        public Object milli(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.milli(this, c, ev);
        }

        public Object seconds(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.seconds(this, c, ev);
        }

        public Object second(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.second(this, c, ev);
        }

        public Object minutes(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minutes(this, c, ev);
        }

        public Object minute(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.minute(this, c, ev);
        }

        public Object hours(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hours(this, c, ev);
        }

        public Object hour(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.hour(this, c, ev);
        }

        public Object days(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.days(this, c, ev);
        }

        public Object day(Object c, DurationConversions.Classifier ev)
        {
            return DurationConversions.class.day(this, c, ev);
        }

        public double d()
        {
            return d;
        }

        public FiniteDuration durationIn(TimeUnit unit)
        {
            return .MODULE..extension(d(), unit);
        }

        public int hashCode()
        {
            return .MODULE..extension(d());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(d(), x$1);
        }

        private final double d;

        public DurationDouble(double d)
        {
            this.d = d;
            super();
            DurationConversions.class.$init$(this);
        }
    }

    public static class DurationDouble.
    {

        public final FiniteDuration durationIn$extension(double $this, TimeUnit unit)
        {
            Duration duration = Duration$.MODULE$.apply($this, unit);
            if(duration instanceof FiniteDuration)
            {
                FiniteDuration finiteduration = (FiniteDuration)duration;
                return finiteduration;
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Duration DSL not applicable to ").append(BoxesRunTime.boxToDouble($this)).toString());
            }
        }

        public final int hashCode$extension(double $this)
        {
            return BoxesRunTime.boxToDouble($this).hashCode();
        }

        public final boolean equals$extension(double $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof DurationDouble)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            double d = ((DurationDouble)x$1).d();
            if($this != d) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final DurationDouble. MODULE$ = this;

        static 
        {
            new DurationDouble.();
        }

        public DurationDouble.()
        {
        }
    }


    public static double DoubleMult(double d)
    {
        return package$.MODULE$.DoubleMult(d);
    }

    public static long LongMult(long l)
    {
        return package$.MODULE$.LongMult(l);
    }

    public static int IntMult(int i)
    {
        return package$.MODULE$.IntMult(i);
    }

    public static double DurationDouble(double d)
    {
        return package$.MODULE$.DurationDouble(d);
    }

    public static long DurationLong(long l)
    {
        return package$.MODULE$.DurationLong(l);
    }

    public static int DurationInt(int i)
    {
        return package$.MODULE$.DurationInt(i);
    }

    public static Tuple2 durationToPair(Duration duration)
    {
        return package$.MODULE$.durationToPair(duration);
    }

    public static FiniteDuration pairLongToDuration(Tuple2 tuple2)
    {
        return package$.MODULE$.pairLongToDuration(tuple2);
    }

    public static Duration pairIntToDuration(Tuple2 tuple2)
    {
        return package$.MODULE$.pairIntToDuration(tuple2);
    }

    public static TimeUnit SECONDS()
    {
        return package$.MODULE$.SECONDS();
    }

    public static TimeUnit NANOSECONDS()
    {
        return package$.MODULE$.NANOSECONDS();
    }

    public static TimeUnit MINUTES()
    {
        return package$.MODULE$.MINUTES();
    }

    public static TimeUnit MILLISECONDS()
    {
        return package$.MODULE$.MILLISECONDS();
    }

    public static TimeUnit MICROSECONDS()
    {
        return package$.MODULE$.MICROSECONDS();
    }

    public static TimeUnit HOURS()
    {
        return package$.MODULE$.HOURS();
    }

    public static TimeUnit DAYS()
    {
        return package$.MODULE$.DAYS();
    }
}
