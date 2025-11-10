// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentHashMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

// Referenced classes of package com.google.common.collect:
//            AbstractMultiset, Iterables, Maps, Lists, 
//            Multiset, CollectPreconditions, Multisets, Serialization, 
//            Iterators, ForwardingSet, Collections2, ForwardingIterator, 
//            AbstractIterator

public final class ConcurrentHashMultiset extends AbstractMultiset
    implements Serializable
{
    private class EntrySet extends AbstractMultiset.EntrySet
    {

        ConcurrentHashMultiset multiset()
        {
            return ConcurrentHashMultiset.this;
        }

        public Object[] toArray()
        {
            return snapshot().toArray();
        }

        public Object[] toArray(Object array[])
        {
            return snapshot().toArray(array);
        }

        private List snapshot()
        {
            List list = Lists.newArrayListWithExpectedSize(size());
            Iterators.addAll(list, iterator());
            return list;
        }

        volatile Multiset multiset()
        {
            return multiset();
        }

        final ConcurrentHashMultiset this$0;

        private EntrySet()
        {
            this$0 = ConcurrentHashMultiset.this;
            super(ConcurrentHashMultiset.this);
        }

    }

    private static class FieldSettersHolder
    {

        static final Serialization.FieldSetter COUNT_MAP_FIELD_SETTER = Serialization.getFieldSetter(com/google/common/collect/ConcurrentHashMultiset, "countMap");


        private FieldSettersHolder()
        {
        }
    }


    public static ConcurrentHashMultiset create()
    {
        return new ConcurrentHashMultiset(new ConcurrentHashMap());
    }

    public static ConcurrentHashMultiset create(Iterable elements)
    {
        ConcurrentHashMultiset multiset = create();
        Iterables.addAll(multiset, elements);
        return multiset;
    }

    public static ConcurrentHashMultiset create(ConcurrentMap countMap)
    {
        return new ConcurrentHashMultiset(countMap);
    }

    ConcurrentHashMultiset(ConcurrentMap countMap)
    {
        Preconditions.checkArgument(countMap.isEmpty(), "the backing map (%s) must be empty", countMap);
        this.countMap = countMap;
    }

    public int count(Object element)
    {
        AtomicInteger existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
        return existingCounter != null ? existingCounter.get() : 0;
    }

    public int size()
    {
        long sum = 0L;
        for(Iterator iterator1 = countMap.values().iterator(); iterator1.hasNext();)
        {
            AtomicInteger value = (AtomicInteger)iterator1.next();
            sum += value.get();
        }

        return Ints.saturatedCast(sum);
    }

    public Object[] toArray()
    {
        return snapshot().toArray();
    }

    public Object[] toArray(Object array[])
    {
        return snapshot().toArray(array);
    }

    private List snapshot()
    {
        List list = Lists.newArrayListWithExpectedSize(size());
        for(Iterator iterator1 = entrySet().iterator(); iterator1.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)iterator1.next();
            Object element = entry.getElement();
            int i = entry.getCount();
            while(i > 0) 
            {
                list.add(element);
                i--;
            }
        }

        return list;
    }

    public int add(Object element, int occurrences)
    {
        Preconditions.checkNotNull(element);
        if(occurrences == 0)
            return count(element);
        CollectPreconditions.checkPositive(occurrences, "occurences");
        AtomicInteger existingCounter;
        AtomicInteger newCounter;
        do
        {
            existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
            if(existingCounter == null)
            {
                existingCounter = (AtomicInteger)countMap.putIfAbsent(element, new AtomicInteger(occurrences));
                if(existingCounter == null)
                    return 0;
            }
            do
            {
                int oldValue = existingCounter.get();
                if(oldValue == 0)
                    break;
                try
                {
                    int newValue = IntMath.checkedAdd(oldValue, occurrences);
                    if(existingCounter.compareAndSet(oldValue, newValue))
                        return oldValue;
                }
                catch(ArithmeticException overflow)
                {
                    throw new IllegalArgumentException((new StringBuilder()).append("Overflow adding ").append(occurrences).append(" occurrences to a count of ").append(oldValue).toString());
                }
            } while(true);
            newCounter = new AtomicInteger(occurrences);
        } while(countMap.putIfAbsent(element, newCounter) != null && !countMap.replace(element, existingCounter, newCounter));
        return 0;
    }

    public int remove(Object element, int occurrences)
    {
        if(occurrences == 0)
            return count(element);
        CollectPreconditions.checkPositive(occurrences, "occurences");
        AtomicInteger existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
        if(existingCounter == null)
            return 0;
        do
        {
            int oldValue = existingCounter.get();
            if(oldValue != 0)
            {
                int newValue = Math.max(0, oldValue - occurrences);
                if(existingCounter.compareAndSet(oldValue, newValue))
                {
                    if(newValue == 0)
                        countMap.remove(element, existingCounter);
                    return oldValue;
                }
            } else
            {
                return 0;
            }
        } while(true);
    }

    public boolean removeExactly(Object element, int occurrences)
    {
        if(occurrences == 0)
            return true;
        CollectPreconditions.checkPositive(occurrences, "occurences");
        AtomicInteger existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
        if(existingCounter == null)
            return false;
        int oldValue;
        int newValue;
        do
        {
            oldValue = existingCounter.get();
            if(oldValue < occurrences)
                return false;
            newValue = oldValue - occurrences;
        } while(!existingCounter.compareAndSet(oldValue, newValue));
        if(newValue == 0)
            countMap.remove(element, existingCounter);
        return true;
    }

    public int setCount(Object element, int count)
    {
        Preconditions.checkNotNull(element);
        CollectPreconditions.checkNonnegative(count, "count");
_L2:
        AtomicInteger existingCounter;
        existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
        if(existingCounter == null)
        {
            if(count == 0)
                return 0;
            existingCounter = (AtomicInteger)countMap.putIfAbsent(element, new AtomicInteger(count));
            if(existingCounter == null)
                return 0;
        }
_L4:
        int oldValue;
        AtomicInteger newCounter;
        oldValue = existingCounter.get();
        if(oldValue != 0)
            continue; /* Loop/switch isn't completed */
        if(count == 0)
            return 0;
        newCounter = new AtomicInteger(count);
        if(countMap.putIfAbsent(element, newCounter) != null && !countMap.replace(element, existingCounter, newCounter)) goto _L2; else goto _L1
_L1:
        return 0;
        if(!existingCounter.compareAndSet(oldValue, count)) goto _L4; else goto _L3
_L3:
        if(count == 0)
            countMap.remove(element, existingCounter);
        return oldValue;
    }

    public boolean setCount(Object element, int expectedOldCount, int newCount)
    {
        Preconditions.checkNotNull(element);
        CollectPreconditions.checkNonnegative(expectedOldCount, "oldCount");
        CollectPreconditions.checkNonnegative(newCount, "newCount");
        AtomicInteger existingCounter = (AtomicInteger)Maps.safeGet(countMap, element);
        if(existingCounter == null)
        {
            if(expectedOldCount != 0)
                return false;
            if(newCount == 0)
                return true;
            else
                return countMap.putIfAbsent(element, new AtomicInteger(newCount)) == null;
        }
        int oldValue = existingCounter.get();
        if(oldValue == expectedOldCount)
        {
            if(oldValue == 0)
                if(newCount == 0)
                {
                    countMap.remove(element, existingCounter);
                    return true;
                } else
                {
                    AtomicInteger newCounter = new AtomicInteger(newCount);
                    return countMap.putIfAbsent(element, newCounter) == null || countMap.replace(element, existingCounter, newCounter);
                }
            if(existingCounter.compareAndSet(oldValue, newCount))
            {
                if(newCount == 0)
                    countMap.remove(element, existingCounter);
                return true;
            }
        }
        return false;
    }

    Set createElementSet()
    {
        final Set delegate = countMap.keySet();
        return new ForwardingSet() {

            protected Set _mthdelegate()
            {
                return delegate;
            }

            public boolean contains(Object object)
            {
                return object != null && Collections2.safeContains(delegate, object);
            }

            public boolean containsAll(Collection collection)
            {
                return standardContainsAll(collection);
            }

            public boolean remove(Object object)
            {
                return object != null && Collections2.safeRemove(delegate, object);
            }

            public boolean removeAll(Collection c)
            {
                return standardRemoveAll(c);
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final Set val$delegate;
            final ConcurrentHashMultiset this$0;

            
            {
                this.this$0 = ConcurrentHashMultiset.this;
                delegate = set;
                super();
            }
        }
;
    }

    Iterator elementIterator()
    {
        throw new AssertionError("should never be called");
    }

    /**
     * @deprecated Method createEntrySet is deprecated
     */

    public Set createEntrySet()
    {
        return new EntrySet();
    }

    int distinctElements()
    {
        return countMap.size();
    }

    public boolean isEmpty()
    {
        return countMap.isEmpty();
    }

    Iterator entryIterator()
    {
        final Iterator readOnlyIterator = new AbstractIterator() {

            protected Multiset.Entry computeNext()
            {
                java.util.Map.Entry mapEntry;
                int count;
                do
                {
                    if(!mapEntries.hasNext())
                        return (Multiset.Entry)endOfData();
                    mapEntry = (java.util.Map.Entry)mapEntries.next();
                    count = ((AtomicInteger)mapEntry.getValue()).get();
                } while(count == 0);
                return Multisets.immutableEntry(mapEntry.getKey(), count);
            }

            protected volatile Object computeNext()
            {
                return computeNext();
            }

            private final Iterator mapEntries;
            final ConcurrentHashMultiset this$0;

            
            {
                this.this$0 = ConcurrentHashMultiset.this;
                super();
                mapEntries = countMap.entrySet().iterator();
            }
        }
;
        return new ForwardingIterator() {

            protected Iterator _mthdelegate()
            {
                return readOnlyIterator;
            }

            public Multiset.Entry next()
            {
                last = (Multiset.Entry)super.next();
                return last;
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(last != null);
                setCount(last.getElement(), 0);
                last = null;
            }

            public volatile Object next()
            {
                return next();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            private Multiset.Entry last;
            final Iterator val$readOnlyIterator;
            final ConcurrentHashMultiset this$0;

            
            {
                this.this$0 = ConcurrentHashMultiset.this;
                readOnlyIterator = iterator1;
                super();
            }
        }
;
    }

    public Iterator iterator()
    {
        return Multisets.iteratorImpl(this);
    }

    public void clear()
    {
        countMap.clear();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(countMap);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        ConcurrentMap deserializedCountMap = (ConcurrentMap)stream.readObject();
        FieldSettersHolder.COUNT_MAP_FIELD_SETTER.set(this, deserializedCountMap);
    }

    public volatile Set entrySet()
    {
        return super.entrySet();
    }

    public volatile Set elementSet()
    {
        return super.elementSet();
    }

    public volatile boolean contains(Object obj)
    {
        return super.contains(obj);
    }

    private final transient ConcurrentMap countMap;
    private static final long serialVersionUID = 1L;

}
