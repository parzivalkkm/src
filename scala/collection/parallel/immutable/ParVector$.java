// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParVector.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.immutable:
//            LazyParVectorCombiner, ParVector

public final class ParVector$ extends ParFactory
    implements Serializable
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return newCombiner();
    }

    public Combiner newCombiner()
    {
        return new LazyParVectorCombiner();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    private ParVector$()
    {
    }

    public static final ParVector$ MODULE$ = this;

    static 
    {
        new ParVector$();
    }
}
