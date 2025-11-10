// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingObject, Multimap, Multiset

public abstract class ForwardingMultimap extends ForwardingObject
    implements Multimap
{

    protected ForwardingMultimap()
    {
    }

    protected abstract Multimap _mthdelegate();

    public Map asMap()
    {
        return _mthdelegate().asMap();
    }

    public void clear()
    {
        _mthdelegate().clear();
    }

    public boolean containsEntry(Object key, Object value)
    {
        return _mthdelegate().containsEntry(key, value);
    }

    public boolean containsKey(Object key)
    {
        return _mthdelegate().containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return _mthdelegate().containsValue(value);
    }

    public Collection entries()
    {
        return _mthdelegate().entries();
    }

    public Collection get(Object key)
    {
        return _mthdelegate().get(key);
    }

    public boolean isEmpty()
    {
        return _mthdelegate().isEmpty();
    }

    public Multiset keys()
    {
        return _mthdelegate().keys();
    }

    public Set keySet()
    {
        return _mthdelegate().keySet();
    }

    public boolean put(Object key, Object value)
    {
        return _mthdelegate().put(key, value);
    }

    public boolean putAll(Object key, Iterable values)
    {
        return _mthdelegate().putAll(key, values);
    }

    public boolean putAll(Multimap multimap)
    {
        return _mthdelegate().putAll(multimap);
    }

    public boolean remove(Object key, Object value)
    {
        return _mthdelegate().remove(key, value);
    }

    public Collection removeAll(Object key)
    {
        return _mthdelegate().removeAll(key);
    }

    public Collection replaceValues(Object key, Iterable values)
    {
        return _mthdelegate().replaceValues(key, values);
    }

    public int size()
    {
        return _mthdelegate().size();
    }

    public Collection values()
    {
        return _mthdelegate().values();
    }

    public boolean equals(Object object)
    {
        return object == this || _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
