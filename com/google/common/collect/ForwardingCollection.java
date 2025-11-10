// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingCollection.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            ForwardingObject, Iterators, Collections2, ObjectArrays

public abstract class ForwardingCollection extends ForwardingObject
    implements Collection
{

    protected ForwardingCollection()
    {
    }

    protected abstract Collection _mthdelegate();

    public Iterator iterator()
    {
        return _mthdelegate().iterator();
    }

    public int size()
    {
        return _mthdelegate().size();
    }

    public boolean removeAll(Collection collection)
    {
        return _mthdelegate().removeAll(collection);
    }

    public boolean isEmpty()
    {
        return _mthdelegate().isEmpty();
    }

    public boolean contains(Object object)
    {
        return _mthdelegate().contains(object);
    }

    public boolean add(Object element)
    {
        return _mthdelegate().add(element);
    }

    public boolean remove(Object object)
    {
        return _mthdelegate().remove(object);
    }

    public boolean containsAll(Collection collection)
    {
        return _mthdelegate().containsAll(collection);
    }

    public boolean addAll(Collection collection)
    {
        return _mthdelegate().addAll(collection);
    }

    public boolean retainAll(Collection collection)
    {
        return _mthdelegate().retainAll(collection);
    }

    public void clear()
    {
        _mthdelegate().clear();
    }

    public Object[] toArray()
    {
        return _mthdelegate().toArray();
    }

    public Object[] toArray(Object array[])
    {
        return _mthdelegate().toArray(array);
    }

    protected boolean standardContains(Object object)
    {
        return Iterators.contains(iterator(), object);
    }

    protected boolean standardContainsAll(Collection collection)
    {
        return Collections2.containsAllImpl(this, collection);
    }

    protected boolean standardAddAll(Collection collection)
    {
        return Iterators.addAll(this, collection.iterator());
    }

    protected boolean standardRemove(Object object)
    {
        for(Iterator iterator = iterator(); iterator.hasNext();)
            if(Objects.equal(iterator.next(), object))
            {
                iterator.remove();
                return true;
            }

        return false;
    }

    protected boolean standardRemoveAll(Collection collection)
    {
        return Iterators.removeAll(iterator(), collection);
    }

    protected boolean standardRetainAll(Collection collection)
    {
        return Iterators.retainAll(iterator(), collection);
    }

    protected void standardClear()
    {
        Iterators.clear(iterator());
    }

    protected boolean standardIsEmpty()
    {
        return !iterator().hasNext();
    }

    protected String standardToString()
    {
        return Collections2.toStringImpl(this);
    }

    protected Object[] standardToArray()
    {
        Object newArray[] = new Object[size()];
        return toArray(newArray);
    }

    protected Object[] standardToArray(Object array[])
    {
        return ObjectArrays.toArrayImpl(this, array);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
