// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Fractional.scala

package scala.math;


// Referenced classes of package scala.math:
//            Numeric

public interface Fractional
    extends Numeric
{
    public static class Implicits.
        implements ExtraImplicits
    {

        public FractionalOps infixFractionalOps(Object x, Fractional num)
        {
            return ExtraImplicits.class.infixFractionalOps(this, x, num);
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

    public class FractionalOps extends Numeric.Ops
    {

        public Object $div(Object rhs)
        {
            return scala$math$Fractional$FractionalOps$$$outer().div(lhs, rhs);
        }

        public Fractional scala$math$Fractional$FractionalOps$$$outer()
        {
            return (Fractional)$outer;
        }

        private final Object lhs;

        public FractionalOps(Object lhs)
        {
            this.lhs = lhs;
            super(Fractional.this, lhs);
        }
    }

    public static interface ExtraImplicits
    {

        public abstract FractionalOps infixFractionalOps(Object obj, Fractional fractional);
    }

    public static abstract class ExtraImplicits.class
    {

        public static FractionalOps infixFractionalOps(ExtraImplicits $this, Object x, Fractional num)
        {
            return num. new FractionalOps(x);
        }

        public static void $init$(ExtraImplicits extraimplicits)
        {
        }
    }


    public abstract Object div(Object obj, Object obj1);

    public abstract FractionalOps mkNumericOps(Object obj);
}
