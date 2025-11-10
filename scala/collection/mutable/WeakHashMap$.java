// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakHashMap.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.Map;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            WeakHashMap

public final class WeakHashMap$ extends MutableMapFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public WeakHashMap empty()
    {
        return new WeakHashMap();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private WeakHashMap$()
    {
    }

    public static final WeakHashMap$ MODULE$ = this;

    static 
    {
        new WeakHashMap$();
    }
}
