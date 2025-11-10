// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function2.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Function1, Serializable, Tuple2, MatchError

public interface Function2
{

    public abstract Object apply(Object obj, Object obj1);

    public abstract Function1 curried();

    public abstract Function1 tupled();

    public abstract String toString();

    public abstract boolean apply$mcZDD$sp(double d, double d1);

    public abstract double apply$mcDDD$sp(double d, double d1);

    public abstract float apply$mcFDD$sp(double d, double d1);

    public abstract int apply$mcIDD$sp(double d, double d1);

    public abstract long apply$mcJDD$sp(double d, double d1);

    public abstract void apply$mcVDD$sp(double d, double d1);

    public abstract boolean apply$mcZDI$sp(double d, int i);

    public abstract double apply$mcDDI$sp(double d, int i);

    public abstract float apply$mcFDI$sp(double d, int i);

    public abstract int apply$mcIDI$sp(double d, int i);

    public abstract long apply$mcJDI$sp(double d, int i);

    public abstract void apply$mcVDI$sp(double d, int i);

    public abstract boolean apply$mcZDJ$sp(double d, long l);

    public abstract double apply$mcDDJ$sp(double d, long l);

    public abstract float apply$mcFDJ$sp(double d, long l);

    public abstract int apply$mcIDJ$sp(double d, long l);

    public abstract long apply$mcJDJ$sp(double d, long l);

    public abstract void apply$mcVDJ$sp(double d, long l);

    public abstract boolean apply$mcZID$sp(int i, double d);

    public abstract double apply$mcDID$sp(int i, double d);

    public abstract float apply$mcFID$sp(int i, double d);

    public abstract int apply$mcIID$sp(int i, double d);

    public abstract long apply$mcJID$sp(int i, double d);

    public abstract void apply$mcVID$sp(int i, double d);

    public abstract boolean apply$mcZII$sp(int i, int j);

    public abstract double apply$mcDII$sp(int i, int j);

    public abstract float apply$mcFII$sp(int i, int j);

    public abstract int apply$mcIII$sp(int i, int j);

    public abstract long apply$mcJII$sp(int i, int j);

    public abstract void apply$mcVII$sp(int i, int j);

    public abstract boolean apply$mcZIJ$sp(int i, long l);

    public abstract double apply$mcDIJ$sp(int i, long l);

    public abstract float apply$mcFIJ$sp(int i, long l);

    public abstract int apply$mcIIJ$sp(int i, long l);

    public abstract long apply$mcJIJ$sp(int i, long l);

    public abstract void apply$mcVIJ$sp(int i, long l);

    public abstract boolean apply$mcZJD$sp(long l, double d);

    public abstract double apply$mcDJD$sp(long l, double d);

    public abstract float apply$mcFJD$sp(long l, double d);

    public abstract int apply$mcIJD$sp(long l, double d);

    public abstract long apply$mcJJD$sp(long l, double d);

    public abstract void apply$mcVJD$sp(long l, double d);

    public abstract boolean apply$mcZJI$sp(long l, int i);

    public abstract double apply$mcDJI$sp(long l, int i);

    public abstract float apply$mcFJI$sp(long l, int i);

    public abstract int apply$mcIJI$sp(long l, int i);

    public abstract long apply$mcJJI$sp(long l, int i);

    public abstract void apply$mcVJI$sp(long l, int i);

    public abstract boolean apply$mcZJJ$sp(long l, long l1);

    public abstract double apply$mcDJJ$sp(long l, long l1);

    public abstract float apply$mcFJJ$sp(long l, long l1);

    public abstract int apply$mcIJJ$sp(long l, long l1);

    public abstract long apply$mcJJJ$sp(long l, long l1);

    public abstract void apply$mcVJJ$sp(long l, long l1);

    public abstract Function1 curried$mcZDD$sp();

    public abstract Function1 curried$mcDDD$sp();

    public abstract Function1 curried$mcFDD$sp();

    public abstract Function1 curried$mcIDD$sp();

    public abstract Function1 curried$mcJDD$sp();

    public abstract Function1 curried$mcVDD$sp();

    public abstract Function1 curried$mcZDI$sp();

    public abstract Function1 curried$mcDDI$sp();

    public abstract Function1 curried$mcFDI$sp();

    public abstract Function1 curried$mcIDI$sp();

    public abstract Function1 curried$mcJDI$sp();

    public abstract Function1 curried$mcVDI$sp();

    public abstract Function1 curried$mcZDJ$sp();

    public abstract Function1 curried$mcDDJ$sp();

    public abstract Function1 curried$mcFDJ$sp();

    public abstract Function1 curried$mcIDJ$sp();

    public abstract Function1 curried$mcJDJ$sp();

    public abstract Function1 curried$mcVDJ$sp();

    public abstract Function1 curried$mcZID$sp();

    public abstract Function1 curried$mcDID$sp();

    public abstract Function1 curried$mcFID$sp();

    public abstract Function1 curried$mcIID$sp();

    public abstract Function1 curried$mcJID$sp();

    public abstract Function1 curried$mcVID$sp();

    public abstract Function1 curried$mcZII$sp();

    public abstract Function1 curried$mcDII$sp();

    public abstract Function1 curried$mcFII$sp();

    public abstract Function1 curried$mcIII$sp();

    public abstract Function1 curried$mcJII$sp();

    public abstract Function1 curried$mcVII$sp();

    public abstract Function1 curried$mcZIJ$sp();

    public abstract Function1 curried$mcDIJ$sp();

    public abstract Function1 curried$mcFIJ$sp();

    public abstract Function1 curried$mcIIJ$sp();

    public abstract Function1 curried$mcJIJ$sp();

    public abstract Function1 curried$mcVIJ$sp();

    public abstract Function1 curried$mcZJD$sp();

    public abstract Function1 curried$mcDJD$sp();

    public abstract Function1 curried$mcFJD$sp();

    public abstract Function1 curried$mcIJD$sp();

    public abstract Function1 curried$mcJJD$sp();

    public abstract Function1 curried$mcVJD$sp();

    public abstract Function1 curried$mcZJI$sp();

    public abstract Function1 curried$mcDJI$sp();

    public abstract Function1 curried$mcFJI$sp();

    public abstract Function1 curried$mcIJI$sp();

    public abstract Function1 curried$mcJJI$sp();

    public abstract Function1 curried$mcVJI$sp();

    public abstract Function1 curried$mcZJJ$sp();

    public abstract Function1 curried$mcDJJ$sp();

    public abstract Function1 curried$mcFJJ$sp();

    public abstract Function1 curried$mcIJJ$sp();

    public abstract Function1 curried$mcJJJ$sp();

    public abstract Function1 curried$mcVJJ$sp();

    public abstract Function1 tupled$mcZDD$sp();

    public abstract Function1 tupled$mcDDD$sp();

    public abstract Function1 tupled$mcFDD$sp();

    public abstract Function1 tupled$mcIDD$sp();

    public abstract Function1 tupled$mcJDD$sp();

    public abstract Function1 tupled$mcVDD$sp();

    public abstract Function1 tupled$mcZDI$sp();

    public abstract Function1 tupled$mcDDI$sp();

    public abstract Function1 tupled$mcFDI$sp();

    public abstract Function1 tupled$mcIDI$sp();

    public abstract Function1 tupled$mcJDI$sp();

    public abstract Function1 tupled$mcVDI$sp();

    public abstract Function1 tupled$mcZDJ$sp();

    public abstract Function1 tupled$mcDDJ$sp();

    public abstract Function1 tupled$mcFDJ$sp();

    public abstract Function1 tupled$mcIDJ$sp();

    public abstract Function1 tupled$mcJDJ$sp();

    public abstract Function1 tupled$mcVDJ$sp();

    public abstract Function1 tupled$mcZID$sp();

    public abstract Function1 tupled$mcDID$sp();

    public abstract Function1 tupled$mcFID$sp();

    public abstract Function1 tupled$mcIID$sp();

    public abstract Function1 tupled$mcJID$sp();

    public abstract Function1 tupled$mcVID$sp();

    public abstract Function1 tupled$mcZII$sp();

    public abstract Function1 tupled$mcDII$sp();

    public abstract Function1 tupled$mcFII$sp();

    public abstract Function1 tupled$mcIII$sp();

    public abstract Function1 tupled$mcJII$sp();

    public abstract Function1 tupled$mcVII$sp();

    public abstract Function1 tupled$mcZIJ$sp();

    public abstract Function1 tupled$mcDIJ$sp();

    public abstract Function1 tupled$mcFIJ$sp();

    public abstract Function1 tupled$mcIIJ$sp();

    public abstract Function1 tupled$mcJIJ$sp();

    public abstract Function1 tupled$mcVIJ$sp();

    public abstract Function1 tupled$mcZJD$sp();

    public abstract Function1 tupled$mcDJD$sp();

    public abstract Function1 tupled$mcFJD$sp();

    public abstract Function1 tupled$mcIJD$sp();

    public abstract Function1 tupled$mcJJD$sp();

    public abstract Function1 tupled$mcVJD$sp();

    public abstract Function1 tupled$mcZJI$sp();

    public abstract Function1 tupled$mcDJI$sp();

    public abstract Function1 tupled$mcFJI$sp();

    public abstract Function1 tupled$mcIJI$sp();

    public abstract Function1 tupled$mcJJI$sp();

    public abstract Function1 tupled$mcVJI$sp();

    public abstract Function1 tupled$mcZJJ$sp();

    public abstract Function1 tupled$mcDJJ$sp();

    public abstract Function1 tupled$mcFJJ$sp();

    public abstract Function1 tupled$mcIJJ$sp();

    public abstract Function1 tupled$mcJJJ$sp();

    public abstract Function1 tupled$mcVJJ$sp();

    // Unreferenced inner class scala/Function2$$anonfun$tupled$1

/* anonymous class */
    public class .anonfun.tupled._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return $outer.apply(x0$1._1(), x0$1._2());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 $outer;

            public 
            {
                if(Function2.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function2.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function2$$anonfun$curried$1

/* anonymous class */
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return new Serializable(x1) {

                public final Object apply(Object x2)
                {
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return new Serializable(x1)                     return $outer.outer.apply(x1$1, x2);
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.curried._cls1 $outer;
                private final Object x1$1;

                    public 
                    {
                        if(.anonfun.curried._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.curried._cls1.this;
                            this.x1$1 = x1$1;
                            super();
                            return;
                        }
                    }
            }
;
        }

        public Function2 scala$Function2$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        public final Function2 $outer;

            public 
            {
                if(Function2.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function2.this;
                    super();
                    return;
                }
            }
    }

}
