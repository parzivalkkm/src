// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function3.scala

package scala;

import scala.runtime.AbstractFunction1;

// Referenced classes of package scala:
//            Function1, Serializable, Tuple3, MatchError

public interface Function3
{

    public abstract Object apply(Object obj, Object obj1, Object obj2);

    public abstract Function1 curried();

    public abstract Function1 tupled();

    public abstract String toString();

    // Unreferenced inner class scala/Function3$$anonfun$tupled$1

/* anonymous class */
    public class .anonfun.tupled._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple3 x0$1)
        {
            if(x0$1 != null)
                return $outer.apply(x0$1._1(), x0$1._2(), x0$1._3());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple3)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function3 $outer;

            public 
            {
                if(Function3.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function3.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function3$$anonfun$curried$1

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

                        public final Object apply(Object x3)
                        {
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return new Serializable(x1)                             return $outer.outer.outer.apply($outer._fld1, x2$1, x3);
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun.apply._cls1 $outer;
                        private final Object x2$1;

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

                public .anonfun.curried._cls1 scala$Function3$$anonfun$$anonfun$$$outer()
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

        public Function3 scala$Function3$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        public final Function3 $outer;

            public 
            {
                if(Function3.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function3.this;
                    super();
                    return;
                }
            }
    }

}
