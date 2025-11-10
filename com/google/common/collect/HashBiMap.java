// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashBiMap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            BiMap, CollectPreconditions, Hashing, Serialization, 
//            ImmutableCollection, AbstractMapEntry

public final class HashBiMap extends AbstractMap
    implements BiMap, Serializable
{
    static final class EntryForValue extends AbstractMapEntry
    {

        private void updateIndex()
        {
            if(index == -1 || index > biMap.size || !Objects.equal(value, biMap.values[index]))
                index = biMap.findEntryByValue(value);
        }

        public Object getKey()
        {
            return value;
        }

        public Object getValue()
        {
            updateIndex();
            return index != -1 ? biMap.keys[index] : null;
        }

        public Object setValue(Object key)
        {
            updateIndex();
            if(index == -1)
                return biMap.putInverse(value, key, false);
            Object oldKey = biMap.keys[index];
            if(Objects.equal(oldKey, key))
            {
                return key;
            } else
            {
                biMap.replaceKeyInEntry(index, key, false);
                return oldKey;
            }
        }

        final HashBiMap biMap;
        final Object value;
        int index;

        EntryForValue(HashBiMap biMap, int index)
        {
            this.biMap = biMap;
            value = biMap.values[index];
            this.index = index;
        }
    }

    static class InverseEntrySet extends View
    {

        public boolean contains(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)o;
                Object v = e.getKey();
                Object k = e.getValue();
                int eIndex = biMap.findEntryByValue(v);
                return eIndex != -1 && Objects.equal(biMap.keys[eIndex], k);
            } else
            {
                return false;
            }
        }

        public boolean remove(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)o;
                Object v = e.getKey();
                Object k = e.getValue();
                int vHash = Hashing.smearedHash(v);
                int eIndex = biMap.findEntryByValue(v, vHash);
                if(eIndex != -1 && Objects.equal(biMap.keys[eIndex], k))
                {
                    biMap.removeEntryValueHashKnown(eIndex, vHash);
                    return true;
                }
            }
            return false;
        }

        java.util.Map.Entry forEntry(int entry)
        {
            return new EntryForValue(biMap, entry);
        }

        volatile Object forEntry(int i)
        {
            return forEntry(i);
        }

        InverseEntrySet(HashBiMap biMap)
        {
            super(biMap);
        }
    }

    static class Inverse extends AbstractMap
        implements BiMap, Serializable
    {

        public int size()
        {
            return forward.size;
        }

        public boolean containsKey(Object key)
        {
            return forward.containsValue(key);
        }

        public Object get(Object key)
        {
            return forward.getInverse(key);
        }

        public boolean containsValue(Object value)
        {
            return forward.containsKey(value);
        }

        public Object put(Object value, Object key)
        {
            return forward.putInverse(value, key, false);
        }

        public Object forcePut(Object value, Object key)
        {
            return forward.putInverse(value, key, true);
        }

        public BiMap inverse()
        {
            return forward;
        }

        public Object remove(Object value)
        {
            return forward.removeInverse(value);
        }

        public void clear()
        {
            forward.clear();
        }

        public Set keySet()
        {
            return forward.values();
        }

        public Set values()
        {
            return forward.keySet();
        }

        public Set entrySet()
        {
            Set result = inverseEntrySet;
            return result != null ? result : (inverseEntrySet = new InverseEntrySet(forward));
        }

        private void readObject(ObjectInputStream in)
            throws ClassNotFoundException, IOException
        {
            in.defaultReadObject();
            forward.inverse = this;
        }

        public volatile Collection values()
        {
            return values();
        }

        private final HashBiMap forward;
        private transient Set inverseEntrySet;

        Inverse(HashBiMap forward)
        {
            this.forward = forward;
        }
    }

    final class EntryForKey extends AbstractMapEntry
    {

        void updateIndex()
        {
            if(index == -1 || index > size || !Objects.equal(keys[index], key))
                index = findEntryByKey(key);
        }

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            updateIndex();
            return index != -1 ? values[index] : null;
        }

        public Object setValue(Object value)
        {
            updateIndex();
            if(index == -1)
                return put(key, value);
            Object oldValue = values[index];
            if(Objects.equal(oldValue, value))
            {
                return value;
            } else
            {
                replaceValueInEntry(index, value, false);
                return oldValue;
            }
        }

        final Object key;
        int index;
        final HashBiMap this$0;

        EntryForKey(int index)
        {
            this.this$0 = HashBiMap.this;
            super();
            key = keys[index];
            this.index = index;
        }
    }

    final class EntrySet extends View
    {

        public boolean contains(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)o;
                Object k = e.getKey();
                Object v = e.getValue();
                int eIndex = findEntryByKey(k);
                return eIndex != -1 && Objects.equal(v, values[eIndex]);
            } else
            {
                return false;
            }
        }

        public boolean remove(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)o;
                Object k = e.getKey();
                Object v = e.getValue();
                int kHash = Hashing.smearedHash(k);
                int eIndex = findEntryByKey(k, kHash);
                if(eIndex != -1 && Objects.equal(v, values[eIndex]))
                {
                    removeEntryKeyHashKnown(eIndex, kHash);
                    return true;
                }
            }
            return false;
        }

        java.util.Map.Entry forEntry(int entry)
        {
            return new EntryForKey(entry);
        }

        volatile Object forEntry(int i)
        {
            return forEntry(i);
        }

        final HashBiMap this$0;

        EntrySet()
        {
            this.this$0 = HashBiMap.this;
            super(HashBiMap.this);
        }
    }

    final class ValueSet extends View
    {

        Object forEntry(int entry)
        {
            return values[entry];
        }

        public boolean contains(Object o)
        {
            return containsValue(o);
        }

        public boolean remove(Object o)
        {
            int oHash = Hashing.smearedHash(o);
            int entry = findEntryByValue(o, oHash);
            if(entry != -1)
            {
                removeEntryValueHashKnown(entry, oHash);
                return true;
            } else
            {
                return false;
            }
        }

        final HashBiMap this$0;

        ValueSet()
        {
            this.this$0 = HashBiMap.this;
            super(HashBiMap.this);
        }
    }

    final class KeySet extends View
    {

        Object forEntry(int entry)
        {
            return keys[entry];
        }

        public boolean contains(Object o)
        {
            return containsKey(o);
        }

        public boolean remove(Object o)
        {
            int oHash = Hashing.smearedHash(o);
            int entry = findEntryByKey(o, oHash);
            if(entry != -1)
            {
                removeEntryKeyHashKnown(entry, oHash);
                return true;
            } else
            {
                return false;
            }
        }

        final HashBiMap this$0;

        KeySet()
        {
            this.this$0 = HashBiMap.this;
            super(HashBiMap.this);
        }
    }

    static abstract class View extends AbstractSet
    {

        abstract Object forEntry(int i);

        public Iterator iterator()
        {
            return new Iterator() {

                private void checkForComodification()
                {
                    if(biMap.modCount != expectedModCount)
                        throw new ConcurrentModificationException();
                    else
                        return;
                }

                public boolean hasNext()
                {
                    checkForComodification();
                    return index != -2 && remaining > 0;
                }

                public Object next()
                {
                    if(!hasNext())
                    {
                        throw new NoSuchElementException();
                    } else
                    {
                        Object result = forEntry(index);
                        indexToRemove = index;
                        index = biMap.nextInInsertionOrder[index];
                        remaining--;
                        return result;
                    }
                }

                public void remove()
                {
                    checkForComodification();
                    CollectPreconditions.checkRemove(indexToRemove != -1);
                    biMap.removeEntry(indexToRemove);
                    if(index == biMap.size)
                        index = indexToRemove;
                    indexToRemove = -1;
                    expectedModCount = biMap.modCount;
                }

                private int index;
                private int indexToRemove;
                private int expectedModCount;
                private int remaining;
                final View this$0;

                
                {
                    this.this$0 = View.this;
                    super();
                    index = biMap.firstInInsertionOrder;
                    indexToRemove = -1;
                    expectedModCount = biMap.modCount;
                    remaining = biMap.size;
                }
            }
;
        }

        public int size()
        {
            return biMap.size;
        }

        public void clear()
        {
            biMap.clear();
        }

        final HashBiMap biMap;

        View(HashBiMap biMap)
        {
            this.biMap = biMap;
        }
    }


    public static HashBiMap create()
    {
        return create(16);
    }

    public static HashBiMap create(int expectedSize)
    {
        return new HashBiMap(expectedSize);
    }

    public static HashBiMap create(Map map)
    {
        HashBiMap bimap = create(map.size());
        bimap.putAll(map);
        return bimap;
    }

    private HashBiMap(int expectedSize)
    {
        init(expectedSize);
    }

    void init(int expectedSize)
    {
        CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        int tableSize = Hashing.closedTableSize(expectedSize, 1.0D);
        size = 0;
        keys = (Object[])new Object[expectedSize];
        values = (Object[])new Object[expectedSize];
        hashTableKToV = createFilledWithAbsent(tableSize);
        hashTableVToK = createFilledWithAbsent(tableSize);
        nextInBucketKToV = createFilledWithAbsent(expectedSize);
        nextInBucketVToK = createFilledWithAbsent(expectedSize);
        firstInInsertionOrder = -2;
        lastInInsertionOrder = -2;
        prevInInsertionOrder = createFilledWithAbsent(expectedSize);
        nextInInsertionOrder = createFilledWithAbsent(expectedSize);
    }

    private static int[] createFilledWithAbsent(int size)
    {
        int array[] = new int[size];
        Arrays.fill(array, -1);
        return array;
    }

    private static int[] expandAndFillWithAbsent(int array[], int newSize)
    {
        int oldSize = array.length;
        int result[] = Arrays.copyOf(array, newSize);
        Arrays.fill(result, oldSize, newSize, -1);
        return result;
    }

    public int size()
    {
        return size;
    }

    private void ensureCapacity(int minCapacity)
    {
        if(nextInBucketKToV.length < minCapacity)
        {
            int oldCapacity = nextInBucketKToV.length;
            int newCapacity = ImmutableCollection.Builder.expandedCapacity(oldCapacity, minCapacity);
            keys = Arrays.copyOf(keys, newCapacity);
            values = Arrays.copyOf(values, newCapacity);
            nextInBucketKToV = expandAndFillWithAbsent(nextInBucketKToV, newCapacity);
            nextInBucketVToK = expandAndFillWithAbsent(nextInBucketVToK, newCapacity);
            prevInInsertionOrder = expandAndFillWithAbsent(prevInInsertionOrder, newCapacity);
            nextInInsertionOrder = expandAndFillWithAbsent(nextInInsertionOrder, newCapacity);
        }
        if(hashTableKToV.length < minCapacity)
        {
            int newTableSize = Hashing.closedTableSize(minCapacity, 1.0D);
            hashTableKToV = createFilledWithAbsent(newTableSize);
            hashTableVToK = createFilledWithAbsent(newTableSize);
            for(int entryToRehash = 0; entryToRehash < size; entryToRehash++)
            {
                int keyHash = Hashing.smearedHash(keys[entryToRehash]);
                int keyBucket = bucket(keyHash);
                nextInBucketKToV[entryToRehash] = hashTableKToV[keyBucket];
                hashTableKToV[keyBucket] = entryToRehash;
                int valueHash = Hashing.smearedHash(values[entryToRehash]);
                int valueBucket = bucket(valueHash);
                nextInBucketVToK[entryToRehash] = hashTableVToK[valueBucket];
                hashTableVToK[valueBucket] = entryToRehash;
            }

        }
    }

    private int bucket(int hash)
    {
        return hash & hashTableKToV.length - 1;
    }

    int findEntryByKey(Object key)
    {
        return findEntryByKey(key, Hashing.smearedHash(key));
    }

    int findEntryByKey(Object key, int keyHash)
    {
        return findEntry(key, keyHash, hashTableKToV, nextInBucketKToV, keys);
    }

    int findEntryByValue(Object value)
    {
        return findEntryByValue(value, Hashing.smearedHash(value));
    }

    int findEntryByValue(Object value, int valueHash)
    {
        return findEntry(value, valueHash, hashTableVToK, nextInBucketVToK, values);
    }

    int findEntry(Object o, int oHash, int hashTable[], int nextInBucket[], Object array[])
    {
        for(int entry = hashTable[bucket(oHash)]; entry != -1; entry = nextInBucket[entry])
            if(Objects.equal(array[entry], o))
                return entry;

        return -1;
    }

    public boolean containsKey(Object key)
    {
        return findEntryByKey(key) != -1;
    }

    public boolean containsValue(Object value)
    {
        return findEntryByValue(value) != -1;
    }

    public Object get(Object key)
    {
        int entry = findEntryByKey(key);
        return entry != -1 ? values[entry] : null;
    }

    Object getInverse(Object value)
    {
        int entry = findEntryByValue(value);
        return entry != -1 ? keys[entry] : null;
    }

    public Object put(Object key, Object value)
    {
        return put(key, value, false);
    }

    Object put(Object key, Object value, boolean force)
    {
        int keyHash = Hashing.smearedHash(key);
        int entryForKey = findEntryByKey(key, keyHash);
        if(entryForKey != -1)
        {
            Object oldValue = values[entryForKey];
            if(Objects.equal(oldValue, value))
            {
                return value;
            } else
            {
                replaceValueInEntry(entryForKey, value, force);
                return oldValue;
            }
        }
        int valueHash = Hashing.smearedHash(value);
        int valueEntry = findEntryByValue(value, valueHash);
        if(force)
        {
            if(valueEntry != -1)
                removeEntryValueHashKnown(valueEntry, valueHash);
        } else
        {
            Preconditions.checkArgument(valueEntry == -1, "Value already present: %s", value);
        }
        ensureCapacity(size + 1);
        keys[size] = key;
        values[size] = value;
        insertIntoTableKToV(size, keyHash);
        insertIntoTableVToK(size, valueHash);
        setSucceeds(lastInInsertionOrder, size);
        setSucceeds(size, -2);
        size++;
        modCount++;
        return null;
    }

    public Object forcePut(Object key, Object value)
    {
        return put(key, value, true);
    }

    Object putInverse(Object value, Object key, boolean force)
    {
        int valueHash = Hashing.smearedHash(value);
        int entryForValue = findEntryByValue(value, valueHash);
        if(entryForValue != -1)
        {
            Object oldKey = keys[entryForValue];
            if(Objects.equal(oldKey, key))
            {
                return key;
            } else
            {
                replaceKeyInEntry(entryForValue, key, force);
                return oldKey;
            }
        }
        int predecessor = lastInInsertionOrder;
        int keyHash = Hashing.smearedHash(key);
        int keyEntry = findEntryByKey(key, keyHash);
        if(force)
        {
            if(keyEntry != -1)
            {
                predecessor = prevInInsertionOrder[keyEntry];
                removeEntryKeyHashKnown(keyEntry, keyHash);
            }
        } else
        {
            Preconditions.checkArgument(keyEntry == -1, "Key already present: %s", key);
        }
        ensureCapacity(size + 1);
        keys[size] = key;
        values[size] = value;
        insertIntoTableKToV(size, keyHash);
        insertIntoTableVToK(size, valueHash);
        int successor = predecessor != -2 ? nextInInsertionOrder[predecessor] : firstInInsertionOrder;
        setSucceeds(predecessor, size);
        setSucceeds(size, successor);
        size++;
        modCount++;
        return null;
    }

    private void setSucceeds(int prev, int next)
    {
        if(prev == -2)
            firstInInsertionOrder = next;
        else
            nextInInsertionOrder[prev] = next;
        if(next == -2)
            lastInInsertionOrder = prev;
        else
            prevInInsertionOrder[next] = prev;
    }

    private void insertIntoTableKToV(int entry, int keyHash)
    {
        Preconditions.checkArgument(entry != -1);
        int keyBucket = bucket(keyHash);
        nextInBucketKToV[entry] = hashTableKToV[keyBucket];
        hashTableKToV[keyBucket] = entry;
    }

    private void insertIntoTableVToK(int entry, int valueHash)
    {
        Preconditions.checkArgument(entry != -1);
        int valueBucket = bucket(valueHash);
        nextInBucketVToK[entry] = hashTableVToK[valueBucket];
        hashTableVToK[valueBucket] = entry;
    }

    private void deleteFromTableKToV(int entry, int keyHash)
    {
        Preconditions.checkArgument(entry != -1);
        int keyBucket = bucket(keyHash);
        if(hashTableKToV[keyBucket] == entry)
        {
            hashTableKToV[keyBucket] = nextInBucketKToV[entry];
            nextInBucketKToV[entry] = -1;
            return;
        }
        int prevInBucket = hashTableKToV[keyBucket];
        for(int entryInBucket = nextInBucketKToV[prevInBucket]; entryInBucket != -1; entryInBucket = nextInBucketKToV[entryInBucket])
        {
            if(entryInBucket == entry)
            {
                nextInBucketKToV[prevInBucket] = nextInBucketKToV[entry];
                nextInBucketKToV[entry] = -1;
                return;
            }
            prevInBucket = entryInBucket;
        }

        throw new AssertionError((new StringBuilder()).append("Expected to find entry with key ").append(keys[entry]).toString());
    }

    private void deleteFromTableVToK(int entry, int valueHash)
    {
        Preconditions.checkArgument(entry != -1);
        int valueBucket = bucket(valueHash);
        if(hashTableVToK[valueBucket] == entry)
        {
            hashTableVToK[valueBucket] = nextInBucketVToK[entry];
            nextInBucketVToK[entry] = -1;
            return;
        }
        int prevInBucket = hashTableVToK[valueBucket];
        for(int entryInBucket = nextInBucketVToK[prevInBucket]; entryInBucket != -1; entryInBucket = nextInBucketVToK[entryInBucket])
        {
            if(entryInBucket == entry)
            {
                nextInBucketVToK[prevInBucket] = nextInBucketVToK[entry];
                nextInBucketVToK[entry] = -1;
                return;
            }
            prevInBucket = entryInBucket;
        }

        throw new AssertionError((new StringBuilder()).append("Expected to find entry with value ").append(values[entry]).toString());
    }

    private void replaceValueInEntry(int entry, Object newValue, boolean force)
    {
        Preconditions.checkArgument(entry != -1);
        int newValueHash = Hashing.smearedHash(newValue);
        int newValueIndex = findEntryByValue(newValue, newValueHash);
        if(newValueIndex != -1)
            if(force)
            {
                removeEntryValueHashKnown(newValueIndex, newValueHash);
                if(entry == size)
                    entry = newValueIndex;
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Value already present in map: ").append(newValue).toString());
            }
        deleteFromTableVToK(entry, Hashing.smearedHash(values[entry]));
        values[entry] = newValue;
        insertIntoTableVToK(entry, newValueHash);
    }

    private void replaceKeyInEntry(int entry, Object newKey, boolean force)
    {
        Preconditions.checkArgument(entry != -1);
        int newKeyHash = Hashing.smearedHash(newKey);
        int newKeyIndex = findEntryByKey(newKey, newKeyHash);
        int newPredecessor = lastInInsertionOrder;
        int newSuccessor = -2;
        if(newKeyIndex != -1)
            if(force)
            {
                newPredecessor = prevInInsertionOrder[newKeyIndex];
                newSuccessor = nextInInsertionOrder[newKeyIndex];
                removeEntryKeyHashKnown(newKeyIndex, newKeyHash);
                if(entry == size)
                    entry = newKeyIndex;
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Key already present in map: ").append(newKey).toString());
            }
        if(newPredecessor == entry)
            newPredecessor = prevInInsertionOrder[entry];
        else
        if(newPredecessor == size)
            newPredecessor = newKeyIndex;
        if(newSuccessor == entry)
            newSuccessor = nextInInsertionOrder[entry];
        else
        if(newSuccessor == size)
            newSuccessor = newKeyIndex;
        int oldPredecessor = prevInInsertionOrder[entry];
        int oldSuccessor = nextInInsertionOrder[entry];
        setSucceeds(oldPredecessor, oldSuccessor);
        deleteFromTableKToV(entry, Hashing.smearedHash(keys[entry]));
        keys[entry] = newKey;
        insertIntoTableKToV(entry, Hashing.smearedHash(newKey));
        setSucceeds(newPredecessor, entry);
        setSucceeds(entry, newSuccessor);
    }

    public Object remove(Object key)
    {
        int keyHash = Hashing.smearedHash(key);
        int entry = findEntryByKey(key, keyHash);
        if(entry == -1)
        {
            return null;
        } else
        {
            Object value = values[entry];
            removeEntryKeyHashKnown(entry, keyHash);
            return value;
        }
    }

    Object removeInverse(Object value)
    {
        int valueHash = Hashing.smearedHash(value);
        int entry = findEntryByValue(value, valueHash);
        if(entry == -1)
        {
            return null;
        } else
        {
            Object key = keys[entry];
            removeEntryValueHashKnown(entry, valueHash);
            return key;
        }
    }

    void removeEntry(int entry)
    {
        removeEntryKeyHashKnown(entry, Hashing.smearedHash(keys[entry]));
    }

    private void removeEntry(int entry, int keyHash, int valueHash)
    {
        Preconditions.checkArgument(entry != -1);
        deleteFromTableKToV(entry, keyHash);
        deleteFromTableVToK(entry, valueHash);
        int oldPredecessor = prevInInsertionOrder[entry];
        int oldSuccessor = nextInInsertionOrder[entry];
        setSucceeds(oldPredecessor, oldSuccessor);
        moveEntryToIndex(size - 1, entry);
        keys[size - 1] = null;
        values[size - 1] = null;
        size--;
        modCount++;
    }

    void removeEntryKeyHashKnown(int entry, int keyHash)
    {
        removeEntry(entry, keyHash, Hashing.smearedHash(values[entry]));
    }

    void removeEntryValueHashKnown(int entry, int valueHash)
    {
        removeEntry(entry, Hashing.smearedHash(keys[entry]), valueHash);
    }

    private void moveEntryToIndex(int src, int dest)
    {
        if(src == dest)
            return;
        int predecessor = prevInInsertionOrder[src];
        int successor = nextInInsertionOrder[src];
        setSucceeds(predecessor, dest);
        setSucceeds(dest, successor);
        Object key = keys[src];
        Object value = values[src];
        keys[dest] = key;
        values[dest] = value;
        int keyHash = Hashing.smearedHash(key);
        int keyBucket = bucket(keyHash);
        if(hashTableKToV[keyBucket] == src)
        {
            hashTableKToV[keyBucket] = dest;
        } else
        {
            int prevInBucket = hashTableKToV[keyBucket];
            int entryInBucket = nextInBucketKToV[prevInBucket];
            do
            {
                if(entryInBucket == src)
                {
                    nextInBucketKToV[prevInBucket] = dest;
                    break;
                }
                prevInBucket = entryInBucket;
                entryInBucket = nextInBucketKToV[entryInBucket];
            } while(true);
        }
        nextInBucketKToV[dest] = nextInBucketKToV[src];
        nextInBucketKToV[src] = -1;
        int valueHash = Hashing.smearedHash(value);
        int valueBucket = bucket(valueHash);
        if(hashTableVToK[valueBucket] == src)
        {
            hashTableVToK[valueBucket] = dest;
        } else
        {
            int prevInBucket = hashTableVToK[valueBucket];
            int entryInBucket = nextInBucketVToK[prevInBucket];
            do
            {
                if(entryInBucket == src)
                {
                    nextInBucketVToK[prevInBucket] = dest;
                    break;
                }
                prevInBucket = entryInBucket;
                entryInBucket = nextInBucketVToK[entryInBucket];
            } while(true);
        }
        nextInBucketVToK[dest] = nextInBucketVToK[src];
        nextInBucketVToK[src] = -1;
    }

    public void clear()
    {
        Arrays.fill(keys, 0, size, null);
        Arrays.fill(values, 0, size, null);
        Arrays.fill(hashTableKToV, -1);
        Arrays.fill(hashTableVToK, -1);
        Arrays.fill(nextInBucketKToV, 0, size, -1);
        Arrays.fill(nextInBucketVToK, 0, size, -1);
        Arrays.fill(prevInInsertionOrder, 0, size, -1);
        Arrays.fill(nextInInsertionOrder, 0, size, -1);
        size = 0;
        firstInInsertionOrder = -2;
        lastInInsertionOrder = -2;
        modCount++;
    }

    public Set keySet()
    {
        Set result = keySet;
        return result != null ? result : (keySet = new KeySet());
    }

    public Set values()
    {
        Set result = valueSet;
        return result != null ? result : (valueSet = new ValueSet());
    }

    public Set entrySet()
    {
        Set result = entrySet;
        return result != null ? result : (entrySet = new EntrySet());
    }

    public BiMap inverse()
    {
        BiMap result = inverse;
        return result != null ? result : (inverse = new Inverse(this));
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        Serialization.writeMap(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        int size = Serialization.readCount(stream);
        init(16);
        Serialization.populateMap(this, stream, size);
    }

    public volatile Collection values()
    {
        return values();
    }

    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    transient Object keys[];
    transient Object values[];
    transient int size;
    transient int modCount;
    private transient int hashTableKToV[];
    private transient int hashTableVToK[];
    private transient int nextInBucketKToV[];
    private transient int nextInBucketVToK[];
    private transient int firstInInsertionOrder;
    private transient int lastInInsertionOrder;
    private transient int prevInInsertionOrder[];
    private transient int nextInInsertionOrder[];
    private transient Set keySet;
    private transient Set valueSet;
    private transient Set entrySet;
    private transient BiMap inverse;





}
