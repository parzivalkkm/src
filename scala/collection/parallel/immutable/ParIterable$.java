// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParVector$, ParIterable, ParSeq$

public final class ParIterable$ extends ParFactory
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return ParVector$.MODULE$.newBuilder();
    }

    public Combiner newCombiner()
    {
        return ParVector$.MODULE$.newCombiner();
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    private ParIterable$()
    {
    }

    public static final ParIterable$ MODULE$ = this;

    static 
    {
        new ParIterable$();
    }

    // Unreferenced inner class scala/collection/parallel/immutable/ParIterable$$anonfun$toSeq$1

/* anonymous class */
    public class anonfun.toSeq._cls1 extends AbstractFunction0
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
