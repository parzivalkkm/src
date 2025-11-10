// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingListMultimap.java

package com.google.common.collect;

import java.util.Collection;
import java.util.List;

// Referenced classes of package com.google.common.collect:
//            ForwardingMultimap, ListMultimap, Multimap

public abstract class ForwardingListMultimap extends ForwardingMultimap
    implements ListMultimap
{

    protected ForwardingListMultimap()
    {
    }

    protected abstract ListMultimap _mthdelegate();

    public List get(Object key)
    {
        return _mthdelegate().get(key);
    }

    public List removeAll(Object key)
    {
        return _mthdelegate().removeAll(key);
    }

    public List replaceValues(Object key, Iterable values)
    {
        return _mthdelegate().replaceValues(key, values);
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    protected volatile Multimap _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
