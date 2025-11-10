// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Duration.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;
import scala.*;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.immutable.*;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.concurrent.duration:
//            FiniteDuration, Duration

public final class Duration$
    implements Serializable
{

    public Duration apply(double length, TimeUnit unit)
    {
        return fromNanos((double)unit.toNanos(1L) * length);
    }

    public FiniteDuration apply(long length, TimeUnit unit)
    {
        return new FiniteDuration(length, unit);
    }

    public FiniteDuration apply(long length, String unit)
    {
        return new FiniteDuration(length, (TimeUnit)timeUnit().apply(unit));
    }

    public Duration apply(String s)
    {
        String s1;
        Predef$ predef$ = Predef$.MODULE$;
        s1 = (String)scala.collection.TraversableLike.class.filterNot(new StringOps(s), new Serializable() {

            public final boolean apply(char x$1)
            {
                Predef$ predef$5 = Predef$.MODULE$;
                return RichChar$.MODULE$.isWhitespace$extension(x$1);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
        "Inf";
        if("Inf" != null)
            break MISSING_BLOCK_LABEL_42;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_55;
        break MISSING_BLOCK_LABEL_50;
        s1;
        equals();
        JVM INSTR ifeq 55;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_50;
_L2:
        break MISSING_BLOCK_LABEL_55;
        boolean flag;
        flag = true;
        break MISSING_BLOCK_LABEL_113;
        "PlusInf";
        if("PlusInf" != null)
            break MISSING_BLOCK_LABEL_70;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_83;
        break MISSING_BLOCK_LABEL_78;
        s1;
        equals();
        JVM INSTR ifeq 83;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_78;
_L4:
        break MISSING_BLOCK_LABEL_83;
        flag = true;
        break MISSING_BLOCK_LABEL_113;
        "+Inf";
        if("+Inf" != null)
            break MISSING_BLOCK_LABEL_98;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_111;
        break MISSING_BLOCK_LABEL_106;
        s1;
        equals();
        JVM INSTR ifeq 111;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_106;
_L6:
        break MISSING_BLOCK_LABEL_111;
        flag = true;
        break MISSING_BLOCK_LABEL_113;
        flag = false;
        Object obj;
        if(flag)
        {
            obj = Inf();
            break MISSING_BLOCK_LABEL_411;
        }
        "MinusInf";
        if("MinusInf" != null)
            break MISSING_BLOCK_LABEL_141;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_155;
        break MISSING_BLOCK_LABEL_149;
        s1;
        equals();
        JVM INSTR ifeq 155;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_149;
_L8:
        break MISSING_BLOCK_LABEL_155;
        boolean flag1;
        flag1 = true;
        break MISSING_BLOCK_LABEL_187;
        "-Inf";
        if("-Inf" != null)
            break MISSING_BLOCK_LABEL_170;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_184;
        break MISSING_BLOCK_LABEL_178;
        s1;
        equals();
        JVM INSTR ifeq 184;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_178;
_L10:
        break MISSING_BLOCK_LABEL_184;
        flag1 = true;
        break MISSING_BLOCK_LABEL_187;
        flag1 = false;
        if(flag1)
        {
            obj = MinusInf();
        } else
        {
            Predef$ predef$1 = Predef$.MODULE$;
            String s2 = (String)scala.collection.IndexedSeqOptimized.class.reverse(new StringOps(s1));
            Predef$ predef$2 = Predef$.MODULE$;
            String s3 = (String)scala.collection.IndexedSeqOptimized.class.takeWhile(new StringOps(s2), new Serializable() {

                public final boolean apply(char x$2)
                {
                    Predef$ predef$5 = Predef$.MODULE$;
                    return RichChar$.MODULE$.isLetter$extension(x$2);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
                }

                public static final long serialVersionUID = 0L;

            }
);
            Predef$ predef$3 = Predef$.MODULE$;
            String unitName = (String)scala.collection.IndexedSeqOptimized.class.reverse(new StringOps(s3));
            Option option = timeUnit().get(unitName);
            if(!(option instanceof Some))
                break MISSING_BLOCK_LABEL_414;
            Some some = (Some)option;
            Predef$ predef$4 = Predef$.MODULE$;
            String valueStr = (String)scala.collection.IndexedSeqOptimized.class.dropRight(new StringOps(s1), unitName.length());
            double valueD = Double.parseDouble(valueStr);
            if(valueD >= -9007199254740992D && valueD <= 9007199254740992D)
            {
                obj = fromNanos((double)((TimeUnit)some.x()).toNanos(1L) * valueD);
            } else
            {
                TimeUnit timeunit = (TimeUnit)some.x();
                long l = Long.parseLong(valueStr);
                Duration$ duration$ = this;
                obj = new FiniteDuration(l, timeunit);
            }
        }
        return ((Duration) (obj));
        throw new NumberFormatException((new StringBuilder()).append("format error ").append(s).toString());
    }

    public List scala$concurrent$duration$Duration$$words(String s)
    {
        return Predef$.MODULE$.refArrayOps((Object[])s.trim().split("\\s+")).toList();
    }

    public List scala$concurrent$duration$Duration$$expandLabels(String labels)
    {
        List list = scala$concurrent$duration$Duration$$words(labels);
        if(list instanceof scala.collection.immutable..colon.colon)
        {
            scala.collection.immutable..colon.colon colon = (scala.collection.immutable..colon.colon)list;
            Tuple2 tuple2 = new Tuple2(colon.hd$1(), colon.tl$1());
            String hd = (String)tuple2._1();
            List rest = (List)tuple2._2();
            return ((List)rest.flatMap(new Serializable() {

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
, List$.MODULE$.canBuildFrom())).$colon$colon(hd);
        } else
        {
            throw new MatchError(list);
        }
    }

    public Map timeUnitName()
    {
        return timeUnitName;
    }

    public Map timeUnit()
    {
        return timeUnit;
    }

    public Option unapply(String s)
    {
        Option option;
        Duration duration;
        return ((Option) ((option = liftedTree1$1(s)).isEmpty() ? None$.MODULE$ : (Option)MODULE$.unapply(duration = (Duration)option.get())));
    }

    public Option unapply(Duration d)
    {
        return ((Option) (d.isFinite() ? new Some(new Tuple2(BoxesRunTime.boxToLong(d.length()), d.unit())) : None$.MODULE$));
    }

    public Duration fromNanos(double nanos)
    {
        if(!Predef$.MODULE$.double2Double(nanos).isInfinite()) goto _L2; else goto _L1
_L1:
        nanos <= (double)0 ? MinusInf() : Inf();
          goto _L3
_L2:
        if(!Predef$.MODULE$.double2Double(nanos).isNaN()) goto _L5; else goto _L4
_L4:
        Undefined();
          goto _L3
_L5:
        if(nanos > (double)0x7fffffffffffffffL || nanos < (double)0x8000000000000000L)
            throw new IllegalArgumentException((new StringBuilder()).append("trying to construct too large duration with ").append(BoxesRunTime.boxToDouble(nanos)).append("ns").toString());
        fromNanos((long)(nanos + 0.5D));
_L3:
        return;
    }

    public FiniteDuration fromNanos(long nanos)
    {
        return nanos % 0x4e94914f0000L != 0L ? nanos % 0x34630b8a000L != 0L ? nanos % 0xdf8475800L != 0L ? nanos % 0x3b9aca00L != 0L ? nanos % 0xf4240L != 0L ? nanos % 1000L != 0L ? apply(nanos, TimeUnit.NANOSECONDS) : apply(nanos / 1000L, TimeUnit.MICROSECONDS) : apply(nanos / 0xf4240L, TimeUnit.MILLISECONDS) : apply(nanos / 0x3b9aca00L, TimeUnit.SECONDS) : apply(nanos / 0xdf8475800L, TimeUnit.MINUTES) : apply(nanos / 0x34630b8a000L, TimeUnit.HOURS) : apply(nanos / 0x4e94914f0000L, TimeUnit.DAYS);
    }

    public FiniteDuration Zero()
    {
        return Zero;
    }

    public Duration.Infinite Undefined()
    {
        return Undefined;
    }

    public Duration.Infinite Inf()
    {
        return Inf;
    }

    public Duration.Infinite MinusInf()
    {
        return MinusInf;
    }

    public FiniteDuration create(long length, TimeUnit unit)
    {
        return apply(length, unit);
    }

    public Duration create(double length, TimeUnit unit)
    {
        return apply(length, unit);
    }

    public FiniteDuration create(long length, String unit)
    {
        return apply(length, unit);
    }

    public Duration create(String s)
    {
        return apply(s);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private final Option liftedTree1$1(String s$1)
    {
        new Some(apply(s$1));
          goto _L1
        JVM INSTR pop ;
        None$.MODULE$;
_L1:
        return;
    }

    private Duration$()
    {
        MODULE$ = this;
        this;
        List$.MODULE$;
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[7];
        atuple2;
        Predef$ predef$ = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(TimeUnit.DAYS, "d day");
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_55;
_L2:
        Predef$ predef$1 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2(TimeUnit.HOURS, "h hour");
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_71;
_L4:
        2;
        break MISSING_BLOCK_LABEL_81;
        Predef$ predef$2 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 3 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L4
        new Tuple2(TimeUnit.MINUTES, "min minute");
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_97;
_L5:
        3;
        break MISSING_BLOCK_LABEL_107;
        Predef$ predef$3 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 4 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L5
        new Tuple2(TimeUnit.SECONDS, "s sec second");
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_123;
_L6:
        4;
        break MISSING_BLOCK_LABEL_133;
        Predef$ predef$4 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 5 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L6
        new Tuple2(TimeUnit.MILLISECONDS, "ms milli millisecond");
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_149;
_L7:
        5;
        break MISSING_BLOCK_LABEL_159;
        Predef$ predef$5 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 6 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L7
        new Tuple2(TimeUnit.MICROSECONDS, "\265s micro microsecond");
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_176;
_L8:
        6;
        break MISSING_BLOCK_LABEL_186;
        Predef$ predef$6 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 7 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L8
        new Tuple2(TimeUnit.NANOSECONDS, "ns nano nanosecond");
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        timeUnitLabels;
        timeUnitName = timeUnitLabels.toMap(Predef$.MODULE$.conforms()).mapValues(new anonfun._cls3()).toMap(Predef$.MODULE$.conforms());
        timeUnit = ((TraversableOnce)timeUnitLabels.flatMap(new anonfun._cls4(), List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.conforms());
        Zero = new FiniteDuration(0L, TimeUnit.DAYS);
        Undefined = new anon._cls1();
        Inf = new anon._cls2();
        MinusInf = new anon._cls3();
        return;
    }

    public static final Duration$ MODULE$;
    private final double maxPreciseDouble;
    private final List timeUnitLabels;
    private final Map timeUnitName;
    private final Map timeUnit;
    private final long B5s_per_ns;
    private final long ms_per_ns;
    private final long s_per_ns;
    private final long min_per_ns;
    private final long h_per_ns;
    private final long d_per_ns;
    private final FiniteDuration Zero;
    private final Duration.Infinite Undefined;
    private final Duration.Infinite Inf;
    private final Duration.Infinite MinusInf;

    static 
    {
        new Duration$();
    }
}
