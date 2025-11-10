// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractTable.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Table, Maps, Iterators, Tables, 
//            Collections2, TransformedIterator

abstract class AbstractTable
    implements Table
{
    class Values extends AbstractCollection
    {

        public Iterator iterator()
        {
            return valuesIterator();
        }

        public boolean contains(Object o)
        {
            return containsValue(o);
        }

        public void clear()
        {
            AbstractTable.this.clear();
        }

        public int size()
        {
            return AbstractTable.this.size();
        }

        final AbstractTable this$0;

        Values()
        {
            this.this$0 = AbstractTable.this;
            super();
        }
    }

    class CellSet extends AbstractSet
    {

        public boolean contains(Object o)
        {
            if(o instanceof Table.Cell)
            {
                Table.Cell cell = (Table.Cell)o;
                Map row = (Map)Maps.safeGet(rowMap(), cell.getRowKey());
                return row != null && Collections2.safeContains(row.entrySet(), Maps.immutableEntry(cell.getColumnKey(), cell.getValue()));
            } else
            {
                return false;
            }
        }

        public boolean remove(Object o)
        {
            if(o instanceof Table.Cell)
            {
                Table.Cell cell = (Table.Cell)o;
                Map row = (Map)Maps.safeGet(rowMap(), cell.getRowKey());
                return row != null && Collections2.safeRemove(row.entrySet(), Maps.immutableEntry(cell.getColumnKey(), cell.getValue()));
            } else
            {
                return false;
            }
        }

        public void clear()
        {
            AbstractTable.this.clear();
        }

        public Iterator iterator()
        {
            return cellIterator();
        }

        public int size()
        {
            return AbstractTable.this.size();
        }

        final AbstractTable this$0;

        CellSet()
        {
            this.this$0 = AbstractTable.this;
            super();
        }
    }


    AbstractTable()
    {
    }

    public boolean containsRow(Object rowKey)
    {
        return Maps.safeContainsKey(rowMap(), rowKey);
    }

    public boolean containsColumn(Object columnKey)
    {
        return Maps.safeContainsKey(columnMap(), columnKey);
    }

    public Set rowKeySet()
    {
        return rowMap().keySet();
    }

    public Set columnKeySet()
    {
        return columnMap().keySet();
    }

    public boolean containsValue(Object value)
    {
        for(Iterator iterator = rowMap().values().iterator(); iterator.hasNext();)
        {
            Map row = (Map)iterator.next();
            if(row.containsValue(value))
                return true;
        }

        return false;
    }

    public boolean contains(Object rowKey, Object columnKey)
    {
        Map row = (Map)Maps.safeGet(rowMap(), rowKey);
        return row != null && Maps.safeContainsKey(row, columnKey);
    }

    public Object get(Object rowKey, Object columnKey)
    {
        Map row = (Map)Maps.safeGet(rowMap(), rowKey);
        return row != null ? Maps.safeGet(row, columnKey) : null;
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public void clear()
    {
        Iterators.clear(cellSet().iterator());
    }

    public Object remove(Object rowKey, Object columnKey)
    {
        Map row = (Map)Maps.safeGet(rowMap(), rowKey);
        return row != null ? Maps.safeRemove(row, columnKey) : null;
    }

    public Object put(Object rowKey, Object columnKey, Object value)
    {
        return row(rowKey).put(columnKey, value);
    }

    public void putAll(Table table)
    {
        Table.Cell cell;
        for(Iterator iterator = table.cellSet().iterator(); iterator.hasNext(); put(cell.getRowKey(), cell.getColumnKey(), cell.getValue()))
            cell = (Table.Cell)iterator.next();

    }

    public Set cellSet()
    {
        Set result = cellSet;
        return result != null ? result : (cellSet = createCellSet());
    }

    Set createCellSet()
    {
        return new CellSet();
    }

    abstract Iterator cellIterator();

    public Collection values()
    {
        Collection result = values;
        return result != null ? result : (values = createValues());
    }

    Collection createValues()
    {
        return new Values();
    }

    Iterator valuesIterator()
    {
        return new TransformedIterator(cellSet().iterator()) {

            Object transform(Table.Cell cell)
            {
                return cell.getValue();
            }

            volatile Object transform(Object obj)
            {
                return transform((Table.Cell)obj);
            }

            final AbstractTable this$0;

            
            {
                this.this$0 = AbstractTable.this;
                super(backingIterator);
            }
        }
;
    }

    public boolean equals(Object obj)
    {
        return Tables.equalsImpl(this, obj);
    }

    public int hashCode()
    {
        return cellSet().hashCode();
    }

    public String toString()
    {
        return rowMap().toString();
    }

    private transient Set cellSet;
    private transient Collection values;
}
