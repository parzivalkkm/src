// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqLike.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.IntRef;

// Referenced classes of package scala.collection.mutable:
//            Cloneable

public interface SeqLike
    extends scala.collection.SeqLike, Cloneable
{

    public abstract Combiner parCombiner();

    public abstract void update(int i, Object obj);

    public abstract SeqLike transform(Function1 function1);

    // Unreferenced inner class scala/collection/mutable/SeqLike$$anonfun$transform$1

/* anonymous class */
    public class .anonfun.transform._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object el)
        {
            $outer.update(i$1.elem, f$1.apply(el));
            i$1.elem = i$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final SeqLike $outer;
        private final IntRef i$1;
        private final Function1 f$1;

            public 
            {
                if(SeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SeqLike.this;
                    this.i$1 = i$1;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }

}
