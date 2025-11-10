// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingSetMultimap.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMultimap, SetMultimap, Multimap

public abstract class ForwardingSetMultimap extends ForwardingMultimap
    implements SetMultimap
{

    public ForwardingSetMultimap()
    {
    }

    protected abstract SetMultimap _mthdelegate();

    public Set entries()
    {
        return _mthdelegate().entries();
    }

    public Set get(Object key)
    {
        return _mthdelegate().get(key);
    }

    public Set removeAll(Object key)
    {
        return _mthdelegate().removeAll(key);
    }

    public Set replaceValues(Object key, Iterable values)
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

    public volatile Collection entries()
    {
        return entries();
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
