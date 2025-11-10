// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.MapFactory;
import scala.collection.immutable.Map;

// Referenced classes of package scala.collection:
//            Map, GenMap

public final class Map$ extends MapFactory
{

    public Map empty()
    {
        return scala.collection.immutable.Map$.MODULE$.empty();
    }

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile scala.collection.Map empty()
    {
        return empty();
    }

    private Map$()
    {
    }

    public static final Map$ MODULE$ = this;

    static 
    {
        new Map$();
    }
}
