// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordering.scala

package scala.math;

import java.util.Comparator;
import scala.*;
import scala.collection.*;
import scala.runtime.*;

// Referenced classes of package scala.math:
//            PartialOrdering, package$, BigInt, BigDecimal, 
//            Ordering$

public interface Ordering
    extends Comparator, PartialOrdering
{
    public class Ops
    {

        public boolean $less(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().lt(lhs, rhs);
        }

        public boolean $less$eq(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().lteq(lhs, rhs);
        }

        public boolean $greater(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().gt(lhs, rhs);
        }

        public boolean $greater$eq(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().gteq(lhs, rhs);
        }

        public boolean equiv(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().equiv(lhs, rhs);
        }

        public Object max(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().max(lhs, rhs);
        }

        public Object min(Object rhs)
        {
            return scala$math$Ordering$Ops$$$outer().min(lhs, rhs);
        }

        public Ordering scala$math$Ordering$Ops$$$outer()
        {
            return $outer;
        }

        private final Object lhs;
        public final Ordering $outer;

        public Ops(Object lhs)
        {
            this.lhs = lhs;
            if(Ordering.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Ordering.this;
                super();
                return;
            }
        }
    }

    public static class Int.
        implements IntOrdering
    {
        private class class
        {

            public static Some tryCompare(Ordering $this, Object x, Object y)
            {
                return new Some(BoxesRunTime.boxToInteger($this.compare(x, y)));
            }

            public static boolean lteq(Ordering $this, Object x, Object y)
            {
                return $this.compare(x, y) <= 0;
            }

            public static boolean gteq(Ordering $this, Object x, Object y)
            {
                return $this.compare(x, y) >= 0;
            }

            public static boolean lt(Ordering $this, Object x, Object y)
            {
                return $this.compare(x, y) < 0;
            }

            public static boolean gt(Ordering $this, Object x, Object y)
            {
                return $this.compare(x, y) > 0;
            }

            public static boolean equiv(Ordering $this, Object x, Object y)
            {
                return $this.compare(x, y) == 0;
            }

            public static Object max(Ordering $this, Object x, Object y)
            {
                return $this.gteq(x, y) ? x : y;
            }

            public static Object min(Ordering $this, Object x, Object y)
            {
                return $this.lteq(x, y) ? x : y;
            }

            public static Ordering reverse(Ordering $this)
            {
                return $this. new Ordering() {

                    public Some tryCompare(Object x, Object y)
                    {
                        return class.tryCompare(this, x, y);
                    }

                    public boolean lteq(Object x, Object y)
                    {
                        return class.lteq(this, x, y);
                    }

                    public boolean gteq(Object x, Object y)
                    {
                        return class.gteq(this, x, y);
                    }

                    public boolean lt(Object x, Object y)
                    {
                        return class.lt(this, x, y);
                    }

                    public boolean gt(Object x, Object y)
                    {
                        return class.gt(this, x, y);
                    }

                    public boolean equiv(Object x, Object y)
                    {
                        return class.equiv(this, x, y);
                    }

                    public Object max(Object x, Object y)
                    {
                        return class.max(this, x, y);
                    }

                    public Object min(Object x, Object y)
                    {
                        return class.min(this, x, y);
                    }

                    public Ordering on(Function1 f)
                    {
                        return class.on(this, f);
                    }

                    public Ops mkOrderingOps(Object lhs)
                    {
                        return class.mkOrderingOps(this, lhs);
                    }

                    public Ordering reverse()
                    {
                        return $outer;
                    }

                    public int compare(Object x, Object y)
                    {
                        return $outer.compare(y, x);
                    }

                    public volatile Option tryCompare(Object x, Object y)
                    {
                        return tryCompare(x, y);
                    }

                    public volatile PartialOrdering reverse()
                    {
                        return reverse();
                    }

                    private final Ordering $outer;

            public 
            {
                if(Ordering.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Ordering.this;
                    super();
                    PartialOrdering.class.$init$(this);
                    class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Ordering on(Ordering $this, Function1 f)
            {
                return $this. new Ordering(f) {

                    public Some tryCompare(Object x, Object y)
                    {
                        return class.tryCompare(this, x, y);
                    }

                    public boolean lteq(Object x, Object y)
                    {
                        return class.lteq(this, x, y);
                    }

                    public boolean gteq(Object x, Object y)
                    {
                        return class.gteq(this, x, y);
                    }

                    public boolean lt(Object x, Object y)
                    {
                        return class.lt(this, x, y);
                    }

                    public boolean gt(Object x, Object y)
                    {
                        return class.gt(this, x, y);
                    }

                    public boolean equiv(Object x, Object y)
                    {
                        return class.equiv(this, x, y);
                    }

                    public Object max(Object x, Object y)
                    {
                        return class.max(this, x, y);
                    }

                    public Object min(Object x, Object y)
                    {
                        return class.min(this, x, y);
                    }

                    public Ordering reverse()
                    {
                        return class.reverse(this);
                    }

                    public Ordering on(Function1 f)
                    {
                        return class.on(this, f);
                    }

                    public Ops mkOrderingOps(Object lhs)
                    {
                        return class.mkOrderingOps(this, lhs);
                    }

                    public int compare(Object x, Object y)
                    {
                        return $outer.compare(f$2.apply(x), f$2.apply(y));
                    }

                    public volatile PartialOrdering reverse()
                    {
                        return reverse();
                    }

                    public volatile Option tryCompare(Object x, Object y)
                    {
                        return tryCompare(x, y);
                    }

                    private final Ordering $outer;
                    private final Function1 f$2;

            public 
            {
                if(Ordering.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Ordering.this;
                    this.f$2 = f$2;
                    super();
                    PartialOrdering.class.$init$(this);
                    class..init.(this);
                    return;
                }
            }
                }
;
            }

            public static Ops mkOrderingOps(Ordering $this, Object lhs)
            {
                return $this. new Ops(lhs);
            }

            public static void $init$(Ordering ordering)
            {
            }
        }


        public int compare(int x, int y)
        {
            return IntOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToInt(x), BoxesRunTime.unboxToInt(y));
        }

        public static final Int. MODULE$ = this;

        static 
        {
            new Int.();
        }

        public Int.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            IntOrdering.class..init.(this);
        }
    }

    public static class Unit.
        implements UnitOrdering
    {

        public int compare(BoxedUnit x, BoxedUnit y)
        {
            return UnitOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare((BoxedUnit)x, (BoxedUnit)y);
        }

        public static final Unit. MODULE$ = this;

        static 
        {
            new Unit.();
        }

        public Unit.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            UnitOrdering.class..init.(this);
        }
    }

    public static class Byte.
        implements ByteOrdering
    {

        public int compare(byte x, byte y)
        {
            return ByteOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToByte(x), BoxesRunTime.unboxToByte(y));
        }

        public static final Byte. MODULE$ = this;

        static 
        {
            new Byte.();
        }

        public Byte.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            ByteOrdering.class..init.(this);
        }
    }

    public static class Char.
        implements CharOrdering
    {

        public int compare(char x, char y)
        {
            return CharOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToChar(x), BoxesRunTime.unboxToChar(y));
        }

        public static final Char. MODULE$ = this;

        static 
        {
            new Char.();
        }

        public Char.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            CharOrdering.class..init.(this);
        }
    }

    public static class Long.
        implements LongOrdering
    {

        public int compare(long x, long y)
        {
            return LongOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToLong(x), BoxesRunTime.unboxToLong(y));
        }

        public static final Long. MODULE$ = this;

        static 
        {
            new Long.();
        }

        public Long.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            LongOrdering.class..init.(this);
        }
    }

    public static class Short.
        implements ShortOrdering
    {

        public int compare(short x, short y)
        {
            return ShortOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToShort(x), BoxesRunTime.unboxToShort(y));
        }

        public static final Short. MODULE$ = this;

        static 
        {
            new Short.();
        }

        public Short.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            ShortOrdering.class..init.(this);
        }
    }

    public static class Float.
        implements FloatOrdering
    {

        public int compare(float x, float y)
        {
            return FloatOrdering.class.compare(this, x, y);
        }

        public boolean lteq(float x, float y)
        {
            return FloatOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(float x, float y)
        {
            return FloatOrdering.class.gteq(this, x, y);
        }

        public boolean lt(float x, float y)
        {
            return FloatOrdering.class.lt(this, x, y);
        }

        public boolean gt(float x, float y)
        {
            return FloatOrdering.class.gt(this, x, y);
        }

        public boolean equiv(float x, float y)
        {
            return FloatOrdering.class.equiv(this, x, y);
        }

        public float max(float x, float y)
        {
            return FloatOrdering.class.max(this, x, y);
        }

        public float min(float x, float y)
        {
            return FloatOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return FloatOrdering.class.reverse(this);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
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

        public static final Float. MODULE$ = this;

        static 
        {
            new Float.();
        }

        public Float.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            FloatOrdering.class..init.(this);
        }
    }

    public static class Double.
        implements DoubleOrdering
    {

        public int compare(double x, double y)
        {
            return DoubleOrdering.class.compare(this, x, y);
        }

        public boolean lteq(double x, double y)
        {
            return DoubleOrdering.class.lteq(this, x, y);
        }

        public boolean gteq(double x, double y)
        {
            return DoubleOrdering.class.gteq(this, x, y);
        }

        public boolean lt(double x, double y)
        {
            return DoubleOrdering.class.lt(this, x, y);
        }

        public boolean gt(double x, double y)
        {
            return DoubleOrdering.class.gt(this, x, y);
        }

        public boolean equiv(double x, double y)
        {
            return DoubleOrdering.class.equiv(this, x, y);
        }

        public double max(double x, double y)
        {
            return DoubleOrdering.class.max(this, x, y);
        }

        public double min(double x, double y)
        {
            return DoubleOrdering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return DoubleOrdering.class.reverse(this);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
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

        public static final Double. MODULE$ = this;

        static 
        {
            new Double.();
        }

        public Double.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            DoubleOrdering.class..init.(this);
        }
    }

    public static class BigInt.
        implements BigIntOrdering
    {

        public int compare(BigInt x, BigInt y)
        {
            return BigIntOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare((BigInt)x, (BigInt)y);
        }

        public static final BigInt. MODULE$ = this;

        static 
        {
            new BigInt.();
        }

        public BigInt.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            BigIntOrdering.class..init.(this);
        }
    }

    public static class String.
        implements StringOrdering
    {

        public int compare(String x, String y)
        {
            return StringOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare((String)x, (String)y);
        }

        public static final String. MODULE$ = this;

        static 
        {
            new String.();
        }

        public String.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            StringOrdering.class..init.(this);
        }
    }

    public static class Boolean.
        implements BooleanOrdering
    {

        public int compare(boolean x, boolean y)
        {
            return BooleanOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare(BoxesRunTime.unboxToBoolean(x), BoxesRunTime.unboxToBoolean(y));
        }

        public static final Boolean. MODULE$ = this;

        static 
        {
            new Boolean.();
        }

        public Boolean.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            BooleanOrdering.class..init.(this);
        }
    }

    public static class Implicits.
        implements ExtraImplicits
    {

        public Ordering seqDerivedOrdering(Ordering ord)
        {
            return ExtraImplicits.class.seqDerivedOrdering(this, ord);
        }

        public Ops infixOrderingOps(Object x, Ordering ord)
        {
            return ExtraImplicits.class.infixOrderingOps(this, x, ord);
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

    public static class BigDecimal.
        implements BigDecimalOrdering
    {

        public int compare(BigDecimal x, BigDecimal y)
        {
            return BigDecimalOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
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
            return compare((BigDecimal)x, (BigDecimal)y);
        }

        public static final BigDecimal. MODULE$ = this;

        static 
        {
            new BigDecimal.();
        }

        public BigDecimal.()
        {
            PartialOrdering.class.$init$(this);
            class..init.(this);
            BigDecimalOrdering.class..init.(this);
        }
    }

    public static interface IntOrdering
        extends Ordering
    {

        public abstract int compare(int i, int j);
    }

    public static interface UnitOrdering
        extends Ordering
    {

        public abstract int compare(BoxedUnit boxedunit, BoxedUnit boxedunit1);
    }

    public static interface ByteOrdering
        extends Ordering
    {

        public abstract int compare(byte byte0, byte byte1);
    }

    public static interface CharOrdering
        extends Ordering
    {

        public abstract int compare(char c, char c1);
    }

    public static interface LongOrdering
        extends Ordering
    {

        public abstract int compare(long l, long l1);
    }

    public static interface ShortOrdering
        extends Ordering
    {

        public abstract int compare(short word0, short word1);
    }

    public static interface FloatOrdering
        extends Ordering
    {

        public abstract int compare(float f, float f1);

        public abstract boolean lteq(float f, float f1);

        public abstract boolean gteq(float f, float f1);

        public abstract boolean lt(float f, float f1);

        public abstract boolean gt(float f, float f1);

        public abstract boolean equiv(float f, float f1);

        public abstract float max(float f, float f1);

        public abstract float min(float f, float f1);

        public abstract Ordering reverse();

        // Unreferenced inner class scala/math/Ordering$FloatOrdering$$anon$1

/* anonymous class */
        public class .anon._cls1
            implements FloatOrdering
        {

            public boolean equiv(float x, float y)
            {
                return class.equiv(this, x, y);
            }

            public float max(float x, float y)
            {
                return class.max(this, x, y);
            }

            public float min(float x, float y)
            {
                return class.min(this, x, y);
            }

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public FloatOrdering reverse()
            {
                return $outer;
            }

            public int compare(float x, float y)
            {
                return $outer.compare(y, x);
            }

            public boolean lteq(float x, float y)
            {
                return $outer.lteq(y, x);
            }

            public boolean gteq(float x, float y)
            {
                return $outer.gteq(y, x);
            }

            public boolean lt(float x, float y)
            {
                return $outer.lt(y, x);
            }

            public boolean gt(float x, float y)
            {
                return $outer.gt(y, x);
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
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

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Ordering reverse()
            {
                return reverse();
            }

            private final FloatOrdering $outer;

                public 
                {
                    if(FloatOrdering.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FloatOrdering.this;
                        super();
                        PartialOrdering.class.$init$(this);
                        class..init.(this);
                        class..init.(this);
                        return;
                    }
                }
        }

    }

    public static interface ExtraImplicits
    {

        public abstract Ordering seqDerivedOrdering(Ordering ordering);

        public abstract Ops infixOrderingOps(Object obj, Ordering ordering);

        // Unreferenced inner class scala/math/Ordering$ExtraImplicits$$anon$8

/* anonymous class */
        public class .anon._cls8
            implements Ordering
        {

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public boolean lteq(Object x, Object y)
            {
                return class.lteq(this, x, y);
            }

            public boolean gteq(Object x, Object y)
            {
                return class.gteq(this, x, y);
            }

            public boolean lt(Object x, Object y)
            {
                return class.lt(this, x, y);
            }

            public boolean gt(Object x, Object y)
            {
                return class.gt(this, x, y);
            }

            public boolean equiv(Object x, Object y)
            {
                return class.equiv(this, x, y);
            }

            public Object max(Object x, Object y)
            {
                return class.max(this, x, y);
            }

            public Object min(Object x, Object y)
            {
                return class.min(this, x, y);
            }

            public Ordering reverse()
            {
                return class.reverse(this);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public int compare(Seq x, Seq y)
            {
                Iterator xe = x.iterator();
                Iterator ye;
                for(ye = y.iterator(); xe.hasNext() && ye.hasNext();)
                {
                    int res = ord$4.compare(xe.next(), ye.next());
                    if(res != 0)
                        return res;
                }

                return Boolean..MODULE..compare(xe.hasNext(), ye.hasNext());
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
                return compare((Seq)x, (Seq)y);
            }

            private final Ordering ord$4;

                public 
                {
                    this.ord$4 = Ordering.this;
                    super();
                    PartialOrdering.class.$init$(this);
                    class..init.(this);
                }
        }

    }

    public static interface DoubleOrdering
        extends Ordering
    {

        public abstract int compare(double d, double d1);

        public abstract boolean lteq(double d, double d1);

        public abstract boolean gteq(double d, double d1);

        public abstract boolean lt(double d, double d1);

        public abstract boolean gt(double d, double d1);

        public abstract boolean equiv(double d, double d1);

        public abstract double max(double d, double d1);

        public abstract double min(double d, double d1);

        public abstract Ordering reverse();

        // Unreferenced inner class scala/math/Ordering$DoubleOrdering$$anon$2

/* anonymous class */
        public class .anon._cls2
            implements DoubleOrdering
        {

            public boolean equiv(double x, double y)
            {
                return class.equiv(this, x, y);
            }

            public double max(double x, double y)
            {
                return class.max(this, x, y);
            }

            public double min(double x, double y)
            {
                return class.min(this, x, y);
            }

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public DoubleOrdering reverse()
            {
                return $outer;
            }

            public int compare(double x, double y)
            {
                return $outer.compare(y, x);
            }

            public boolean lteq(double x, double y)
            {
                return $outer.lteq(y, x);
            }

            public boolean gteq(double x, double y)
            {
                return $outer.gteq(y, x);
            }

            public boolean lt(double x, double y)
            {
                return $outer.lt(y, x);
            }

            public boolean gt(double x, double y)
            {
                return $outer.gt(y, x);
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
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

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Ordering reverse()
            {
                return reverse();
            }

            private final DoubleOrdering $outer;

                public 
                {
                    if(DoubleOrdering.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = DoubleOrdering.this;
                        super();
                        PartialOrdering.class.$init$(this);
                        class..init.(this);
                        class..init.(this);
                        return;
                    }
                }
        }

    }

    public static interface BigIntOrdering
        extends Ordering
    {

        public abstract int compare(BigInt bigint, BigInt bigint1);
    }

    public static interface StringOrdering
        extends Ordering
    {

        public abstract int compare(String s, String s1);
    }

    public static interface OptionOrdering
        extends Ordering
    {

        public abstract Ordering optionOrdering();

        public abstract int compare(Option option, Option option1);
    }

    public static interface BooleanOrdering
        extends Ordering
    {

        public abstract int compare(boolean flag, boolean flag1);
    }

    public static abstract class IntOrdering.class
    {

        public static int compare(IntOrdering $this, int x, int y)
        {
            return x >= y ? ((int) (x != y ? 1 : 0)) : -1;
        }

        public static void $init$(IntOrdering intordering)
        {
        }
    }

    public static interface BigDecimalOrdering
        extends Ordering
    {

        public abstract int compare(BigDecimal bigdecimal, BigDecimal bigdecimal1);
    }

    public static abstract class ByteOrdering.class
    {

        public static int compare(ByteOrdering $this, byte x, byte y)
        {
            return x - y;
        }

        public static void $init$(ByteOrdering byteordering)
        {
        }
    }

    public static abstract class CharOrdering.class
    {

        public static int compare(CharOrdering $this, char x, char y)
        {
            return x - y;
        }

        public static void $init$(CharOrdering charordering)
        {
        }
    }

    public static abstract class LongOrdering.class
    {

        public static int compare(LongOrdering $this, long x, long y)
        {
            return x >= y ? ((int) (x != y ? 1 : 0)) : -1;
        }

        public static void $init$(LongOrdering longordering)
        {
        }
    }

    public static abstract class UnitOrdering.class
    {

        public static int compare(UnitOrdering $this, BoxedUnit x, BoxedUnit y)
        {
            return 0;
        }

        public static void $init$(UnitOrdering unitordering)
        {
        }
    }

    public static abstract class ShortOrdering.class
    {

        public static int compare(ShortOrdering $this, short x, short y)
        {
            return x - y;
        }

        public static void $init$(ShortOrdering shortordering)
        {
        }
    }

    public static abstract class FloatOrdering.class
    {

        public static int compare(FloatOrdering $this, float x, float y)
        {
            return Float.compare(x, y);
        }

        public static boolean lteq(FloatOrdering $this, float x, float y)
        {
            return x <= y;
        }

        public static boolean gteq(FloatOrdering $this, float x, float y)
        {
            return x >= y;
        }

        public static boolean lt(FloatOrdering $this, float x, float y)
        {
            return x < y;
        }

        public static boolean gt(FloatOrdering $this, float x, float y)
        {
            return x > y;
        }

        public static boolean equiv(FloatOrdering $this, float x, float y)
        {
            return x == y;
        }

        public static float max(FloatOrdering $this, float x, float y)
        {
            return package$.MODULE$.max(x, y);
        }

        public static float min(FloatOrdering $this, float x, float y)
        {
            return package$.MODULE$.min(x, y);
        }

        public static Ordering reverse(FloatOrdering $this)
        {
            return $this. new FloatOrdering()         public class .anon._cls1
            implements FloatOrdering
        {

            public boolean equiv(float x, float y)
            {
                return class.equiv(this, x, y);
            }

            public float max(float x, float y)
            {
                return class.max(this, x, y);
            }

            public float min(float x, float y)
            {
                return class.min(this, x, y);
            }

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public FloatOrdering reverse()
            {
                return $outer;
            }

            public int compare(float x, float y)
            {
                return $outer.compare(y, x);
            }

            public boolean lteq(float x, float y)
            {
                return $outer.lteq(y, x);
            }

            public boolean gteq(float x, float y)
            {
                return $outer.gteq(y, x);
            }

            public boolean lt(float x, float y)
            {
                return $outer.lt(y, x);
            }

            public boolean gt(float x, float y)
            {
                return $outer.gt(y, x);
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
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

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Ordering reverse()
            {
                return reverse();
            }

            private final FloatOrdering $outer;

                public 
                {
                    if(FloatOrdering.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FloatOrdering.this;
                        super();
                        PartialOrdering.class.$init$(this);
                        class..init.(this);
                        class..init.(this);
                        return;
                    }
                }
        }
;
        }

        public static void $init$(FloatOrdering floatordering)
        {
        }
    }

    public static abstract class StringOrdering.class
    {

        public static int compare(StringOrdering $this, String x, String y)
        {
            return x.compareTo(y);
        }

        public static void $init$(StringOrdering stringordering)
        {
        }
    }

    public static abstract class BigIntOrdering.class
    {

        public static int compare(BigIntOrdering $this, BigInt x, BigInt y)
        {
            return x.compare(y);
        }

        public static void $init$(BigIntOrdering bigintordering)
        {
        }
    }

    public static abstract class DoubleOrdering.class
    {

        public static int compare(DoubleOrdering $this, double x, double y)
        {
            return Double.compare(x, y);
        }

        public static boolean lteq(DoubleOrdering $this, double x, double y)
        {
            return x <= y;
        }

        public static boolean gteq(DoubleOrdering $this, double x, double y)
        {
            return x >= y;
        }

        public static boolean lt(DoubleOrdering $this, double x, double y)
        {
            return x < y;
        }

        public static boolean gt(DoubleOrdering $this, double x, double y)
        {
            return x > y;
        }

        public static boolean equiv(DoubleOrdering $this, double x, double y)
        {
            return x == y;
        }

        public static double max(DoubleOrdering $this, double x, double y)
        {
            return package$.MODULE$.max(x, y);
        }

        public static double min(DoubleOrdering $this, double x, double y)
        {
            return package$.MODULE$.min(x, y);
        }

        public static Ordering reverse(DoubleOrdering $this)
        {
            return $this. new DoubleOrdering()         public class .anon._cls2
            implements DoubleOrdering
        {

            public boolean equiv(double x, double y)
            {
                return class.equiv(this, x, y);
            }

            public double max(double x, double y)
            {
                return class.max(this, x, y);
            }

            public double min(double x, double y)
            {
                return class.min(this, x, y);
            }

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public DoubleOrdering reverse()
            {
                return $outer;
            }

            public int compare(double x, double y)
            {
                return $outer.compare(y, x);
            }

            public boolean lteq(double x, double y)
            {
                return $outer.lteq(y, x);
            }

            public boolean gteq(double x, double y)
            {
                return $outer.gteq(y, x);
            }

            public boolean lt(double x, double y)
            {
                return $outer.lt(y, x);
            }

            public boolean gt(double x, double y)
            {
                return $outer.gt(y, x);
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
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

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Ordering reverse()
            {
                return reverse();
            }

            private final DoubleOrdering $outer;

                public 
                {
                    if(DoubleOrdering.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = DoubleOrdering.this;
                        super();
                        PartialOrdering.class.$init$(this);
                        class..init.(this);
                        class..init.(this);
                        return;
                    }
                }
        }
;
        }

        public static void $init$(DoubleOrdering doubleordering)
        {
        }
    }

    public static abstract class ExtraImplicits.class
    {

        public static Ordering seqDerivedOrdering(ExtraImplicits $this, Ordering ord)
        {
            return $this. ord. new Ordering()         public class .anon._cls8
            implements Ordering
        {

            public Some tryCompare(Object x, Object y)
            {
                return class.tryCompare(this, x, y);
            }

            public boolean lteq(Object x, Object y)
            {
                return class.lteq(this, x, y);
            }

            public boolean gteq(Object x, Object y)
            {
                return class.gteq(this, x, y);
            }

            public boolean lt(Object x, Object y)
            {
                return class.lt(this, x, y);
            }

            public boolean gt(Object x, Object y)
            {
                return class.gt(this, x, y);
            }

            public boolean equiv(Object x, Object y)
            {
                return class.equiv(this, x, y);
            }

            public Object max(Object x, Object y)
            {
                return class.max(this, x, y);
            }

            public Object min(Object x, Object y)
            {
                return class.min(this, x, y);
            }

            public Ordering reverse()
            {
                return class.reverse(this);
            }

            public Ordering on(Function1 f)
            {
                return class.on(this, f);
            }

            public Ops mkOrderingOps(Object lhs)
            {
                return class.mkOrderingOps(this, lhs);
            }

            public int compare(Seq x, Seq y)
            {
                Iterator xe = x.iterator();
                Iterator ye;
                for(ye = y.iterator(); xe.hasNext() && ye.hasNext();)
                {
                    int res = ord$4.compare(xe.next(), ye.next());
                    if(res != 0)
                        return res;
                }

                return Boolean..MODULE..compare(xe.hasNext(), ye.hasNext());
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
                return compare((Seq)x, (Seq)y);
            }

            private final Ordering ord$4;

                public 
                {
                    this.ord$4 = Ordering.this;
                    super();
                    PartialOrdering.class.$init$(this);
                    class..init.(this);
                }
        }
;
        }

        public static Ops infixOrderingOps(ExtraImplicits $this, Object x, Ordering ord)
        {
            return ord. new Ops(x);
        }

        public static void $init$(ExtraImplicits extraimplicits)
        {
        }
    }

    public static abstract class OptionOrdering.class
    {

        public static int compare(OptionOrdering $this, Option x, Option y)
        {
            Tuple2 tuple2;
            tuple2 = new Tuple2(x, y);
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_80;
            None$.MODULE$;
            Object obj;
            obj = tuple2._1();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_36;
            JVM INSTR pop ;
            if(obj != null)
                break MISSING_BLOCK_LABEL_80;
            break MISSING_BLOCK_LABEL_44;
            obj;
            equals();
            JVM INSTR ifeq 80;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_44;
_L2:
            break MISSING_BLOCK_LABEL_80;
            None$.MODULE$;
            Object obj1;
            obj1 = tuple2._2();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_66;
            JVM INSTR pop ;
            if(obj1 != null)
                break MISSING_BLOCK_LABEL_80;
            break MISSING_BLOCK_LABEL_74;
            obj1;
            equals();
            JVM INSTR ifeq 80;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_74;
_L4:
            break MISSING_BLOCK_LABEL_80;
            int i;
            i = 0;
            break MISSING_BLOCK_LABEL_225;
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_120;
            None$.MODULE$;
            Object obj2;
            obj2 = tuple2._1();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_106;
            JVM INSTR pop ;
            if(obj2 != null)
                break MISSING_BLOCK_LABEL_120;
            break MISSING_BLOCK_LABEL_114;
            obj2;
            equals();
            JVM INSTR ifeq 120;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_114;
_L6:
            break MISSING_BLOCK_LABEL_120;
            i = -1;
            break MISSING_BLOCK_LABEL_225;
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_160;
            None$.MODULE$;
            Object obj3;
            obj3 = tuple2._2();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_146;
            JVM INSTR pop ;
            if(obj3 != null)
                break MISSING_BLOCK_LABEL_160;
            break MISSING_BLOCK_LABEL_154;
            obj3;
            equals();
            JVM INSTR ifeq 160;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_154;
_L8:
            break MISSING_BLOCK_LABEL_160;
            i = 1;
            break MISSING_BLOCK_LABEL_225;
            if(tuple2 == null || !(tuple2._1() instanceof Some))
                break MISSING_BLOCK_LABEL_228;
            Some some = (Some)tuple2._1();
            if(!(tuple2._2() instanceof Some))
                break MISSING_BLOCK_LABEL_228;
            Some some1 = (Some)tuple2._2();
            i = $this.optionOrdering().compare(some.x(), some1.x());
            return i;
            throw new MatchError(tuple2);
        }

        public static void $init$(OptionOrdering optionordering)
        {
        }
    }

    public static abstract class BooleanOrdering.class
    {

        public static int compare(BooleanOrdering $this, boolean x, boolean y)
        {
            scala.Tuple2.mcZZ.sp sp = new scala.Tuple2.mcZZ.sp(x, y);
            byte byte0;
            if(sp != null && !sp._1$mcZ$sp() && sp._2$mcZ$sp())
                byte0 = -1;
            else
            if(sp != null && sp._1$mcZ$sp() && !sp._2$mcZ$sp())
                byte0 = 1;
            else
                byte0 = 0;
            return byte0;
        }

        public static void $init$(BooleanOrdering booleanordering)
        {
        }
    }

    public static abstract class BigDecimalOrdering.class
    {

        public static int compare(BigDecimalOrdering $this, BigDecimal x, BigDecimal y)
        {
            return x.compare(y);
        }

        public static void $init$(BigDecimalOrdering bigdecimalordering)
        {
        }
    }


    public abstract Some tryCompare(Object obj, Object obj1);

    public abstract int compare(Object obj, Object obj1);

    public abstract boolean lteq(Object obj, Object obj1);

    public abstract boolean gteq(Object obj, Object obj1);

    public abstract boolean lt(Object obj, Object obj1);

    public abstract boolean gt(Object obj, Object obj1);

    public abstract boolean equiv(Object obj, Object obj1);

    public abstract Object max(Object obj, Object obj1);

    public abstract Object min(Object obj, Object obj1);

    public abstract Ordering reverse();

    public abstract Ordering on(Function1 function1);

    public abstract Ops mkOrderingOps(Object obj);

    // Unreferenced inner class scala/math/Ordering$$anon$9

/* anonymous class */
    public static class .anon._cls9
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Object x, Object y)
        {
            return BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y)) ? -1 : ((int) (BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x)) ? 1 : 0));
        }

        public boolean lt(Object x, Object y)
        {
            return BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y));
        }

        public boolean gt(Object x, Object y)
        {
            return BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x));
        }

        public boolean gteq(Object x, Object y)
        {
            return !BoxesRunTime.unboxToBoolean(cmp$1.apply(x, y));
        }

        public boolean lteq(Object x, Object y)
        {
            return !BoxesRunTime.unboxToBoolean(cmp$1.apply(y, x));
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        private final Function2 cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements OptionOrdering
    {

        public int compare(Option x, Option y)
        {
            return OptionOrdering.class.compare(this, x, y);
        }

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public Ordering optionOrdering()
        {
            return optionOrdering;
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
            return compare((Option)x, (Option)y);
        }

        private final Ordering optionOrdering;

            public 
            {
                PartialOrdering.class.$init$(this);
                class..init.(this);
                OptionOrdering.class..init.(this);
                optionOrdering = ord$2;
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$10

/* anonymous class */
    public static class .anon._cls10
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Iterable x, Iterable y)
        {
            Iterator xe = x.iterator();
            Iterator ye;
            for(ye = y.iterator(); xe.hasNext() && ye.hasNext();)
            {
                int res = ord$1.compare(xe.next(), ye.next());
                if(res != 0)
                    return res;
            }

            return Boolean..MODULE..compare(xe.hasNext(), ye.hasNext());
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
            return compare((Iterable)x, (Iterable)y);
        }

        private final Ordering ord$1;

            public 
            {
                this.ord$1 = ord$1;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$11

/* anonymous class */
    public static class .anon._cls11
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple2 x, Tuple2 y)
        {
            int compare1 = ord1$8.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$8.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            else
                return 0;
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
            return compare((Tuple2)x, (Tuple2)y);
        }

        private final Ordering ord1$8;
        private final Ordering ord2$8;

            public 
            {
                this.ord1$8 = ord1$8;
                this.ord2$8 = ord2$8;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$12

/* anonymous class */
    public static class .anon._cls12
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple3 x, Tuple3 y)
        {
            int compare1 = ord1$7.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$7.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$7.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            else
                return 0;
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
            return compare((Tuple3)x, (Tuple3)y);
        }

        private final Ordering ord1$7;
        private final Ordering ord2$7;
        private final Ordering ord3$7;

            public 
            {
                this.ord1$7 = ord1$7;
                this.ord2$7 = ord2$7;
                this.ord3$7 = ord3$7;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$13

/* anonymous class */
    public static class .anon._cls13
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple4 x, Tuple4 y)
        {
            int compare1 = ord1$6.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$6.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$6.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$6.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            else
                return 0;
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
            return compare((Tuple4)x, (Tuple4)y);
        }

        private final Ordering ord1$6;
        private final Ordering ord2$6;
        private final Ordering ord3$6;
        private final Ordering ord4$6;

            public 
            {
                this.ord1$6 = ord1$6;
                this.ord2$6 = ord2$6;
                this.ord3$6 = ord3$6;
                this.ord4$6 = ord4$6;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$14

/* anonymous class */
    public static class .anon._cls14
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple5 x, Tuple5 y)
        {
            int compare1 = ord1$5.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$5.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$5.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$5.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            int compare5 = ord5$5.compare(x._5(), y._5());
            if(compare5 != 0)
                return compare5;
            else
                return 0;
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
            return compare((Tuple5)x, (Tuple5)y);
        }

        private final Ordering ord1$5;
        private final Ordering ord2$5;
        private final Ordering ord3$5;
        private final Ordering ord4$5;
        private final Ordering ord5$5;

            public 
            {
                this.ord1$5 = ord1$5;
                this.ord2$5 = ord2$5;
                this.ord3$5 = ord3$5;
                this.ord4$5 = ord4$5;
                this.ord5$5 = ord5$5;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$15

/* anonymous class */
    public static class .anon._cls15
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple6 x, Tuple6 y)
        {
            int compare1 = ord1$4.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$4.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$4.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$4.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            int compare5 = ord5$4.compare(x._5(), y._5());
            if(compare5 != 0)
                return compare5;
            int compare6 = ord6$4.compare(x._6(), y._6());
            if(compare6 != 0)
                return compare6;
            else
                return 0;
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
            return compare((Tuple6)x, (Tuple6)y);
        }

        private final Ordering ord1$4;
        private final Ordering ord2$4;
        private final Ordering ord3$4;
        private final Ordering ord4$4;
        private final Ordering ord5$4;
        private final Ordering ord6$4;

            public 
            {
                this.ord1$4 = ord1$4;
                this.ord2$4 = ord2$4;
                this.ord3$4 = ord3$4;
                this.ord4$4 = ord4$4;
                this.ord5$4 = ord5$4;
                this.ord6$4 = ord6$4;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$16

/* anonymous class */
    public static class .anon._cls16
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple7 x, Tuple7 y)
        {
            int compare1 = ord1$3.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$3.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$3.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$3.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            int compare5 = ord5$3.compare(x._5(), y._5());
            if(compare5 != 0)
                return compare5;
            int compare6 = ord6$3.compare(x._6(), y._6());
            if(compare6 != 0)
                return compare6;
            int compare7 = ord7$3.compare(x._7(), y._7());
            if(compare7 != 0)
                return compare7;
            else
                return 0;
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
            return compare((Tuple7)x, (Tuple7)y);
        }

        private final Ordering ord1$3;
        private final Ordering ord2$3;
        private final Ordering ord3$3;
        private final Ordering ord4$3;
        private final Ordering ord5$3;
        private final Ordering ord6$3;
        private final Ordering ord7$3;

            public 
            {
                this.ord1$3 = ord1$3;
                this.ord2$3 = ord2$3;
                this.ord3$3 = ord3$3;
                this.ord4$3 = ord4$3;
                this.ord5$3 = ord5$3;
                this.ord6$3 = ord6$3;
                this.ord7$3 = ord7$3;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$17

/* anonymous class */
    public static class .anon._cls17
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple8 x, Tuple8 y)
        {
            int compare1 = ord1$2.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$2.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$2.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$2.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            int compare5 = ord5$2.compare(x._5(), y._5());
            if(compare5 != 0)
                return compare5;
            int compare6 = ord6$2.compare(x._6(), y._6());
            if(compare6 != 0)
                return compare6;
            int compare7 = ord7$2.compare(x._7(), y._7());
            if(compare7 != 0)
                return compare7;
            int compare8 = ord8$2.compare(x._8(), y._8());
            if(compare8 != 0)
                return compare8;
            else
                return 0;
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
            return compare((Tuple8)x, (Tuple8)y);
        }

        private final Ordering ord1$2;
        private final Ordering ord2$2;
        private final Ordering ord3$2;
        private final Ordering ord4$2;
        private final Ordering ord5$2;
        private final Ordering ord6$2;
        private final Ordering ord7$2;
        private final Ordering ord8$2;

            public 
            {
                this.ord1$2 = ord1$2;
                this.ord2$2 = ord2$2;
                this.ord3$2 = ord3$2;
                this.ord4$2 = ord4$2;
                this.ord5$2 = ord5$2;
                this.ord6$2 = ord6$2;
                this.ord7$2 = ord7$2;
                this.ord8$2 = ord8$2;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anon$18

/* anonymous class */
    public static class .anon._cls18
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return class.on(this, f);
        }

        public Ops mkOrderingOps(Object lhs)
        {
            return class.mkOrderingOps(this, lhs);
        }

        public int compare(Tuple9 x, Tuple9 y)
        {
            int compare1 = ord1$1.compare(x._1(), y._1());
            if(compare1 != 0)
                return compare1;
            int compare2 = ord2$1.compare(x._2(), y._2());
            if(compare2 != 0)
                return compare2;
            int compare3 = ord3$1.compare(x._3(), y._3());
            if(compare3 != 0)
                return compare3;
            int compare4 = ord4$1.compare(x._4(), y._4());
            if(compare4 != 0)
                return compare4;
            int compare5 = ord5$1.compare(x._5(), y._5());
            if(compare5 != 0)
                return compare5;
            int compare6 = ord6$1.compare(x._6(), y._6());
            if(compare6 != 0)
                return compare6;
            int compare7 = ord7$1.compare(x._7(), y._7());
            if(compare7 != 0)
                return compare7;
            int compare8 = ord8$1.compare(x._8(), y._8());
            if(compare8 != 0)
                return compare8;
            int compare9 = ord9$1.compare(x._9(), y._9());
            if(compare9 != 0)
                return compare9;
            else
                return 0;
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
            return compare((Tuple9)x, (Tuple9)y);
        }

        private final Ordering ord1$1;
        private final Ordering ord2$1;
        private final Ordering ord3$1;
        private final Ordering ord4$1;
        private final Ordering ord5$1;
        private final Ordering ord6$1;
        private final Ordering ord7$1;
        private final Ordering ord8$1;
        private final Ordering ord9$1;

            public 
            {
                this.ord1$1 = ord1$1;
                this.ord2$1 = ord2$1;
                this.ord3$1 = ord3$1;
                this.ord4$1 = ord4$1;
                this.ord5$1 = ord5$1;
                this.ord6$1 = ord6$1;
                this.ord7$1 = ord7$1;
                this.ord8$1 = ord8$1;
                this.ord9$1 = ord9$1;
                super();
                PartialOrdering.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/math/Ordering$$anonfun$by$1

/* anonymous class */
    public static class .anonfun.by._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(Object x, Object y)
        {
            return ord$3.lt(f$1.apply(x), f$1.apply(y));
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;
        private final Ordering ord$3;

            public 
            {
                this.f$1 = f$1;
                this.ord$3 = ord$3;
                super();
            }
    }

}
