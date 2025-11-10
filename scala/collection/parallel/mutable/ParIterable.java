// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel.mutable;

import scala.Mutable;
import scala.Serializable;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Iterable;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParSeq, ParSeq$

public interface ParIterable
    extends scala.collection.parallel.ParIterable, Mutable
{

    public abstract GenericCompanion companion();

    public abstract ParIterable toIterable();

    public abstract ParSeq toSeq();

    public abstract Iterable seq();

    // Unreferenced inner class scala/collection/parallel/mutable/ParIterable$$anonfun$toSeq$1

/* anonymous class */
    public class .anonfun.toSeq._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Combiner apply()
        {
            return ParSeq$.MODULE$.newCombiner();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }

}
