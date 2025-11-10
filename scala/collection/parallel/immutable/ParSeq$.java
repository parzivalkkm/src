// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeq.scala

package scala.collection.parallel.immutable;

import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParVector$

public final class ParSeq$ extends ParFactory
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

    private ParSeq$()
    {
    }

    public static final ParSeq$ MODULE$ = this;

    static 
    {
        new ParSeq$();
    }
}
