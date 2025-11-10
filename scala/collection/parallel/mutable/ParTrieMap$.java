// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTrieMap.scala

package scala.collection.parallel.mutable;

import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParMapFactory;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParTrieMap

public final class ParTrieMap$ extends ParMapFactory
    implements Serializable
{

    public ParTrieMap empty()
    {
        return new ParTrieMap();
    }

    public Combiner newCombiner()
    {
        return new ParTrieMap();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParMapFactory.CanCombineFromMap(this);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private ParTrieMap$()
    {
    }

    public static final ParTrieMap$ MODULE$ = this;

    static 
    {
        new ParTrieMap$();
    }
}
