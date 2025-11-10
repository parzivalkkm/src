// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyCombiner.scala

package scala.collection.parallel.mutable;

import scala.Serializable;
import scala.collection.generic.Growable;
import scala.collection.generic.Sizing;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

public interface LazyCombiner
    extends Combiner
{

    public abstract void scala$collection$parallel$mutable$LazyCombiner$_setter_$lastbuff_$eq(Growable growable);

    public abstract ArrayBuffer chain();

    public abstract Growable lastbuff();

    public abstract LazyCombiner $plus$eq(Object obj);

    public abstract Object result();

    public abstract void clear();

    public abstract Combiner combine(Combiner combiner);

    public abstract int size();

    public abstract Object allocateAndCopy();

    public abstract LazyCombiner newLazyCombiner(ArrayBuffer arraybuffer);

    // Unreferenced inner class scala/collection/parallel/mutable/LazyCombiner$$anonfun$size$1

/* anonymous class */
    public class .anonfun.size._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final int apply(int x$1, Growable x$2)
        {
            return x$1 + ((Sizing)x$2).size();
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (Growable)v2));
        }

        public static final long serialVersionUID = 0L;

    }

}
