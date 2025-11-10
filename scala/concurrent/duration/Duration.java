// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Duration.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.*;
import scala.collection.LinearSeqOptimized;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.StringBuilder;
import scala.math.*;
import scala.runtime.*;

// Referenced classes of package scala.concurrent.duration:
//            Duration$, FiniteDuration

public abstract class Duration
    implements Serializable, Ordered
{
    public static abstract class Infinite extends Duration
    {

        public Duration $plus(Duration other)
        {
            Infinite infinite1;
label0:
            {
                if(other == Duration$.MODULE$.Undefined())
                {
                    infinite1 = Duration$.MODULE$.Undefined();
                    break label0;
                }
                if(other instanceof Infinite)
                {
                    Infinite infinite = (Infinite)other;
                    if(infinite != this)
                    {
                        infinite1 = Duration$.MODULE$.Undefined();
                        break label0;
                    }
                }
                infinite1 = this;
            }
            return infinite1;
        }

        public Duration $minus(Duration other)
        {
            Infinite infinite1;
label0:
            {
                if(other == Duration$.MODULE$.Undefined())
                {
                    infinite1 = Duration$.MODULE$.Undefined();
                    break label0;
                }
                if(other instanceof Infinite)
                {
                    Infinite infinite = (Infinite)other;
                    if(infinite == this)
                    {
                        infinite1 = Duration$.MODULE$.Undefined();
                        break label0;
                    }
                }
                infinite1 = this;
            }
            return infinite1;
        }

        public Duration $times(double factor)
        {
            return ((Duration) (factor != 0.0D && !Predef$.MODULE$.double2Double(factor).isNaN() ? factor >= 0.0D ? this : unary_$minus() : Duration$.MODULE$.Undefined()));
        }

        public Duration $div(double divisor)
        {
            if(!Predef$.MODULE$.double2Double(divisor).isNaN() && !Predef$.MODULE$.double2Double(divisor).isInfinite()) goto _L2; else goto _L1
_L1:
            Duration$.MODULE$.Undefined();
              goto _L3
_L2:
            Predef$ predef$ = Predef$.MODULE$;
            (new RichDouble(divisor)).compare(BoxesRunTime.boxToDouble(0.0D)) >= 0 ? this : unary_$minus();
_L3:
            return;
        }

        public double $div(Duration divisor)
        {
            double d;
            if(divisor instanceof Infinite)
                d = (0.0D / 0.0D);
            else
                d = (1.0D / 0.0D) * (double)($greater(Duration$.MODULE$.Zero()) ^ divisor.$greater$eq(Duration$.MODULE$.Zero()) ? -1 : 1);
            return d;
        }

        public final boolean isFinite()
        {
            return false;
        }

        private Nothing$ fail(String what)
        {
            throw new IllegalArgumentException((new StringContext(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
                "", " not allowed on infinite Durations"
            })))).s(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                what
            })))));
        }

        public final long length()
        {
            throw fail("length");
        }

        public final TimeUnit unit()
        {
            throw fail("unit");
        }

        public final long toNanos()
        {
            throw fail("toNanos");
        }

        public final long toMicros()
        {
            throw fail("toMicros");
        }

        public final long toMillis()
        {
            throw fail("toMillis");
        }

        public final long toSeconds()
        {
            throw fail("toSeconds");
        }

        public final long toMinutes()
        {
            throw fail("toMinutes");
        }

        public final long toHours()
        {
            throw fail("toHours");
        }

        public final long toDays()
        {
            throw fail("toDays");
        }

        public Infinite()
        {
        }
    }

    public static class DurationIsOrdered.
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

        public int compare(Duration a, Duration b)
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
            return compare((Duration)x, (Duration)y);
        }

        public static final DurationIsOrdered. MODULE$ = this;

        static 
        {
            new DurationIsOrdered.();
        }

        public DurationIsOrdered.()
        {
            scala.math.PartialOrdering.class.$init$(this);
            scala.math.Ordering.class.$init$(this);
        }
    }


    public static Duration create(String s)
    {
        return Duration$.MODULE$.create(s);
    }

    public static FiniteDuration create(long l, String s)
    {
        return Duration$.MODULE$.create(l, s);
    }

    public static Duration create(double d, TimeUnit timeunit)
    {
        return Duration$.MODULE$.create(d, timeunit);
    }

    public static FiniteDuration create(long l, TimeUnit timeunit)
    {
        return Duration$.MODULE$.create(l, timeunit);
    }

    public static Infinite MinusInf()
    {
        return Duration$.MODULE$.MinusInf();
    }

    public static Infinite Inf()
    {
        return Duration$.MODULE$.Inf();
    }

    public static Infinite Undefined()
    {
        return Duration$.MODULE$.Undefined();
    }

    public static FiniteDuration Zero()
    {
        return Duration$.MODULE$.Zero();
    }

    public static FiniteDuration fromNanos(long l)
    {
        return Duration$.MODULE$.fromNanos(l);
    }

    public static Duration fromNanos(double d)
    {
        return Duration$.MODULE$.fromNanos(d);
    }

    public static Option unapply(Duration duration)
    {
        return Duration$.MODULE$.unapply(duration);
    }

    public static Option unapply(String s)
    {
        return Duration$.MODULE$.unapply(s);
    }

    public static Duration apply(String s)
    {
        return Duration$.MODULE$.apply(s);
    }

    public static FiniteDuration apply(long l, String s)
    {
        return Duration$.MODULE$.apply(l, s);
    }

    public static FiniteDuration apply(long l, TimeUnit timeunit)
    {
        return Duration$.MODULE$.apply(l, timeunit);
    }

    public static Duration apply(double d, TimeUnit timeunit)
    {
        return Duration$.MODULE$.apply(d, timeunit);
    }

    public boolean $less(Object that)
    {
        return scala.math.Ordered.class.$less(this, that);
    }

    public boolean $greater(Object that)
    {
        return scala.math.Ordered.class.$greater(this, that);
    }

    public boolean $less$eq(Object that)
    {
        return scala.math.Ordered.class.$less$eq(this, that);
    }

    public boolean $greater$eq(Object that)
    {
        return scala.math.Ordered.class.$greater$eq(this, that);
    }

    public int compareTo(Object that)
    {
        return scala.math.Ordered.class.compareTo(this, that);
    }

    public abstract long length();

    public abstract TimeUnit unit();

    public abstract long toNanos();

    public abstract long toMicros();

    public abstract long toMillis();

    public abstract long toSeconds();

    public abstract long toMinutes();

    public abstract long toHours();

    public abstract long toDays();

    public abstract double toUnit(TimeUnit timeunit);

    public abstract Duration $plus(Duration duration);

    public abstract Duration $minus(Duration duration);

    public abstract Duration $times(double d);

    public abstract Duration $div(double d);

    public abstract double $div(Duration duration);

    public abstract Duration unary_$minus();

    public abstract boolean isFinite();

    public Duration min(Duration other)
    {
        return $less(other) ? this : other;
    }

    public Duration max(Duration other)
    {
        return $greater(other) ? this : other;
    }

    public Duration div(double divisor)
    {
        return $div(divisor);
    }

    public double div(Duration other)
    {
        return $div(other);
    }

    public boolean gt(Duration other)
    {
        return $greater(other);
    }

    public boolean gteq(Duration other)
    {
        return $greater$eq(other);
    }

    public boolean lt(Duration other)
    {
        return $less(other);
    }

    public boolean lteq(Duration other)
    {
        return $less$eq(other);
    }

    public Duration minus(Duration other)
    {
        return $minus(other);
    }

    public Duration mul(double factor)
    {
        return $times(factor);
    }

    public Duration neg()
    {
        return unary_$minus();
    }

    public Duration plus(Duration other)
    {
        return $plus(other);
    }

    public Duration()
    {
        scala.math.Ordered.class.$init$(this);
    }

    // Unreferenced inner class scala/concurrent/duration/Duration$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends Infinite
    {

        public String toString()
        {
            return "Duration.Undefined";
        }

        public boolean equals(Object other)
        {
            return false;
        }

        public Duration $plus(Duration other)
        {
            return this;
        }

        public Duration $minus(Duration other)
        {
            return this;
        }

        public Duration $times(double factor)
        {
            return this;
        }

        public Duration $div(double factor)
        {
            return this;
        }

        public double $div(Duration other)
        {
            return (0.0D / 0.0D);
        }

        public int compare(Duration other)
        {
            return other != this ? 1 : 0;
        }

        public Duration unary_$minus()
        {
            return this;
        }

        public double toUnit(TimeUnit unit)
        {
            return (0.0D / 0.0D);
        }

        public volatile int compare(Object that)
        {
            return compare((Duration)that);
        }

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends Infinite
    {

        public String toString()
        {
            return "Duration.Inf";
        }

        public int compare(Duration other)
        {
            byte byte0;
            if(other == Duration$.MODULE$.Undefined())
                byte0 = -1;
            else
            if(other == this)
                byte0 = 0;
            else
                byte0 = 1;
            return byte0;
        }

        public Duration unary_$minus()
        {
            return Duration$.MODULE$.MinusInf();
        }

        public double toUnit(TimeUnit unit)
        {
            return (1.0D / 0.0D);
        }

        public volatile int compare(Object that)
        {
            return compare((Duration)that);
        }

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anon$3

/* anonymous class */
    public static class .anon._cls3 extends Infinite
    {

        public String toString()
        {
            return "Duration.MinusInf";
        }

        public int compare(Duration other)
        {
            return other != this ? -1 : 0;
        }

        public Duration unary_$minus()
        {
            return Duration$.MODULE$.Inf();
        }

        public double toUnit(TimeUnit unit)
        {
            return (-1.0D / 0.0D);
        }

        public volatile int compare(Object that)
        {
            return compare((Duration)that);
        }

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char x$1)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return RichChar$.MODULE$.isWhitespace$extension(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char x$2)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return RichChar$.MODULE$.isLetter$extension(x$2);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anonfun$3

/* anonymous class */
    public static class .anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String s)
        {
            return (String)Duration$.MODULE$.scala$concurrent$duration$Duration$$words(s).last();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anonfun$4

/* anonymous class */
    public static class .anonfun._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return (List)Duration$.MODULE$.scala$concurrent$duration$Duration$$expandLabels((String)x0$1._2()).map(new Serializable(x0$1) {

                    public final Tuple2 apply(String x$5)
                    {
                        Predef$ predef$ = Predef$.MODULE$;
                        Object obj = x1$1._1();
                        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
                        return new Tuple2(x$5, obj);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((String)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Tuple2 x1$1;

                    public 
                    {
                        this.x1$1 = x1$1;
                        super();
                    }
                }
, List$.MODULE$.canBuildFrom());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/duration/Duration$$anonfun$scala$concurrent$duration$Duration$$expandLabels$1

/* anonymous class */
    public static class .anonfun.scala.concurrent.duration.Duration..expandLabels._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(String s)
        {
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
                s, (new StringBuilder()).append(s).append("s").toString()
            })));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
