// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingList.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingCollection, Lists

public abstract class ForwardingList extends ForwardingCollection
    implements List
{

    protected ForwardingList()
    {
    }

    protected abstract List _mthdelegate();

    public void add(int index, Object element)
    {
        _mthdelegate().add(index, element);
    }

    public boolean addAll(int index, Collection elements)
    {
        return _mthdelegate().addAll(index, elements);
    }

    public Object get(int index)
    {
        return _mthdelegate().get(index);
    }

    public int indexOf(Object element)
    {
        return _mthdelegate().indexOf(element);
    }

    public int lastIndexOf(Object element)
    {
        return _mthdelegate().lastIndexOf(element);
    }

    public ListIterator listIterator()
    {
        return _mthdelegate().listIterator();
    }

    public ListIterator listIterator(int index)
    {
        return _mthdelegate().listIterator(index);
    }

    public Object remove(int index)
    {
        return _mthdelegate().remove(index);
    }

    public Object set(int index, Object element)
    {
        return _mthdelegate().set(index, element);
    }

    public List subList(int fromIndex, int toIndex)
    {
        return _mthdelegate().subList(fromIndex, toIndex);
    }

    public boolean equals(Object object)
    {
        return object == this || _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    protected boolean standardAdd(Object element)
    {
        add(size(), element);
        return true;
    }

    protected boolean standardAddAll(int index, Iterable elements)
    {
        return Lists.addAllImpl(this, index, elements);
    }

    protected int standardIndexOf(Object element)
    {
        return Lists.indexOfImpl(this, element);
    }

    protected int standardLastIndexOf(Object element)
    {
        return Lists.lastIndexOfImpl(this, element);
    }

    protected Iterator standardIterator()
    {
        return listIterator();
    }

    protected ListIterator standardListIterator()
    {
        return listIterator(0);
    }

    protected ListIterator standardListIterator(int start)
    {
        return Lists.listIteratorImpl(this, start);
    }

    protected List standardSubList(int fromIndex, int toIndex)
    {
        return Lists.subListImpl(this, fromIndex, toIndex);
    }

    protected boolean standardEquals(Object object)
    {
        return Lists.equalsImpl(this, object);
    }

    protected int standardHashCode()
    {
        return Lists.hashCodeImpl(this);
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
