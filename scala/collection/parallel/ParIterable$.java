// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel;

import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.mutable.ResizableParArrayCombiner$;
import scala.collection.parallel.mutable.package$;

// Referenced classes of package scala.collection.parallel:
//            Combiner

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
}
