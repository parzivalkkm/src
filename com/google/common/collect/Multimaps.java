// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Multimaps.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultimap, Multimap, ImmutableSetMultimap, SetMultimap, 
//            ImmutableListMultimap, ListMultimap, FilteredKeyMultimap, FilteredMultimap, 
//            FilteredKeySetMultimap, FilteredSetMultimap, FilteredKeyListMultimap, FilteredEntryMultimap, 
//            FilteredEntrySetMultimap, Synchronized, Maps, SortedSetMultimap, 
//            AbstractMultiset, CollectPreconditions, Multiset, TransformedIterator, 
//            Multisets, Lists, AbstractMultimap, Collections2, 
//            Iterators, Sets, ForwardingMultimap, AbstractSortedSetMultimap, 
//            AbstractSetMultimap, AbstractMapBasedMultimap, AbstractListMultimap

public final class Multimaps
{
    static final class AsMap extends Maps.ViewCachingAbstractMap
    {
        class EntrySet extends Maps.EntrySet
        {

            Map map()
            {
                return AsMap.this;
            }

            public Iterator iterator()
            {
                return Maps.asMapEntryIterator(multimap.keySet(), new Function() {

                    public Collection apply(Object key)
                    {
                        return multimap.get(key);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final EntrySet this$1;

                    
                    {
                        this.this$1 = EntrySet.this;
                        super();
                    }
                }
);
            }

            public boolean remove(Object o)
            {
                if(!contains(o))
                {
                    return false;
                } else
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)o;
                    removeValuesForKey(entry.getKey());
                    return true;
                }
            }

            final AsMap this$0;

            EntrySet()
            {
                this.this$0 = AsMap.this;
                super();
            }
        }


        public int size()
        {
            return multimap.keySet().size();
        }

        protected Set createEntrySet()
        {
            return new EntrySet();
        }

        void removeValuesForKey(Object key)
        {
            multimap.keySet().remove(key);
        }

        public Collection get(Object key)
        {
            return containsKey(key) ? multimap.get(key) : null;
        }

        public Collection remove(Object key)
        {
            return containsKey(key) ? multimap.removeAll(key) : null;
        }

        public Set keySet()
        {
            return multimap.keySet();
        }

        public boolean isEmpty()
        {
            return multimap.isEmpty();
        }

        public boolean containsKey(Object key)
        {
            return multimap.containsKey(key);
        }

        public void clear()
        {
            multimap.clear();
        }

        public volatile Object remove(Object obj)
        {
            return remove(obj);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        private final Multimap multimap;


        AsMap(Multimap multimap)
        {
            this.multimap = (Multimap)Preconditions.checkNotNull(multimap);
        }
    }

    static abstract class Entries extends AbstractCollection
    {

        abstract Multimap multimap();

        public int size()
        {
            return multimap().size();
        }

        public boolean contains(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                return multimap().containsEntry(entry.getKey(), entry.getValue());
            } else
            {
                return false;
            }
        }

        public boolean remove(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                return multimap().remove(entry.getKey(), entry.getValue());
            } else
            {
                return false;
            }
        }

        public void clear()
        {
            multimap().clear();
        }

        Entries()
        {
        }
    }

    static class Keys extends AbstractMultiset
    {

        Iterator entryIterator()
        {
            return new TransformedIterator(multimap.asMap().entrySet().iterator()) {

                Multiset.Entry transform(final java.util.Map.Entry backingEntry)
                {
                    return new Multisets.AbstractEntry() {

                        public Object getElement()
                        {
                            return backingEntry.getKey();
                        }

                        public int getCount()
                        {
                            return ((Collection)backingEntry.getValue()).size();
                        }

                        final java.util.Map.Entry val$backingEntry;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            backingEntry = entry;
                            super();
                        }
                    }
;
                }

                volatile Object transform(Object obj)
                {
                    return transform((java.util.Map.Entry)obj);
                }

                final Keys this$0;

                
                {
                    this.this$0 = Keys.this;
                    super(backingIterator);
                }
            }
;
        }

        int distinctElements()
        {
            return multimap.asMap().size();
        }

        public int size()
        {
            return multimap.size();
        }

        public boolean contains(Object element)
        {
            return multimap.containsKey(element);
        }

        public Iterator iterator()
        {
            return Maps.keyIterator(multimap.entries().iterator());
        }

        public int count(Object element)
        {
            Collection values = (Collection)Maps.safeGet(multimap.asMap(), element);
            return values != null ? values.size() : 0;
        }

        public int remove(Object element, int occurrences)
        {
            CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if(occurrences == 0)
                return count(element);
            Collection values = (Collection)Maps.safeGet(multimap.asMap(), element);
            if(values == null)
                return 0;
            int oldCount = values.size();
            if(occurrences >= oldCount)
            {
                values.clear();
            } else
            {
                Iterator iterator = values.iterator();
                for(int i = 0; i < occurrences; i++)
                {
                    iterator.next();
                    iterator.remove();
                }

            }
            return oldCount;
        }

        public void clear()
        {
            multimap.clear();
        }

        public Set elementSet()
        {
            return multimap.keySet();
        }

        Iterator elementIterator()
        {
            throw new AssertionError("should never be called");
        }

        final Multimap multimap;

        Keys(Multimap multimap)
        {
            this.multimap = multimap;
        }
    }

    private static final class TransformedEntriesListMultimap extends TransformedEntriesMultimap
        implements ListMultimap
    {

        List transform(Object key, Collection values)
        {
            return Lists.transform((List)values, Maps.asValueToValueFunction(transformer, key));
        }

        public List get(Object key)
        {
            return transform(key, fromMultimap.get(key));
        }

        public List removeAll(Object key)
        {
            return transform(key, fromMultimap.removeAll(key));
        }

        public List replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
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

        volatile Collection transform(Object obj, Collection collection)
        {
            return transform(obj, collection);
        }

        TransformedEntriesListMultimap(ListMultimap fromMultimap, Maps.EntryTransformer transformer)
        {
            super(fromMultimap, transformer);
        }
    }

    private static class TransformedEntriesMultimap extends AbstractMultimap
    {

        Collection transform(Object key, Collection values)
        {
            Function function = Maps.asValueToValueFunction(transformer, key);
            if(values instanceof List)
                return Lists.transform((List)values, function);
            else
                return Collections2.transform(values, function);
        }

        Map createAsMap()
        {
            return Maps.transformEntries(fromMultimap.asMap(), new Maps.EntryTransformer() {

                public Collection transformEntry(Object key, Collection value)
                {
                    return transform(key, value);
                }

                public volatile Object transformEntry(Object obj, Object obj1)
                {
                    return transformEntry(obj, (Collection)obj1);
                }

                final TransformedEntriesMultimap this$0;

                
                {
                    this.this$0 = TransformedEntriesMultimap.this;
                    super();
                }
            }
);
        }

        public void clear()
        {
            fromMultimap.clear();
        }

        public boolean containsKey(Object key)
        {
            return fromMultimap.containsKey(key);
        }

        Collection createEntries()
        {
            return new AbstractMultimap.Entries(this);
        }

        Iterator entryIterator()
        {
            return Iterators.transform(fromMultimap.entries().iterator(), Maps.asEntryToEntryFunction(transformer));
        }

        public Collection get(Object key)
        {
            return transform(key, fromMultimap.get(key));
        }

        public boolean isEmpty()
        {
            return fromMultimap.isEmpty();
        }

        Set createKeySet()
        {
            return fromMultimap.keySet();
        }

        Multiset createKeys()
        {
            return fromMultimap.keys();
        }

        public boolean put(Object key, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Multimap multimap)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(Object key, Object value)
        {
            return get(key).remove(value);
        }

        public Collection removeAll(Object key)
        {
            return transform(key, fromMultimap.removeAll(key));
        }

        public Collection replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public int size()
        {
            return fromMultimap.size();
        }

        Collection createValues()
        {
            return Collections2.transform(fromMultimap.entries(), Maps.asEntryToValueFunction(transformer));
        }

        final Multimap fromMultimap;
        final Maps.EntryTransformer transformer;

        TransformedEntriesMultimap(Multimap fromMultimap, Maps.EntryTransformer transformer)
        {
            this.fromMultimap = (Multimap)Preconditions.checkNotNull(fromMultimap);
            this.transformer = (Maps.EntryTransformer)Preconditions.checkNotNull(transformer);
        }
    }

    private static class MapMultimap extends AbstractMultimap
        implements SetMultimap, Serializable
    {

        public int size()
        {
            return map.size();
        }

        public boolean containsKey(Object key)
        {
            return map.containsKey(key);
        }

        public boolean containsValue(Object value)
        {
            return map.containsValue(value);
        }

        public boolean containsEntry(Object key, Object value)
        {
            return map.entrySet().contains(Maps.immutableEntry(key, value));
        }

        public Set get(final Object key)
        {
            return new Sets.ImprovedAbstractSet() {

                public Iterator iterator()
                {
                    return new Iterator() {

                        public boolean hasNext()
                        {
                            return i == 0 && map.containsKey(key);
                        }

                        public Object next()
                        {
                            if(!hasNext())
                            {
                                throw new NoSuchElementException();
                            } else
                            {
                                i++;
                                return map.get(key);
                            }
                        }

                        public void remove()
                        {
                            CollectPreconditions.checkRemove(i == 1);
                            i = -1;
                            map.remove(key);
                        }

                        int i;
                        final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                        }
                    }
;
                }

                public int size()
                {
                    return map.containsKey(key) ? 1 : 0;
                }

                final Object val$key;
                final MapMultimap this$0;

                
                {
                    this.this$0 = MapMultimap.this;
                    key = obj;
                    super();
                }
            }
;
        }

        public boolean put(Object key, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Multimap multimap)
        {
            throw new UnsupportedOperationException();
        }

        public Set replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(Object key, Object value)
        {
            return map.entrySet().remove(Maps.immutableEntry(key, value));
        }

        public Set removeAll(Object key)
        {
            Set values = new HashSet(2);
            if(!map.containsKey(key))
            {
                return values;
            } else
            {
                values.add(map.remove(key));
                return values;
            }
        }

        public void clear()
        {
            map.clear();
        }

        Set createKeySet()
        {
            return map.keySet();
        }

        Collection createValues()
        {
            return map.values();
        }

        public Set entries()
        {
            return map.entrySet();
        }

        Collection createEntries()
        {
            throw new AssertionError("unreachable");
        }

        Multiset createKeys()
        {
            return new Keys(this);
        }

        Iterator entryIterator()
        {
            return map.entrySet().iterator();
        }

        Map createAsMap()
        {
            return new AsMap(this);
        }

        public int hashCode()
        {
            return map.hashCode();
        }

        public volatile Collection entries()
        {
            return entries();
        }

        public volatile Collection replaceValues(Object obj, Iterable iterable)
        {
            return replaceValues(obj, iterable);
        }

        public volatile Collection get(Object obj)
        {
            return get(obj);
        }

        public volatile Collection removeAll(Object obj)
        {
            return removeAll(obj);
        }

        final Map map;
        private static final long serialVersionUID = 0x6cdfd44a398c560fL;

        MapMultimap(Map map)
        {
            this.map = (Map)Preconditions.checkNotNull(map);
        }
    }

    private static class UnmodifiableSortedSetMultimap extends UnmodifiableSetMultimap
        implements SortedSetMultimap
    {

        public SortedSetMultimap _mthdelegate()
        {
            return (SortedSetMultimap)super._mthdelegate();
        }

        public SortedSet get(Object key)
        {
            return Collections.unmodifiableSortedSet(_mthdelegate().get(key));
        }

        public SortedSet removeAll(Object key)
        {
            throw new UnsupportedOperationException();
        }

        public SortedSet replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public Comparator valueComparator()
        {
            return _mthdelegate().valueComparator();
        }

        public volatile Set replaceValues(Object obj, Iterable iterable)
        {
            return replaceValues(obj, iterable);
        }

        public volatile Set removeAll(Object obj)
        {
            return removeAll(obj);
        }

        public volatile Set get(Object obj)
        {
            return get(obj);
        }

        public volatile SetMultimap _mthdelegate()
        {
            return _mthdelegate();
        }

        public volatile Collection get(Object obj)
        {
            return get(obj);
        }

        public volatile Collection removeAll(Object obj)
        {
            return removeAll(obj);
        }

        public volatile Collection replaceValues(Object obj, Iterable iterable)
        {
            return replaceValues(obj, iterable);
        }

        public volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        public volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        UnmodifiableSortedSetMultimap(SortedSetMultimap delegate)
        {
            super(delegate);
        }
    }

    private static class UnmodifiableSetMultimap extends UnmodifiableMultimap
        implements SetMultimap
    {

        public SetMultimap _mthdelegate()
        {
            return (SetMultimap)super._mthdelegate();
        }

        public Set get(Object key)
        {
            return Collections.unmodifiableSet(_mthdelegate().get(key));
        }

        public Set entries()
        {
            return Maps.unmodifiableEntrySet(_mthdelegate().entries());
        }

        public Set removeAll(Object key)
        {
            throw new UnsupportedOperationException();
        }

        public Set replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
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

        public volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        public volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        UnmodifiableSetMultimap(SetMultimap delegate)
        {
            super(delegate);
        }
    }

    private static class UnmodifiableListMultimap extends UnmodifiableMultimap
        implements ListMultimap
    {

        public ListMultimap _mthdelegate()
        {
            return (ListMultimap)super._mthdelegate();
        }

        public List get(Object key)
        {
            return Collections.unmodifiableList(_mthdelegate().get(key));
        }

        public List removeAll(Object key)
        {
            throw new UnsupportedOperationException();
        }

        public List replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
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

        public volatile Multimap _mthdelegate()
        {
            return _mthdelegate();
        }

        public volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 0L;

        UnmodifiableListMultimap(ListMultimap delegate)
        {
            super(delegate);
        }
    }

    private static class UnmodifiableMultimap extends ForwardingMultimap
        implements Serializable
    {

        protected Multimap _mthdelegate()
        {
            return _flddelegate;
        }

        public void clear()
        {
            throw new UnsupportedOperationException();
        }

        public Map asMap()
        {
            Map result = map;
            if(result == null)
                result = map = Collections.unmodifiableMap(Maps.transformValues(_flddelegate.asMap(), new Function() {

                    public Collection apply(Collection collection)
                    {
                        return Multimaps.unmodifiableValueCollection(collection);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Collection)obj);
                    }

                    final UnmodifiableMultimap this$0;

                
                {
                    this.this$0 = UnmodifiableMultimap.this;
                    super();
                }
                }
));
            return result;
        }

        public Collection entries()
        {
            Collection result = entries;
            if(result == null)
                entries = result = Multimaps.unmodifiableEntries(_flddelegate.entries());
            return result;
        }

        public Collection get(Object key)
        {
            return Multimaps.unmodifiableValueCollection(_flddelegate.get(key));
        }

        public Multiset keys()
        {
            Multiset result = keys;
            if(result == null)
                keys = result = Multisets.unmodifiableMultiset(_flddelegate.keys());
            return result;
        }

        public Set keySet()
        {
            Set result = keySet;
            if(result == null)
                keySet = result = Collections.unmodifiableSet(_flddelegate.keySet());
            return result;
        }

        public boolean put(Object key, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public boolean putAll(Multimap multimap)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(Object key, Object value)
        {
            throw new UnsupportedOperationException();
        }

        public Collection removeAll(Object key)
        {
            throw new UnsupportedOperationException();
        }

        public Collection replaceValues(Object key, Iterable values)
        {
            throw new UnsupportedOperationException();
        }

        public Collection values()
        {
            Collection result = values;
            if(result == null)
                values = result = Collections.unmodifiableCollection(_flddelegate.values());
            return result;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Multimap _flddelegate;
        transient Collection entries;
        transient Multiset keys;
        transient Set keySet;
        transient Collection values;
        transient Map map;
        private static final long serialVersionUID = 0L;

        UnmodifiableMultimap(Multimap delegate)
        {
            _flddelegate = (Multimap)Preconditions.checkNotNull(delegate);
        }
    }

    private static class CustomSortedSetMultimap extends AbstractSortedSetMultimap
    {

        Set createKeySet()
        {
            return createMaybeNavigableKeySet();
        }

        Map createAsMap()
        {
            return createMaybeNavigableAsMap();
        }

        protected SortedSet createCollection()
        {
            return (SortedSet)factory.get();
        }

        public Comparator valueComparator()
        {
            return valueComparator;
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            stream.writeObject(factory);
            stream.writeObject(backingMap());
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            factory = (Supplier)stream.readObject();
            valueComparator = ((SortedSet)factory.get()).comparator();
            Map map = (Map)stream.readObject();
            setMap(map);
        }

        protected volatile Set createCollection()
        {
            return createCollection();
        }

        protected volatile Collection createCollection()
        {
            return createCollection();
        }

        transient Supplier factory;
        transient Comparator valueComparator;
        private static final long serialVersionUID = 0L;

        CustomSortedSetMultimap(Map map, Supplier factory)
        {
            super(map);
            this.factory = (Supplier)Preconditions.checkNotNull(factory);
            valueComparator = ((SortedSet)factory.get()).comparator();
        }
    }

    private static class CustomSetMultimap extends AbstractSetMultimap
    {

        Set createKeySet()
        {
            return createMaybeNavigableKeySet();
        }

        Map createAsMap()
        {
            return createMaybeNavigableAsMap();
        }

        protected Set createCollection()
        {
            return (Set)factory.get();
        }

        Collection unmodifiableCollectionSubclass(Collection collection)
        {
            if(collection instanceof NavigableSet)
                return Sets.unmodifiableNavigableSet((NavigableSet)collection);
            if(collection instanceof SortedSet)
                return Collections.unmodifiableSortedSet((SortedSet)collection);
            else
                return Collections.unmodifiableSet((Set)collection);
        }

        Collection wrapCollection(Object key, Collection collection)
        {
            if(collection instanceof NavigableSet)
                return new AbstractMapBasedMultimap.WrappedNavigableSet(this, key, (NavigableSet)collection, null);
            if(collection instanceof SortedSet)
                return new AbstractMapBasedMultimap.WrappedSortedSet(this, key, (SortedSet)collection, null);
            else
                return new AbstractMapBasedMultimap.WrappedSet(this, key, (Set)collection);
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            stream.writeObject(factory);
            stream.writeObject(backingMap());
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            factory = (Supplier)stream.readObject();
            Map map = (Map)stream.readObject();
            setMap(map);
        }

        protected volatile Collection createCollection()
        {
            return createCollection();
        }

        transient Supplier factory;
        private static final long serialVersionUID = 0L;

        CustomSetMultimap(Map map, Supplier factory)
        {
            super(map);
            this.factory = (Supplier)Preconditions.checkNotNull(factory);
        }
    }

    private static class CustomListMultimap extends AbstractListMultimap
    {

        Set createKeySet()
        {
            return createMaybeNavigableKeySet();
        }

        Map createAsMap()
        {
            return createMaybeNavigableAsMap();
        }

        protected List createCollection()
        {
            return (List)factory.get();
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            stream.writeObject(factory);
            stream.writeObject(backingMap());
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            factory = (Supplier)stream.readObject();
            Map map = (Map)stream.readObject();
            setMap(map);
        }

        protected volatile Collection createCollection()
        {
            return createCollection();
        }

        transient Supplier factory;
        private static final long serialVersionUID = 0L;

        CustomListMultimap(Map map, Supplier factory)
        {
            super(map);
            this.factory = (Supplier)Preconditions.checkNotNull(factory);
        }
    }

    private static class CustomMultimap extends AbstractMapBasedMultimap
    {

        Set createKeySet()
        {
            return createMaybeNavigableKeySet();
        }

        Map createAsMap()
        {
            return createMaybeNavigableAsMap();
        }

        protected Collection createCollection()
        {
            return (Collection)factory.get();
        }

        Collection unmodifiableCollectionSubclass(Collection collection)
        {
            if(collection instanceof NavigableSet)
                return Sets.unmodifiableNavigableSet((NavigableSet)collection);
            if(collection instanceof SortedSet)
                return Collections.unmodifiableSortedSet((SortedSet)collection);
            if(collection instanceof Set)
                return Collections.unmodifiableSet((Set)collection);
            if(collection instanceof List)
                return Collections.unmodifiableList((List)collection);
            else
                return Collections.unmodifiableCollection(collection);
        }

        Collection wrapCollection(Object key, Collection collection)
        {
            if(collection instanceof List)
                return wrapList(key, (List)collection, null);
            if(collection instanceof NavigableSet)
                return new AbstractMapBasedMultimap.WrappedNavigableSet(this, key, (NavigableSet)collection, null);
            if(collection instanceof SortedSet)
                return new AbstractMapBasedMultimap.WrappedSortedSet(this, key, (SortedSet)collection, null);
            if(collection instanceof Set)
                return new AbstractMapBasedMultimap.WrappedSet(this, key, (Set)collection);
            else
                return new AbstractMapBasedMultimap.WrappedCollection(this, key, collection, null);
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            stream.writeObject(factory);
            stream.writeObject(backingMap());
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            factory = (Supplier)stream.readObject();
            Map map = (Map)stream.readObject();
            setMap(map);
        }

        transient Supplier factory;
        private static final long serialVersionUID = 0L;

        CustomMultimap(Map map, Supplier factory)
        {
            super(map);
            this.factory = (Supplier)Preconditions.checkNotNull(factory);
        }
    }


    private Multimaps()
    {
    }

    public static Multimap newMultimap(Map map, Supplier factory)
    {
        return new CustomMultimap(map, factory);
    }

    public static ListMultimap newListMultimap(Map map, Supplier factory)
    {
        return new CustomListMultimap(map, factory);
    }

    public static SetMultimap newSetMultimap(Map map, Supplier factory)
    {
        return new CustomSetMultimap(map, factory);
    }

    public static SortedSetMultimap newSortedSetMultimap(Map map, Supplier factory)
    {
        return new CustomSortedSetMultimap(map, factory);
    }

    public static Multimap invertFrom(Multimap source, Multimap dest)
    {
        Preconditions.checkNotNull(dest);
        java.util.Map.Entry entry;
        for(Iterator iterator = source.entries().iterator(); iterator.hasNext(); dest.put(entry.getValue(), entry.getKey()))
            entry = (java.util.Map.Entry)iterator.next();

        return dest;
    }

    public static Multimap synchronizedMultimap(Multimap multimap)
    {
        return Synchronized.multimap(multimap, null);
    }

    public static Multimap unmodifiableMultimap(Multimap delegate)
    {
        if((delegate instanceof UnmodifiableMultimap) || (delegate instanceof ImmutableMultimap))
            return delegate;
        else
            return new UnmodifiableMultimap(delegate);
    }

    /**
     * @deprecated Method unmodifiableMultimap is deprecated
     */

    public static Multimap unmodifiableMultimap(ImmutableMultimap delegate)
    {
        return (Multimap)Preconditions.checkNotNull(delegate);
    }

    public static SetMultimap synchronizedSetMultimap(SetMultimap multimap)
    {
        return Synchronized.setMultimap(multimap, null);
    }

    public static SetMultimap unmodifiableSetMultimap(SetMultimap delegate)
    {
        if((delegate instanceof UnmodifiableSetMultimap) || (delegate instanceof ImmutableSetMultimap))
            return delegate;
        else
            return new UnmodifiableSetMultimap(delegate);
    }

    /**
     * @deprecated Method unmodifiableSetMultimap is deprecated
     */

    public static SetMultimap unmodifiableSetMultimap(ImmutableSetMultimap delegate)
    {
        return (SetMultimap)Preconditions.checkNotNull(delegate);
    }

    public static SortedSetMultimap synchronizedSortedSetMultimap(SortedSetMultimap multimap)
    {
        return Synchronized.sortedSetMultimap(multimap, null);
    }

    public static SortedSetMultimap unmodifiableSortedSetMultimap(SortedSetMultimap delegate)
    {
        if(delegate instanceof UnmodifiableSortedSetMultimap)
            return delegate;
        else
            return new UnmodifiableSortedSetMultimap(delegate);
    }

    public static ListMultimap synchronizedListMultimap(ListMultimap multimap)
    {
        return Synchronized.listMultimap(multimap, null);
    }

    public static ListMultimap unmodifiableListMultimap(ListMultimap delegate)
    {
        if((delegate instanceof UnmodifiableListMultimap) || (delegate instanceof ImmutableListMultimap))
            return delegate;
        else
            return new UnmodifiableListMultimap(delegate);
    }

    /**
     * @deprecated Method unmodifiableListMultimap is deprecated
     */

    public static ListMultimap unmodifiableListMultimap(ImmutableListMultimap delegate)
    {
        return (ListMultimap)Preconditions.checkNotNull(delegate);
    }

    private static Collection unmodifiableValueCollection(Collection collection)
    {
        if(collection instanceof SortedSet)
            return Collections.unmodifiableSortedSet((SortedSet)collection);
        if(collection instanceof Set)
            return Collections.unmodifiableSet((Set)collection);
        if(collection instanceof List)
            return Collections.unmodifiableList((List)collection);
        else
            return Collections.unmodifiableCollection(collection);
    }

    private static Collection unmodifiableEntries(Collection entries)
    {
        if(entries instanceof Set)
            return Maps.unmodifiableEntrySet((Set)entries);
        else
            return new Maps.UnmodifiableEntries(Collections.unmodifiableCollection(entries));
    }

    public static Map asMap(ListMultimap multimap)
    {
        return multimap.asMap();
    }

    public static Map asMap(SetMultimap multimap)
    {
        return multimap.asMap();
    }

    public static Map asMap(SortedSetMultimap multimap)
    {
        return multimap.asMap();
    }

    public static Map asMap(Multimap multimap)
    {
        return multimap.asMap();
    }

    public static SetMultimap forMap(Map map)
    {
        return new MapMultimap(map);
    }

    public static Multimap transformValues(Multimap fromMultimap, Function function)
    {
        Preconditions.checkNotNull(function);
        Maps.EntryTransformer transformer = Maps.asEntryTransformer(function);
        return transformEntries(fromMultimap, transformer);
    }

    public static ListMultimap transformValues(ListMultimap fromMultimap, Function function)
    {
        Preconditions.checkNotNull(function);
        Maps.EntryTransformer transformer = Maps.asEntryTransformer(function);
        return transformEntries(fromMultimap, transformer);
    }

    public static Multimap transformEntries(Multimap fromMap, Maps.EntryTransformer transformer)
    {
        return new TransformedEntriesMultimap(fromMap, transformer);
    }

    public static ListMultimap transformEntries(ListMultimap fromMap, Maps.EntryTransformer transformer)
    {
        return new TransformedEntriesListMultimap(fromMap, transformer);
    }

    public static ImmutableListMultimap index(Iterable values, Function keyFunction)
    {
        return index(values.iterator(), keyFunction);
    }

    public static ImmutableListMultimap index(Iterator values, Function keyFunction)
    {
        Preconditions.checkNotNull(keyFunction);
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        Object value;
        for(; values.hasNext(); builder.put(keyFunction.apply(value), value))
        {
            value = values.next();
            Preconditions.checkNotNull(value, values);
        }

        return builder.build();
    }

    public static Multimap filterKeys(Multimap unfiltered, Predicate keyPredicate)
    {
        if(unfiltered instanceof SetMultimap)
            return filterKeys((SetMultimap)unfiltered, keyPredicate);
        if(unfiltered instanceof ListMultimap)
            return filterKeys((ListMultimap)unfiltered, keyPredicate);
        if(unfiltered instanceof FilteredKeyMultimap)
        {
            FilteredKeyMultimap prev = (FilteredKeyMultimap)unfiltered;
            return new FilteredKeyMultimap(prev.unfiltered, Predicates.and(prev.keyPredicate, keyPredicate));
        }
        if(unfiltered instanceof FilteredMultimap)
        {
            FilteredMultimap prev = (FilteredMultimap)unfiltered;
            return filterFiltered(prev, Maps.keyPredicateOnEntries(keyPredicate));
        } else
        {
            return new FilteredKeyMultimap(unfiltered, keyPredicate);
        }
    }

    public static SetMultimap filterKeys(SetMultimap unfiltered, Predicate keyPredicate)
    {
        if(unfiltered instanceof FilteredKeySetMultimap)
        {
            FilteredKeySetMultimap prev = (FilteredKeySetMultimap)unfiltered;
            return new FilteredKeySetMultimap(prev.unfiltered(), Predicates.and(prev.keyPredicate, keyPredicate));
        }
        if(unfiltered instanceof FilteredSetMultimap)
        {
            FilteredSetMultimap prev = (FilteredSetMultimap)unfiltered;
            return filterFiltered(prev, Maps.keyPredicateOnEntries(keyPredicate));
        } else
        {
            return new FilteredKeySetMultimap(unfiltered, keyPredicate);
        }
    }

    public static ListMultimap filterKeys(ListMultimap unfiltered, Predicate keyPredicate)
    {
        if(unfiltered instanceof FilteredKeyListMultimap)
        {
            FilteredKeyListMultimap prev = (FilteredKeyListMultimap)unfiltered;
            return new FilteredKeyListMultimap(prev.unfiltered(), Predicates.and(prev.keyPredicate, keyPredicate));
        } else
        {
            return new FilteredKeyListMultimap(unfiltered, keyPredicate);
        }
    }

    public static Multimap filterValues(Multimap unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, Maps.valuePredicateOnEntries(valuePredicate));
    }

    public static SetMultimap filterValues(SetMultimap unfiltered, Predicate valuePredicate)
    {
        return filterEntries(unfiltered, Maps.valuePredicateOnEntries(valuePredicate));
    }

    public static Multimap filterEntries(Multimap unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(entryPredicate);
        if(unfiltered instanceof SetMultimap)
            return filterEntries((SetMultimap)unfiltered, entryPredicate);
        else
            return ((Multimap) ((unfiltered instanceof FilteredMultimap) ? filterFiltered((FilteredMultimap)unfiltered, entryPredicate) : new FilteredEntryMultimap((Multimap)Preconditions.checkNotNull(unfiltered), entryPredicate)));
    }

    public static SetMultimap filterEntries(SetMultimap unfiltered, Predicate entryPredicate)
    {
        Preconditions.checkNotNull(entryPredicate);
        return ((SetMultimap) ((unfiltered instanceof FilteredSetMultimap) ? filterFiltered((FilteredSetMultimap)unfiltered, entryPredicate) : new FilteredEntrySetMultimap((SetMultimap)Preconditions.checkNotNull(unfiltered), entryPredicate)));
    }

    private static Multimap filterFiltered(FilteredMultimap multimap, Predicate entryPredicate)
    {
        Predicate predicate = Predicates.and(multimap.entryPredicate(), entryPredicate);
        return new FilteredEntryMultimap(multimap.unfiltered(), predicate);
    }

    private static SetMultimap filterFiltered(FilteredSetMultimap multimap, Predicate entryPredicate)
    {
        Predicate predicate = Predicates.and(multimap.entryPredicate(), entryPredicate);
        return new FilteredEntrySetMultimap(multimap.unfiltered(), predicate);
    }

    static boolean equalsImpl(Multimap multimap, Object object)
    {
        if(object == multimap)
            return true;
        if(object instanceof Multimap)
        {
            Multimap that = (Multimap)object;
            return multimap.asMap().equals(that.asMap());
        } else
        {
            return false;
        }
    }


}
