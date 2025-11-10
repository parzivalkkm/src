// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashSet.java

package fj.data;

import fj.*;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            HashMap, Option, List

public final class HashSet
    implements Iterable
{

    public Iterator iterator()
    {
        return toCollection().iterator();
    }

    public HashSet(Equal e, Hash h)
    {
        m = new HashMap(e, h);
    }

    public HashSet(Equal e, Hash h, int initialCapacity)
    {
        m = new HashMap(e, h, initialCapacity);
    }

    public HashSet(Equal e, Hash h, int initialCapacity, float loadFactor)
    {
        m = new HashMap(e, h, initialCapacity, loadFactor);
    }

    public boolean eq(Object a1, Object a2)
    {
        return m.eq(a1, a2);
    }

    public int hash(Object a)
    {
        return m.hash(a);
    }

    public boolean contains(Object a)
    {
        return m.contains(a);
    }

    public void set(Object a)
    {
        m.set(a, Unit.unit());
    }

    public void clear()
    {
        m.clear();
    }

    public boolean isEmpty()
    {
        return m.isEmpty();
    }

    public int size()
    {
        return m.size();
    }

    public boolean delete(Object a)
    {
        return m.getDelete(a).isSome();
    }

    public List toList()
    {
        return m.keys();
    }

    public Collection toCollection()
    {
        return toList().toCollection();
    }

    private final HashMap m;
}
