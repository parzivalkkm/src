// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParSetFactory;
import scala.collection.immutable.HashSet;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashSetCombiner$, ParHashSet

public final class ParHashSet$ extends ParSetFactory
    implements Serializable
{

    public Combiner newCombiner()
    {
        return HashSetCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParSetFactory.GenericCanCombineFrom(this);
    }

    public ParHashSet fromTrie(HashSet t)
    {
        return new ParHashSet(t);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ParHashSet$()
    {
    }

    public static final ParHashSet$ MODULE$ = this;

    static 
    {
        new ParHashSet$();
    }
}
