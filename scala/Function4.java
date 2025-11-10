// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function4.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Function1, Serializable, Tuple4, MatchError

public interface Function4
{

    public abstract Object apply(Object obj, Object obj1, Object obj2, Object obj3);

    public abstract Function1 curried();

    public abstract Function1 tupled();

    public abstract String toString();

    // Unreferenced inner class scala/Function4$$anonfun$tupled$1

/* anonymous class */
    public class .anonfun.tupled._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple4 x0$1)
        {
            if(x0$1 != null)
                return $outer.apply(x0$1._1(), x0$1._2(), x0$1._3(), x0$1._4());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple4)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function4 $outer;

            public 
            {
                if(Function4.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function4.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function4$$anonfun$curried$1

/* anonymous class */
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return new Serializable(x1) {

                public final Function1 apply(Object x2)
                {
                    return new Serializable(x2) {

                        public final Function1 apply(Object x3)
                        {
                            return new Serializable(x3) {

                                public final Object apply(Object x4)
                                {
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return new Serializable(x1)                                     return $outer.outer.outer.outer.apply($outer.outer._fld1, $outer._fld1, x3$1, x4);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.apply._cls2 $outer;
                                private final Object x3$1;

                            public 
                            {
                                if(.anonfun.apply._cls2.this == null)
                                {
                                    throw new NullPointerException();
                                } else
                                {
                                    this.$outer = .anonfun.apply._cls2.this;
                                    this.x3$1 = x3$1;
                                    super();
                                    return;
                                }
                            }
                            }
;
                        }

                        public .anonfun.apply._cls1 scala$Function4$$anonfun$$anonfun$$anonfun$$$outer()
                        {
                            return $outer;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        public final .anonfun.apply._cls1 $outer;
                        public final Object x2$1;

                        public 
                        {
                            if(.anonfun.apply._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls1.this;
                                this.x2$1 = x2$1;
                                super();
                                return;
                            }
                        }
                    }
;
                }

                public .anonfun.curried._cls1 scala$Function4$$anonfun$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                public final .anonfun.curried._cls1 $outer;
                public final Object x1$1;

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

        public Function4 scala$Function4$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        public final Function4 $outer;

            public 
            {
                if(Function4.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function4.this;
                    super();
                    return;
                }
            }
    }

}
