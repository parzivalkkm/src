// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Growable.scala

package scala.collection.generic;

import scala.Serializable;
import scala.collection.Seq;
import scala.collection.TraversableOnce;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.generic:
//            Clearable

public interface Growable
    extends Clearable
{

    public abstract Growable $plus$eq(Object obj);

    public abstract Growable $plus$eq(Object obj, Object obj1, Seq seq);

    public abstract Growable $plus$plus$eq(TraversableOnce traversableonce);

    public abstract void clear();

    // Unreferenced inner class scala/collection/generic/Growable$$anonfun$$plus$plus$eq$1

/* anonymous class */
    public class .anonfun..plus.plus.eq._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Growable apply(Object elem)
        {
            return $outer.$plus$eq(elem);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Growable $outer;

            public 
            {
                if(Growable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Growable.this;
                    super();
                    return;
                }
            }
    }

}
