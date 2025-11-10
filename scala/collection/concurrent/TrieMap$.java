// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.Map;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.concurrent:
//            TrieMap, INodeBase, MainNode

public final class TrieMap$ extends MutableMapFactory
    implements Serializable
{

    public AtomicReferenceFieldUpdater inodeupdater()
    {
        return inodeupdater;
    }

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public TrieMap empty()
    {
        return new TrieMap();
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

    private TrieMap$()
    {
    }

    public static final TrieMap$ MODULE$ = this;
    private final AtomicReferenceFieldUpdater inodeupdater = AtomicReferenceFieldUpdater.newUpdater(scala/collection/concurrent/INodeBase, scala/collection/concurrent/MainNode, "mainnode");

    static 
    {
        new TrieMap$();
    }
}
