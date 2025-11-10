// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactHashMap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Hashing, AbstractMapEntry, CollectPreconditions

class CompactHashMap extends AbstractMap
    implements Serializable
{
    class ValuesView extends AbstractCollection
    {

        public int size()
        {
            return CompactHashMap.this.size;
        }

        public void clear()
        {
            CompactHashMap.this.clear();
        }

        public Iterator iterator()
        {
            return valuesIterator();
        }

        final CompactHashMap this$0;

        ValuesView()
        {
            this.this$0 = CompactHashMap.this;
            super();
        }
    }

    final class MapEntry extends AbstractMapEntry
    {

        public Object getKey()
        {
            return key;
        }

        private void updateLastKnownIndex()
        {
            if(lastKnownIndex == -1 || lastKnownIndex >= size() || !Objects.equal(key, keys[lastKnownIndex]))
                lastKnownIndex = indexOf(key);
        }

        public Object getValue()
        {
            updateLastKnownIndex();
            return lastKnownIndex != -1 ? values[lastKnownIndex] : null;
        }

        public Object setValue(Object value)
        {
            updateLastKnownIndex();
            if(lastKnownIndex == -1)
            {
                put(key, value);
                return null;
            } else
            {
                Object old = values[lastKnownIndex];
                values[lastKnownIndex] = value;
                return old;
            }
        }

        private final Object key;
        private int lastKnownIndex;
        final CompactHashMap this$0;

        MapEntry(int index)
        {
            this.this$0 = CompactHashMap.this;
            super();
            key = keys[index];
            lastKnownIndex = index;
        }
    }

    class EntrySetView extends AbstractSet
    {

        public int size()
        {
            return CompactHashMap.this.size;
        }

        public void clear()
        {
            CompactHashMap.this.clear();
        }

        public Iterator iterator()
        {
            return entrySetIterator();
        }

        public boolean contains(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)o;
                int index = indexOf(entry.getKey());
                return index != -1 && Objects.equal(values[index], entry.getValue());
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
                int index = indexOf(entry.getKey());
                if(index != -1 && Objects.equal(values[index], entry.getValue()))
                {
                    removeEntry(index);
                    return true;
                }
            }
            return false;
        }

        final CompactHashMap this$0;

        EntrySetView()
        {
            this.this$0 = CompactHashMap.this;
            super();
        }
    }

    class KeySetView extends AbstractSet
    {

        public int size()
        {
            return CompactHashMap.this.size;
        }

        public boolean contains(Object o)
        {
            return containsKey(o);
        }

        public boolean remove(Object o)
        {
            int index = indexOf(o);
            if(index == -1)
            {
                return false;
            } else
            {
                removeEntry(index);
                return true;
            }
        }

        public Iterator iterator()
        {
            return keySetIterator();
        }

        public void clear()
        {
            CompactHashMap.this.clear();
        }

        final CompactHashMap this$0;

        KeySetView()
        {
            this.this$0 = CompactHashMap.this;
            super();
        }
    }

    private abstract class Itr
        implements Iterator
    {

        public boolean hasNext()
        {
            return currentIndex >= 0;
        }

        abstract Object getOutput(int i);

        public Object next()
        {
            checkForConcurrentModification();
            if(!hasNext())
            {
                throw new NoSuchElementException();
            } else
            {
                indexToRemove = currentIndex;
                Object result = getOutput(currentIndex);
                currentIndex = getSuccessor(currentIndex);
                return result;
            }
        }

        public void remove()
        {
            checkForConcurrentModification();
            CollectPreconditions.checkRemove(indexToRemove >= 0);
            expectedModCount++;
            removeEntry(indexToRemove);
            currentIndex = adjustAfterRemove(currentIndex, indexToRemove);
            indexToRemove = -1;
        }

        private void checkForConcurrentModification()
        {
            if(modCount != expectedModCount)
                throw new ConcurrentModificationException();
            else
                return;
        }

        int expectedModCount;
        int currentIndex;
        int indexToRemove;
        final CompactHashMap this$0;

        private Itr()
        {
            this$0 = CompactHashMap.this;
            super();
            expectedModCount = modCount;
            currentIndex = firstEntryIndex();
            indexToRemove = -1;
        }

    }


    public static CompactHashMap create()
    {
        return new CompactHashMap();
    }

    public static CompactHashMap createWithExpectedSize(int expectedSize)
    {
        return new CompactHashMap(expectedSize);
    }

    CompactHashMap()
    {
        init(3, 1.0F);
    }

    CompactHashMap(int capacity)
    {
        this(capacity, 1.0F);
    }

    CompactHashMap(int expectedSize, float loadFactor)
    {
        init(expectedSize, loadFactor);
    }

    void init(int expectedSize, float loadFactor)
    {
        Preconditions.checkArgument(expectedSize >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(loadFactor > 0.0F, "Illegal load factor");
        int buckets = Hashing.closedTableSize(expectedSize, loadFactor);
        table = newTable(buckets);
        this.loadFactor = loadFactor;
        keys = new Object[expectedSize];
        values = new Object[expectedSize];
        entries = newEntries(expectedSize);
        threshold = Math.max(1, (int)((float)buckets * loadFactor));
    }

    private static int[] newTable(int size)
    {
        int array[] = new int[size];
        Arrays.fill(array, -1);
        return array;
    }

    private static long[] newEntries(int size)
    {
        long array[] = new long[size];
        Arrays.fill(array, -1L);
        return array;
    }

    private int hashTableMask()
    {
        return table.length - 1;
    }

    private static int getHash(long entry)
    {
        return (int)(entry >>> 32);
    }

    private static int getNext(long entry)
    {
        return (int)entry;
    }

    private static long swapNext(long entry, int newNext)
    {
        return 0xffffffff00000000L & entry | 0xffffffffL & (long)newNext;
    }

    void accessEntry(int i)
    {
    }

    public Object put(Object key, Object value)
    {
        long entries[] = this.entries;
        Object keys[] = this.keys;
        Object values[] = this.values;
        int hash = Hashing.smearedHash(key);
        int tableIndex = hash & hashTableMask();
        int newEntryIndex = size;
        int next = table[tableIndex];
        if(next == -1)
        {
            table[tableIndex] = newEntryIndex;
        } else
        {
            int last;
            long entry;
            do
            {
                last = next;
                entry = entries[next];
                if(getHash(entry) == hash && Objects.equal(key, keys[next]))
                {
                    Object oldValue = values[next];
                    values[next] = value;
                    accessEntry(next);
                    return oldValue;
                }
                next = getNext(entry);
            } while(next != -1);
            entries[last] = swapNext(entry, newEntryIndex);
        }
        if(newEntryIndex == 0x7fffffff)
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        int newSize = newEntryIndex + 1;
        resizeMeMaybe(newSize);
        insertEntry(newEntryIndex, key, value, hash);
        size = newSize;
        if(newEntryIndex >= threshold)
            resizeTable(2 * table.length);
        modCount++;
        return null;
    }

    void insertEntry(int entryIndex, Object key, Object value, int hash)
    {
        entries[entryIndex] = (long)hash << 32 | 0xffffffffL;
        keys[entryIndex] = key;
        values[entryIndex] = value;
    }

    private void resizeMeMaybe(int newSize)
    {
        int entriesSize = entries.length;
        if(newSize > entriesSize)
        {
            int newCapacity = entriesSize + Math.max(1, entriesSize >>> 1);
            if(newCapacity < 0)
                newCapacity = 0x7fffffff;
            if(newCapacity != entriesSize)
                resizeEntries(newCapacity);
        }
    }

    void resizeEntries(int newCapacity)
    {
        keys = Arrays.copyOf(keys, newCapacity);
        values = Arrays.copyOf(values, newCapacity);
        long entries[] = this.entries;
        int oldCapacity = entries.length;
        entries = Arrays.copyOf(entries, newCapacity);
        if(newCapacity > oldCapacity)
            Arrays.fill(entries, oldCapacity, newCapacity, -1L);
        this.entries = entries;
    }

    private void resizeTable(int newCapacity)
    {
        int oldTable[] = table;
        int oldCapacity = oldTable.length;
        if(oldCapacity >= 0x40000000)
        {
            threshold = 0x7fffffff;
            return;
        }
        int newThreshold = 1 + (int)((float)newCapacity * loadFactor);
        int newTable[] = newTable(newCapacity);
        long entries[] = this.entries;
        int mask = newTable.length - 1;
        for(int i = 0; i < size; i++)
        {
            long oldEntry = entries[i];
            int hash = getHash(oldEntry);
            int tableIndex = hash & mask;
            int next = newTable[tableIndex];
            newTable[tableIndex] = i;
            entries[i] = (long)hash << 32 | 0xffffffffL & (long)next;
        }

        threshold = newThreshold;
        table = newTable;
    }

    private int indexOf(Object key)
    {
        int hash = Hashing.smearedHash(key);
        long entry;
        for(int next = table[hash & hashTableMask()]; next != -1; next = getNext(entry))
        {
            entry = entries[next];
            if(getHash(entry) == hash && Objects.equal(key, keys[next]))
                return next;
        }

        return -1;
    }

    public boolean containsKey(Object key)
    {
        return indexOf(key) != -1;
    }

    public Object get(Object key)
    {
        int index = indexOf(key);
        accessEntry(index);
        return index != -1 ? values[index] : null;
    }

    public Object remove(Object key)
    {
        return remove(key, Hashing.smearedHash(key));
    }

    private Object remove(Object key, int hash)
    {
        int tableIndex = hash & hashTableMask();
        int next = table[tableIndex];
        if(next == -1)
            return null;
        int last = -1;
        do
        {
            if(getHash(entries[next]) == hash && Objects.equal(key, keys[next]))
            {
                Object oldValue = values[next];
                if(last == -1)
                    table[tableIndex] = getNext(entries[next]);
                else
                    entries[last] = swapNext(entries[last], getNext(entries[next]));
                moveLastEntry(next);
                size--;
                modCount++;
                return oldValue;
            }
            last = next;
            next = getNext(entries[next]);
        } while(next != -1);
        return null;
    }

    private Object removeEntry(int entryIndex)
    {
        return remove(keys[entryIndex], getHash(entries[entryIndex]));
    }

    void moveLastEntry(int dstIndex)
    {
        int srcIndex = size() - 1;
        if(dstIndex < srcIndex)
        {
            keys[dstIndex] = keys[srcIndex];
            values[dstIndex] = values[srcIndex];
            keys[srcIndex] = null;
            values[srcIndex] = null;
            long lastEntry = entries[srcIndex];
            entries[dstIndex] = lastEntry;
            entries[srcIndex] = -1L;
            int tableIndex = getHash(lastEntry) & hashTableMask();
            int lastNext = table[tableIndex];
            if(lastNext == srcIndex)
            {
                table[tableIndex] = dstIndex;
            } else
            {
                int previous;
                long entry;
                do
                {
                    previous = lastNext;
                    lastNext = getNext(entry = entries[lastNext]);
                } while(lastNext != srcIndex);
                entries[previous] = swapNext(entry, dstIndex);
            }
        } else
        {
            keys[dstIndex] = null;
            values[dstIndex] = null;
            entries[dstIndex] = -1L;
        }
    }

    int firstEntryIndex()
    {
        return isEmpty() ? -1 : 0;
    }

    int getSuccessor(int entryIndex)
    {
        return entryIndex + 1 >= size ? -1 : entryIndex + 1;
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved)
    {
        return indexBeforeRemove - 1;
    }

    public Set keySet()
    {
        return keySetView != null ? keySetView : (keySetView = createKeySet());
    }

    Set createKeySet()
    {
        return new KeySetView();
    }

    Iterator keySetIterator()
    {
        return new Itr() {

            Object getOutput(int entry)
            {
                return keys[entry];
            }

            final CompactHashMap this$0;

            
            {
                this.this$0 = CompactHashMap.this;
                super();
            }
        }
;
    }

    public Set entrySet()
    {
        return entrySetView != null ? entrySetView : (entrySetView = createEntrySet());
    }

    Set createEntrySet()
    {
        return new EntrySetView();
    }

    Iterator entrySetIterator()
    {
        return new Itr() {

            java.util.Map.Entry getOutput(int entry)
            {
                return new MapEntry(entry);
            }

            volatile Object getOutput(int i)
            {
                return getOutput(i);
            }

            final CompactHashMap this$0;

            
            {
                this.this$0 = CompactHashMap.this;
                super();
            }
        }
;
    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public boolean containsValue(Object value)
    {
        for(int i = 0; i < size; i++)
            if(Objects.equal(value, values[i]))
                return true;

        return false;
    }

    public Collection values()
    {
        return valuesView != null ? valuesView : (valuesView = createValues());
    }

    Collection createValues()
    {
        return new ValuesView();
    }

    Iterator valuesIterator()
    {
        return new Itr() {

            Object getOutput(int entry)
            {
                return values[entry];
            }

            final CompactHashMap this$0;

            
            {
                this.this$0 = CompactHashMap.this;
                super();
            }
        }
;
    }

    public void trimToSize()
    {
        int size = this.size;
        if(size < entries.length)
            resizeEntries(size);
        int minimumTableSize = Math.max(1, Integer.highestOneBit((int)((float)size / loadFactor)));
        if(minimumTableSize < 0x40000000)
        {
            double load = (double)size / (double)minimumTableSize;
            if(load > (double)loadFactor)
                minimumTableSize <<= 1;
        }
        if(minimumTableSize < table.length)
            resizeTable(minimumTableSize);
    }

    public void clear()
    {
        modCount++;
        Arrays.fill(keys, 0, size, null);
        Arrays.fill(values, 0, size, null);
        Arrays.fill(table, -1);
        Arrays.fill(entries, -1L);
        size = 0;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeInt(size);
        for(int i = 0; i < size; i++)
        {
            stream.writeObject(keys[i]);
            stream.writeObject(values[i]);
        }

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        init(3, 1.0F);
        int elementCount = stream.readInt();
        for(int i = elementCount; --i >= 0;)
        {
            Object key = stream.readObject();
            Object value = stream.readObject();
            put(key, value);
        }

    }

    private static final int MAXIMUM_CAPACITY = 0x40000000;
    static final float DEFAULT_LOAD_FACTOR = 1F;
    private static final long NEXT_MASK = 0xffffffffL;
    private static final long HASH_MASK = 0xffffffff00000000L;
    static final int DEFAULT_SIZE = 3;
    static final int UNSET = -1;
    private transient int table[];
    transient long entries[];
    transient Object keys[];
    transient Object values[];
    transient float loadFactor;
    transient int modCount;
    private transient int threshold;
    private transient int size;
    private transient Set keySetView;
    private transient Set entrySetView;
    private transient Collection valuesView;



}
