// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSetAdaptor.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.immutable.List;
import scala.collection.immutable.Set;

// Referenced classes of package scala.collection.mutable:
//            AbstractSet, SetLike, Builder

public class ImmutableSetAdaptor extends AbstractSet
    implements Serializable
{

    public Set set()
    {
        return set;
    }

    public void set_$eq(Set x$1)
    {
        set = x$1;
    }

    public int size()
    {
        return set().size();
    }

    public boolean isEmpty()
    {
        return set().isEmpty();
    }

    public boolean contains(Object elem)
    {
        return set().contains(elem);
    }

    public void foreach(Function1 f)
    {
        set().foreach(f);
    }

    public boolean exists(Function1 p)
    {
        return set().exists(p);
    }

    public List toList()
    {
        return set().toList();
    }

    public String toString()
    {
        return set().toString();
    }

    public Iterator iterator()
    {
        return set().iterator();
    }

    public ImmutableSetAdaptor $plus$eq(Object elem)
    {
        set_$eq((Set)set().$plus(elem));
        return this;
    }

    public ImmutableSetAdaptor $minus$eq(Object elem)
    {
        set_$eq((Set)set().$minus(elem));
        return this;
    }

    public void clear()
    {
        set_$eq((Set)set().empty());
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile SetLike $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile SetLike $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public ImmutableSetAdaptor(Set set)
    {
        this.set = set;
        super();
    }

    private Set set;
}
