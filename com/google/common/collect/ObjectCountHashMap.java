// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectCountHashMap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;

// Referenced classes of package com.google.common.collect:
//            Hashing, CollectPreconditions, Multiset, Multisets

class ObjectCountHashMap
{
    class MapEntry extends Multisets.AbstractEntry
    {

        public Object getElement()
        {
            return key;
        }

        void updateLastKnownIndex()
        {
            if(lastKnownIndex == -1 || lastKnownIndex >= size() || !Objects.equal(key, keys[lastKnownIndex]))
                lastKnownIndex = indexOf(key);
        }

        public int getCount()
        {
            updateLastKnownIndex();
            return lastKnownIndex != -1 ? values[lastKnownIndex] : 0;
        }

        public int setCount(int count)
        {
            updateLastKnownIndex();
            if(lastKnownIndex == -1)
            {
                put(key, count);
                return 0;
            } else
            {
                int old = values[lastKnownIndex];
                values[lastKnownIndex] = count;
                return old;
            }
        }

        final Object key;
        int lastKnownIndex;
        final ObjectCountHashMap this$0;

        MapEntry(int index)
        {
            this.this$0 = ObjectCountHashMap.this;
            super();
            key = keys[index];
            lastKnownIndex = index;
        }
    }


    public static ObjectCountHashMap create()
    {
        return new ObjectCountHashMap();
    }

    public static ObjectCountHashMap createWithExpectedSize(int expectedSize)
    {
        return new ObjectCountHashMap(expectedSize);
    }

    ObjectCountHashMap()
    {
        init(3, 1.0F);
    }

    ObjectCountHashMap(ObjectCountHashMap map)
    {
        init(map.size(), 1.0F);
        for(int i = map.firstIndex(); i != -1; i = map.nextIndex(i))
            put(map.getKey(i), map.getValue(i));

    }

    ObjectCountHashMap(int capacity)
    {
        this(capacity, 1.0F);
    }

    ObjectCountHashMap(int expectedSize, float loadFactor)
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
        values = new int[expectedSize];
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

    int firstIndex()
    {
        return size != 0 ? 0 : -1;
    }

    int nextIndex(int index)
    {
        return index + 1 >= size ? -1 : index + 1;
    }

    int nextIndexAfterRemove(int oldNextIndex, int removedIndex)
    {
        return oldNextIndex - 1;
    }

    int size()
    {
        return size;
    }

    Object getKey(int index)
    {
        Preconditions.checkElementIndex(index, size);
        return keys[index];
    }

    int getValue(int index)
    {
        Preconditions.checkElementIndex(index, size);
        return values[index];
    }

    void setValue(int index, int newValue)
    {
        Preconditions.checkElementIndex(index, size);
        values[index] = newValue;
    }

    Multiset.Entry getEntry(int index)
    {
        Preconditions.checkElementIndex(index, size);
        return new MapEntry(index);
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

    void ensureCapacity(int minCapacity)
    {
        if(minCapacity > entries.length)
            resizeEntries(minCapacity);
        if(minCapacity >= threshold)
        {
            int newTableSize = Math.max(2, Integer.highestOneBit(minCapacity - 1) << 1);
            resizeTable(newTableSize);
        }
    }

    public int put(Object key, int value)
    {
        CollectPreconditions.checkPositive(value, "count");
        long entries[] = this.entries;
        Object keys[] = this.keys;
        int values[] = this.values;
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
                    int oldValue = values[next];
                    values[next] = value;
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
        return 0;
    }

    void insertEntry(int entryIndex, Object key, int value, int hash)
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

    int indexOf(Object key)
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

    public int get(Object key)
    {
        int index = indexOf(key);
        return index != -1 ? values[index] : 0;
    }

    public int remove(Object key)
    {
        return remove(key, Hashing.smearedHash(key));
    }

    private int remove(Object key, int hash)
    {
        int tableIndex = hash & hashTableMask();
        int next = table[tableIndex];
        if(next == -1)
            return 0;
        int last = -1;
        do
        {
            if(getHash(entries[next]) == hash && Objects.equal(key, keys[next]))
            {
                int oldValue = values[next];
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
        return 0;
    }

    int removeEntry(int entryIndex)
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
            values[srcIndex] = 0;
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
            values[dstIndex] = 0;
            entries[dstIndex] = -1L;
        }
    }

    public void clear()
    {
        modCount++;
        Arrays.fill(keys, 0, size, null);
        Arrays.fill(values, 0, size, 0);
        Arrays.fill(table, -1);
        Arrays.fill(entries, -1L);
        size = 0;
    }

    private static final int MAXIMUM_CAPACITY = 0x40000000;
    static final float DEFAULT_LOAD_FACTOR = 1F;
    private static final long NEXT_MASK = 0xffffffffL;
    private static final long HASH_MASK = 0xffffffff00000000L;
    static final int DEFAULT_SIZE = 3;
    static final int UNSET = -1;
    transient Object keys[];
    transient int values[];
    transient int size;
    transient int modCount;
    private transient int table[];
    transient long entries[];
    private transient float loadFactor;
    private transient int threshold;
}
