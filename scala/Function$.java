// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function.scala

package scala;

import scala.collection.Seq;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.AbstractFunction3;
import scala.runtime.AbstractFunction4;
import scala.runtime.AbstractFunction5;

// Referenced classes of package scala:
//            PartialFunction$, Function1, PartialFunction, Function2, 
//            Function3, Function4, Function5, Serializable, 
//            Tuple2, MatchError, Tuple3, Tuple4, 
//            Tuple5

public final class Function$
{

    public Function1 chain(Seq fs)
    {
        return new Serializable(fs) {

            public final Object apply(Object x)
            {
                return fs$1.$div$colon(x, new Serializable() {

                    public final Object apply(Object x, Function1 f)
                    {
                        return f.apply(x);
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply(v1, (Function1)v2);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public static final long serialVersionUID = 0L;
            private final Seq fs$1;

            public 
            {
                this.fs$1 = fs$1;
                super();
            }
        }
;
    }

    public Object _mthconst(Object x, Object y)
    {
        return x;
    }

    public PartialFunction unlift(Function1 f)
    {
        return PartialFunction$.MODULE$.unlifted(f);
    }

    public Function2 uncurried(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2)
            {
                return ((Function1)f$1.apply(x1)).apply(x2);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
        }
;
    }

    public Function3 uncurried(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3)
            {
                return ((Function1)((Function1)f$2.apply(x1)).apply(x2)).apply(x3);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$2;

            public 
            {
                this.f$2 = f$2;
                super();
            }
        }
;
    }

    public Function4 uncurried(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3, Object x4)
            {
                return ((Function1)((Function1)((Function1)f$3.apply(x1)).apply(x2)).apply(x3)).apply(x4);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$3;

            public 
            {
                this.f$3 = f$3;
                super();
            }
        }
;
    }

    public Function5 uncurried(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3, Object x4, Object x5)
            {
                return ((Function1)((Function1)((Function1)((Function1)f$4.apply(x1)).apply(x2)).apply(x3)).apply(x4)).apply(x5);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$4;

            public 
            {
                this.f$4 = f$4;
                super();
            }
        }
;
    }

    public Function1 tupled(Function2 f)
    {
        return new Serializable(f) {

            public final Object apply(Tuple2 x0$1)
            {
                if(x0$1 != null)
                    return f$5.apply(x0$1._1(), x0$1._2());
                else
                    throw new MatchError(x0$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function2 f$5;

            public 
            {
                this.f$5 = f$5;
                super();
            }
        }
;
    }

    public Function1 tupled(Function3 f)
    {
        return new Serializable(f) {

            public final Object apply(Tuple3 x0$2)
            {
                if(x0$2 != null)
                    return f$6.apply(x0$2._1(), x0$2._2(), x0$2._3());
                else
                    throw new MatchError(x0$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple3)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function3 f$6;

            public 
            {
                this.f$6 = f$6;
                super();
            }
        }
;
    }

    public Function1 tupled(Function4 f)
    {
        return new Serializable(f) {

            public final Object apply(Tuple4 x0$3)
            {
                if(x0$3 != null)
                    return f$7.apply(x0$3._1(), x0$3._2(), x0$3._3(), x0$3._4());
                else
                    throw new MatchError(x0$3);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple4)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function4 f$7;

            public 
            {
                this.f$7 = f$7;
                super();
            }
        }
;
    }

    public Function1 tupled(Function5 f)
    {
        return new Serializable(f) {

            public final Object apply(Tuple5 x0$4)
            {
                if(x0$4 != null)
                    return f$8.apply(x0$4._1(), x0$4._2(), x0$4._3(), x0$4._4(), x0$4._5());
                else
                    throw new MatchError(x0$4);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple5)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function5 f$8;

            public 
            {
                this.f$8 = f$8;
                super();
            }
        }
;
    }

    public Function2 untupled(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2)
            {
                return f$9.apply(new Tuple2(x1, x2));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$9;

            public 
            {
                this.f$9 = f$9;
                super();
            }
        }
;
    }

    public Function3 untupled(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3)
            {
                return f$10.apply(new Tuple3(x1, x2, x3));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$10;

            public 
            {
                this.f$10 = f$10;
                super();
            }
        }
;
    }

    public Function4 untupled(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3, Object x4)
            {
                return f$11.apply(new Tuple4(x1, x2, x3, x4));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$11;

            public 
            {
                this.f$11 = f$11;
                super();
            }
        }
;
    }

    public Function5 untupled(Function1 f)
    {
        return new Serializable(f) {

            public final Object apply(Object x1, Object x2, Object x3, Object x4, Object x5)
            {
                return f$12.apply(new Tuple5(x1, x2, x3, x4, x5));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$12;

            public 
            {
                this.f$12 = f$12;
                super();
            }
        }
;
    }

    private Function$()
    {
    }

    public static final Function$ MODULE$ = this;

    static 
    {
        new Function$();
    }
}
