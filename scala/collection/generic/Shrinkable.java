// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shrinkable.scala

package scala.collection.generic;

import scala.Serializable;
import scala.collection.Seq;
import scala.collection.TraversableOnce;
import scala.runtime.AbstractFunction1;

public interface Shrinkable
{

    public abstract Shrinkable $minus$eq(Object obj);

    public abstract Shrinkable $minus$eq(Object obj, Object obj1, Seq seq);

    public abstract Shrinkable $minus$minus$eq(TraversableOnce traversableonce);

    // Unreferenced inner class scala/collection/generic/Shrinkable$$anonfun$$minus$minus$eq$1

/* anonymous class */
    public class .anonfun..minus.minus.eq._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Shrinkable apply(Object elem)
        {
            return $outer.$minus$eq(elem);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Shrinkable $outer;

            public 
            {
                if(Shrinkable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Shrinkable.this;
                    super();
                    return;
                }
            }
    }

}
