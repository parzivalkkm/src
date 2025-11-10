// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Function14.scala

package scala;

import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction13;

// Referenced classes of package scala:
//            Function1, Serializable, Tuple14, MatchError, 
//            Function13

public interface Function14
{

    public abstract Object apply(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
            Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13);

    public abstract Function1 curried();

    public abstract Function1 tupled();

    public abstract String toString();

    // Unreferenced inner class scala/Function14$$anonfun$tupled$1

/* anonymous class */
    public class .anonfun.tupled._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple14 x0$1)
        {
            if(x0$1 != null)
                return $outer.apply(x0$1._1(), x0$1._2(), x0$1._3(), x0$1._4(), x0$1._5(), x0$1._6(), x0$1._7(), x0$1._8(), x0$1._9(), x0$1._10(), x0$1._11(), x0$1._12(), x0$1._13(), x0$1._14());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple14)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function14 $outer;

            public 
            {
                if(Function14.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function14.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/Function14$$anonfun$curried$1

/* anonymous class */
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return (new Serializable(x1) {

                public final Object apply(Object x2, Object x3, Object x4, Object x5, Object x6, Object x7, Object x8, 
                        Object x9, Object x10, Object x11, Object x12, Object x13, Object x14)
                {
    public class .anonfun.curried._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Function1 apply(Object x1)
        {
            return (new Serializable(x1)                     return $outer.outer.apply(x1$1, x2, x3, x4, x5, x6, x7, x8, x9, x10, x11, x12, x13, x14);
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

        public Function14 scala$Function14$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        public final Function14 $outer;

            public 
            {
                if(Function14.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Function14.this;
                    super();
                    return;
                }
            }
    }

}
