// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMapBasedMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultimap, SetMultimap, Maps, Multimaps, 
//            Multiset, Iterators, CollectPreconditions, Collections2, 
//            Sets

abstract class AbstractMapBasedMultimap extends AbstractMultimap
    implements Serializable
{
    class NavigableAsMap extends SortedAsMap
        implements NavigableMap
    {

        NavigableMap sortedMap()
        {
            return (NavigableMap)super.sortedMap();
        }

        public java.util.Map.Entry lowerEntry(Object key)
        {
            java.util.Map.Entry entry = sortedMap().lowerEntry(key);
            return entry != null ? wrapEntry(entry) : null;
        }

        public Object lowerKey(Object key)
        {
            return sortedMap().lowerKey(key);
        }

        public java.util.Map.Entry floorEntry(Object key)
        {
            java.util.Map.Entry entry = sortedMap().floorEntry(key);
            return entry != null ? wrapEntry(entry) : null;
        }

        public Object floorKey(Object key)
        {
            return sortedMap().floorKey(key);
        }

        public java.util.Map.Entry ceilingEntry(Object key)
        {
            java.util.Map.Entry entry = sortedMap().ceilingEntry(key);
            return entry != null ? wrapEntry(entry) : null;
        }

        public Object ceilingKey(Object key)
        {
            return sortedMap().ceilingKey(key);
        }

        public java.util.Map.Entry higherEntry(Object key)
        {
            java.util.Map.Entry entry = sortedMap().higherEntry(key);
            return entry != null ? wrapEntry(entry) : null;
        }

        public Object higherKey(Object key)
        {
            return sortedMap().higherKey(key);
        }

        public java.util.Map.Entry firstEntry()
        {
            java.util.Map.Entry entry = sortedMap().firstEntry();
            return entry != null ? wrapEntry(entry) : null;
        }

        public java.util.Map.Entry lastEntry()
        {
            java.util.Map.Entry entry = sortedMap().lastEntry();
            return entry != null ? wrapEntry(entry) : null;
        }

        public java.util.Map.Entry pollFirstEntry()
        {
            return pollAsMapEntry(entrySet().iterator());
        }

        public java.util.Map.Entry pollLastEntry()
        {
            return pollAsMapEntry(descendingMap().entrySet().iterator());
        }

        java.util.Map.Entry pollAsMapEntry(Iterator entryIterator)
        {
            if(!entryIterator.hasNext())
            {
                return null;
            } else
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
                Collection output = createCollection();
                output.addAll((Collection)entry.getValue());
                entryIterator.remove();
                return Maps.immutableEntry(entry.getKey(), unmodifiableCollectionSubclass(output));
            }
        }

        public NavigableMap descendingMap()
        {
            return new NavigableAsMap(sortedMap().descendingMap());
        }

        public NavigableSet keySet()
        {
            return (NavigableSet)super.keySet();
        }

        NavigableSet createKeySet()
        {
            return new NavigableKeySet(sortedMap());
        }

        public NavigableSet navigableKeySet()
        {
            return keySet();
        }

        public NavigableSet descendingKeySet()
        {
            return descendingMap().navigableKeySet();
        }

        public NavigableMap subMap(Object fromKey, Object toKey)
        {
            return subMap(fromKey, true, toKey, false);
        }

        public NavigableMap subMap(Object fromKey, boolean fromInclusive, Object toKey, boolean toInclusive)
        {
            return new NavigableAsMap(sortedMap().subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        public NavigableMap headMap(Object toKey)
        {
            return headMap(toKey, false);
        }

        public NavigableMap headMap(Object toKey, boolean inclusive)
        {
            return new NavigableAsMap(sortedMap().headMap(toKey, inclusive));
        }

        public NavigableMap tailMap(Object fromKey)
        {
            return tailMap(fromKey, true);
        }

        public NavigableMap tailMap(Object fromKey, boolean inclusive)
        {
            return new NavigableAsMap(sortedMap().tailMap(fromKey, inclusive));
        }

        volatile SortedSet createKeySet()
        {
            return createKeySet();
        }

        public volatile SortedSet keySet()
        {
            return keySet();
        }

        public volatile SortedMap tailMap(Object obj)
        {
            return tailMap(obj);
        }

        public volatile SortedMap subMap(Object obj, Object obj1)
        {
            return subMap(obj, obj1);
        }

        public volatile SortedMap headMap(Object obj)
        {
            return headMap(obj);
        }

        volatile SortedMap sortedMap()
        {
            return sortedMap();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        volatile Set createKeySet()
        {
            return createKeySet();
        }

        final AbstractMapBasedMultimap this$0;

        NavigableAsMap(NavigableMap submap)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(submap);
        }
    }

    private class SortedAsMap extends AsMap
        implements SortedMap
    {

        SortedMap sortedMap()
        {
            return (SortedMap)submap;
        }

        public Comparator comparator()
        {
            return sortedMap().comparator();
        }

        public Object firstKey()
        {
            return sortedMap().firstKey();
        }

        public Object lastKey()
        {
            return sortedMap().lastKey();
        }

        public SortedMap headMap(Object toKey)
        {
            return new SortedAsMap(sortedMap().headMap(toKey));
        }

        public SortedMap subMap(Object fromKey, Object toKey)
        {
            return new SortedAsMap(sortedMap().subMap(fromKey, toKey));
        }

        public SortedMap tailMap(Object fromKey)
        {
            return new SortedAsMap(sortedMap().tailMap(fromKey));
        }

        public SortedSet keySet()
        {
            SortedSet result = sortedKeySet;
            return result != null ? result : (sortedKeySet = createKeySet());
        }

        SortedSet createKeySet()
        {
            return new SortedKeySet(sortedMap());
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        volatile Set createKeySet()
        {
            return createKeySet();
        }

        SortedSet sortedKeySet;
        final AbstractMapBasedMultimap this$0;

        SortedAsMap(SortedMap submap)
        {
            this$0 = AbstractMapBasedMultimap.this;
            super(submap);
        }
    }

    private class AsMap extends Maps.ViewCachingAbstractMap
    {
        class AsMapIterator
            implements Iterator
        {

            public boolean hasNext()
            {
                return delegateIterator.hasNext();
            }

            public java.util.Map.Entry next()
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)delegateIterator.next();
                collection = (Collection)entry.getValue();
                return wrapEntry(entry);
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(collection != null);
                delegateIterator.remove();
                totalSize = totalSize - collection.size();
                collection.clear();
                collection = null;
            }

            public volatile Object next()
            {
                return next();
            }

            final Iterator delegateIterator;
            Collection collection;
            final AsMap this$1;

            AsMapIterator()
            {
                this.this$1 = AsMap.this;
                super();
                delegateIterator = submap.entrySet().iterator();
            }
        }

        class AsMapEntries extends Maps.EntrySet
        {

            Map map()
            {
                return AsMap.this;
            }

            public Iterator iterator()
            {
                return new AsMapIterator();
            }

            public boolean contains(Object o)
            {
                return Collections2.safeContains(submap.entrySet(), o);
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

            final AsMap this$1;

            AsMapEntries()
            {
                this.this$1 = AsMap.this;
                super();
            }
        }


        protected Set createEntrySet()
        {
            return new AsMapEntries();
        }

        public boolean containsKey(Object key)
        {
            return Maps.safeContainsKey(submap, key);
        }

        public Collection get(Object key)
        {
            Collection collection = (Collection)Maps.safeGet(submap, key);
            if(collection == null)
            {
                return null;
            } else
            {
                Object k = key;
                return wrapCollection(k, collection);
            }
        }

        public Set keySet()
        {
            return AbstractMapBasedMultimap.this.keySet();
        }

        public int size()
        {
            return submap.size();
        }

        public Collection remove(Object key)
        {
            Collection collection = (Collection)submap.remove(key);
            if(collection == null)
            {
                return null;
            } else
            {
                Collection output = createCollection();
                output.addAll(collection);
                totalSize = totalSize - collection.size();
                collection.clear();
                return output;
            }
        }

        public boolean equals(Object object)
        {
            return this == object || submap.equals(object);
        }

        public int hashCode()
        {
            return submap.hashCode();
        }

        public String toString()
        {
            return submap.toString();
        }

        public void clear()
        {
            if(submap == map)
                AbstractMapBasedMultimap.this.clear();
            else
                Iterators.clear(new AsMapIterator());
        }

        java.util.Map.Entry wrapEntry(java.util.Map.Entry entry)
        {
            Object key = entry.getKey();
            return Maps.immutableEntry(key, wrapCollection(key, (Collection)entry.getValue()));
        }

        public volatile Object remove(Object obj)
        {
            return remove(obj);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final transient Map submap;
        final AbstractMapBasedMultimap this$0;

        AsMap(Map submap)
        {
            this$0 = AbstractMapBasedMultimap.this;
            super();
            this.submap = submap;
        }
    }

    private abstract class Itr
        implements Iterator
    {

        abstract Object output(Object obj, Object obj1);

        public boolean hasNext()
        {
            return keyIterator.hasNext() || valueIterator.hasNext();
        }

        public Object next()
        {
            if(!valueIterator.hasNext())
            {
                java.util.Map.Entry mapEntry = (java.util.Map.Entry)keyIterator.next();
                key = mapEntry.getKey();
                collection = (Collection)mapEntry.getValue();
                valueIterator = collection.iterator();
            }
            return output(key, valueIterator.next());
        }

        public void remove()
        {
            valueIterator.remove();
            if(collection.isEmpty())
                keyIterator.remove();
            totalSize--;
        }

        final Iterator keyIterator;
        Object key;
        Collection collection;
        Iterator valueIterator;
        final AbstractMapBasedMultimap this$0;

        Itr()
        {
            this$0 = AbstractMapBasedMultimap.this;
            super();
            keyIterator = map.entrySet().iterator();
            key = null;
            collection = null;
            valueIterator = Iterators.emptyModifiableIterator();
        }
    }

    class NavigableKeySet extends SortedKeySet
        implements NavigableSet
    {

        NavigableMap sortedMap()
        {
            return (NavigableMap)super.sortedMap();
        }

        public Object lower(Object k)
        {
            return sortedMap().lowerKey(k);
        }

        public Object floor(Object k)
        {
            return sortedMap().floorKey(k);
        }

        public Object ceiling(Object k)
        {
            return sortedMap().ceilingKey(k);
        }

        public Object higher(Object k)
        {
            return sortedMap().higherKey(k);
        }

        public Object pollFirst()
        {
            return Iterators.pollNext(iterator());
        }

        public Object pollLast()
        {
            return Iterators.pollNext(descendingIterator());
        }

        public NavigableSet descendingSet()
        {
            return new NavigableKeySet(sortedMap().descendingMap());
        }

        public Iterator descendingIterator()
        {
            return descendingSet().iterator();
        }

        public NavigableSet headSet(Object toElement)
        {
            return headSet(toElement, false);
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return new NavigableKeySet(sortedMap().headMap(toElement, inclusive));
        }

        public NavigableSet subSet(Object fromElement, Object toElement)
        {
            return subSet(fromElement, true, toElement, false);
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return new NavigableKeySet(sortedMap().subMap(fromElement, fromInclusive, toElement, toInclusive));
        }

        public NavigableSet tailSet(Object fromElement)
        {
            return tailSet(fromElement, true);
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return new NavigableKeySet(sortedMap().tailMap(fromElement, inclusive));
        }

        public volatile SortedSet tailSet(Object obj)
        {
            return tailSet(obj);
        }

        public volatile SortedSet subSet(Object obj, Object obj1)
        {
            return subSet(obj, obj1);
        }

        public volatile SortedSet headSet(Object obj)
        {
            return headSet(obj);
        }

        volatile SortedMap sortedMap()
        {
            return sortedMap();
        }

        final AbstractMapBasedMultimap this$0;

        NavigableKeySet(NavigableMap subMap)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(subMap);
        }
    }

    private class SortedKeySet extends KeySet
        implements SortedSet
    {

        SortedMap sortedMap()
        {
            return (SortedMap)super.map();
        }

        public Comparator comparator()
        {
            return sortedMap().comparator();
        }

        public Object first()
        {
            return sortedMap().firstKey();
        }

        public SortedSet headSet(Object toElement)
        {
            return new SortedKeySet(sortedMap().headMap(toElement));
        }

        public Object last()
        {
            return sortedMap().lastKey();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return new SortedKeySet(sortedMap().subMap(fromElement, toElement));
        }

        public SortedSet tailSet(Object fromElement)
        {
            return new SortedKeySet(sortedMap().tailMap(fromElement));
        }

        final AbstractMapBasedMultimap this$0;

        SortedKeySet(SortedMap subMap)
        {
            this$0 = AbstractMapBasedMultimap.this;
            super(subMap);
        }
    }

    private class KeySet extends Maps.KeySet
    {

        public Iterator iterator()
        {
            final Iterator entryIterator = map().entrySet().iterator();
            return new Iterator() {

                public boolean hasNext()
                {
                    return entryIterator.hasNext();
                }

                public Object next()
                {
                    entry = (java.util.Map.Entry)entryIterator.next();
                    return entry.getKey();
                }

                public void remove()
                {
                    CollectPreconditions.checkRemove(entry != null);
                    Collection collection = (Collection)entry.getValue();
                    entryIterator.remove();
                    totalSize = totalSize - collection.size();
                    collection.clear();
                    entry = null;
                }

                java.util.Map.Entry entry;
                final Iterator val$entryIterator;
                final KeySet this$1;

                
                {
                    this.this$1 = KeySet.this;
                    entryIterator = iterator1;
                    super();
                }
            }
;
        }

        public boolean remove(Object key)
        {
            int count = 0;
            Collection collection = (Collection)map().remove(key);
            if(collection != null)
            {
                count = collection.size();
                collection.clear();
                totalSize = totalSize - count;
            }
            return count > 0;
        }

        public void clear()
        {
            Iterators.clear(iterator());
        }

        public boolean containsAll(Collection c)
        {
            return map().keySet().containsAll(c);
        }

        public boolean equals(Object object)
        {
            return this == object || map().keySet().equals(object);
        }

        public int hashCode()
        {
            return map().keySet().hashCode();
        }

        final AbstractMapBasedMultimap this$0;

        KeySet(Map subMap)
        {
            this$0 = AbstractMapBasedMultimap.this;
            super(subMap);
        }
    }

    private class RandomAccessWrappedList extends WrappedList
        implements RandomAccess
    {

        final AbstractMapBasedMultimap this$0;

        RandomAccessWrappedList(Object key, List delegate, WrappedCollection ancestor)
        {
            this$0 = AbstractMapBasedMultimap.this;
            super(key, delegate, ancestor);
        }
    }

    class WrappedList extends WrappedCollection
        implements List
    {
        private class WrappedListIterator extends WrappedCollection.WrappedIterator
            implements ListIterator
        {

            private ListIterator getDelegateListIterator()
            {
                return (ListIterator)getDelegateIterator();
            }

            public boolean hasPrevious()
            {
                return getDelegateListIterator().hasPrevious();
            }

            public Object previous()
            {
                return getDelegateListIterator().previous();
            }

            public int nextIndex()
            {
                return getDelegateListIterator().nextIndex();
            }

            public int previousIndex()
            {
                return getDelegateListIterator().previousIndex();
            }

            public void set(Object value)
            {
                getDelegateListIterator().set(value);
            }

            public void add(Object value)
            {
                boolean wasEmpty = isEmpty();
                getDelegateListIterator().add(value);
                totalSize++;
                if(wasEmpty)
                    addToMap();
            }

            final WrappedList this$1;

            WrappedListIterator()
            {
                this$1 = WrappedList.this;
                super();
            }

            public WrappedListIterator(int index)
            {
                this$1 = WrappedList.this;
                super(getListDelegate().listIterator(index));
            }
        }


        List getListDelegate()
        {
            return (List)getDelegate();
        }

        public boolean addAll(int index, Collection c)
        {
            if(c.isEmpty())
                return false;
            int oldSize = size();
            boolean changed = getListDelegate().addAll(index, c);
            if(changed)
            {
                int newSize = getDelegate().size();
                totalSize = totalSize + (newSize - oldSize);
                if(oldSize == 0)
                    addToMap();
            }
            return changed;
        }

        public Object get(int index)
        {
            refreshIfEmpty();
            return getListDelegate().get(index);
        }

        public Object set(int index, Object element)
        {
            refreshIfEmpty();
            return getListDelegate().set(index, element);
        }

        public void add(int index, Object element)
        {
            refreshIfEmpty();
            boolean wasEmpty = getDelegate().isEmpty();
            getListDelegate().add(index, element);
            totalSize++;
            if(wasEmpty)
                addToMap();
        }

        public Object remove(int index)
        {
            refreshIfEmpty();
            Object value = getListDelegate().remove(index);
            totalSize--;
            removeIfEmpty();
            return value;
        }

        public int indexOf(Object o)
        {
            refreshIfEmpty();
            return getListDelegate().indexOf(o);
        }

        public int lastIndexOf(Object o)
        {
            refreshIfEmpty();
            return getListDelegate().lastIndexOf(o);
        }

        public ListIterator listIterator()
        {
            refreshIfEmpty();
            return new WrappedListIterator();
        }

        public ListIterator listIterator(int index)
        {
            refreshIfEmpty();
            return new WrappedListIterator(index);
        }

        public List subList(int fromIndex, int toIndex)
        {
            refreshIfEmpty();
            return wrapList(getKey(), getListDelegate().subList(fromIndex, toIndex), ((WrappedCollection) (getAncestor() != null ? getAncestor() : ((WrappedCollection) (this)))));
        }

        final AbstractMapBasedMultimap this$0;

        WrappedList(Object key, List delegate, WrappedCollection ancestor)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(key, delegate, ancestor);
        }
    }

    class WrappedNavigableSet extends WrappedSortedSet
        implements NavigableSet
    {

        NavigableSet getSortedSetDelegate()
        {
            return (NavigableSet)super.getSortedSetDelegate();
        }

        public Object lower(Object v)
        {
            return getSortedSetDelegate().lower(v);
        }

        public Object floor(Object v)
        {
            return getSortedSetDelegate().floor(v);
        }

        public Object ceiling(Object v)
        {
            return getSortedSetDelegate().ceiling(v);
        }

        public Object higher(Object v)
        {
            return getSortedSetDelegate().higher(v);
        }

        public Object pollFirst()
        {
            return Iterators.pollNext(iterator());
        }

        public Object pollLast()
        {
            return Iterators.pollNext(descendingIterator());
        }

        private NavigableSet wrap(NavigableSet wrapped)
        {
            return new WrappedNavigableSet(key, wrapped, ((WrappedCollection) (getAncestor() != null ? getAncestor() : ((WrappedCollection) (this)))));
        }

        public NavigableSet descendingSet()
        {
            return wrap(getSortedSetDelegate().descendingSet());
        }

        public Iterator descendingIterator()
        {
            return new WrappedCollection.WrappedIterator(getSortedSetDelegate().descendingIterator());
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return wrap(getSortedSetDelegate().subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return wrap(getSortedSetDelegate().headSet(toElement, inclusive));
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return wrap(getSortedSetDelegate().tailSet(fromElement, inclusive));
        }

        volatile SortedSet getSortedSetDelegate()
        {
            return getSortedSetDelegate();
        }

        final AbstractMapBasedMultimap this$0;

        WrappedNavigableSet(Object key, NavigableSet delegate, WrappedCollection ancestor)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(key, delegate, ancestor);
        }
    }

    class WrappedSortedSet extends WrappedCollection
        implements SortedSet
    {

        SortedSet getSortedSetDelegate()
        {
            return (SortedSet)getDelegate();
        }

        public Comparator comparator()
        {
            return getSortedSetDelegate().comparator();
        }

        public Object first()
        {
            refreshIfEmpty();
            return getSortedSetDelegate().first();
        }

        public Object last()
        {
            refreshIfEmpty();
            return getSortedSetDelegate().last();
        }

        public SortedSet headSet(Object toElement)
        {
            refreshIfEmpty();
            return new WrappedSortedSet(getKey(), getSortedSetDelegate().headSet(toElement), ((WrappedCollection) (getAncestor() != null ? getAncestor() : ((WrappedCollection) (this)))));
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            refreshIfEmpty();
            return new WrappedSortedSet(getKey(), getSortedSetDelegate().subSet(fromElement, toElement), ((WrappedCollection) (getAncestor() != null ? getAncestor() : ((WrappedCollection) (this)))));
        }

        public SortedSet tailSet(Object fromElement)
        {
            refreshIfEmpty();
            return new WrappedSortedSet(getKey(), getSortedSetDelegate().tailSet(fromElement), ((WrappedCollection) (getAncestor() != null ? getAncestor() : ((WrappedCollection) (this)))));
        }

        final AbstractMapBasedMultimap this$0;

        WrappedSortedSet(Object key, SortedSet delegate, WrappedCollection ancestor)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(key, delegate, ancestor);
        }
    }

    class WrappedSet extends WrappedCollection
        implements Set
    {

        public boolean removeAll(Collection c)
        {
            if(c.isEmpty())
                return false;
            int oldSize = size();
            boolean changed = Sets.removeAllImpl((Set)_flddelegate, c);
            if(changed)
            {
                int newSize = _flddelegate.size();
                totalSize = totalSize + (newSize - oldSize);
                removeIfEmpty();
            }
            return changed;
        }

        final AbstractMapBasedMultimap this$0;

        WrappedSet(Object key, Set delegate)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super(key, delegate, null);
        }
    }

    class WrappedCollection extends AbstractCollection
    {
        class WrappedIterator
            implements Iterator
        {

            void validateIterator()
            {
                refreshIfEmpty();
                if(_flddelegate != originalDelegate)
                    throw new ConcurrentModificationException();
                else
                    return;
            }

            public boolean hasNext()
            {
                validateIterator();
                return delegateIterator.hasNext();
            }

            public Object next()
            {
                validateIterator();
                return delegateIterator.next();
            }

            public void remove()
            {
                delegateIterator.remove();
                totalSize--;
                removeIfEmpty();
            }

            Iterator getDelegateIterator()
            {
                validateIterator();
                return delegateIterator;
            }

            final Iterator delegateIterator;
            final Collection originalDelegate;
            final WrappedCollection this$1;

            WrappedIterator()
            {
                this.this$1 = WrappedCollection.this;
                super();
                originalDelegate = _flddelegate;
                delegateIterator = AbstractMapBasedMultimap.iteratorOrListIterator(_flddelegate);
            }

            WrappedIterator(Iterator delegateIterator)
            {
                this.this$1 = WrappedCollection.this;
                super();
                originalDelegate = _flddelegate;
                this.delegateIterator = delegateIterator;
            }
        }


        void refreshIfEmpty()
        {
            if(ancestor != null)
            {
                ancestor.refreshIfEmpty();
                if(ancestor.getDelegate() != ancestorDelegate)
                    throw new ConcurrentModificationException();
            } else
            if(_flddelegate.isEmpty())
            {
                Collection newDelegate = (Collection)map.get(key);
                if(newDelegate != null)
                    _flddelegate = newDelegate;
            }
        }

        void removeIfEmpty()
        {
            if(ancestor != null)
                ancestor.removeIfEmpty();
            else
            if(_flddelegate.isEmpty())
                map.remove(key);
        }

        Object getKey()
        {
            return key;
        }

        void addToMap()
        {
            if(ancestor != null)
                ancestor.addToMap();
            else
                map.put(key, _flddelegate);
        }

        public int size()
        {
            refreshIfEmpty();
            return _flddelegate.size();
        }

        public boolean equals(Object object)
        {
            if(object == this)
            {
                return true;
            } else
            {
                refreshIfEmpty();
                return _flddelegate.equals(object);
            }
        }

        public int hashCode()
        {
            refreshIfEmpty();
            return _flddelegate.hashCode();
        }

        public String toString()
        {
            refreshIfEmpty();
            return _flddelegate.toString();
        }

        Collection getDelegate()
        {
            return _flddelegate;
        }

        public Iterator iterator()
        {
            refreshIfEmpty();
            return new WrappedIterator();
        }

        public boolean add(Object value)
        {
            refreshIfEmpty();
            boolean wasEmpty = _flddelegate.isEmpty();
            boolean changed = _flddelegate.add(value);
            if(changed)
            {
                totalSize++;
                if(wasEmpty)
                    addToMap();
            }
            return changed;
        }

        WrappedCollection getAncestor()
        {
            return ancestor;
        }

        public boolean addAll(Collection collection)
        {
            if(collection.isEmpty())
                return false;
            int oldSize = size();
            boolean changed = _flddelegate.addAll(collection);
            if(changed)
            {
                int newSize = _flddelegate.size();
                totalSize = totalSize + (newSize - oldSize);
                if(oldSize == 0)
                    addToMap();
            }
            return changed;
        }

        public boolean contains(Object o)
        {
            refreshIfEmpty();
            return _flddelegate.contains(o);
        }

        public boolean containsAll(Collection c)
        {
            refreshIfEmpty();
            return _flddelegate.containsAll(c);
        }

        public void clear()
        {
            int oldSize = size();
            if(oldSize == 0)
            {
                return;
            } else
            {
                _flddelegate.clear();
                totalSize = totalSize - oldSize;
                removeIfEmpty();
                return;
            }
        }

        public boolean remove(Object o)
        {
            refreshIfEmpty();
            boolean changed = _flddelegate.remove(o);
            if(changed)
            {
                totalSize--;
                removeIfEmpty();
            }
            return changed;
        }

        public boolean removeAll(Collection c)
        {
            if(c.isEmpty())
                return false;
            int oldSize = size();
            boolean changed = _flddelegate.removeAll(c);
            if(changed)
            {
                int newSize = _flddelegate.size();
                totalSize = totalSize + (newSize - oldSize);
                removeIfEmpty();
            }
            return changed;
        }

        public boolean retainAll(Collection c)
        {
            Preconditions.checkNotNull(c);
            int oldSize = size();
            boolean changed = _flddelegate.retainAll(c);
            if(changed)
            {
                int newSize = _flddelegate.size();
                totalSize = totalSize + (newSize - oldSize);
                removeIfEmpty();
            }
            return changed;
        }

        final Object key;
        Collection _flddelegate;
        final WrappedCollection ancestor;
        final Collection ancestorDelegate;
        final AbstractMapBasedMultimap this$0;

        WrappedCollection(Object key, Collection delegate, WrappedCollection ancestor)
        {
            this.this$0 = AbstractMapBasedMultimap.this;
            super();
            this.key = key;
            _flddelegate = delegate;
            this.ancestor = ancestor;
            ancestorDelegate = ancestor != null ? ancestor.getDelegate() : null;
        }
    }


    protected AbstractMapBasedMultimap(Map map)
    {
        Preconditions.checkArgument(map.isEmpty());
        this.map = map;
    }

    final void setMap(Map map)
    {
        this.map = map;
        totalSize = 0;
        for(Iterator iterator = map.values().iterator(); iterator.hasNext();)
        {
            Collection values = (Collection)iterator.next();
            Preconditions.checkArgument(!values.isEmpty());
            totalSize += values.size();
        }

    }

    Collection createUnmodifiableEmptyCollection()
    {
        return unmodifiableCollectionSubclass(createCollection());
    }

    abstract Collection createCollection();

    Collection createCollection(Object key)
    {
        return createCollection();
    }

    Map backingMap()
    {
        return map;
    }

    public int size()
    {
        return totalSize;
    }

    public boolean containsKey(Object key)
    {
        return map.containsKey(key);
    }

    public boolean put(Object key, Object value)
    {
        Collection collection = (Collection)map.get(key);
        if(collection == null)
        {
            collection = createCollection(key);
            if(collection.add(value))
            {
                totalSize++;
                map.put(key, collection);
                return true;
            } else
            {
                throw new AssertionError("New Collection violated the Collection spec");
            }
        }
        if(collection.add(value))
        {
            totalSize++;
            return true;
        } else
        {
            return false;
        }
    }

    private Collection getOrCreateCollection(Object key)
    {
        Collection collection = (Collection)map.get(key);
        if(collection == null)
        {
            collection = createCollection(key);
            map.put(key, collection);
        }
        return collection;
    }

    public Collection replaceValues(Object key, Iterable values)
    {
        Iterator iterator = values.iterator();
        if(!iterator.hasNext())
            return removeAll(key);
        Collection collection = getOrCreateCollection(key);
        Collection oldValues = createCollection();
        oldValues.addAll(collection);
        totalSize -= collection.size();
        collection.clear();
        do
        {
            if(!iterator.hasNext())
                break;
            if(collection.add(iterator.next()))
                totalSize++;
        } while(true);
        return unmodifiableCollectionSubclass(oldValues);
    }

    public Collection removeAll(Object key)
    {
        Collection collection = (Collection)map.remove(key);
        if(collection == null)
        {
            return createUnmodifiableEmptyCollection();
        } else
        {
            Collection output = createCollection();
            output.addAll(collection);
            totalSize -= collection.size();
            collection.clear();
            return unmodifiableCollectionSubclass(output);
        }
    }

    Collection unmodifiableCollectionSubclass(Collection collection)
    {
        return Collections.unmodifiableCollection(collection);
    }

    public void clear()
    {
        Collection collection;
        for(Iterator iterator = map.values().iterator(); iterator.hasNext(); collection.clear())
            collection = (Collection)iterator.next();

        map.clear();
        totalSize = 0;
    }

    public Collection get(Object key)
    {
        Collection collection = (Collection)map.get(key);
        if(collection == null)
            collection = createCollection(key);
        return wrapCollection(key, collection);
    }

    Collection wrapCollection(Object key, Collection collection)
    {
        return new WrappedCollection(key, collection, null);
    }

    final List wrapList(Object key, List list, WrappedCollection ancestor)
    {
        return ((List) ((list instanceof RandomAccess) ? new RandomAccessWrappedList(key, list, ancestor) : new WrappedList(key, list, ancestor)));
    }

    private static Iterator iteratorOrListIterator(Collection collection)
    {
        return ((Iterator) ((collection instanceof List) ? ((List)collection).listIterator() : collection.iterator()));
    }

    Set createKeySet()
    {
        return new KeySet(map);
    }

    final Set createMaybeNavigableKeySet()
    {
        if(map instanceof NavigableMap)
            return new NavigableKeySet((NavigableMap)map);
        if(map instanceof SortedMap)
            return new SortedKeySet((SortedMap)map);
        else
            return new KeySet(map);
    }

    private void removeValuesForKey(Object key)
    {
        Collection collection = (Collection)Maps.safeRemove(map, key);
        if(collection != null)
        {
            int count = collection.size();
            collection.clear();
            totalSize -= count;
        }
    }

    public Collection values()
    {
        return super.values();
    }

    Collection createValues()
    {
        return new AbstractMultimap.Values(this);
    }

    Iterator valueIterator()
    {
        return new Itr() {

            Object output(Object key, Object value)
            {
                return value;
            }

            final AbstractMapBasedMultimap this$0;

            
            {
                this.this$0 = AbstractMapBasedMultimap.this;
                super();
            }
        }
;
    }

    Multiset createKeys()
    {
        return new Multimaps.Keys(this);
    }

    public Collection entries()
    {
        return super.entries();
    }

    Collection createEntries()
    {
        if(this instanceof SetMultimap)
            return new AbstractMultimap.EntrySet(this);
        else
            return new AbstractMultimap.Entries(this);
    }

    Iterator entryIterator()
    {
        return new Itr() {

            java.util.Map.Entry output(Object key, Object value)
            {
                return Maps.immutableEntry(key, value);
            }

            volatile Object output(Object obj, Object obj1)
            {
                return output(obj, obj1);
            }

            final AbstractMapBasedMultimap this$0;

            
            {
                this.this$0 = AbstractMapBasedMultimap.this;
                super();
            }
        }
;
    }

    Map createAsMap()
    {
        return new AsMap(map);
    }

    final Map createMaybeNavigableAsMap()
    {
        if(map instanceof NavigableMap)
            return new NavigableAsMap((NavigableMap)map);
        if(map instanceof SortedMap)
            return new SortedAsMap((SortedMap)map);
        else
            return new AsMap(map);
    }

    private transient Map map;
    private transient int totalSize;
    private static final long serialVersionUID = 0x21f766b1f568c81dL;







}
