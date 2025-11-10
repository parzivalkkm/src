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
//            Serializable, Function0, None$, Responder, 
//            Option, Function1, Some

public final class Responder$
    implements Serializable
{

    public Responder constant(Object x)
    {
        return new Responder(x) {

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
;
    }

    public boolean exec(Function0 x)
    {
        x.apply$mcV$sp();
        return true;
    }

    public Option run(Responder r)
    {
        ObjectRef result = new ObjectRef(None$.MODULE$);
        r.foreach(new Serializable(result) {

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
);
        return (Option)result.elem;
    }

    public Responder loop(Responder r)
    {
        return r.flatMap(new Serializable(r) {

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
);
    }

    public Responder loopWhile(Function0 cond, Responder r)
    {
        return cond.apply$mcZ$sp() ? r.flatMap(new Serializable(cond, r) {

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
) : constant(BoxedUnit.UNIT);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Responder$()
    {
    }

    public static final Responder$ MODULE$ = this;

    static 
    {
        new Responder$();
    }

    // Unreferenced inner class scala/Responder$$anon$3

/* anonymous class */
    public class anon._cls3 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k) {

                public final void apply(Object x)
                {
    public class anon._cls3 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k)                     k$2.apply($outer._fld2.apply(x));
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final anon._cls3 $outer;
                private final Function1 k$2;

                    public 
                    {
                        if(anon._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls3.this;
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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$2 = f$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Responder$$anon$2

/* anonymous class */
    public class anon._cls2 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k) {

                public final void apply(Object x)
                {
    public class anon._cls2 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k)                     ((Responder)$outer._fld1.apply(x)).respond(k$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final anon._cls2 $outer;
                private final Function1 k$1;

                    public 
                    {
                        if(anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls2.this;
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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Responder$$anon$4

/* anonymous class */
    public class anon._cls4 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k) {

                public final void apply(Object x)
                {
    public class anon._cls4 extends Responder
    {

        public void respond(Function1 k)
        {
            $outer.respond(new Serializable(k)                     if(BoxesRunTime.unboxToBoolean($outer._fld1.apply(x)))
                        k$3.apply(x);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final anon._cls4 $outer;
                private final Function1 k$3;

                    public 
                    {
                        if(anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls4.this;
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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$1 = p$1;
                    super();
                    return;
                }
            }
    }

}
