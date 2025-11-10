// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function1.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Serializable

public interface Function1
{

    public abstract Object apply(Object obj);

    public abstract Function1 compose(Function1 function1);

    public abstract Function1 andThen(Function1 function1);

    public abstract String toString();

    public abstract boolean apply$mcZD$sp(double d);

    public abstract double apply$mcDD$sp(double d);

    public abstract float apply$mcFD$sp(double d);

    public abstract int apply$mcID$sp(double d);

    public abstract long apply$mcJD$sp(double d);

    public abstract void apply$mcVD$sp(double d);

    public abstract boolean apply$mcZF$sp(float f);

    public abstract double apply$mcDF$sp(float f);

    public abstract float apply$mcFF$sp(float f);

    public abstract int apply$mcIF$sp(float f);

    public abstract long apply$mcJF$sp(float f);

    public abstract void apply$mcVF$sp(float f);

    public abstract boolean apply$mcZI$sp(int i);

    public abstract double apply$mcDI$sp(int i);

    public abstract float apply$mcFI$sp(int i);

    public abstract int apply$mcII$sp(int i);

    public abstract long apply$mcJI$sp(int i);

    public abstract void apply$mcVI$sp(int i);

    public abstract boolean apply$mcZJ$sp(long l);

    public abstract double apply$mcDJ$sp(long l);

    public abstract float apply$mcFJ$sp(long l);

    public abstract int apply$mcIJ$sp(long l);

    public abstract long apply$mcJJ$sp(long l);

    public abstract void apply$mcVJ$sp(long l);

    public abstract Function1 compose$mcZD$sp(Function1 function1);

    public abstract Function1 compose$mcDD$sp(Function1 function1);

    public abstract Function1 compose$mcFD$sp(Function1 function1);

    public abstract Function1 compose$mcID$sp(Function1 function1);

    public abstract Function1 compose$mcJD$sp(Function1 function1);

    public abstract Function1 compose$mcVD$sp(Function1 function1);

    public abstract Function1 compose$mcZF$sp(Function1 function1);

    public abstract Function1 compose$mcDF$sp(Function1 function1);

    public abstract Function1 compose$mcFF$sp(Function1 function1);

    public abstract Function1 compose$mcIF$sp(Function1 function1);

    public abstract Function1 compose$mcJF$sp(Function1 function1);

    public abstract Function1 compose$mcVF$sp(Function1 function1);

    public abstract Function1 compose$mcZI$sp(Function1 function1);

    public abstract Function1 compose$mcDI$sp(Function1 function1);

    public abstract Function1 compose$mcFI$sp(Function1 function1);

    public abstract Function1 compose$mcII$sp(Function1 function1);

    public abstract Function1 compose$mcJI$sp(Function1 function1);

    public abstract Function1 compose$mcVI$sp(Function1 function1);

    public abstract Function1 compose$mcZJ$sp(Function1 function1);

    public abstract Function1 compose$mcDJ$sp(Function1 function1);

    public abstract Function1 compose$mcFJ$sp(Function1 function1);

    public abstract Function1 compose$mcIJ$sp(Function1 function1);

    public abstract Function1 compose$mcJJ$sp(Function1 function1);

    public abstract Function1 compose$mcVJ$sp(Function1 function1);

    public abstract Function1 andThen$mcZD$sp(Function1 function1);

    public abstract Function1 andThen$mcDD$sp(Function1 function1);

    public abstract Function1 andThen$mcFD$sp(Function1 function1);

    public abstract Function1 andThen$mcID$sp(Function1 function1);

    public abstract Function1 andThen$mcJD$sp(Function1 function1);

    public abstract Function1 andThen$mcVD$sp(Function1 function1);

    public abstract Function1 andThen$mcZF$sp(Function1 function1);

    public abstract Function1 andThen$mcDF$sp(Function1 function1);

    public abstract Function1 andThen$mcFF$sp(Function1 function1);

    public abstract Function1 andThen$mcIF$sp(Function1 function1);

    public abstract Function1 andThen$mcJF$sp(Function1 function1);

    public abstract Function1 andThen$mcVF$sp(Function1 function1);

    public abstract Function1 andThen$mcZI$sp(Function1 function1);

    public abstract Function1 andThen$mcDI$sp(Function1 function1);

    public abstract Function1 andThen$mcFI$sp(Function1 function1);

    public abstract Function1 andThen$mcII$sp(Function1 function1);

    public abstract Function1 andThen$mcJI$sp(Function1 function1);

    public abstract Function1 andThen$mcVI$sp(Function1 function1);

    public abstract Function1 andThen$mcZJ$sp(Function1 function1);

    public abstract Function1 andThen$mcDJ$sp(Function1 function1);

    public abstract Function1 andThen$mcFJ$sp(Function1 function1);

    public abstract Function1 andThen$mcIJ$sp(Function1 function1);

    public abstract Function1 andThen$mcJJ$sp(Function1 function1);

    public abstract Function1 andThen$mcVJ$sp(Function1 function1);

    // Unreferenced inner class scala/Function1$$anonfun$compose$1

/* anonymous class */
    public class .anonfun.compose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            return $outer.apply(g$1.apply(x));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 $outer;
        private final Function1 g$1;

            public 
            {
                if(Function1.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function1.this;
                    this.g$1 = g$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function1$$anonfun$andThen$1

/* anonymous class */
    public class .anonfun.andThen._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            return g$2.apply($outer.apply(x));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 $outer;
        private final Function1 g$2;

            public 
            {
                if(Function1.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function1.this;
                    this.g$2 = g$2;
                    super();
                    return;
                }
            }
    }

}
