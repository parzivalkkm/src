// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.immutable;

import java.util.concurrent.atomic.AtomicInteger;
import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParMapFactory;
import scala.collection.immutable.HashMap;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParHashMap, HashMapCombiner$

public final class ParHashMap$ extends ParMapFactory
    implements Serializable
{

    public ParHashMap empty()
    {
        return new ParHashMap();
    }

    public Combiner newCombiner()
    {
        return HashMapCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParMapFactory.CanCombineFromMap(this);
    }

    public ParHashMap fromTrie(HashMap t)
    {
        return new ParHashMap(t);
    }

    public AtomicInteger totalcombines()
    {
        return totalcombines;
    }

    public void totalcombines_$eq(AtomicInteger x$1)
    {
        totalcombines = x$1;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private ParHashMap$()
    {
        totalcombines = new AtomicInteger(0);
    }

    public static final ParHashMap$ MODULE$ = this;
    private AtomicInteger totalcombines;

    static 
    {
        new ParHashMap$();
    }
}
