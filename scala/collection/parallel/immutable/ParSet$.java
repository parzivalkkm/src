// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSet.scala

package scala.collection.parallel.immutable;

import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParSetFactory;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashSetCombiner$

public final class ParSet$ extends ParSetFactory
{

    public Combiner newCombiner()
    {
        return HashSetCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParSetFactory.GenericCanCombineFrom(this);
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
