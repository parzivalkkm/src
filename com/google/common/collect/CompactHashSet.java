// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactHashSet.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Hashing, ObjectArrays, CollectPreconditions

class CompactHashSet extends AbstractSet
    implements Serializable
{

    public static CompactHashSet create()
    {
        return new CompactHashSet();
    }

    public static CompactHashSet create(Collection collection)
    {
        CompactHashSet set = createWithExpectedSize(collection.size());
        set.addAll(collection);
        return set;
    }

    public static transient CompactHashSet create(Object elements[])
    {
        CompactHashSet set = createWithExpectedSize(elements.length);
        Collections.addAll(set, elements);
        return set;
    }

    public static CompactHashSet createWithExpectedSize(int expectedSize)
    {
        return new CompactHashSet(expectedSize);
    }

    CompactHashSet()
    {
        init(3, 1.0F);
    }

    CompactHashSet(int expectedSize)
    {
        init(expectedSize, 1.0F);
    }

    void init(int expectedSize, float loadFactor)
    {
        Preconditions.checkArgument(expectedSize >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(loadFactor > 0.0F, "Illegal load factor");
        int buckets = Hashing.closedTableSize(expectedSize, loadFactor);
        table = newTable(buckets);
        this.loadFactor = loadFactor;
        elements = new Object[expectedSize];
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

    private int hashTableMask()
    {
        return table.length - 1;
    }

    public boolean add(Object object)
    {
        long entries[] = this.entries;
        Object elements[] = this.elements;
        int hash = Hashing.smearedHash(object);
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
                if(getHash(entry) == hash && Objects.equal(object, elements[next]))
                    return false;
                next = getNext(entry);
            } while(next != -1);
            entries[last] = swapNext(entry, newEntryIndex);
        }
        if(newEntryIndex == 0x7fffffff)
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        int newSize = newEntryIndex + 1;
        resizeMeMaybe(newSize);
        insertEntry(newEntryIndex, object, hash);
        size = newSize;
        if(newEntryIndex >= threshold)
            resizeTable(2 * table.length);
        modCount++;
        return true;
    }

    void insertEntry(int entryIndex, Object object, int hash)
    {
        entries[entryIndex] = (long)hash << 32 | 0xffffffffL;
        elements[entryIndex] = object;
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
        elements = Arrays.copyOf(elements, newCapacity);
        long entries[] = this.entries;
        int oldSize = entries.length;
        entries = Arrays.copyOf(entries, newCapacity);
        if(newCapacity > oldSize)
            Arrays.fill(entries, oldSize, newCapacity, -1L);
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

    public boolean contains(Object object)
    {
        int hash = Hashing.smearedHash(object);
        long entry;
        for(int next = table[hash & hashTableMask()]; next != -1; next = getNext(entry))
        {
            entry = entries[next];
            if(getHash(entry) == hash && Objects.equal(object, elements[next]))
                return true;
        }

        return false;
    }

    public boolean remove(Object object)
    {
        return remove(object, Hashing.smearedHash(object));
    }

    private boolean remove(Object object, int hash)
    {
        int tableIndex = hash & hashTableMask();
        int next = table[tableIndex];
        if(next == -1)
            return false;
        int last = -1;
        do
        {
            if(getHash(entries[next]) == hash && Objects.equal(object, elements[next]))
            {
                if(last == -1)
                    table[tableIndex] = getNext(entries[next]);
                else
                    entries[last] = swapNext(entries[last], getNext(entries[next]));
                moveEntry(next);
                size--;
                modCount++;
                return true;
            }
            last = next;
            next = getNext(entries[next]);
        } while(next != -1);
        return false;
    }

    void moveEntry(int dstIndex)
    {
        int srcIndex = size() - 1;
        if(dstIndex < srcIndex)
        {
            elements[dstIndex] = elements[srcIndex];
            elements[srcIndex] = null;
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
            elements[dstIndex] = null;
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

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return index >= 0;
            }

            public Object next()
            {
                checkForConcurrentModification();
                if(!hasNext())
                {
                    throw new NoSuchElementException();
                } else
                {
                    indexToRemove = index;
                    Object result = elements[index];
                    index = getSuccessor(index);
                    return result;
                }
            }

            public void remove()
            {
                checkForConcurrentModification();
                CollectPreconditions.checkRemove(indexToRemove >= 0);
                expectedModCount++;
                CompactHashSet.this.remove(elements[indexToRemove], CompactHashSet.getHash(entries[indexToRemove]));
                index = adjustAfterRemove(index, indexToRemove);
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
            int index;
            int indexToRemove;
            final CompactHashSet this$0;

            
            {
                this.this$0 = CompactHashSet.this;
                super();
                expectedModCount = modCount;
                index = firstEntryIndex();
                indexToRemove = -1;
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

    public Object[] toArray()
    {
        return Arrays.copyOf(elements, size);
    }

    public Object[] toArray(Object a[])
    {
        return ObjectArrays.toArrayImpl(elements, 0, size, a);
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
        Arrays.fill(elements, 0, size, null);
        Arrays.fill(table, -1);
        Arrays.fill(entries, -1L);
        size = 0;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeInt(size);
        Object e;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); stream.writeObject(e))
            e = iterator1.next();

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        init(3, 1.0F);
        int elementCount = stream.readInt();
        for(int i = elementCount; --i >= 0;)
        {
            Object element = stream.readObject();
            add(element);
        }

    }

    private static final int MAXIMUM_CAPACITY = 0x40000000;
    private static final float DEFAULT_LOAD_FACTOR = 1F;
    private static final long NEXT_MASK = 0xffffffffL;
    private static final long HASH_MASK = 0xffffffff00000000L;
    private static final int DEFAULT_SIZE = 3;
    static final int UNSET = -1;
    private transient int table[];
    private transient long entries[];
    transient Object elements[];
    transient float loadFactor;
    transient int modCount;
    private transient int threshold;
    private transient int size;



}
