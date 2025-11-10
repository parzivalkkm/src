// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingConcurrentMap.java

package com.google.common.collect;

import java.util.Map;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package com.google.common.collect:
//            ForwardingMap

public abstract class ForwardingConcurrentMap extends ForwardingMap
    implements ConcurrentMap
{

    protected ForwardingConcurrentMap()
    {
    }

    protected abstract ConcurrentMap _mthdelegate();

    public Object putIfAbsent(Object key, Object value)
    {
        return _mthdelegate().putIfAbsent(key, value);
    }

    public boolean remove(Object key, Object value)
    {
        return _mthdelegate().remove(key, value);
    }

    public Object replace(Object key, Object value)
    {
        return _mthdelegate().replace(key, value);
    }

    public boolean replace(Object key, Object oldValue, Object newValue)
    {
        return _mthdelegate().replace(key, oldValue, newValue);
    }

    protected volatile Map _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
