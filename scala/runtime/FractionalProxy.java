// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaNumberProxy.scala

package scala.runtime;

import scala.Serializable;
import scala.collection.immutable.*;
import scala.math.Fractional;
import scala.math.Integral;

// Referenced classes of package scala.runtime:
//            ScalaNumberProxy, RangedProxy, AbstractFunction1

public interface FractionalProxy
    extends ScalaNumberProxy, RangedProxy
{

    public abstract Fractional num();

    public abstract Integral integralNum();

    public abstract boolean isWhole();

    public abstract scala.collection.immutable.Range.Partial until(Object obj);

    public abstract scala.collection.immutable.NumericRange.Exclusive until(Object obj, Object obj1);

    public abstract scala.collection.immutable.Range.Partial to(Object obj);

    public abstract scala.collection.immutable.NumericRange.Inclusive to(Object obj, Object obj1);

    // Unreferenced inner class scala/runtime/FractionalProxy$$anonfun$to$1

/* anonymous class */
    public class .anonfun.to._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.immutable.NumericRange.Inclusive apply(Object x$2)
        {
            return NumericRange$.MODULE$.inclusive($outer.self(), end$2, x$2, $outer.integralNum());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final FractionalProxy $outer;
        private final Object end$2;

            public 
            {
                if(FractionalProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FractionalProxy.this;
                    this.end$2 = end$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/runtime/FractionalProxy$$anonfun$until$1

/* anonymous class */
    public class .anonfun.until._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.immutable.NumericRange.Exclusive apply(Object x$1)
        {
            return NumericRange$.MODULE$.apply($outer.self(), end$1, x$1, $outer.integralNum());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final FractionalProxy $outer;
        private final Object end$1;

            public 
            {
                if(FractionalProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FractionalProxy.this;
                    this.end$1 = end$1;
                    super();
                    return;
                }
            }
    }

}
