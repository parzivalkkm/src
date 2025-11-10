// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardTable.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractTable, Maps, Table, Lists, 
//            Sets, Collections2, AbstractIterator, Iterators, 
//            AbstractMapEntry, ForwardingMapEntry, Tables

class StandardTable extends AbstractTable
    implements Serializable
{
    private class ColumnMap extends Maps.ViewCachingAbstractMap
    {
        private class ColumnMapValues extends Maps.Values
        {

            public boolean remove(Object obj)
            {
                for(Iterator iterator = entrySet().iterator(); iterator.hasNext();)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                    if(((Map)entry.getValue()).equals(obj))
                    {
                        removeColumn(entry.getKey());
                        return true;
                    }
                }

                return false;
            }

            public boolean removeAll(Collection c)
            {
                Preconditions.checkNotNull(c);
                boolean changed = false;
                Iterator iterator = Lists.newArrayList(columnKeySet().iterator()).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Object columnKey = iterator.next();
                    if(c.contains(column(columnKey)))
                    {
                        removeColumn(columnKey);
                        changed = true;
                    }
                } while(true);
                return changed;
            }

            public boolean retainAll(Collection c)
            {
                Preconditions.checkNotNull(c);
                boolean changed = false;
                Iterator iterator = Lists.newArrayList(columnKeySet().iterator()).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Object columnKey = iterator.next();
                    if(!c.contains(column(columnKey)))
                    {
                        removeColumn(columnKey);
                        changed = true;
                    }
                } while(true);
                return changed;
            }

            final ColumnMap this$1;

            ColumnMapValues()
            {
                this$1 = ColumnMap.this;
                super(ColumnMap.this);
            }
        }

        class ColumnMapEntrySet extends TableSet
        {

            public Iterator iterator()
            {
                return Maps.asMapEntryIterator(columnKeySet(), new Function() {

                    public Map apply(Object columnKey)
                    {
                        return column(columnKey);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final ColumnMapEntrySet this$2;

                    
                    {
                        this.this$2 = ColumnMapEntrySet.this;
                        super();
                    }
                }
);
            }

            public int size()
            {
                return columnKeySet().size();
            }

            public boolean contains(Object obj)
            {
                if(obj instanceof java.util.Map.Entry)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)obj;
                    if(containsColumn(entry.getKey()))
                    {
                        Object columnKey = entry.getKey();
                        return get(columnKey).equals(entry.getValue());
                    }
                }
                return false;
            }

            public boolean remove(Object obj)
            {
                if(contains(obj))
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)obj;
                    removeColumn(entry.getKey());
                    return true;
                } else
                {
                    return false;
                }
            }

            public boolean removeAll(Collection c)
            {
                Preconditions.checkNotNull(c);
                return Sets.removeAllImpl(this, c.iterator());
            }

            public boolean retainAll(Collection c)
            {
                Preconditions.checkNotNull(c);
                boolean changed = false;
                Iterator iterator1 = Lists.newArrayList(columnKeySet().iterator()).iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object columnKey = iterator1.next();
                    if(!c.contains(Maps.immutableEntry(columnKey, column(columnKey))))
                    {
                        removeColumn(columnKey);
                        changed = true;
                    }
                } while(true);
                return changed;
            }

            final ColumnMap this$1;

            ColumnMapEntrySet()
            {
                this.this$1 = ColumnMap.this;
                super();
            }
        }


        public Map get(Object key)
        {
            return containsColumn(key) ? column(key) : null;
        }

        public boolean containsKey(Object key)
        {
            return containsColumn(key);
        }

        public Map remove(Object key)
        {
            return containsColumn(key) ? removeColumn(key) : null;
        }

        public Set createEntrySet()
        {
            return new ColumnMapEntrySet();
        }

        public Set keySet()
        {
            return columnKeySet();
        }

        Collection createValues()
        {
            return new ColumnMapValues();
        }

        public volatile Object remove(Object obj)
        {
            return remove(obj);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final StandardTable this$0;

        private ColumnMap()
        {
            this$0 = StandardTable.this;
            super();
        }

    }

    class RowMap extends Maps.ViewCachingAbstractMap
    {
        class EntrySet extends TableSet
        {

            public Iterator iterator()
            {
                return Maps.asMapEntryIterator(backingMap.keySet(), new Function() {

                    public Map apply(Object rowKey)
                    {
                        return row(rowKey);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final EntrySet this$2;

                    
                    {
                        this.this$2 = EntrySet.this;
                        super();
                    }
                }
);
            }

            public int size()
            {
                return backingMap.size();
            }

            public boolean contains(Object obj)
            {
                if(obj instanceof java.util.Map.Entry)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)obj;
                    return entry.getKey() != null && (entry.getValue() instanceof Map) && Collections2.safeContains(backingMap.entrySet(), entry);
                } else
                {
                    return false;
                }
            }

            public boolean remove(Object obj)
            {
                if(obj instanceof java.util.Map.Entry)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)obj;
                    return entry.getKey() != null && (entry.getValue() instanceof Map) && backingMap.entrySet().remove(entry);
                } else
                {
                    return false;
                }
            }

            final RowMap this$1;

            EntrySet()
            {
                this.this$1 = RowMap.this;
                super();
            }
        }


        public boolean containsKey(Object key)
        {
            return containsRow(key);
        }

        public Map get(Object key)
        {
            return containsRow(key) ? row(key) : null;
        }

        public Map remove(Object key)
        {
            return key != null ? (Map)backingMap.remove(key) : null;
        }

        protected Set createEntrySet()
        {
            return new EntrySet();
        }

        public volatile Object remove(Object obj)
        {
            return remove(obj);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final StandardTable this$0;

        RowMap()
        {
            this.this$0 = StandardTable.this;
            super();
        }
    }

    private class ColumnKeyIterator extends AbstractIterator
    {

        protected Object computeNext()
        {
            do
                if(entryIterator.hasNext())
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
                    if(!seen.containsKey(entry.getKey()))
                    {
                        seen.put(entry.getKey(), entry.getValue());
                        return entry.getKey();
                    }
                } else
                if(mapIterator.hasNext())
                    entryIterator = ((Map)mapIterator.next()).entrySet().iterator();
                else
                    return endOfData();
            while(true);
        }

        final Map seen;
        final Iterator mapIterator;
        Iterator entryIterator;
        final StandardTable this$0;

        private ColumnKeyIterator()
        {
            this$0 = StandardTable.this;
            super();
            seen = (Map)factory.get();
            mapIterator = backingMap.values().iterator();
            entryIterator = Iterators.emptyIterator();
        }

    }

    private class ColumnKeySet extends TableSet
    {

        public Iterator iterator()
        {
            return createColumnKeyIterator();
        }

        public int size()
        {
            return Iterators.size(iterator());
        }

        public boolean remove(Object obj)
        {
            if(obj == null)
                return false;
            boolean changed = false;
            Iterator iterator = backingMap.values().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Map map = (Map)iterator.next();
                if(map.keySet().remove(obj))
                {
                    changed = true;
                    if(map.isEmpty())
                        iterator.remove();
                }
            } while(true);
            return changed;
        }

        public boolean removeAll(Collection c)
        {
            Preconditions.checkNotNull(c);
            boolean changed = false;
            Iterator iterator = backingMap.values().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Map map = (Map)iterator.next();
                if(Iterators.removeAll(map.keySet().iterator(), c))
                {
                    changed = true;
                    if(map.isEmpty())
                        iterator.remove();
                }
            } while(true);
            return changed;
        }

        public boolean retainAll(Collection c)
        {
            Preconditions.checkNotNull(c);
            boolean changed = false;
            Iterator iterator = backingMap.values().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Map map = (Map)iterator.next();
                if(map.keySet().retainAll(c))
                {
                    changed = true;
                    if(map.isEmpty())
                        iterator.remove();
                }
            } while(true);
            return changed;
        }

        public boolean contains(Object obj)
        {
            return containsColumn(obj);
        }

        final StandardTable this$0;

        private ColumnKeySet()
        {
            this$0 = StandardTable.this;
            super();
        }

    }

    private class Column extends Maps.ViewCachingAbstractMap
    {
        private class Values extends Maps.Values
        {

            public boolean remove(Object obj)
            {
                return obj != null && removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.equalTo(obj)));
            }

            public boolean removeAll(Collection c)
            {
                return removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.in(c)));
            }

            public boolean retainAll(Collection c)
            {
                return removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(c))));
            }

            final Column this$1;

            Values()
            {
                this$1 = Column.this;
                super(Column.this);
            }
        }

        private class KeySet extends Maps.KeySet
        {

            public boolean contains(Object obj)
            {
                return StandardTable.this.contains(obj, columnKey);
            }

            public boolean remove(Object obj)
            {
                return StandardTable.this.remove(obj, columnKey) != null;
            }

            public boolean retainAll(Collection c)
            {
                return removeFromColumnIf(Maps.keyPredicateOnEntries(Predicates.not(Predicates.in(c))));
            }

            final Column this$1;

            KeySet()
            {
                this$1 = Column.this;
                super(Column.this);
            }
        }

        private class EntrySetIterator extends AbstractIterator
        {

            protected java.util.Map.Entry computeNext()
            {
                while(iterator.hasNext()) 
                {
                    final java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                    class _cls1EntryImpl extends AbstractMapEntry
                    {

                        public Object getKey()
                        {
                            return entry.getKey();
                        }

                        public Object getValue()
                        {
                            return ((Map)entry.getValue()).get(columnKey);
                        }

                        public Object setValue(Object value)
                        {
                            return ((Map)entry.getValue()).put(columnKey, Preconditions.checkNotNull(value));
                        }

                        final java.util.Map.Entry val$entry;
                        final EntrySetIterator this$2;

                    _cls1EntryImpl()
                    {
                        this.this$2 = EntrySetIterator.this;
                        entry = entry1;
                        super();
                    }
                    }

                    if(((Map)entry.getValue()).containsKey(columnKey))
                        return new _cls1EntryImpl();
                }
                return (java.util.Map.Entry)endOfData();
            }

            protected volatile Object computeNext()
            {
                return computeNext();
            }

            final Iterator iterator;
            final Column this$1;

            private EntrySetIterator()
            {
                this$1 = Column.this;
                super();
                iterator = backingMap.entrySet().iterator();
            }

        }

        private class EntrySet extends Sets.ImprovedAbstractSet
        {

            public Iterator iterator()
            {
                return new EntrySetIterator();
            }

            public int size()
            {
                int size = 0;
                Iterator iterator1 = backingMap.values().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Map map = (Map)iterator1.next();
                    if(map.containsKey(columnKey))
                        size++;
                } while(true);
                return size;
            }

            public boolean isEmpty()
            {
                return !containsColumn(columnKey);
            }

            public void clear()
            {
                removeFromColumnIf(Predicates.alwaysTrue());
            }

            public boolean contains(Object o)
            {
                if(o instanceof java.util.Map.Entry)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)o;
                    return containsMapping(entry.getKey(), columnKey, entry.getValue());
                } else
                {
                    return false;
                }
            }

            public boolean remove(Object obj)
            {
                if(obj instanceof java.util.Map.Entry)
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)obj;
                    return removeMapping(entry.getKey(), columnKey, entry.getValue());
                } else
                {
                    return false;
                }
            }

            public boolean retainAll(Collection c)
            {
                return removeFromColumnIf(Predicates.not(Predicates.in(c)));
            }

            final Column this$1;

            private EntrySet()
            {
                this$1 = Column.this;
                super();
            }

        }


        public Object put(Object key, Object value)
        {
            return StandardTable.this.put(key, columnKey, value);
        }

        public Object get(Object key)
        {
            return StandardTable.this.get(key, columnKey);
        }

        public boolean containsKey(Object key)
        {
            return contains(key, columnKey);
        }

        public Object remove(Object key)
        {
            return StandardTable.this.remove(key, columnKey);
        }

        boolean removeFromColumnIf(Predicate predicate)
        {
            boolean changed = false;
            Iterator iterator = backingMap.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                Map map = (Map)entry.getValue();
                Object value = map.get(columnKey);
                if(value != null && predicate.apply(Maps.immutableEntry(entry.getKey(), value)))
                {
                    map.remove(columnKey);
                    changed = true;
                    if(map.isEmpty())
                        iterator.remove();
                }
            } while(true);
            return changed;
        }

        Set createEntrySet()
        {
            return new EntrySet();
        }

        Set createKeySet()
        {
            return new KeySet();
        }

        Collection createValues()
        {
            return new Values();
        }

        final Object columnKey;
        final StandardTable this$0;

        Column(Object columnKey)
        {
            this$0 = StandardTable.this;
            super();
            this.columnKey = Preconditions.checkNotNull(columnKey);
        }
    }

    class Row extends Maps.IteratorBasedAbstractMap
    {

        Map backingRowMap()
        {
            return backingRowMap != null && (!backingRowMap.isEmpty() || !backingMap.containsKey(rowKey)) ? backingRowMap : (backingRowMap = computeBackingRowMap());
        }

        Map computeBackingRowMap()
        {
            return (Map)backingMap.get(rowKey);
        }

        void maintainEmptyInvariant()
        {
            if(backingRowMap() != null && backingRowMap.isEmpty())
            {
                backingMap.remove(rowKey);
                backingRowMap = null;
            }
        }

        public boolean containsKey(Object key)
        {
            Map backingRowMap = backingRowMap();
            return key != null && backingRowMap != null && Maps.safeContainsKey(backingRowMap, key);
        }

        public Object get(Object key)
        {
            Map backingRowMap = backingRowMap();
            return key == null || backingRowMap == null ? null : Maps.safeGet(backingRowMap, key);
        }

        public Object put(Object key, Object value)
        {
            Preconditions.checkNotNull(key);
            Preconditions.checkNotNull(value);
            if(backingRowMap != null && !backingRowMap.isEmpty())
                return backingRowMap.put(key, value);
            else
                return StandardTable.this.put(rowKey, key, value);
        }

        public Object remove(Object key)
        {
            Map backingRowMap = backingRowMap();
            if(backingRowMap == null)
            {
                return null;
            } else
            {
                Object result = Maps.safeRemove(backingRowMap, key);
                maintainEmptyInvariant();
                return result;
            }
        }

        public void clear()
        {
            Map backingRowMap = backingRowMap();
            if(backingRowMap != null)
                backingRowMap.clear();
            maintainEmptyInvariant();
        }

        public int size()
        {
            Map map = backingRowMap();
            return map != null ? map.size() : 0;
        }

        Iterator entryIterator()
        {
            Map map = backingRowMap();
            if(map == null)
            {
                return Iterators.emptyModifiableIterator();
            } else
            {
                final Iterator iterator = map.entrySet().iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return iterator.hasNext();
                    }

                    public java.util.Map.Entry next()
                    {
                        return wrapEntry((java.util.Map.Entry)iterator.next());
                    }

                    public void remove()
                    {
                        iterator.remove();
                        maintainEmptyInvariant();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    final Iterator val$iterator;
                    final Row this$1;

                
                {
                    this.this$1 = Row.this;
                    iterator = iterator1;
                    super();
                }
                }
;
            }
        }

        java.util.Map.Entry wrapEntry(final java.util.Map.Entry entry)
        {
            return new ForwardingMapEntry() {

                protected java.util.Map.Entry _mthdelegate()
                {
                    return entry;
                }

                public Object setValue(Object value)
                {
                    return super.setValue(Preconditions.checkNotNull(value));
                }

                public boolean equals(Object object)
                {
                    return standardEquals(object);
                }

                protected volatile Object _mthdelegate()
                {
                    return _mthdelegate();
                }

                final java.util.Map.Entry val$entry;
                final Row this$1;

                
                {
                    this.this$1 = Row.this;
                    entry = entry1;
                    super();
                }
            }
;
        }

        final Object rowKey;
        Map backingRowMap;
        final StandardTable this$0;

        Row(Object rowKey)
        {
            this.this$0 = StandardTable.this;
            super();
            this.rowKey = Preconditions.checkNotNull(rowKey);
        }
    }

    private class CellIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return rowIterator.hasNext() || columnIterator.hasNext();
        }

        public Table.Cell next()
        {
            if(!columnIterator.hasNext())
            {
                rowEntry = (java.util.Map.Entry)rowIterator.next();
                columnIterator = ((Map)rowEntry.getValue()).entrySet().iterator();
            }
            java.util.Map.Entry columnEntry = (java.util.Map.Entry)columnIterator.next();
            return Tables.immutableCell(rowEntry.getKey(), columnEntry.getKey(), columnEntry.getValue());
        }

        public void remove()
        {
            columnIterator.remove();
            if(((Map)rowEntry.getValue()).isEmpty())
            {
                rowIterator.remove();
                rowEntry = null;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        final Iterator rowIterator;
        java.util.Map.Entry rowEntry;
        Iterator columnIterator;
        final StandardTable this$0;

        private CellIterator()
        {
            this$0 = StandardTable.this;
            super();
            rowIterator = backingMap.entrySet().iterator();
            columnIterator = Iterators.emptyModifiableIterator();
        }

    }

    private abstract class TableSet extends Sets.ImprovedAbstractSet
    {

        public boolean isEmpty()
        {
            return backingMap.isEmpty();
        }

        public void clear()
        {
            backingMap.clear();
        }

        final StandardTable this$0;

        private TableSet()
        {
            this$0 = StandardTable.this;
            super();
        }

    }


    StandardTable(Map backingMap, Supplier factory)
    {
        this.backingMap = backingMap;
        this.factory = factory;
    }

    public boolean contains(Object rowKey, Object columnKey)
    {
        return rowKey != null && columnKey != null && super.contains(rowKey, columnKey);
    }

    public boolean containsColumn(Object columnKey)
    {
        if(columnKey == null)
            return false;
        for(Iterator iterator = backingMap.values().iterator(); iterator.hasNext();)
        {
            Map map = (Map)iterator.next();
            if(Maps.safeContainsKey(map, columnKey))
                return true;
        }

        return false;
    }

    public boolean containsRow(Object rowKey)
    {
        return rowKey != null && Maps.safeContainsKey(backingMap, rowKey);
    }

    public boolean containsValue(Object value)
    {
        return value != null && super.containsValue(value);
    }

    public Object get(Object rowKey, Object columnKey)
    {
        return rowKey != null && columnKey != null ? super.get(rowKey, columnKey) : null;
    }

    public boolean isEmpty()
    {
        return backingMap.isEmpty();
    }

    public int size()
    {
        int size = 0;
        for(Iterator iterator = backingMap.values().iterator(); iterator.hasNext();)
        {
            Map map = (Map)iterator.next();
            size += map.size();
        }

        return size;
    }

    public void clear()
    {
        backingMap.clear();
    }

    private Map getOrCreate(Object rowKey)
    {
        Map map = (Map)backingMap.get(rowKey);
        if(map == null)
        {
            map = (Map)factory.get();
            backingMap.put(rowKey, map);
        }
        return map;
    }

    public Object put(Object rowKey, Object columnKey, Object value)
    {
        Preconditions.checkNotNull(rowKey);
        Preconditions.checkNotNull(columnKey);
        Preconditions.checkNotNull(value);
        return getOrCreate(rowKey).put(columnKey, value);
    }

    public Object remove(Object rowKey, Object columnKey)
    {
        if(rowKey == null || columnKey == null)
            return null;
        Map map = (Map)Maps.safeGet(backingMap, rowKey);
        if(map == null)
            return null;
        Object value = map.remove(columnKey);
        if(map.isEmpty())
            backingMap.remove(rowKey);
        return value;
    }

    private Map removeColumn(Object column)
    {
        Map output = new LinkedHashMap();
        Iterator iterator = backingMap.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Object value = ((Map)entry.getValue()).remove(column);
            if(value != null)
            {
                output.put(entry.getKey(), value);
                if(((Map)entry.getValue()).isEmpty())
                    iterator.remove();
            }
        } while(true);
        return output;
    }

    private boolean containsMapping(Object rowKey, Object columnKey, Object value)
    {
        return value != null && value.equals(get(rowKey, columnKey));
    }

    private boolean removeMapping(Object rowKey, Object columnKey, Object value)
    {
        if(containsMapping(rowKey, columnKey, value))
        {
            remove(rowKey, columnKey);
            return true;
        } else
        {
            return false;
        }
    }

    public Set cellSet()
    {
        return super.cellSet();
    }

    Iterator cellIterator()
    {
        return new CellIterator();
    }

    public Map row(Object rowKey)
    {
        return new Row(rowKey);
    }

    public Map column(Object columnKey)
    {
        return new Column(columnKey);
    }

    public Set rowKeySet()
    {
        return rowMap().keySet();
    }

    public Set columnKeySet()
    {
        Set result = columnKeySet;
        return result != null ? result : (columnKeySet = new ColumnKeySet());
    }

    Iterator createColumnKeyIterator()
    {
        return new ColumnKeyIterator();
    }

    public Collection values()
    {
        return super.values();
    }

    public Map rowMap()
    {
        Map result = rowMap;
        return result != null ? result : (rowMap = createRowMap());
    }

    Map createRowMap()
    {
        return new RowMap();
    }

    public Map columnMap()
    {
        ColumnMap result = columnMap;
        return result != null ? result : (columnMap = new ColumnMap());
    }

    final Map backingMap;
    final Supplier factory;
    private transient Set columnKeySet;
    private transient Map rowMap;
    private transient ColumnMap columnMap;
    private static final long serialVersionUID = 0L;



}
