// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSet.scala

package scala.collection.parallel.mutable;

import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParSetFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashSet$

public final class ParSet$ extends ParSetFactory
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParSetFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return ParHashSet$.MODULE$.newBuilder();
    }

    public Combiner newCombiner()
    {
        return ParHashSet$.MODULE$.newCombiner();
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    private ParSet$()
    {
    }

    public static final ParSet$ MODULE$ = this;

    static 
    {
        new ParSet$();
    }
}
