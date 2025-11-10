// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel.mutable;

import scala.Serializable;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel.mutable:
//            package$, ResizableParArrayCombiner$, ParIterable, ParSeq$

public final class ParIterable$ extends ParFactory
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return package$.MODULE$.ParArrayCombiner().apply();
    }

    public Combiner newCombiner()
    {
        return package$.MODULE$.ParArrayCombiner().apply();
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

    // Unreferenced inner class scala/collection/parallel/mutable/ParIterable$$anonfun$toSeq$1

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
