// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PartialFunction.scala

package scala;

import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractPartialFunction;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;

// Referenced classes of package scala:
//            Function1, PartialFunction$, None$, Some, 
//            Option, Serializable, MatchError

public interface PartialFunction
    extends Function1
{
    public static class OrElse
        implements PartialFunction
    {
        private class class
        {

            public static PartialFunction orElse(PartialFunction $this, PartialFunction that)
            {
                return new OrElse($this, that);
            }

            public static PartialFunction andThen(PartialFunction $this, Function1 k)
            {
                return new AndThen($this, k);
            }

            public static Function1 lift(PartialFunction $this)
            {
                return new Lifted($this);
            }

            public static Object applyOrElse(PartialFunction $this, Object x, Function1 default)
            {
                return $this.isDefinedAt(x) ? $this.apply(x) : default.apply(x);
            }

            public static Function1 runWith(PartialFunction $this, Function1 action)
            {
                return $this. new Serializable(action) {

                    public final boolean apply(Object x)
                    {
                        Object z = $outer.applyOrElse(x, PartialFunction$.MODULE$.scala$PartialFunction$$checkFallback());
                        if(!PartialFunction$.MODULE$.scala$PartialFunction$$fallbackOccurred(z)) goto _L2; else goto _L1
_L1:
                        false;
                          goto _L3
_L2:
                        action$1.apply(z);
                        true;
_L3:
                        return;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final PartialFunction $outer;
                    private final Function1 action$1;

            public 
            {
                if(PartialFunction.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PartialFunction.this;
                    this.action$1 = action$1;
                    super();
                    return;
                }
            }
                }
;
            }

            public static void $init$(PartialFunction partialfunction)
            {
            }
        }


        public Function1 lift()
        {
            return class.lift(this);
        }

        public Function1 runWith(Function1 action)
        {
            return class.runWith(this, action);
        }

        public boolean apply$mcZD$sp(double v1)
        {
            return Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcVJ$sp(this, g);
        }

        public String toString()
        {
            return Function1.class.toString(this);
        }

        public boolean isDefinedAt(Object x)
        {
            return f1.isDefinedAt(x) || f2.isDefinedAt(x);
        }

        public Object apply(Object x)
        {
            return f1.applyOrElse(x, f2);
        }

        public Object applyOrElse(Object x, Function1 default)
        {
            Object z = f1.applyOrElse(x, PartialFunction$.MODULE$.scala$PartialFunction$$checkFallback());
            return PartialFunction$.MODULE$.scala$PartialFunction$$fallbackOccurred(z) ? f2.applyOrElse(x, default) : z;
        }

        public OrElse orElse(PartialFunction that)
        {
            return new OrElse(f1, f2.orElse(that));
        }

        public OrElse andThen(Function1 k)
        {
            return new OrElse(f1.andThen(k), f2.andThen(k));
        }

        public volatile Function1 andThen(Function1 g)
        {
            return andThen(g);
        }

        public volatile PartialFunction andThen(Function1 k)
        {
            return andThen(k);
        }

        public volatile PartialFunction orElse(PartialFunction that)
        {
            return orElse(that);
        }

        private final PartialFunction f1;
        private final PartialFunction f2;

        public OrElse(PartialFunction f1, PartialFunction f2)
        {
            this.f1 = f1;
            this.f2 = f2;
            super();
            Function1.class.$init$(this);
            class..init.(this);
        }
    }

    public static class Lifted extends AbstractFunction1
    {

        public PartialFunction pf()
        {
            return pf;
        }

        public Option apply(Object x)
        {
            Object z = pf().applyOrElse(x, PartialFunction$.MODULE$.scala$PartialFunction$$checkFallback());
            return ((Option) (PartialFunction$.MODULE$.scala$PartialFunction$$fallbackOccurred(z) ? None$.MODULE$ : new Some(z)));
        }

        public volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        private final PartialFunction pf;

        public Lifted(PartialFunction pf)
        {
            this.pf = pf;
            super();
        }
    }

    public static class AndThen
        implements PartialFunction
    {

        public PartialFunction orElse(PartialFunction that)
        {
            return class.orElse(this, that);
        }

        public PartialFunction andThen(Function1 k)
        {
            return class.andThen(this, k);
        }

        public Function1 lift()
        {
            return class.lift(this);
        }

        public Function1 runWith(Function1 action)
        {
            return class.runWith(this, action);
        }

        public boolean apply$mcZD$sp(double v1)
        {
            return Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcVJ$sp(this, g);
        }

        public String toString()
        {
            return Function1.class.toString(this);
        }

        public boolean isDefinedAt(Object x)
        {
            return pf.isDefinedAt(x);
        }

        public Object apply(Object x)
        {
            return k.apply(pf.apply(x));
        }

        public Object applyOrElse(Object x, Function1 default)
        {
            Object z = pf.applyOrElse(x, PartialFunction$.MODULE$.scala$PartialFunction$$checkFallback());
            return PartialFunction$.MODULE$.scala$PartialFunction$$fallbackOccurred(z) ? default.apply(x) : k.apply(z);
        }

        public volatile Function1 andThen(Function1 g)
        {
            return andThen(g);
        }

        private final PartialFunction pf;
        private final Function1 k;

        public AndThen(PartialFunction pf, Function1 k)
        {
            this.pf = pf;
            this.k = k;
            super();
            Function1.class.$init$(this);
            class..init.(this);
        }
    }

    public static class Unlifted extends AbstractPartialFunction
    {

        public boolean isDefinedAt(Object x)
        {
            return ((Option)f.apply(x)).isDefined();
        }

        public Object applyOrElse(Object x, Function1 default)
        {
            Option z = (Option)f.apply(x);
            return z.isEmpty() ? default.apply(x) : z.get();
        }

        public Function1 lift()
        {
            return f;
        }

        private final Function1 f;

        public Unlifted(Function1 f)
        {
            this.f = f;
            super();
        }
    }


    public abstract boolean isDefinedAt(Object obj);

    public abstract PartialFunction orElse(PartialFunction partialfunction);

    public abstract PartialFunction andThen(Function1 function1);

    public abstract Function1 lift();

    public abstract Object applyOrElse(Object obj, Function1 function1);

    public abstract Function1 runWith(Function1 function1);

    // Unreferenced inner class scala/PartialFunction$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements PartialFunction
    {

        public Object applyOrElse(Object x, Function1 default)
        {
            return class.applyOrElse(this, x, default);
        }

        public boolean apply$mcZD$sp(double v1)
        {
            return Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcVJ$sp(this, g);
        }

        public String toString()
        {
            return Function1.class.toString(this);
        }

        public boolean isDefinedAt(Object x)
        {
            return false;
        }

        public Nothing$ apply(Object x)
        {
            throw new MatchError(x);
        }

        public PartialFunction orElse(PartialFunction that)
        {
            return that;
        }

        public .anon._cls1 andThen(Function1 k)
        {
            return this;
        }

        public Function1 lift()
        {
            return lift;
        }

        public Function1 runWith(Function1 action)
        {
            return PartialFunction$.MODULE$.scala$PartialFunction$$constFalse;
        }

        public volatile Function1 andThen(Function1 g)
        {
            return andThen(g);
        }

        public volatile PartialFunction andThen(Function1 k)
        {
            return andThen(k);
        }

        public volatile Object apply(Object v1)
        {
            throw apply(v1);
        }

        private final Function1 lift = new Serializable() {

            public final None$ apply(Object x)
            {
                return None$.MODULE$;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;

        }
;

            public 
            {
                Function1.class.$init$(this);
                class..init.(this);
            }
    }


    // Unreferenced inner class scala/PartialFunction$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractPartialFunction
        implements Serializable
    {

        public final Object applyOrElse(Object x1, Function1 default)
        {
            return PartialFunction$.MODULE$.scala$PartialFunction$$fallback_pf;
        }

        public final boolean isDefinedAt(Object x1)
        {
            return true;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/PartialFunction$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$1)
        {
            return false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/PartialFunction$$anonfun$apply$1

/* anonymous class */
    public static class .anonfun.apply._cls1 extends AbstractPartialFunction
        implements Serializable
    {

        public final Object applyOrElse(Object x2, Function1 default)
        {
            return f$1.apply(x2);
        }

        public final boolean isDefinedAt(Object x2)
        {
            return true;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }

}
