// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetProxyLike.scala

package scala.collection;


// Referenced classes of package scala.collection:
//            SetLike, IterableProxyLike, Set, GenSet

public interface SetProxyLike
    extends SetLike, IterableProxyLike
{

    public abstract Set empty();

    public abstract boolean contains(Object obj);

    public abstract Set $plus(Object obj);

    public abstract Set $minus(Object obj);

    public abstract boolean isEmpty();

    public abstract boolean apply(Object obj);

    public abstract Set intersect(GenSet genset);

    public abstract Set $amp(GenSet genset);

    public abstract Set union(GenSet genset);

    public abstract Set $bar(GenSet genset);

    public abstract Set diff(GenSet genset);

    public abstract Set $amp$tilde(GenSet genset);

    public abstract boolean subsetOf(GenSet genset);
}
