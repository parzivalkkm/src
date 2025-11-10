// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMap.scala

package scala.collection.parallel;

import scala.collection.GenMap;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParMapFactory;
import scala.collection.parallel.mutable.ParHashMap;
import scala.collection.parallel.mutable.ParHashMapCombiner$;

// Referenced classes of package scala.collection.parallel:
//            ParMap, Combiner

public final class ParMap$ extends ParMapFactory
{

    public ParMap empty()
    {
        return new ParHashMap();
    }

    public Combiner newCombiner()
    {
        return ParHashMapCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParMapFactory.CanCombineFromMap(this);
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private ParMap$()
    {
    }

    public static final ParMap$ MODULE$ = this;

    static 
    {
        new ParMap$();
    }
}
