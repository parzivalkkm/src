// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function8.scala

package scala;

import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction7;

// Referenced classes of package scala:
//            Function1, Serializable, Tuple8, MatchError, 
//            Function7

public interface Function8
{

    public abstract Object apply(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
            Object obj7);

    public abstract Function1 curried();

    public abstract Function1 tupled();

    public abstract String toString();

    // Unreferenced inner class scala/Function8$$anonfun$tupled$1

/* anonymous class */
    public class .anonfun.tupled._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple8 x0$1)
        {
            if(x0$1 != null)
                return $outer.apply(x0$1._1(), x0$1._2(), x0$1._3(), x0$1._4(), x0$1._5(), x0$1._6(), x0$1._7(), x0$1._8());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple8)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function8 $outer;

            public 
            {
                if(Function8.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function8.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function8$$anonfun$curried$1

/* anonymous class */
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return (new Serializable(x1) {

                public final Object apply(Object x2, Object x3, Object x4, Object x5, Object x6, Object x7, Object x8)
                {
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return (new Serializable(x1)                     return $outer.outer.apply(x1$1, x2, x3, x4, x5, x6, x7, x8);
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
).curried();
        }

        public Function8 scala$Function8$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        public final Function8 $outer;

            public 
            {
                if(Function8.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function8.this;
                    super();
                    return;
                }
            }
    }

}
