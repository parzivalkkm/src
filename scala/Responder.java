// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Responder.scala

package scala;

import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.ObjectRef;

// Referenced classes of package scala:
//            Serializable, Responder$, Function0, Option, 
//            Function1, Some

public abstract class Responder
    implements Serializable
{

    public static Responder loopWhile(Function0 function0, Responder responder)
    {
        return Responder$.MODULE$.loopWhile(function0, responder);
    }

    public static Responder loop(Responder responder)
    {
        return Responder$.MODULE$.loop(responder);
    }

    public static Option run(Responder responder)
    {
        return Responder$.MODULE$.run(responder);
    }

    public static boolean exec(Function0 function0)
    {
        return Responder$.MODULE$.exec(function0);
    }

    public static Responder constant(Object obj)
    {
        return Responder$.MODULE$.constant(obj);
    }

    public abstract void respond(Function1 function1);

    public void foreach(Function1 k)
    {
        respond(k);
    }

    public Responder map(Function1 f)
    {
        return new Responder(f) {

            public void respond(Function1 k)
            {
                $outer.respond(new Serializable(k) {

                    public final void apply(Object x)
                    {
                        k$2.apply($outer._fld2.apply(x));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls3 $outer;
                    private final Function1 k$2;

                    public 
                    {
                        if(.anon._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls3.this;
                            this.k$2 = k$2;
                            super();
                            return;
                        }
                    }
                }
);
            }

            private final Responder $outer;
            public final Function1 f$2;

            public 
            {
                if(Responder.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Responder.this;
                    this.f$2 = f$2;
                    super();
                    return;
                }
            }
        }
;
    }

    public Responder flatMap(Function1 f)
    {
        return new Responder(f) {

            public void respond(Function1 k)
            {
                $outer.respond(new Serializable(k) {

                    public final void apply(Object x)
                    {
                        ((Responder)$outer._fld1.apply(x)).respond(k$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls2 $outer;
                    private final Function1 k$1;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            this.k$1 = k$1;
                            super();
                            return;
                        }
                    }
                }
);
            }

            private final Responder $outer;
            public final Function1 f$1;

            public 
            {
                if(Responder.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Responder.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
        }
;
    }

    public Responder filter(Function1 p)
    {
        return new Responder(p) {

            public void respond(Function1 k)
            {
                $outer.respond(new Serializable(k) {

                    public final void apply(Object x)
                    {
                        if(BoxesRunTime.unboxToBoolean($outer._fld1.apply(x)))
                            k$3.apply(x);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls4 $outer;
                    private final Function1 k$3;

                    public 
                    {
                        if(.anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls4.this;
                            this.k$3 = k$3;
                            super();
                            return;
                        }
                    }
                }
);
            }

            private final Responder $outer;
            public final Function1 p$1;

            public 
            {
                if(Responder.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Responder.this;
                    this.p$1 = p$1;
                    super();
                    return;
                }
            }
        }
;
    }

    public String toString()
    {
        return "Responder";
    }

    public Responder()
    {
    }

    // Unreferenced inner class scala/Responder$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends Responder
    {

        public void respond(Function1 k)
        {
            k.apply(x$1);
        }

        private final Object x$1;

            public 
            {
                this.x$1 = x$1;
                super();
            }
    }


    // Unreferenced inner class scala/Responder$$anonfun$run$1

/* anonymous class */
    public static class .anonfun.run._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            result$1.elem = new Some(x);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
    }


    // Unreferenced inner class scala/Responder$$anonfun$loop$1

/* anonymous class */
    public static class .anonfun.loop._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Responder apply(BoxedUnit _)
        {
            return Responder$.MODULE$.loop(r$1).map(new Serializable() {

                public final Nothing$ apply(Nothing$ y)
                {
                    return y;
                }

                public final volatile Object apply(Object v1)
                {
                    throw apply((Nothing$)v1);
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((BoxedUnit)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Responder r$1;

            public 
            {
                this.r$1 = r$1;
                super();
            }
    }


    // Unreferenced inner class scala/Responder$$anonfun$loopWhile$1

/* anonymous class */
    public static class .anonfun.loopWhile._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Responder apply(BoxedUnit _)
        {
            return Responder$.MODULE$.loopWhile(cond$1, r$2).map(new Serializable() {

                public final void apply(BoxedUnit boxedunit)
                {
                }

                public final volatile Object apply(Object v1)
                {
                    apply((BoxedUnit)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((BoxedUnit)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function0 cond$1;
        private final Responder r$2;

            public 
            {
                this.cond$1 = cond$1;
                this.r$2 = r$2;
                super();
            }
    }

}
