// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Integral.scala

package scala.math;

import scala.Tuple2;

// Referenced classes of package scala.math:
//            Numeric

public interface Integral
    extends Numeric
{
    public static class Implicits.
        implements ExtraImplicits
    {

        public IntegralOps infixIntegralOps(Object x, Integral num)
        {
            return ExtraImplicits.class.infixIntegralOps(this, x, num);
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

    public class IntegralOps extends Numeric.Ops
    {

        public Object $div(Object rhs)
        {
            return scala$math$Integral$IntegralOps$$$outer().quot(lhs, rhs);
        }

        public Object $percent(Object rhs)
        {
            return scala$math$Integral$IntegralOps$$$outer().rem(lhs, rhs);
        }

        public Tuple2 $div$percent(Object rhs)
        {
            return new Tuple2(scala$math$Integral$IntegralOps$$$outer().quot(lhs, rhs), scala$math$Integral$IntegralOps$$$outer().rem(lhs, rhs));
        }

        public Integral scala$math$Integral$IntegralOps$$$outer()
        {
            return (Integral)$outer;
        }

        private final Object lhs;

        public IntegralOps(Object lhs)
        {
            this.lhs = lhs;
            super(Integral.this, lhs);
        }
    }

    public static interface ExtraImplicits
    {

        public abstract IntegralOps infixIntegralOps(Object obj, Integral integral);
    }

    public static abstract class ExtraImplicits.class
    {

        public static IntegralOps infixIntegralOps(ExtraImplicits $this, Object x, Integral num)
        {
            return num. new IntegralOps(x);
        }

        public static void $init$(ExtraImplicits extraimplicits)
        {
        }
    }


    public abstract Object quot(Object obj, Object obj1);

    public abstract Object rem(Object obj, Object obj1);

    public abstract IntegralOps mkNumericOps(Object obj);
}
