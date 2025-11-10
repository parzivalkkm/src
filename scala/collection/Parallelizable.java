// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parallelizable.scala

package scala.collection;

import scala.Serializable;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection:
//            TraversableOnce, Parallel

public interface Parallelizable
{

    public abstract TraversableOnce seq();

    public abstract Parallel par();

    public abstract Combiner parCombiner();

    // Unreferenced inner class scala/collection/Parallelizable$$anonfun$par$1

/* anonymous class */
    public class .anonfun.par._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Combiner apply(Object x)
        {
            return (Combiner)cb$1.$plus$eq(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Combiner cb$1;

            public 
            {
                this.cb$1 = cb$1;
                super();
            }
    }

}
