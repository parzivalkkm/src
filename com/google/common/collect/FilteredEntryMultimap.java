// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredEntryMultimap.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultimap, Multimap, SetMultimap, FilteredMultimapValues, 
//            FilteredMultimap, Maps, Sets, Collections2, 
//            Multiset, CollectPreconditions, Multimaps, Multisets, 
//            Lists, Iterators, AbstractIterator

class FilteredEntryMultimap extends AbstractMultimap
    implements FilteredMultimap
{
    class Keys extends Multimaps.Keys
    {

        public int remove(Object key, int occurrences)
        {
            CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if(occurrences == 0)
                return count(key);
            Collection collection = (Collection)unfiltered.asMap().get(key);
            if(collection == null)
                return 0;
            Object k = key;
            int oldCount = 0;
            Iterator itr = collection.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                Object v = itr.next();
                if(satisfies(k, v) && ++oldCount <= occurrences)
                    itr.remove();
            } while(true);
            return oldCount;
        }

        public Set entrySet()
        {
            return new Multisets.EntrySet() {

                Multiset multiset()
                {
                    return Keys.this;
                }

                public Iterator iterator()
                {
                    return entryIterator();
                }

                public int size()
                {
                    return keySet().size();
                }

                private boolean removeEntriesIf(final Predicate predicate)
                {
                    return FilteredEntryMultimap.this.removeEntriesIf(new Predicate() {

                        public boolean apply(java.util.Map.Entry entry)
                        {
                            return predicate.apply(Multisets.immutableEntry(entry.getKey(), ((Collection)entry.getValue()).size()));
                        }

                        public volatile boolean apply(Object obj)
                        {
                            return apply((java.util.Map.Entry)obj);
                        }

                        final Predicate val$predicate;
                        final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            predicate = predicate1;
                            super();
                        }
                    }
);
                }

                public boolean removeAll(Collection c)
                {
                    return removeEntriesIf(Predicates.in(c));
                }

                public boolean retainAll(Collection c)
                {
                    return removeEntriesIf(Predicates.not(Predicates.in(c)));
                }

                final Keys this$1;

                
                {
                    this.this$1 = Keys.this;
                    super();
                }
            }
;
        }

        final FilteredEntryMultimap this$0;

        Keys()
        {
            this.this$0 = FilteredEntryMultimap.this;
            super(FilteredEntryMultimap.this);
        }
    }

    class AsMap extends Maps.ViewCachingAbstractMap
    {

        public boolean containsKey(Object key)
        {
            return get(key) != null;
        }

        public void clear()
        {
            FilteredEntryMultimap.this.clear();
        }

        public Collection get(Object key)
        {
            Collection result = (Collection)unfiltered.asMap().get(key);
            if(result == null)
            {
                return null;
            } else
            {
                Object k = key;
                result = FilteredEntryMultimap.filterCollection(result, new ValuePredicate(k));
                return result.isEmpty() ? null : result;
            }
        }

        public Collection remove(Object key)
        {
            Collection collection = (Collection)unfiltered.asMap().get(key);
            if(collection == null)
                return null;
            Object k = key;
            List result = Lists.newArrayList();
            Iterator itr = collection.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                Object v = itr.next();
                if(satisfies(k, v))
                {
                    itr.remove();
                    result.add(v);
                }
            } while(true);
            if(result.isEmpty())
                return null;
            if(unfiltered instanceof SetMultimap)
                return Collections.unmodifiableSet(Sets.newLinkedHashSet(result));
            else
                return Collections.unmodifiableList(result);
        }

        Set createKeySet()
        {
            class _cls1KeySetImpl extends Maps.KeySet
            {

                public boolean removeAll(Collection c)
                {
                    return removeEntriesIf(Maps.keyPredicateOnEntries(Predicates.in(c)));
                }

                public boolean retainAll(Collection c)
                {
                    return removeEntriesIf(Maps.keyPredicateOnEntries(Predicates.not(Predicates.in(c))));
                }

                public boolean remove(Object o)
                {
                    return AsMap.this.remove(o) != null;
                }

                final AsMap this$1;

                _cls1KeySetImpl()
                {
                    this.this$1 = AsMap.this;
                    super(AsMap.this);
                }
            }

            return new _cls1KeySetImpl();
        }

        Set createEntrySet()
        {
            class _cls1EntrySetImpl extends Maps.EntrySet
            {

                Map map()
                {
                    return AsMap.this;
                }

                public Iterator iterator()
                {
                    return new AbstractIterator() {

                        protected java.util.Map.Entry computeNext()
                        {
                            while(backingIterator.hasNext()) 
                            {
                                java.util.Map.Entry entry = (java.util.Map.Entry)backingIterator.next();
                                Object key = entry.getKey();
                                Collection collection = FilteredEntryMultimap.filterCollection((Collection)entry.getValue(), new ValuePredicate(key));
                                if(!collection.isEmpty())
                                    return Maps.immutableEntry(key, collection);
                            }
                            return (java.util.Map.Entry)endOfData();
                        }

                        protected volatile Object computeNext()
                        {
                            return computeNext();
                        }

                        final Iterator backingIterator;
                        final _cls1EntrySetImpl this$2;

                        
                        {
                            this.this$2 = _cls1EntrySetImpl.this;
                            super();
                            backingIterator = unfiltered.asMap().entrySet().iterator();
                        }
                    }
;
                }

                public boolean removeAll(Collection c)
                {
                    return removeEntriesIf(Predicates.in(c));
                }

                public boolean retainAll(Collection c)
                {
                    return removeEntriesIf(Predicates.not(Predicates.in(c)));
                }

                public int size()
                {
                    return Iterators.size(iterator());
                }

                final AsMap this$1;

                _cls1EntrySetImpl()
                {
                    this.this$1 = AsMap.this;
                    super();
                }
            }

            return new _cls1EntrySetImpl();
        }

        Collection createValues()
        {
            class _cls1ValuesImpl extends Maps.Values
            {

                public boolean remove(Object o)
                {
label0:
                    {
                        if(!(o instanceof Collection))
                            break label0;
                        Collection c = (Collection)o;
                        Iterator entryIterator = unfiltered.asMap().entrySet().iterator();
                        java.util.Map.Entry entry;
                        Collection collection;
                        do
                        {
                            if(!entryIterator.hasNext())
                                break label0;
                            entry = (java.util.Map.Entry)entryIterator.next();
                            Object key = entry.getKey();
                            collection = FilteredEntryMultimap.filterCollection((Collection)entry.getValue(), new ValuePredicate(key));
                        } while(collection.isEmpty() || !c.equals(collection));
                        if(collection.size() == ((Collection)entry.getValue()).size())
                            entryIterator.remove();
                        else
                            collection.clear();
                        return true;
                    }
                    return false;
                }

                public boolean removeAll(Collection c)
                {
                    return removeEntriesIf(Maps.valuePredicateOnEntries(Predicates.in(c)));
                }

                public boolean retainAll(Collection c)
                {
                    return removeEntriesIf(Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(c))));
                }

                final AsMap this$1;

                _cls1ValuesImpl()
                {
                    this.this$1 = AsMap.this;
                    super(AsMap.this);
                }
            }

            return new _cls1ValuesImpl();
        }

        public volatile Object remove(Object obj)
        {
            return remove(obj);
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final FilteredEntryMultimap this$0;

        AsMap()
        {
            this.this$0 = FilteredEntryMultimap.this;
            super();
        }
    }

    final class ValuePredicate
        implements Predicate
    {

        public boolean apply(Object value)
        {
            return satisfies(key, value);
        }

        private final Object key;
        final FilteredEntryMultimap this$0;

        ValuePredicate(Object key)
        {
            this.this$0 = FilteredEntryMultimap.this;
            super();
            this.key = key;
        }
    }


    FilteredEntryMultimap(Multimap unfiltered, Predicate predicate)
    {
        this.unfiltered = (Multimap)Preconditions.checkNotNull(unfiltered);
        this.predicate = (Predicate)Preconditions.checkNotNull(predicate);
    }

    public Multimap unfiltered()
    {
        return unfiltered;
    }

    public Predicate entryPredicate()
    {
        return predicate;
    }

    public int size()
    {
        return entries().size();
    }

    private boolean satisfies(Object key, Object value)
    {
        return predicate.apply(Maps.immutableEntry(key, value));
    }

    static Collection filterCollection(Collection collection, Predicate predicate)
    {
        if(collection instanceof Set)
            return Sets.filter((Set)collection, predicate);
        else
            return Collections2.filter(collection, predicate);
    }

    public boolean containsKey(Object key)
    {
        return asMap().get(key) != null;
    }

    public Collection removeAll(Object key)
    {
        return (Collection)MoreObjects.firstNonNull(asMap().remove(key), unmodifiableEmptyCollection());
    }

    Collection unmodifiableEmptyCollection()
    {
        return ((Collection) ((unfiltered instanceof SetMultimap) ? Collections.emptySet() : Collections.emptyList()));
    }

    public void clear()
    {
        entries().clear();
    }

    public Collection get(Object key)
    {
        return filterCollection(unfiltered.get(key), new ValuePredicate(key));
    }

    Collection createEntries()
    {
        return filterCollection(unfiltered.entries(), predicate);
    }

    Collection createValues()
    {
        return new FilteredMultimapValues(this);
    }

    Iterator entryIterator()
    {
        throw new AssertionError("should never be called");
    }

    Map createAsMap()
    {
        return new AsMap();
    }

    Set createKeySet()
    {
        return asMap().keySet();
    }

    boolean removeEntriesIf(Predicate predicate)
    {
        Iterator entryIterator = unfiltered.asMap().entrySet().iterator();
        boolean changed = false;
        do
        {
            if(!entryIterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)entryIterator.next();
            Object key = entry.getKey();
            Collection collection = filterCollection((Collection)entry.getValue(), new ValuePredicate(key));
            if(!collection.isEmpty() && predicate.apply(Maps.immutableEntry(key, collection)))
            {
                if(collection.size() == ((Collection)entry.getValue()).size())
                    entryIterator.remove();
                else
                    collection.clear();
                changed = true;
            }
        } while(true);
        return changed;
    }

    Multiset createKeys()
    {
        return new Keys();
    }

    final Multimap unfiltered;
    final Predicate predicate;

}
