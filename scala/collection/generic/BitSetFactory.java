// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSetFactory.scala

package scala.collection.generic;

import scala.Serializable;
import scala.collection.BitSet;
import scala.collection.Seq;
import scala.collection.mutable.Builder;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public interface BitSetFactory
{

    public abstract BitSet empty();

    public abstract Builder newBuilder();

    public abstract BitSet apply(Seq seq);

    public abstract CanBuildFrom bitsetCanBuildFrom();

    // Unreferenced inner class scala/collection/generic/BitSetFactory$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements CanBuildFrom
    {

        public Builder apply(BitSet from)
        {
            return $outer.newBuilder();
        }

        public Builder apply()
        {
            return $outer.newBuilder();
        }

        public volatile Builder apply(Object from)
        {
            return apply((BitSet)from);
        }

        private final BitSetFactory $outer;

            public 
            {
                if(BitSetFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetFactory.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/generic/BitSetFactory$$anonfun$apply$1

/* anonymous class */
    public class .anonfun.apply._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final BitSet apply(BitSet x$2, int x$3)
        {
            return (BitSet)x$2.$plus(BoxesRunTime.boxToInteger(x$3));
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((BitSet)v1, BoxesRunTime.unboxToInt(v2));
        }

        public static final long serialVersionUID = 0L;

    }

}
