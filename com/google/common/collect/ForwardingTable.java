// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingTable.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingObject, Table

public abstract class ForwardingTable extends ForwardingObject
    implements Table
{

    protected ForwardingTable()
    {
    }

    protected abstract Table _mthdelegate();

    public Set cellSet()
    {
        return _mthdelegate().cellSet();
    }

    public void clear()
    {
        _mthdelegate().clear();
    }

    public Map column(Object columnKey)
    {
        return _mthdelegate().column(columnKey);
    }

    public Set columnKeySet()
    {
        return _mthdelegate().columnKeySet();
    }

    public Map columnMap()
    {
        return _mthdelegate().columnMap();
    }

    public boolean contains(Object rowKey, Object columnKey)
    {
        return _mthdelegate().contains(rowKey, columnKey);
    }

    public boolean containsColumn(Object columnKey)
    {
        return _mthdelegate().containsColumn(columnKey);
    }

    public boolean containsRow(Object rowKey)
    {
        return _mthdelegate().containsRow(rowKey);
    }

    public boolean containsValue(Object value)
    {
        return _mthdelegate().containsValue(value);
    }

    public Object get(Object rowKey, Object columnKey)
    {
        return _mthdelegate().get(rowKey, columnKey);
    }

    public boolean isEmpty()
    {
        return _mthdelegate().isEmpty();
    }

    public Object put(Object rowKey, Object columnKey, Object value)
    {
        return _mthdelegate().put(rowKey, columnKey, value);
    }

    public void putAll(Table table)
    {
        _mthdelegate().putAll(table);
    }

    public Object remove(Object rowKey, Object columnKey)
    {
        return _mthdelegate().remove(rowKey, columnKey);
    }

    public Map row(Object rowKey)
    {
        return _mthdelegate().row(rowKey);
    }

    public Set rowKeySet()
    {
        return _mthdelegate().rowKeySet();
    }

    public Map rowMap()
    {
        return _mthdelegate().rowMap();
    }

    public int size()
    {
        return _mthdelegate().size();
    }

    public Collection values()
    {
        return _mthdelegate().values();
    }

    public boolean equals(Object obj)
    {
        return obj == this || _mthdelegate().equals(obj);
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
