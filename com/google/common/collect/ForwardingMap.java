// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingMap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingObject, Maps, Iterators, Sets

public abstract class ForwardingMap extends ForwardingObject
    implements Map
{
    protected abstract class StandardEntrySet extends Maps.EntrySet
    {

        Map map()
        {
            return ForwardingMap.this;
        }

        final ForwardingMap this$0;

        public StandardEntrySet()
        {
            this.this$0 = ForwardingMap.this;
            super();
        }
    }

    protected class StandardValues extends Maps.Values
    {

        final ForwardingMap this$0;

        public StandardValues()
        {
            this.this$0 = ForwardingMap.this;
            super(ForwardingMap.this);
        }
    }

    protected class StandardKeySet extends Maps.KeySet
    {

        final ForwardingMap this$0;

        public StandardKeySet()
        {
            this.this$0 = ForwardingMap.this;
            super(ForwardingMap.this);
        }
    }


    protected ForwardingMap()
    {
    }

    protected abstract Map _mthdelegate();

    public int size()
    {
        return _mthdelegate().size();
    }

    public boolean isEmpty()
    {
        return _mthdelegate().isEmpty();
    }

    public Object remove(Object object)
    {
        return _mthdelegate().remove(object);
    }

    public void clear()
    {
        _mthdelegate().clear();
    }

    public boolean containsKey(Object key)
    {
        return _mthdelegate().containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return _mthdelegate().containsValue(value);
    }

    public Object get(Object key)
    {
        return _mthdelegate().get(key);
    }

    public Object put(Object key, Object value)
    {
        return _mthdelegate().put(key, value);
    }

    public void putAll(Map map)
    {
        _mthdelegate().putAll(map);
    }

    public Set keySet()
    {
        return _mthdelegate().keySet();
    }

    public Collection values()
    {
        return _mthdelegate().values();
    }

    public Set entrySet()
    {
        return _mthdelegate().entrySet();
    }

    public boolean equals(Object object)
    {
        return object == this || _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    protected void standardPutAll(Map map)
    {
        Maps.putAllImpl(this, map);
    }

    protected Object standardRemove(Object key)
    {
        for(Iterator entryIterator = entrySet().iterator(); entryIterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
            if(Objects.equal(entry.getKey(), key))
            {
                Object value = entry.getValue();
                entryIterator.remove();
                return value;
            }
        }

        return null;
    }

    protected void standardClear()
    {
        Iterators.clear(entrySet().iterator());
    }

    protected boolean standardContainsKey(Object key)
    {
        return Maps.containsKeyImpl(this, key);
    }

    protected boolean standardContainsValue(Object value)
    {
        return Maps.containsValueImpl(this, value);
    }

    protected boolean standardIsEmpty()
    {
        return !entrySet().iterator().hasNext();
    }

    protected boolean standardEquals(Object object)
    {
        return Maps.equalsImpl(this, object);
    }

    protected int standardHashCode()
    {
        return Sets.hashCodeImpl(entrySet());
    }

    protected String standardToString()
    {
        return Maps.toStringImpl(this);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
