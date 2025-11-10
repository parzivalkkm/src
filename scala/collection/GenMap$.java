// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenMap.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.Map;
import scala.collection.immutable.Map$;

// Referenced classes of package scala.collection:
//            GenMap

public final class GenMap$ extends GenMapFactory
{

    public Map empty()
    {
        return Map$.MODULE$.empty();
    }

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private GenMap$()
    {
    }

    public static final GenMap$ MODULE$ = this;

    static 
    {
        new GenMap$();
    }
}
