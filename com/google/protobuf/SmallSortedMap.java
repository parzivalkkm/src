// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmallSortedMap.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            FieldSet

class SmallSortedMap extends AbstractMap
{
    private static class EmptySet
    {

        static Iterable iterable()
        {
            return ITERABLE;
        }

        private static final Iterator ITERATOR = new Iterator() {

            public boolean hasNext()
            {
                return false;
            }

            public Object next()
            {
                throw new NoSuchElementException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

        }
;
        private static final Iterable ITERABLE = new Iterable() {

            public Iterator iterator()
            {
                return EmptySet.ITERATOR;
            }

        }
;



        private EmptySet()
        {
        }
    }

    private class DescendingEntryIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return pos > 0 && pos <= entryList.size() || getOverflowIterator().hasNext();
        }

        public java.util.Map.Entry next()
        {
            if(getOverflowIterator().hasNext())
                return (java.util.Map.Entry)getOverflowIterator().next();
            else
                return (java.util.Map.Entry)entryList.get(--pos);
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        private Iterator getOverflowIterator()
        {
            if(lazyOverflowIterator == null)
                lazyOverflowIterator = overflowEntriesDescending.entrySet().iterator();
            return lazyOverflowIterator;
        }

        public volatile Object next()
        {
            return next();
        }

        private int pos;
        private Iterator lazyOverflowIterator;
        final SmallSortedMap this$0;

        private DescendingEntryIterator()
        {
            this$0 = SmallSortedMap.this;
            super();
            pos = entryList.size();
        }

    }

    private class EntryIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return pos + 1 < entryList.size() || !overflowEntries.isEmpty() && getOverflowIterator().hasNext();
        }

        public java.util.Map.Entry next()
        {
            nextCalledBeforeRemove = true;
            if(++pos < entryList.size())
                return (java.util.Map.Entry)entryList.get(pos);
            else
                return (java.util.Map.Entry)getOverflowIterator().next();
        }

        public void remove()
        {
            if(!nextCalledBeforeRemove)
                throw new IllegalStateException("remove() was called before next()");
            nextCalledBeforeRemove = false;
            checkMutable();
            if(pos < entryList.size())
                removeArrayEntryAt(pos--);
            else
                getOverflowIterator().remove();
        }

        private Iterator getOverflowIterator()
        {
            if(lazyOverflowIterator == null)
                lazyOverflowIterator = overflowEntries.entrySet().iterator();
            return lazyOverflowIterator;
        }

        public volatile Object next()
        {
            return next();
        }

        private int pos;
        private boolean nextCalledBeforeRemove;
        private Iterator lazyOverflowIterator;
        final SmallSortedMap this$0;

        private EntryIterator()
        {
            this$0 = SmallSortedMap.this;
            super();
            pos = -1;
        }

    }

    private class DescendingEntrySet extends EntrySet
    {

        public Iterator iterator()
        {
            return new DescendingEntryIterator();
        }

        final SmallSortedMap this$0;

        private DescendingEntrySet()
        {
            this$0 = SmallSortedMap.this;
            super();
        }

    }

    private class EntrySet extends AbstractSet
    {

        public Iterator iterator()
        {
            return new EntryIterator();
        }

        public int size()
        {
            return SmallSortedMap.this.size();
        }

        public boolean contains(Object o)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)o;
            Object existing = get(entry.getKey());
            Object value = entry.getValue();
            return existing == value || existing != null && existing.equals(value);
        }

        public boolean add(java.util.Map.Entry entry)
        {
            if(!contains(entry))
            {
                put((Comparable)entry.getKey(), entry.getValue());
                return true;
            } else
            {
                return false;
            }
        }

        public boolean remove(Object o)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)o;
            if(contains(entry))
            {
                SmallSortedMap.this.remove(entry.getKey());
                return true;
            } else
            {
                return false;
            }
        }

        public void clear()
        {
            SmallSortedMap.this.clear();
        }

        public volatile boolean add(Object obj)
        {
            return add((java.util.Map.Entry)obj);
        }

        final SmallSortedMap this$0;

        private EntrySet()
        {
            this$0 = SmallSortedMap.this;
            super();
        }

    }

    private class Entry
        implements java.util.Map.Entry, Comparable
    {

        public Comparable getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public int compareTo(Entry other)
        {
            return getKey().compareTo(other.getKey());
        }

        public Object setValue(Object newValue)
        {
            checkMutable();
            Object oldValue = value;
            value = newValue;
            return oldValue;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            if(!(o instanceof java.util.Map.Entry))
            {
                return false;
            } else
            {
                java.util.Map.Entry other = (java.util.Map.Entry)o;
                return equals(key, other.getKey()) && equals(value, other.getValue());
            }
        }

        public int hashCode()
        {
            return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
        }

        public String toString()
        {
            return (new StringBuilder()).append(key).append("=").append(value).toString();
        }

        private boolean equals(Object o1, Object o2)
        {
            return o1 != null ? o1.equals(o2) : o2 == null;
        }

        public volatile Object getKey()
        {
            return getKey();
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Entry)obj);
        }

        private final Comparable key;
        private Object value;
        final SmallSortedMap this$0;

        Entry(java.util.Map.Entry copy)
        {
            this((Comparable)copy.getKey(), copy.getValue());
        }

        Entry(Comparable key, Object value)
        {
            this$0 = SmallSortedMap.this;
            super();
            this.key = key;
            this.value = value;
        }
    }


    static SmallSortedMap newFieldMap(int arraySize)
    {
        return new SmallSortedMap(arraySize) {

            public void makeImmutable()
            {
                if(!isImmutable())
                {
                    for(int i = 0; i < getNumArrayEntries(); i++)
                    {
                        java.util.Map.Entry entry = getArrayEntryAt(i);
                        if(((FieldSet.FieldDescriptorLite)entry.getKey()).isRepeated())
                        {
                            List value = (List)entry.getValue();
                            entry.setValue(Collections.unmodifiableList(value));
                        }
                    }

                    Iterator iterator = getOverflowEntries().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                        if(((FieldSet.FieldDescriptorLite)entry.getKey()).isRepeated())
                        {
                            List value = (List)entry.getValue();
                            entry.setValue(Collections.unmodifiableList(value));
                        }
                    } while(true);
                }
                makeImmutable();
            }

            public volatile Object put(Object obj, Object obj1)
            {
                return put((FieldSet.FieldDescriptorLite)obj, obj1);
            }

        }
;
    }

    static SmallSortedMap newInstanceForTest(int arraySize)
    {
        return new SmallSortedMap(arraySize);
    }

    private SmallSortedMap(int arraySize)
    {
        maxArraySize = arraySize;
        entryList = Collections.emptyList();
        overflowEntries = Collections.emptyMap();
        overflowEntriesDescending = Collections.emptyMap();
    }

    public void makeImmutable()
    {
        if(!isImmutable)
        {
            overflowEntries = overflowEntries.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(overflowEntries);
            overflowEntriesDescending = overflowEntriesDescending.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(overflowEntriesDescending);
            isImmutable = true;
        }
    }

    public boolean isImmutable()
    {
        return isImmutable;
    }

    public int getNumArrayEntries()
    {
        return entryList.size();
    }

    public java.util.Map.Entry getArrayEntryAt(int index)
    {
        return (java.util.Map.Entry)entryList.get(index);
    }

    public int getNumOverflowEntries()
    {
        return overflowEntries.size();
    }

    public Iterable getOverflowEntries()
    {
        return ((Iterable) (overflowEntries.isEmpty() ? EmptySet.iterable() : overflowEntries.entrySet()));
    }

    Iterable getOverflowEntriesDescending()
    {
        return ((Iterable) (overflowEntriesDescending.isEmpty() ? EmptySet.iterable() : overflowEntriesDescending.entrySet()));
    }

    public int size()
    {
        return entryList.size() + overflowEntries.size();
    }

    public boolean containsKey(Object o)
    {
        Comparable key = (Comparable)o;
        return binarySearchInArray(key) >= 0 || overflowEntries.containsKey(key);
    }

    public Object get(Object o)
    {
        Comparable key = (Comparable)o;
        int index = binarySearchInArray(key);
        if(index >= 0)
            return ((Entry)entryList.get(index)).getValue();
        else
            return overflowEntries.get(key);
    }

    public Object put(Comparable key, Object value)
    {
        checkMutable();
        int index = binarySearchInArray(key);
        if(index >= 0)
            return ((Entry)entryList.get(index)).setValue(value);
        ensureEntryArrayMutable();
        int insertionPoint = -(index + 1);
        if(insertionPoint >= maxArraySize)
            return getOverflowEntriesMutable().put(key, value);
        if(entryList.size() == maxArraySize)
        {
            Entry lastEntryInArray = (Entry)entryList.remove(maxArraySize - 1);
            getOverflowEntriesMutable().put(lastEntryInArray.getKey(), lastEntryInArray.getValue());
        }
        entryList.add(insertionPoint, new Entry(key, value));
        return null;
    }

    public void clear()
    {
        checkMutable();
        if(!entryList.isEmpty())
            entryList.clear();
        if(!overflowEntries.isEmpty())
            overflowEntries.clear();
    }

    public Object remove(Object o)
    {
        checkMutable();
        Comparable key = (Comparable)o;
        int index = binarySearchInArray(key);
        if(index >= 0)
            return removeArrayEntryAt(index);
        if(overflowEntries.isEmpty())
            return null;
        else
            return overflowEntries.remove(key);
    }

    private Object removeArrayEntryAt(int index)
    {
        checkMutable();
        Object removed = ((Entry)entryList.remove(index)).getValue();
        if(!overflowEntries.isEmpty())
        {
            Iterator iterator = getOverflowEntriesMutable().entrySet().iterator();
            entryList.add(new Entry((java.util.Map.Entry)iterator.next()));
            iterator.remove();
        }
        return removed;
    }

    private int binarySearchInArray(Comparable key)
    {
        int left = 0;
        int right = entryList.size() - 1;
        if(right >= 0)
        {
            int cmp = key.compareTo(((Entry)entryList.get(right)).getKey());
            if(cmp > 0)
                return -(right + 2);
            if(cmp == 0)
                return right;
        }
        while(left <= right) 
        {
            int mid = (left + right) / 2;
            int cmp = key.compareTo(((Entry)entryList.get(mid)).getKey());
            if(cmp < 0)
                right = mid - 1;
            else
            if(cmp > 0)
                left = mid + 1;
            else
                return mid;
        }
        return -(left + 1);
    }

    public Set entrySet()
    {
        if(lazyEntrySet == null)
            lazyEntrySet = new EntrySet();
        return lazyEntrySet;
    }

    Set descendingEntrySet()
    {
        if(lazyDescendingEntrySet == null)
            lazyDescendingEntrySet = new DescendingEntrySet();
        return lazyDescendingEntrySet;
    }

    private void checkMutable()
    {
        if(isImmutable)
            throw new UnsupportedOperationException();
        else
            return;
    }

    private SortedMap getOverflowEntriesMutable()
    {
        checkMutable();
        if(overflowEntries.isEmpty() && !(overflowEntries instanceof TreeMap))
        {
            overflowEntries = new TreeMap();
            overflowEntriesDescending = ((TreeMap)overflowEntries).descendingMap();
        }
        return (SortedMap)overflowEntries;
    }

    private void ensureEntryArrayMutable()
    {
        checkMutable();
        if(entryList.isEmpty() && !(entryList instanceof ArrayList))
            entryList = new ArrayList(maxArraySize);
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof SmallSortedMap))
            return super.equals(o);
        SmallSortedMap other = (SmallSortedMap)o;
        int size = size();
        if(size != other.size())
            return false;
        int numArrayEntries = getNumArrayEntries();
        if(numArrayEntries != other.getNumArrayEntries())
            return entrySet().equals(other.entrySet());
        for(int i = 0; i < numArrayEntries; i++)
            if(!getArrayEntryAt(i).equals(other.getArrayEntryAt(i)))
                return false;

        if(numArrayEntries != size)
            return overflowEntries.equals(other.overflowEntries);
        else
            return true;
    }

    public int hashCode()
    {
        int h = 0;
        int listSize = getNumArrayEntries();
        for(int i = 0; i < listSize; i++)
            h += ((Entry)entryList.get(i)).hashCode();

        if(getNumOverflowEntries() > 0)
            h += overflowEntries.hashCode();
        return h;
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((Comparable)obj, obj1);
    }


    private final int maxArraySize;
    private List entryList;
    private Map overflowEntries;
    private boolean isImmutable;
    private volatile EntrySet lazyEntrySet;
    private Map overflowEntriesDescending;
    private volatile DescendingEntrySet lazyDescendingEntrySet;





}
