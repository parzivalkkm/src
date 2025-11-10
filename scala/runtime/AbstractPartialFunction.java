// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractPartialFunction.scala

package scala.runtime;

import scala.*;

// Referenced classes of package scala.runtime:
//            BoxesRunTime

public abstract class AbstractPartialFunction
    implements PartialFunction
{

    public PartialFunction orElse(PartialFunction that)
    {
        return scala.PartialFunction.class.orElse(this, that);
    }

    public PartialFunction andThen(Function1 k)
    {
        return scala.PartialFunction.class.andThen(this, k);
    }

    public Function1 lift()
    {
        return scala.PartialFunction.class.lift(this);
    }

    public Object applyOrElse(Object x, Function1 default)
    {
        return scala.PartialFunction.class.applyOrElse(this, x, default);
    }

    public Function1 runWith(Function1 action)
    {
        return scala.PartialFunction.class.runWith(this, action);
    }

    public Function1 compose(Function1 g)
    {
        return scala.Function1.class.compose(this, g);
    }

    public Function1 compose$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZD$sp(this, g);
    }

    public Function1 compose$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDD$sp(this, g);
    }

    public Function1 compose$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFD$sp(this, g);
    }

    public Function1 compose$mcID$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcID$sp(this, g);
    }

    public Function1 compose$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJD$sp(this, g);
    }

    public Function1 compose$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVD$sp(this, g);
    }

    public Function1 compose$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZF$sp(this, g);
    }

    public Function1 compose$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDF$sp(this, g);
    }

    public Function1 compose$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFF$sp(this, g);
    }

    public Function1 compose$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIF$sp(this, g);
    }

    public Function1 compose$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJF$sp(this, g);
    }

    public Function1 compose$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVF$sp(this, g);
    }

    public Function1 compose$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZI$sp(this, g);
    }

    public Function1 compose$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDI$sp(this, g);
    }

    public Function1 compose$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFI$sp(this, g);
    }

    public Function1 compose$mcII$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcII$sp(this, g);
    }

    public Function1 compose$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJI$sp(this, g);
    }

    public Function1 compose$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVI$sp(this, g);
    }

    public Function1 compose$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZJ$sp(this, g);
    }

    public Function1 compose$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDJ$sp(this, g);
    }

    public Function1 compose$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFJ$sp(this, g);
    }

    public Function1 compose$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIJ$sp(this, g);
    }

    public Function1 compose$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJJ$sp(this, g);
    }

    public Function1 compose$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVJ$sp(this, g);
    }

    public Function1 andThen$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZD$sp(this, g);
    }

    public Function1 andThen$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDD$sp(this, g);
    }

    public Function1 andThen$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFD$sp(this, g);
    }

    public Function1 andThen$mcID$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcID$sp(this, g);
    }

    public Function1 andThen$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJD$sp(this, g);
    }

    public Function1 andThen$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVD$sp(this, g);
    }

    public Function1 andThen$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZF$sp(this, g);
    }

    public Function1 andThen$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDF$sp(this, g);
    }

    public Function1 andThen$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFF$sp(this, g);
    }

    public Function1 andThen$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIF$sp(this, g);
    }

    public Function1 andThen$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJF$sp(this, g);
    }

    public Function1 andThen$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVF$sp(this, g);
    }

    public Function1 andThen$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZI$sp(this, g);
    }

    public Function1 andThen$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDI$sp(this, g);
    }

    public Function1 andThen$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFI$sp(this, g);
    }

    public Function1 andThen$mcII$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcII$sp(this, g);
    }

    public Function1 andThen$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJI$sp(this, g);
    }

    public Function1 andThen$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVI$sp(this, g);
    }

    public Function1 andThen$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZJ$sp(this, g);
    }

    public Function1 andThen$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDJ$sp(this, g);
    }

    public Function1 andThen$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFJ$sp(this, g);
    }

    public Function1 andThen$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIJ$sp(this, g);
    }

    public Function1 andThen$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJJ$sp(this, g);
    }

    public Function1 andThen$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVJ$sp(this, g);
    }

    public String toString()
    {
        return scala.Function1.class.toString(this);
    }

    public Object apply(Object x)
    {
        return applyOrElse(x, PartialFunction$.MODULE$.empty());
    }

    public boolean apply$mcZD$sp(double x)
    {
        return BoxesRunTime.unboxToBoolean(apply(BoxesRunTime.boxToDouble(x)));
    }

    public double apply$mcDD$sp(double x)
    {
        return BoxesRunTime.unboxToDouble(apply(BoxesRunTime.boxToDouble(x)));
    }

    public float apply$mcFD$sp(double x)
    {
        return BoxesRunTime.unboxToFloat(apply(BoxesRunTime.boxToDouble(x)));
    }

    public int apply$mcID$sp(double x)
    {
        return BoxesRunTime.unboxToInt(apply(BoxesRunTime.boxToDouble(x)));
    }

    public long apply$mcJD$sp(double x)
    {
        return BoxesRunTime.unboxToLong(apply(BoxesRunTime.boxToDouble(x)));
    }

    public Object apply$mcLD$sp(double x)
    {
        return apply(BoxesRunTime.boxToDouble(x));
    }

    public void apply$mcVD$sp(double x)
    {
        apply(BoxesRunTime.boxToDouble(x));
    }

    public boolean apply$mcZF$sp(float x)
    {
        return BoxesRunTime.unboxToBoolean(apply(BoxesRunTime.boxToFloat(x)));
    }

    public double apply$mcDF$sp(float x)
    {
        return BoxesRunTime.unboxToDouble(apply(BoxesRunTime.boxToFloat(x)));
    }

    public float apply$mcFF$sp(float x)
    {
        return BoxesRunTime.unboxToFloat(apply(BoxesRunTime.boxToFloat(x)));
    }

    public int apply$mcIF$sp(float x)
    {
        return BoxesRunTime.unboxToInt(apply(BoxesRunTime.boxToFloat(x)));
    }

    public long apply$mcJF$sp(float x)
    {
        return BoxesRunTime.unboxToLong(apply(BoxesRunTime.boxToFloat(x)));
    }

    public Object apply$mcLF$sp(float x)
    {
        return apply(BoxesRunTime.boxToFloat(x));
    }

    public void apply$mcVF$sp(float x)
    {
        apply(BoxesRunTime.boxToFloat(x));
    }

    public boolean apply$mcZI$sp(int x)
    {
        return BoxesRunTime.unboxToBoolean(apply(BoxesRunTime.boxToInteger(x)));
    }

    public double apply$mcDI$sp(int x)
    {
        return BoxesRunTime.unboxToDouble(apply(BoxesRunTime.boxToInteger(x)));
    }

    public float apply$mcFI$sp(int x)
    {
        return BoxesRunTime.unboxToFloat(apply(BoxesRunTime.boxToInteger(x)));
    }

    public int apply$mcII$sp(int x)
    {
        return BoxesRunTime.unboxToInt(apply(BoxesRunTime.boxToInteger(x)));
    }

    public long apply$mcJI$sp(int x)
    {
        return BoxesRunTime.unboxToLong(apply(BoxesRunTime.boxToInteger(x)));
    }

    public Object apply$mcLI$sp(int x)
    {
        return apply(BoxesRunTime.boxToInteger(x));
    }

    public void apply$mcVI$sp(int x)
    {
        apply(BoxesRunTime.boxToInteger(x));
    }

    public boolean apply$mcZJ$sp(long x)
    {
        return BoxesRunTime.unboxToBoolean(apply(BoxesRunTime.boxToLong(x)));
    }

    public double apply$mcDJ$sp(long x)
    {
        return BoxesRunTime.unboxToDouble(apply(BoxesRunTime.boxToLong(x)));
    }

    public float apply$mcFJ$sp(long x)
    {
        return BoxesRunTime.unboxToFloat(apply(BoxesRunTime.boxToLong(x)));
    }

    public int apply$mcIJ$sp(long x)
    {
        return BoxesRunTime.unboxToInt(apply(BoxesRunTime.boxToLong(x)));
    }

    public long apply$mcJJ$sp(long x)
    {
        return BoxesRunTime.unboxToLong(apply(BoxesRunTime.boxToLong(x)));
    }

    public Object apply$mcLJ$sp(long x)
    {
        return apply(BoxesRunTime.boxToLong(x));
    }

    public void apply$mcVJ$sp(long x)
    {
        apply(BoxesRunTime.boxToLong(x));
    }

    public boolean apply$mcZL$sp(Object x)
    {
        return BoxesRunTime.unboxToBoolean(apply(x));
    }

    public double apply$mcDL$sp(Object x)
    {
        return BoxesRunTime.unboxToDouble(apply(x));
    }

    public float apply$mcFL$sp(Object x)
    {
        return BoxesRunTime.unboxToFloat(apply(x));
    }

    public int apply$mcIL$sp(Object x)
    {
        return BoxesRunTime.unboxToInt(apply(x));
    }

    public long apply$mcJL$sp(Object x)
    {
        return BoxesRunTime.unboxToLong(apply(x));
    }

    public void apply$mcVL$sp(Object x)
    {
        apply(x);
    }

    public volatile Function1 andThen(Function1 g)
    {
        return andThen(g);
    }

    public AbstractPartialFunction()
    {
        scala.Function1.class.$init$(this);
        scala.PartialFunction.class.$init$(this);
    }
}
