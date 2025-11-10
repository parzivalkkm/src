// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Numeric.scala

package scala.math;

import scala.*;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.math:
//            Ordering, Integral, PartialOrdering, BigInt, 
//            BigInt$, Fractional, BigDecimal$, BigDecimal

public interface Numeric
    extends Ordering
{
    public class Ops
    {

        public Object $plus(Object rhs)
        {
            return scala$math$Numeric$Ops$$$outer().plus(lhs, rhs);
        }

        public Object $minus(Object rhs)
        {
            return scala$math$Numeric$Ops$$$outer().minus(lhs, rhs);
        }

        public Object $times(Object rhs)
        {
            return scala$math$Numeric$Ops$$$outer().times(lhs, rhs);
        }

        public Object unary_$minus()
        {
            return scala$math$Numeric$Ops$$$outer().negate(lhs);
        }

        public Object abs()
        {
            return scala$math$Numeric$Ops$$$outer().abs(lhs);
        }

        public int signum()
        {
            return scala$math$Numeric$Ops$$$outer().signum(lhs);
        }

        public int toInt()
        {
            return scala$math$Numeric$Ops$$$outer().toInt(lhs);
        }

        public long toLong()
        {
            return scala$math$Numeric$Ops$$$outer().toLong(lhs);
        }

        public float toFloat()
        {
            return scala$math$Numeric$Ops$$$outer().toFloat(lhs);
        }

        public double toDouble()
        {
            return scala$math$Numeric$Ops$$$outer().toDouble(lhs);
        }

        public Numeric scala$math$Numeric$Ops$$$outer()
        {
            return $outer;
        }

        private final Object lhs;
        public final Numeric $outer;

        public Ops(Object lhs)
        {
            this.lhs = lhs;
            if(Numeric.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Numeric.this;
                super();
                return;
            }
        }
    }

    public static class Implicits.
        implements ExtraImplicits
    {

        public Ops infixNumericOps(Object x, Numeric num)
        {
            return ExtraImplicits.class.infixNumericOps(this, x, num);
        }

        public static final Implicits. MODULE$ = this;

        static 
        {
            new Implicits.();
        }

        public Implicits.()
        {
            ExtraImplicits.class..init.(this);
        }
    }

    public static interface IntIsIntegral
        extends Integral
    {

        public abstract int plus(int i, int j);

        public abstract int minus(int i, int j);

        public abstract int times(int i, int j);

        public abstract int quot(int i, int j);

        public abstract int rem(int i, int j);

        public abstract int negate(int i);

        public abstract int fromInt(int i);

        public abstract int toInt(int i);

        public abstract long toLong(int i);

        public abstract float toFloat(int i);

        public abstract double toDouble(int i);
    }

    public static class IntIsIntegral.
        implements IntIsIntegral, Ordering.IntOrdering
    {
        private class class
        {

            public static Object zero(Numeric $this)
            {
                return $this.fromInt(0);
            }

            public static Object one(Numeric $this)
            {
                return $this.fromInt(1);
            }

            public static Object abs(Numeric $this, Object x)
            {
                return $this.lt(x, $this.zero()) ? $this.negate(x) : x;
            }

            public static int signum(Numeric $this, Object x)
            {
                return $this.lt(x, $this.zero()) ? -1 : ((int) ($this.gt(x, $this.zero()) ? 1 : 0));
            }

            public static Ops mkNumericOps(Numeric $this, Object lhs)
            {
                return $this. new Ops(lhs);
            }

            public static void $init$(Numeric numeric)
            {
            }
        }


        public int compare(int x, int y)
        {
            return Ordering.IntOrdering.class.compare(this, x, y);
        }

        public int plus(int x, int y)
        {
            return IntIsIntegral.class.plus(this, x, y);
        }

        public int minus(int x, int y)
        {
            return IntIsIntegral.class.minus(this, x, y);
        }

        public int times(int x, int y)
        {
            return IntIsIntegral.class.times(this, x, y);
        }

        public int quot(int x, int y)
        {
            return IntIsIntegral.class.quot(this, x, y);
        }

        public int rem(int x, int y)
        {
            return IntIsIntegral.class.rem(this, x, y);
        }

        public int negate(int x)
        {
            return IntIsIntegral.class.negate(this, x);
        }

        public int fromInt(int x)
        {
            return IntIsIntegral.class.fromInt(this, x);
        }

        public int toInt(int x)
        {
            return IntIsIntegral.class.toInt(this, x);
        }

        public long toLong(int x)
        {
            return IntIsIntegral.class.toLong(this, x);
        }

        public float toFloat(int x)
        {
            return IntIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(int x)
        {
            return IntIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToInt(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToInt(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToInt(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToInt(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToInteger(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToInteger(negate(BoxesRunTime.unboxToInt(x)));
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToInteger(rem(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToInteger(quot(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToInteger(times(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToInteger(minus(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToInteger(plus(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y)));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y));
        }

        public static final IntIsIntegral. MODULE$ = this;

        static 
        {
            new IntIsIntegral.();
        }

        public IntIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            IntIsIntegral.class..init.(this);
            Ordering.IntOrdering.class.$init$(this);
        }
    }

    public static interface ExtraImplicits
    {

        public abstract Ops infixNumericOps(Object obj, Numeric numeric);
    }

    public static interface ByteIsIntegral
        extends Integral
    {

        public abstract byte plus(byte byte0, byte byte1);

        public abstract byte minus(byte byte0, byte byte1);

        public abstract byte times(byte byte0, byte byte1);

        public abstract byte quot(byte byte0, byte byte1);

        public abstract byte rem(byte byte0, byte byte1);

        public abstract byte negate(byte byte0);

        public abstract byte fromInt(int i);

        public abstract int toInt(byte byte0);

        public abstract long toLong(byte byte0);

        public abstract float toFloat(byte byte0);

        public abstract double toDouble(byte byte0);
    }

    public static class ByteIsIntegral.
        implements ByteIsIntegral, Ordering.ByteOrdering
    {

        public int compare(byte x, byte y)
        {
            return Ordering.ByteOrdering.class.compare(this, x, y);
        }

        public byte plus(byte x, byte y)
        {
            return ByteIsIntegral.class.plus(this, x, y);
        }

        public byte minus(byte x, byte y)
        {
            return ByteIsIntegral.class.minus(this, x, y);
        }

        public byte times(byte x, byte y)
        {
            return ByteIsIntegral.class.times(this, x, y);
        }

        public byte quot(byte x, byte y)
        {
            return ByteIsIntegral.class.quot(this, x, y);
        }

        public byte rem(byte x, byte y)
        {
            return ByteIsIntegral.class.rem(this, x, y);
        }

        public byte negate(byte x)
        {
            return ByteIsIntegral.class.negate(this, x);
        }

        public byte fromInt(int x)
        {
            return ByteIsIntegral.class.fromInt(this, x);
        }

        public int toInt(byte x)
        {
            return ByteIsIntegral.class.toInt(this, x);
        }

        public long toLong(byte x)
        {
            return ByteIsIntegral.class.toLong(this, x);
        }

        public float toFloat(byte x)
        {
            return ByteIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(byte x)
        {
            return ByteIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToByte(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToByte(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToByte(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToByte(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToByte(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToByte(negate(BoxesRunTime.unboxToByte(x)));
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToByte(rem(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToByte(quot(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToByte(times(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToByte(minus(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToByte(plus(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y)));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y));
        }

        public static final ByteIsIntegral. MODULE$ = this;

        static 
        {
            new ByteIsIntegral.();
        }

        public ByteIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            ByteIsIntegral.class..init.(this);
            Ordering.ByteOrdering.class.$init$(this);
        }
    }

    public static interface CharIsIntegral
        extends Integral
    {

        public abstract char plus(char c, char c1);

        public abstract char minus(char c, char c1);

        public abstract char times(char c, char c1);

        public abstract char quot(char c, char c1);

        public abstract char rem(char c, char c1);

        public abstract char negate(char c);

        public abstract char fromInt(int i);

        public abstract int toInt(char c);

        public abstract long toLong(char c);

        public abstract float toFloat(char c);

        public abstract double toDouble(char c);
    }

    public static class CharIsIntegral.
        implements CharIsIntegral, Ordering.CharOrdering
    {

        public int compare(char x, char y)
        {
            return Ordering.CharOrdering.class.compare(this, x, y);
        }

        public char plus(char x, char y)
        {
            return CharIsIntegral.class.plus(this, x, y);
        }

        public char minus(char x, char y)
        {
            return CharIsIntegral.class.minus(this, x, y);
        }

        public char times(char x, char y)
        {
            return CharIsIntegral.class.times(this, x, y);
        }

        public char quot(char x, char y)
        {
            return CharIsIntegral.class.quot(this, x, y);
        }

        public char rem(char x, char y)
        {
            return CharIsIntegral.class.rem(this, x, y);
        }

        public char negate(char x)
        {
            return CharIsIntegral.class.negate(this, x);
        }

        public char fromInt(int x)
        {
            return CharIsIntegral.class.fromInt(this, x);
        }

        public int toInt(char x)
        {
            return CharIsIntegral.class.toInt(this, x);
        }

        public long toLong(char x)
        {
            return CharIsIntegral.class.toLong(this, x);
        }

        public float toFloat(char x)
        {
            return CharIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(char x)
        {
            return CharIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToChar(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToChar(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToChar(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToChar(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToCharacter(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToCharacter(negate(BoxesRunTime.unboxToChar(x)));
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToCharacter(rem(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToCharacter(quot(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToCharacter(times(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToCharacter(minus(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToCharacter(plus(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y)));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y));
        }

        public static final CharIsIntegral. MODULE$ = this;

        static 
        {
            new CharIsIntegral.();
        }

        public CharIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            CharIsIntegral.class..init.(this);
            Ordering.CharOrdering.class.$init$(this);
        }
    }

    public static interface LongIsIntegral
        extends Integral
    {

        public abstract long plus(long l, long l1);

        public abstract long minus(long l, long l1);

        public abstract long times(long l, long l1);

        public abstract long quot(long l, long l1);

        public abstract long rem(long l, long l1);

        public abstract long negate(long l);

        public abstract long fromInt(int i);

        public abstract int toInt(long l);

        public abstract long toLong(long l);

        public abstract float toFloat(long l);

        public abstract double toDouble(long l);
    }

    public static class LongIsIntegral.
        implements LongIsIntegral, Ordering.LongOrdering
    {

        public int compare(long x, long y)
        {
            return Ordering.LongOrdering.class.compare(this, x, y);
        }

        public long plus(long x, long y)
        {
            return LongIsIntegral.class.plus(this, x, y);
        }

        public long minus(long x, long y)
        {
            return LongIsIntegral.class.minus(this, x, y);
        }

        public long times(long x, long y)
        {
            return LongIsIntegral.class.times(this, x, y);
        }

        public long quot(long x, long y)
        {
            return LongIsIntegral.class.quot(this, x, y);
        }

        public long rem(long x, long y)
        {
            return LongIsIntegral.class.rem(this, x, y);
        }

        public long negate(long x)
        {
            return LongIsIntegral.class.negate(this, x);
        }

        public long fromInt(int x)
        {
            return LongIsIntegral.class.fromInt(this, x);
        }

        public int toInt(long x)
        {
            return LongIsIntegral.class.toInt(this, x);
        }

        public long toLong(long x)
        {
            return LongIsIntegral.class.toLong(this, x);
        }

        public float toFloat(long x)
        {
            return LongIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(long x)
        {
            return LongIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToLong(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToLong(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToLong(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToLong(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToLong(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToLong(negate(BoxesRunTime.unboxToLong(x)));
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToLong(rem(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToLong(quot(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToLong(times(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToLong(minus(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToLong(plus(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y)));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y));
        }

        public static final LongIsIntegral. MODULE$ = this;

        static 
        {
            new LongIsIntegral.();
        }

        public LongIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            LongIsIntegral.class..init.(this);
            Ordering.LongOrdering.class.$init$(this);
        }
    }

    public static interface ShortIsIntegral
        extends Integral
    {

        public abstract short plus(short word0, short word1);

        public abstract short minus(short word0, short word1);

        public abstract short times(short word0, short word1);

        public abstract short quot(short word0, short word1);

        public abstract short rem(short word0, short word1);

        public abstract short negate(short word0);

        public abstract short fromInt(int i);

        public abstract int toInt(short word0);

        public abstract long toLong(short word0);

        public abstract float toFloat(short word0);

        public abstract double toDouble(short word0);
    }

    public static class ShortIsIntegral.
        implements ShortIsIntegral, Ordering.ShortOrdering
    {

        public int compare(short x, short y)
        {
            return Ordering.ShortOrdering.class.compare(this, x, y);
        }

        public short plus(short x, short y)
        {
            return ShortIsIntegral.class.plus(this, x, y);
        }

        public short minus(short x, short y)
        {
            return ShortIsIntegral.class.minus(this, x, y);
        }

        public short times(short x, short y)
        {
            return ShortIsIntegral.class.times(this, x, y);
        }

        public short quot(short x, short y)
        {
            return ShortIsIntegral.class.quot(this, x, y);
        }

        public short rem(short x, short y)
        {
            return ShortIsIntegral.class.rem(this, x, y);
        }

        public short negate(short x)
        {
            return ShortIsIntegral.class.negate(this, x);
        }

        public short fromInt(int x)
        {
            return ShortIsIntegral.class.fromInt(this, x);
        }

        public int toInt(short x)
        {
            return ShortIsIntegral.class.toInt(this, x);
        }

        public long toLong(short x)
        {
            return ShortIsIntegral.class.toLong(this, x);
        }

        public float toFloat(short x)
        {
            return ShortIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(short x)
        {
            return ShortIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToShort(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToShort(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToShort(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToShort(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToShort(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToShort(negate(BoxesRunTime.unboxToShort(x)));
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToShort(rem(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToShort(quot(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToShort(times(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToShort(minus(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToShort(plus(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y)));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y));
        }

        public static final ShortIsIntegral. MODULE$ = this;

        static 
        {
            new ShortIsIntegral.();
        }

        public ShortIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            ShortIsIntegral.class..init.(this);
            Ordering.ShortOrdering.class.$init$(this);
        }
    }

    public static interface BigIntIsIntegral
        extends Integral
    {

        public abstract BigInt plus(BigInt bigint, BigInt bigint1);

        public abstract BigInt minus(BigInt bigint, BigInt bigint1);

        public abstract BigInt times(BigInt bigint, BigInt bigint1);

        public abstract BigInt quot(BigInt bigint, BigInt bigint1);

        public abstract BigInt rem(BigInt bigint, BigInt bigint1);

        public abstract BigInt negate(BigInt bigint);

        public abstract BigInt fromInt(int i);

        public abstract int toInt(BigInt bigint);

        public abstract long toLong(BigInt bigint);

        public abstract float toFloat(BigInt bigint);

        public abstract double toDouble(BigInt bigint);
    }

    public static class BigIntIsIntegral.
        implements BigIntIsIntegral, Ordering.BigIntOrdering
    {

        public int compare(BigInt x, BigInt y)
        {
            return Ordering.BigIntOrdering.class.compare(this, x, y);
        }

        public BigInt plus(BigInt x, BigInt y)
        {
            return BigIntIsIntegral.class.plus(this, x, y);
        }

        public BigInt minus(BigInt x, BigInt y)
        {
            return BigIntIsIntegral.class.minus(this, x, y);
        }

        public BigInt times(BigInt x, BigInt y)
        {
            return BigIntIsIntegral.class.times(this, x, y);
        }

        public BigInt quot(BigInt x, BigInt y)
        {
            return BigIntIsIntegral.class.quot(this, x, y);
        }

        public BigInt rem(BigInt x, BigInt y)
        {
            return BigIntIsIntegral.class.rem(this, x, y);
        }

        public BigInt negate(BigInt x)
        {
            return BigIntIsIntegral.class.negate(this, x);
        }

        public BigInt fromInt(int x)
        {
            return BigIntIsIntegral.class.fromInt(this, x);
        }

        public int toInt(BigInt x)
        {
            return BigIntIsIntegral.class.toInt(this, x);
        }

        public long toLong(BigInt x)
        {
            return BigIntIsIntegral.class.toLong(this, x);
        }

        public float toFloat(BigInt x)
        {
            return BigIntIsIntegral.class.toFloat(this, x);
        }

        public double toDouble(BigInt x)
        {
            return BigIntIsIntegral.class.toDouble(this, x);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble((BigInt)x);
        }

        public volatile float toFloat(Object x)
        {
            return toFloat((BigInt)x);
        }

        public volatile long toLong(Object x)
        {
            return toLong((BigInt)x);
        }

        public volatile int toInt(Object x)
        {
            return toInt((BigInt)x);
        }

        public volatile Object fromInt(int x)
        {
            return fromInt(x);
        }

        public volatile Object negate(Object x)
        {
            return negate((BigInt)x);
        }

        public volatile Object rem(Object x, Object y)
        {
            return rem((BigInt)x, (BigInt)y);
        }

        public volatile Object quot(Object x, Object y)
        {
            return quot((BigInt)x, (BigInt)y);
        }

        public volatile Object times(Object x, Object y)
        {
            return times((BigInt)x, (BigInt)y);
        }

        public volatile Object minus(Object x, Object y)
        {
            return minus((BigInt)x, (BigInt)y);
        }

        public volatile Object plus(Object x, Object y)
        {
            return plus((BigInt)x, (BigInt)y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((BigInt)x, (BigInt)y);
        }

        public static final BigIntIsIntegral. MODULE$ = this;

        static 
        {
            new BigIntIsIntegral.();
        }

        public BigIntIsIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            Integral.class.$init$(this);
            BigIntIsIntegral.class..init.(this);
            Ordering.BigIntOrdering.class.$init$(this);
        }
    }

    public static interface FloatIsConflicted
        extends Numeric
    {

        public abstract float plus(float f, float f1);

        public abstract float minus(float f, float f1);

        public abstract float times(float f, float f1);

        public abstract float negate(float f);

        public abstract float fromInt(int i);

        public abstract int toInt(float f);

        public abstract long toLong(float f);

        public abstract float toFloat(float f);

        public abstract double toDouble(float f);
    }

    public static interface FloatIsFractional
        extends FloatIsConflicted, Fractional
    {

        public abstract float div(float f, float f1);
    }

    public static interface FloatAsIfIntegral
        extends FloatIsConflicted, Integral
    {

        public abstract float quot(float f, float f1);

        public abstract float rem(float f, float f1);
    }

    public static class FloatIsFractional.
        implements FloatIsFractional, Ordering.FloatOrdering
    {

        public int compare(float x, float y)
        {
            return Ordering.FloatOrdering.class.compare(this, x, y);
        }

        public boolean lteq(float x, float y)
        {
            return Ordering.FloatOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(float x, float y)
        {
            return Ordering.FloatOrdering.class.gteq(this, x, y);
        }

        public boolean lt(float x, float y)
        {
            return Ordering.FloatOrdering.class.lt(this, x, y);
        }

        public boolean gt(float x, float y)
        {
            return Ordering.FloatOrdering.class.gt(this, x, y);
        }

        public boolean equiv(float x, float y)
        {
            return Ordering.FloatOrdering.class.equiv(this, x, y);
        }

        public float max(float x, float y)
        {
            return Ordering.FloatOrdering.class.max(this, x, y);
        }

        public float min(float x, float y)
        {
            return Ordering.FloatOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.FloatOrdering.class.reverse(this);
        }

        public float div(float x, float y)
        {
            return FloatIsFractional.class.div(this, x, y);
        }

        public Fractional.FractionalOps mkNumericOps(Object lhs)
        {
            return Fractional.class.mkNumericOps(this, lhs);
        }

        public float plus(float x, float y)
        {
            return FloatIsConflicted.class.plus(this, x, y);
        }

        public float minus(float x, float y)
        {
            return FloatIsConflicted.class.minus(this, x, y);
        }

        public float times(float x, float y)
        {
            return FloatIsConflicted.class.times(this, x, y);
        }

        public float negate(float x)
        {
            return FloatIsConflicted.class.negate(this, x);
        }

        public float fromInt(int x)
        {
            return FloatIsConflicted.class.fromInt(this, x);
        }

        public int toInt(float x)
        {
            return FloatIsConflicted.class.toInt(this, x);
        }

        public long toLong(float x)
        {
            return FloatIsConflicted.class.toLong(this, x);
        }

        public float toFloat(float x)
        {
            return FloatIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(float x)
        {
            return FloatIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToFloat(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToFloat(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToFloat(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToFloat(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToFloat(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToFloat(negate(BoxesRunTime.unboxToFloat(x)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(times(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(minus(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(plus(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object div(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(div(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Object min(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(min(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object max(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(max(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile boolean equiv(Object x, Object y)
        {
            return equiv(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean gt(Object x, Object y)
        {
            return gt(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean lt(Object x, Object y)
        {
            return lt(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean gteq(Object x, Object y)
        {
            return gteq(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean lteq(Object x, Object y)
        {
            return lteq(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public static final FloatIsFractional. MODULE$ = this;

        static 
        {
            new FloatIsFractional.();
        }

        public FloatIsFractional.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            FloatIsConflicted.class..init.(this);
            Fractional.class.$init$(this);
            FloatIsFractional.class..init.(this);
            Ordering.FloatOrdering.class.$init$(this);
        }
    }

    public static class FloatAsIfIntegral.
        implements FloatAsIfIntegral, Ordering.FloatOrdering
    {

        public int compare(float x, float y)
        {
            return Ordering.FloatOrdering.class.compare(this, x, y);
        }

        public boolean lteq(float x, float y)
        {
            return Ordering.FloatOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(float x, float y)
        {
            return Ordering.FloatOrdering.class.gteq(this, x, y);
        }

        public boolean lt(float x, float y)
        {
            return Ordering.FloatOrdering.class.lt(this, x, y);
        }

        public boolean gt(float x, float y)
        {
            return Ordering.FloatOrdering.class.gt(this, x, y);
        }

        public boolean equiv(float x, float y)
        {
            return Ordering.FloatOrdering.class.equiv(this, x, y);
        }

        public float max(float x, float y)
        {
            return Ordering.FloatOrdering.class.max(this, x, y);
        }

        public float min(float x, float y)
        {
            return Ordering.FloatOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.FloatOrdering.class.reverse(this);
        }

        public float quot(float x, float y)
        {
            return FloatAsIfIntegral.class.quot(this, x, y);
        }

        public float rem(float x, float y)
        {
            return FloatAsIfIntegral.class.rem(this, x, y);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public float plus(float x, float y)
        {
            return FloatIsConflicted.class.plus(this, x, y);
        }

        public float minus(float x, float y)
        {
            return FloatIsConflicted.class.minus(this, x, y);
        }

        public float times(float x, float y)
        {
            return FloatIsConflicted.class.times(this, x, y);
        }

        public float negate(float x)
        {
            return FloatIsConflicted.class.negate(this, x);
        }

        public float fromInt(int x)
        {
            return FloatIsConflicted.class.fromInt(this, x);
        }

        public int toInt(float x)
        {
            return FloatIsConflicted.class.toInt(this, x);
        }

        public long toLong(float x)
        {
            return FloatIsConflicted.class.toLong(this, x);
        }

        public float toFloat(float x)
        {
            return FloatIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(float x)
        {
            return FloatIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToFloat(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToFloat(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToFloat(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToFloat(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToFloat(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToFloat(negate(BoxesRunTime.unboxToFloat(x)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(times(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(minus(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(plus(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(rem(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(quot(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Object min(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(min(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile Object max(Object x, Object y)
        {
            return BoxesRunTime.boxToFloat(max(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y)));
        }

        public volatile boolean equiv(Object x, Object y)
        {
            return equiv(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean gt(Object x, Object y)
        {
            return gt(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean lt(Object x, Object y)
        {
            return lt(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean gteq(Object x, Object y)
        {
            return gteq(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile boolean lteq(Object x, Object y)
        {
            return lteq(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToFloat(x), BoxesRunTime.unboxToFloat(y));
        }

        public static final FloatAsIfIntegral. MODULE$ = this;

        static 
        {
            new FloatAsIfIntegral.();
        }

        public FloatAsIfIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            FloatIsConflicted.class..init.(this);
            Integral.class.$init$(this);
            FloatAsIfIntegral.class..init.(this);
            Ordering.FloatOrdering.class.$init$(this);
        }
    }

    public static interface DoubleIsConflicted
        extends Numeric
    {

        public abstract double plus(double d, double d1);

        public abstract double minus(double d, double d1);

        public abstract double times(double d, double d1);

        public abstract double negate(double d);

        public abstract double fromInt(int i);

        public abstract int toInt(double d);

        public abstract long toLong(double d);

        public abstract float toFloat(double d);

        public abstract double toDouble(double d);
    }

    public static interface DoubleIsFractional
        extends DoubleIsConflicted, Fractional
    {

        public abstract double div(double d, double d1);
    }

    public static interface DoubleAsIfIntegral
        extends DoubleIsConflicted, Integral
    {

        public abstract double quot(double d, double d1);

        public abstract double rem(double d, double d1);
    }

    public static class DoubleIsFractional.
        implements DoubleIsFractional, Ordering.DoubleOrdering
    {

        public int compare(double x, double y)
        {
            return Ordering.DoubleOrdering.class.compare(this, x, y);
        }

        public boolean lteq(double x, double y)
        {
            return Ordering.DoubleOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(double x, double y)
        {
            return Ordering.DoubleOrdering.class.gteq(this, x, y);
        }

        public boolean lt(double x, double y)
        {
            return Ordering.DoubleOrdering.class.lt(this, x, y);
        }

        public boolean gt(double x, double y)
        {
            return Ordering.DoubleOrdering.class.gt(this, x, y);
        }

        public boolean equiv(double x, double y)
        {
            return Ordering.DoubleOrdering.class.equiv(this, x, y);
        }

        public double max(double x, double y)
        {
            return Ordering.DoubleOrdering.class.max(this, x, y);
        }

        public double min(double x, double y)
        {
            return Ordering.DoubleOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.DoubleOrdering.class.reverse(this);
        }

        public double div(double x, double y)
        {
            return DoubleIsFractional.class.div(this, x, y);
        }

        public Fractional.FractionalOps mkNumericOps(Object lhs)
        {
            return Fractional.class.mkNumericOps(this, lhs);
        }

        public double plus(double x, double y)
        {
            return DoubleIsConflicted.class.plus(this, x, y);
        }

        public double minus(double x, double y)
        {
            return DoubleIsConflicted.class.minus(this, x, y);
        }

        public double times(double x, double y)
        {
            return DoubleIsConflicted.class.times(this, x, y);
        }

        public double negate(double x)
        {
            return DoubleIsConflicted.class.negate(this, x);
        }

        public double fromInt(int x)
        {
            return DoubleIsConflicted.class.fromInt(this, x);
        }

        public int toInt(double x)
        {
            return DoubleIsConflicted.class.toInt(this, x);
        }

        public long toLong(double x)
        {
            return DoubleIsConflicted.class.toLong(this, x);
        }

        public float toFloat(double x)
        {
            return DoubleIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(double x)
        {
            return DoubleIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToDouble(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToDouble(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToDouble(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToDouble(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToDouble(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToDouble(negate(BoxesRunTime.unboxToDouble(x)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(times(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(minus(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(plus(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object div(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(div(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Object min(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(min(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object max(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(max(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile boolean equiv(Object x, Object y)
        {
            return equiv(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean gt(Object x, Object y)
        {
            return gt(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean lt(Object x, Object y)
        {
            return lt(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean gteq(Object x, Object y)
        {
            return gteq(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean lteq(Object x, Object y)
        {
            return lteq(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public static final DoubleIsFractional. MODULE$ = this;

        static 
        {
            new DoubleIsFractional.();
        }

        public DoubleIsFractional.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            DoubleIsConflicted.class..init.(this);
            Fractional.class.$init$(this);
            DoubleIsFractional.class..init.(this);
            Ordering.DoubleOrdering.class.$init$(this);
        }
    }

    public static class DoubleAsIfIntegral.
        implements DoubleAsIfIntegral, Ordering.DoubleOrdering
    {

        public int compare(double x, double y)
        {
            return Ordering.DoubleOrdering.class.compare(this, x, y);
        }

        public boolean lteq(double x, double y)
        {
            return Ordering.DoubleOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(double x, double y)
        {
            return Ordering.DoubleOrdering.class.gteq(this, x, y);
        }

        public boolean lt(double x, double y)
        {
            return Ordering.DoubleOrdering.class.lt(this, x, y);
        }

        public boolean gt(double x, double y)
        {
            return Ordering.DoubleOrdering.class.gt(this, x, y);
        }

        public boolean equiv(double x, double y)
        {
            return Ordering.DoubleOrdering.class.equiv(this, x, y);
        }

        public double max(double x, double y)
        {
            return Ordering.DoubleOrdering.class.max(this, x, y);
        }

        public double min(double x, double y)
        {
            return Ordering.DoubleOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.DoubleOrdering.class.reverse(this);
        }

        public double quot(double x, double y)
        {
            return DoubleAsIfIntegral.class.quot(this, x, y);
        }

        public double rem(double x, double y)
        {
            return DoubleAsIfIntegral.class.rem(this, x, y);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public double plus(double x, double y)
        {
            return DoubleIsConflicted.class.plus(this, x, y);
        }

        public double minus(double x, double y)
        {
            return DoubleIsConflicted.class.minus(this, x, y);
        }

        public double times(double x, double y)
        {
            return DoubleIsConflicted.class.times(this, x, y);
        }

        public double negate(double x)
        {
            return DoubleIsConflicted.class.negate(this, x);
        }

        public double fromInt(int x)
        {
            return DoubleIsConflicted.class.fromInt(this, x);
        }

        public int toInt(double x)
        {
            return DoubleIsConflicted.class.toInt(this, x);
        }

        public long toLong(double x)
        {
            return DoubleIsConflicted.class.toLong(this, x);
        }

        public float toFloat(double x)
        {
            return DoubleIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(double x)
        {
            return DoubleIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile double toDouble(Object x)
        {
            return toDouble(BoxesRunTime.unboxToDouble(x));
        }

        public volatile float toFloat(Object x)
        {
            return toFloat(BoxesRunTime.unboxToDouble(x));
        }

        public volatile long toLong(Object x)
        {
            return toLong(BoxesRunTime.unboxToDouble(x));
        }

        public volatile int toInt(Object x)
        {
            return toInt(BoxesRunTime.unboxToDouble(x));
        }

        public volatile Object fromInt(int x)
        {
            return BoxesRunTime.boxToDouble(fromInt(x));
        }

        public volatile Object negate(Object x)
        {
            return BoxesRunTime.boxToDouble(negate(BoxesRunTime.unboxToDouble(x)));
        }

        public volatile Object times(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(times(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object minus(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(minus(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object plus(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(plus(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object rem(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(rem(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object quot(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(quot(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Object min(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(min(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile Object max(Object x, Object y)
        {
            return BoxesRunTime.boxToDouble(max(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y)));
        }

        public volatile boolean equiv(Object x, Object y)
        {
            return equiv(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean gt(Object x, Object y)
        {
            return gt(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean lt(Object x, Object y)
        {
            return lt(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean gteq(Object x, Object y)
        {
            return gteq(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile boolean lteq(Object x, Object y)
        {
            return lteq(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public volatile int compare(Object x, Object y)
        {
            return compare(BoxesRunTime.unboxToDouble(x), BoxesRunTime.unboxToDouble(y));
        }

        public static final DoubleAsIfIntegral. MODULE$ = this;

        static 
        {
            new DoubleAsIfIntegral.();
        }

        public DoubleAsIfIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            DoubleIsConflicted.class..init.(this);
            Integral.class.$init$(this);
            DoubleAsIfIntegral.class..init.(this);
            Ordering.DoubleOrdering.class.$init$(this);
        }
    }

    public static abstract class IntIsIntegral.class
    {

        public static int plus(IntIsIntegral $this, int x, int y)
        {
            return x + y;
        }

        public static int minus(IntIsIntegral $this, int x, int y)
        {
            return x - y;
        }

        public static int times(IntIsIntegral $this, int x, int y)
        {
            return x * y;
        }

        public static int quot(IntIsIntegral $this, int x, int y)
        {
            return x / y;
        }

        public static int rem(IntIsIntegral $this, int x, int y)
        {
            return x % y;
        }

        public static int negate(IntIsIntegral $this, int x)
        {
            return -x;
        }

        public static int fromInt(IntIsIntegral $this, int x)
        {
            return x;
        }

        public static int toInt(IntIsIntegral $this, int x)
        {
            return x;
        }

        public static long toLong(IntIsIntegral $this, int x)
        {
            return (long)x;
        }

        public static float toFloat(IntIsIntegral $this, int x)
        {
            return (float)x;
        }

        public static double toDouble(IntIsIntegral $this, int x)
        {
            return (double)x;
        }

        public static void $init$(IntIsIntegral intisintegral)
        {
        }
    }

    public static abstract class ByteIsIntegral.class
    {

        public static byte plus(ByteIsIntegral $this, byte x, byte y)
        {
            return (byte)(x + y);
        }

        public static byte minus(ByteIsIntegral $this, byte x, byte y)
        {
            return (byte)(x - y);
        }

        public static byte times(ByteIsIntegral $this, byte x, byte y)
        {
            return (byte)(x * y);
        }

        public static byte quot(ByteIsIntegral $this, byte x, byte y)
        {
            return (byte)(x / y);
        }

        public static byte rem(ByteIsIntegral $this, byte x, byte y)
        {
            return (byte)(x % y);
        }

        public static byte negate(ByteIsIntegral $this, byte x)
        {
            return (byte)(-x);
        }

        public static byte fromInt(ByteIsIntegral $this, int x)
        {
            return (byte)x;
        }

        public static int toInt(ByteIsIntegral $this, byte x)
        {
            return x;
        }

        public static long toLong(ByteIsIntegral $this, byte x)
        {
            return (long)x;
        }

        public static float toFloat(ByteIsIntegral $this, byte x)
        {
            return (float)x;
        }

        public static double toDouble(ByteIsIntegral $this, byte x)
        {
            return (double)x;
        }

        public static void $init$(ByteIsIntegral byteisintegral)
        {
        }
    }

    public static abstract class CharIsIntegral.class
    {

        public static char plus(CharIsIntegral $this, char x, char y)
        {
            return (char)(x + y);
        }

        public static char minus(CharIsIntegral $this, char x, char y)
        {
            return (char)(x - y);
        }

        public static char times(CharIsIntegral $this, char x, char y)
        {
            return (char)(x * y);
        }

        public static char quot(CharIsIntegral $this, char x, char y)
        {
            return (char)(x / y);
        }

        public static char rem(CharIsIntegral $this, char x, char y)
        {
            return (char)(x % y);
        }

        public static char negate(CharIsIntegral $this, char x)
        {
            return (char)(-x);
        }

        public static char fromInt(CharIsIntegral $this, int x)
        {
            return (char)x;
        }

        public static int toInt(CharIsIntegral $this, char x)
        {
            return x;
        }

        public static long toLong(CharIsIntegral $this, char x)
        {
            return (long)x;
        }

        public static float toFloat(CharIsIntegral $this, char x)
        {
            return (float)x;
        }

        public static double toDouble(CharIsIntegral $this, char x)
        {
            return (double)x;
        }

        public static void $init$(CharIsIntegral charisintegral)
        {
        }
    }

    public static abstract class LongIsIntegral.class
    {

        public static long plus(LongIsIntegral $this, long x, long y)
        {
            return x + y;
        }

        public static long minus(LongIsIntegral $this, long x, long y)
        {
            return x - y;
        }

        public static long times(LongIsIntegral $this, long x, long y)
        {
            return x * y;
        }

        public static long quot(LongIsIntegral $this, long x, long y)
        {
            return x / y;
        }

        public static long rem(LongIsIntegral $this, long x, long y)
        {
            return x % y;
        }

        public static long negate(LongIsIntegral $this, long x)
        {
            return -x;
        }

        public static long fromInt(LongIsIntegral $this, int x)
        {
            return (long)x;
        }

        public static int toInt(LongIsIntegral $this, long x)
        {
            return (int)x;
        }

        public static long toLong(LongIsIntegral $this, long x)
        {
            return x;
        }

        public static float toFloat(LongIsIntegral $this, long x)
        {
            return (float)x;
        }

        public static double toDouble(LongIsIntegral $this, long x)
        {
            return (double)x;
        }

        public static void $init$(LongIsIntegral longisintegral)
        {
        }
    }

    public static abstract class ExtraImplicits.class
    {

        public static Ops infixNumericOps(ExtraImplicits $this, Object x, Numeric num)
        {
            return num. new Ops(x);
        }

        public static void $init$(ExtraImplicits extraimplicits)
        {
        }
    }

    public static abstract class ShortIsIntegral.class
    {

        public static short plus(ShortIsIntegral $this, short x, short y)
        {
            return (short)(x + y);
        }

        public static short minus(ShortIsIntegral $this, short x, short y)
        {
            return (short)(x - y);
        }

        public static short times(ShortIsIntegral $this, short x, short y)
        {
            return (short)(x * y);
        }

        public static short quot(ShortIsIntegral $this, short x, short y)
        {
            return (short)(x / y);
        }

        public static short rem(ShortIsIntegral $this, short x, short y)
        {
            return (short)(x % y);
        }

        public static short negate(ShortIsIntegral $this, short x)
        {
            return (short)(-x);
        }

        public static short fromInt(ShortIsIntegral $this, int x)
        {
            return (short)x;
        }

        public static int toInt(ShortIsIntegral $this, short x)
        {
            return x;
        }

        public static long toLong(ShortIsIntegral $this, short x)
        {
            return (long)x;
        }

        public static float toFloat(ShortIsIntegral $this, short x)
        {
            return (float)x;
        }

        public static double toDouble(ShortIsIntegral $this, short x)
        {
            return (double)x;
        }

        public static void $init$(ShortIsIntegral shortisintegral)
        {
        }
    }

    public static interface BigDecimalIsConflicted
        extends Numeric
    {

        public abstract BigDecimal plus(BigDecimal bigdecimal, BigDecimal bigdecimal1);

        public abstract BigDecimal minus(BigDecimal bigdecimal, BigDecimal bigdecimal1);

        public abstract BigDecimal times(BigDecimal bigdecimal, BigDecimal bigdecimal1);

        public abstract BigDecimal negate(BigDecimal bigdecimal);

        public abstract BigDecimal fromInt(int i);

        public abstract int toInt(BigDecimal bigdecimal);

        public abstract long toLong(BigDecimal bigdecimal);

        public abstract float toFloat(BigDecimal bigdecimal);

        public abstract double toDouble(BigDecimal bigdecimal);
    }

    public static interface BigDecimalIsFractional
        extends BigDecimalIsConflicted, Fractional
    {

        public abstract BigDecimal div(BigDecimal bigdecimal, BigDecimal bigdecimal1);
    }

    public static interface BigDecimalAsIfIntegral
        extends BigDecimalIsConflicted, Integral
    {

        public abstract BigDecimal quot(BigDecimal bigdecimal, BigDecimal bigdecimal1);

        public abstract BigDecimal rem(BigDecimal bigdecimal, BigDecimal bigdecimal1);
    }

    public static class BigDecimalIsFractional.
        implements BigDecimalIsFractional, Ordering.BigDecimalOrdering
    {

        public int compare(BigDecimal x, BigDecimal y)
        {
            return Ordering.BigDecimalOrdering.class.compare(this, x, y);
        }

        public BigDecimal div(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsFractional.class.div(this, x, y);
        }

        public Fractional.FractionalOps mkNumericOps(Object lhs)
        {
            return Fractional.class.mkNumericOps(this, lhs);
        }

        public BigDecimal plus(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.plus(this, x, y);
        }

        public BigDecimal minus(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.minus(this, x, y);
        }

        public BigDecimal times(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.times(this, x, y);
        }

        public BigDecimal negate(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.negate(this, x);
        }

        public BigDecimal fromInt(int x)
        {
            return BigDecimalIsConflicted.class.fromInt(this, x);
        }

        public int toInt(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toInt(this, x);
        }

        public long toLong(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toLong(this, x);
        }

        public float toFloat(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile double toDouble(Object x)
        {
            return toDouble((BigDecimal)x);
        }

        public volatile float toFloat(Object x)
        {
            return toFloat((BigDecimal)x);
        }

        public volatile long toLong(Object x)
        {
            return toLong((BigDecimal)x);
        }

        public volatile int toInt(Object x)
        {
            return toInt((BigDecimal)x);
        }

        public volatile Object fromInt(int x)
        {
            return fromInt(x);
        }

        public volatile Object negate(Object x)
        {
            return negate((BigDecimal)x);
        }

        public volatile Object times(Object x, Object y)
        {
            return times((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Object minus(Object x, Object y)
        {
            return minus((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Object plus(Object x, Object y)
        {
            return plus((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object div(Object x, Object y)
        {
            return div((BigDecimal)x, (BigDecimal)y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((BigDecimal)x, (BigDecimal)y);
        }

        public static final BigDecimalIsFractional. MODULE$ = this;

        static 
        {
            new BigDecimalIsFractional.();
        }

        public BigDecimalIsFractional.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            BigDecimalIsConflicted.class..init.(this);
            Fractional.class.$init$(this);
            BigDecimalIsFractional.class..init.(this);
            Ordering.BigDecimalOrdering.class.$init$(this);
        }
    }

    public static class BigDecimalAsIfIntegral.
        implements BigDecimalAsIfIntegral, Ordering.BigDecimalOrdering
    {

        public int compare(BigDecimal x, BigDecimal y)
        {
            return Ordering.BigDecimalOrdering.class.compare(this, x, y);
        }

        public BigDecimal quot(BigDecimal x, BigDecimal y)
        {
            return BigDecimalAsIfIntegral.class.quot(this, x, y);
        }

        public BigDecimal rem(BigDecimal x, BigDecimal y)
        {
            return BigDecimalAsIfIntegral.class.rem(this, x, y);
        }

        public Integral.IntegralOps mkNumericOps(Object lhs)
        {
            return Integral.class.mkNumericOps(this, lhs);
        }

        public BigDecimal plus(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.plus(this, x, y);
        }

        public BigDecimal minus(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.minus(this, x, y);
        }

        public BigDecimal times(BigDecimal x, BigDecimal y)
        {
            return BigDecimalIsConflicted.class.times(this, x, y);
        }

        public BigDecimal negate(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.negate(this, x);
        }

        public BigDecimal fromInt(int x)
        {
            return BigDecimalIsConflicted.class.fromInt(this, x);
        }

        public int toInt(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toInt(this, x);
        }

        public long toLong(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toLong(this, x);
        }

        public float toFloat(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toFloat(this, x);
        }

        public double toDouble(BigDecimal x)
        {
            return BigDecimalIsConflicted.class.toDouble(this, x);
        }

        public Object zero()
        {
            return class.zero(this);
        }

        public Object one()
        {
            return class.one(this);
        }

        public Object abs(Object x)
        {
            return class.abs(this, x);
        }

        public int signum(Object x)
        {
            return class.signum(this, x);
        }

        public Some tryCompare(Object x, Object y)
        {
            return Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return Ordering.class.on(this, f);
        }

        public Ordering.Ops mkOrderingOps(Object lhs)
        {
            return Ordering.class.mkOrderingOps(this, lhs);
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

        public volatile double toDouble(Object x)
        {
            return toDouble((BigDecimal)x);
        }

        public volatile float toFloat(Object x)
        {
            return toFloat((BigDecimal)x);
        }

        public volatile long toLong(Object x)
        {
            return toLong((BigDecimal)x);
        }

        public volatile int toInt(Object x)
        {
            return toInt((BigDecimal)x);
        }

        public volatile Object fromInt(int x)
        {
            return fromInt(x);
        }

        public volatile Object negate(Object x)
        {
            return negate((BigDecimal)x);
        }

        public volatile Object times(Object x, Object y)
        {
            return times((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Object minus(Object x, Object y)
        {
            return minus((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Object plus(Object x, Object y)
        {
            return plus((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Ops mkNumericOps(Object lhs)
        {
            return mkNumericOps(lhs);
        }

        public volatile Object rem(Object x, Object y)
        {
            return rem((BigDecimal)x, (BigDecimal)y);
        }

        public volatile Object quot(Object x, Object y)
        {
            return quot((BigDecimal)x, (BigDecimal)y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((BigDecimal)x, (BigDecimal)y);
        }

        public static final BigDecimalAsIfIntegral. MODULE$ = this;

        static 
        {
            new BigDecimalAsIfIntegral.();
        }

        public BigDecimalAsIfIntegral.()
        {
            PartialOrdering.class.$init$(this);
            Ordering.class.$init$(this);
            class..init.(this);
            BigDecimalIsConflicted.class..init.(this);
            Integral.class.$init$(this);
            BigDecimalAsIfIntegral.class..init.(this);
            Ordering.BigDecimalOrdering.class.$init$(this);
        }
    }

    public static abstract class BigIntIsIntegral.class
    {

        public static BigInt plus(BigIntIsIntegral $this, BigInt x, BigInt y)
        {
            return x.$plus(y);
        }

        public static BigInt minus(BigIntIsIntegral $this, BigInt x, BigInt y)
        {
            return x.$minus(y);
        }

        public static BigInt times(BigIntIsIntegral $this, BigInt x, BigInt y)
        {
            return x.$times(y);
        }

        public static BigInt quot(BigIntIsIntegral $this, BigInt x, BigInt y)
        {
            return x.$div(y);
        }

        public static BigInt rem(BigIntIsIntegral $this, BigInt x, BigInt y)
        {
            return x.$percent(y);
        }

        public static BigInt negate(BigIntIsIntegral $this, BigInt x)
        {
            return x.unary_$minus();
        }

        public static BigInt fromInt(BigIntIsIntegral $this, int x)
        {
            return BigInt$.MODULE$.apply(x);
        }

        public static int toInt(BigIntIsIntegral $this, BigInt x)
        {
            return x.intValue();
        }

        public static long toLong(BigIntIsIntegral $this, BigInt x)
        {
            return x.longValue();
        }

        public static float toFloat(BigIntIsIntegral $this, BigInt x)
        {
            return x.floatValue();
        }

        public static double toDouble(BigIntIsIntegral $this, BigInt x)
        {
            return x.doubleValue();
        }

        public static void $init$(BigIntIsIntegral bigintisintegral)
        {
        }
    }

    public static abstract class FloatAsIfIntegral.class
    {

        public static float quot(FloatAsIfIntegral $this, float x, float y)
        {
            return BigDecimal$.MODULE$.apply(x).$div(BigDecimal$.MODULE$.apply(y)).floatValue();
        }

        public static float rem(FloatAsIfIntegral $this, float x, float y)
        {
            return BigDecimal$.MODULE$.apply(x).remainder(BigDecimal$.MODULE$.apply(y)).floatValue();
        }

        public static void $init$(FloatAsIfIntegral floatasifintegral)
        {
        }
    }

    public static abstract class FloatIsConflicted.class
    {

        public static float plus(FloatIsConflicted $this, float x, float y)
        {
            return x + y;
        }

        public static float minus(FloatIsConflicted $this, float x, float y)
        {
            return x - y;
        }

        public static float times(FloatIsConflicted $this, float x, float y)
        {
            return x * y;
        }

        public static float negate(FloatIsConflicted $this, float x)
        {
            return -x;
        }

        public static float fromInt(FloatIsConflicted $this, int x)
        {
            return (float)x;
        }

        public static int toInt(FloatIsConflicted $this, float x)
        {
            return (int)x;
        }

        public static long toLong(FloatIsConflicted $this, float x)
        {
            return (long)x;
        }

        public static float toFloat(FloatIsConflicted $this, float x)
        {
            return x;
        }

        public static double toDouble(FloatIsConflicted $this, float x)
        {
            return (double)x;
        }

        public static void $init$(FloatIsConflicted floatisconflicted)
        {
        }
    }

    public static abstract class FloatIsFractional.class
    {

        public static float div(FloatIsFractional $this, float x, float y)
        {
            return x / y;
        }

        public static void $init$(FloatIsFractional floatisfractional)
        {
        }
    }

    public static abstract class DoubleAsIfIntegral.class
    {

        public static double quot(DoubleAsIfIntegral $this, double x, double y)
        {
            return BigDecimal$.MODULE$.apply(x).$div(BigDecimal$.MODULE$.apply(y)).doubleValue();
        }

        public static double rem(DoubleAsIfIntegral $this, double x, double y)
        {
            return BigDecimal$.MODULE$.apply(x).remainder(BigDecimal$.MODULE$.apply(y)).doubleValue();
        }

        public static void $init$(DoubleAsIfIntegral doubleasifintegral)
        {
        }
    }

    public static abstract class DoubleIsConflicted.class
    {

        public static double plus(DoubleIsConflicted $this, double x, double y)
        {
            return x + y;
        }

        public static double minus(DoubleIsConflicted $this, double x, double y)
        {
            return x - y;
        }

        public static double times(DoubleIsConflicted $this, double x, double y)
        {
            return x * y;
        }

        public static double negate(DoubleIsConflicted $this, double x)
        {
            return -x;
        }

        public static double fromInt(DoubleIsConflicted $this, int x)
        {
            return (double)x;
        }

        public static int toInt(DoubleIsConflicted $this, double x)
        {
            return (int)x;
        }

        public static long toLong(DoubleIsConflicted $this, double x)
        {
            return (long)x;
        }

        public static float toFloat(DoubleIsConflicted $this, double x)
        {
            return (float)x;
        }

        public static double toDouble(DoubleIsConflicted $this, double x)
        {
            return x;
        }

        public static void $init$(DoubleIsConflicted doubleisconflicted)
        {
        }
    }

    public static abstract class DoubleIsFractional.class
    {

        public static double div(DoubleIsFractional $this, double x, double y)
        {
            return x / y;
        }

        public static void $init$(DoubleIsFractional doubleisfractional)
        {
        }
    }

    public static abstract class BigDecimalAsIfIntegral.class
    {

        public static BigDecimal quot(BigDecimalAsIfIntegral $this, BigDecimal x, BigDecimal y)
        {
            return x.$div(y);
        }

        public static BigDecimal rem(BigDecimalAsIfIntegral $this, BigDecimal x, BigDecimal y)
        {
            return x.remainder(y);
        }

        public static void $init$(BigDecimalAsIfIntegral bigdecimalasifintegral)
        {
        }
    }

    public static abstract class BigDecimalIsConflicted.class
    {

        public static BigDecimal plus(BigDecimalIsConflicted $this, BigDecimal x, BigDecimal y)
        {
            return x.$plus(y);
        }

        public static BigDecimal minus(BigDecimalIsConflicted $this, BigDecimal x, BigDecimal y)
        {
            return x.$minus(y);
        }

        public static BigDecimal times(BigDecimalIsConflicted $this, BigDecimal x, BigDecimal y)
        {
            return x.$times(y);
        }

        public static BigDecimal negate(BigDecimalIsConflicted $this, BigDecimal x)
        {
            return x.unary_$minus();
        }

        public static BigDecimal fromInt(BigDecimalIsConflicted $this, int x)
        {
            return BigDecimal$.MODULE$.apply(x);
        }

        public static int toInt(BigDecimalIsConflicted $this, BigDecimal x)
        {
            return x.intValue();
        }

        public static long toLong(BigDecimalIsConflicted $this, BigDecimal x)
        {
            return x.longValue();
        }

        public static float toFloat(BigDecimalIsConflicted $this, BigDecimal x)
        {
            return x.floatValue();
        }

        public static double toDouble(BigDecimalIsConflicted $this, BigDecimal x)
        {
            return x.doubleValue();
        }

        public static void $init$(BigDecimalIsConflicted bigdecimalisconflicted)
        {
        }
    }

    public static abstract class BigDecimalIsFractional.class
    {

        public static BigDecimal div(BigDecimalIsFractional $this, BigDecimal x, BigDecimal y)
        {
            return x.$div(y);
        }

        public static void $init$(BigDecimalIsFractional bigdecimalisfractional)
        {
        }
    }


    public abstract Object plus(Object obj, Object obj1);

    public abstract Object minus(Object obj, Object obj1);

    public abstract Object times(Object obj, Object obj1);

    public abstract Object negate(Object obj);

    public abstract Object fromInt(int i);

    public abstract int toInt(Object obj);

    public abstract long toLong(Object obj);

    public abstract float toFloat(Object obj);

    public abstract double toDouble(Object obj);

    public abstract Object zero();

    public abstract Object one();

    public abstract Object abs(Object obj);

    public abstract int signum(Object obj);

    public abstract Ops mkNumericOps(Object obj);
}
