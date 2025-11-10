// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel.immutable;

import scala.Immutable;
import scala.Serializable;
import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParSeq, ParSeq$

public interface ParIterable
    extends scala.collection.parallel.ParIterable, Immutable
{

    public abstract GenericCompanion companion();

    public abstract ParIterable toIterable();

    public abstract ParSeq toSeq();

    // Unreferenced inner class scala/collection/parallel/immutable/ParIterable$$anonfun$toSeq$1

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
