// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashMultimap.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            LinkedHashMultimapGwtSerializationDependencies, Maps, Multimap, Platform, 
//            CollectPreconditions, Multiset, Hashing, Sets, 
//            ImmutableEntry

public final class LinkedHashMultimap extends LinkedHashMultimapGwtSerializationDependencies
{
    final class ValueSet extends Sets.ImprovedAbstractSet
        implements ValueSetLink
    {

        private int mask()
        {
            return hashTable.length - 1;
        }

        public ValueSetLink getPredecessorInValueSet()
        {
            return lastEntry;
        }

        public ValueSetLink getSuccessorInValueSet()
        {
            return firstEntry;
        }

        public void setPredecessorInValueSet(ValueSetLink entry)
        {
            lastEntry = entry;
        }

        public void setSuccessorInValueSet(ValueSetLink entry)
        {
            firstEntry = entry;
        }

        public Iterator iterator()
        {
            return new Iterator() {

                private void checkForComodification()
                {
                    if(modCount != expectedModCount)
                        throw new ConcurrentModificationException();
                    else
                        return;
                }

                public boolean hasNext()
                {
                    checkForComodification();
                    return nextEntry != ValueSet.this;
                }

                public Object next()
                {
                    if(!hasNext())
                    {
                        throw new NoSuchElementException();
                    } else
                    {
                        ValueEntry entry = (ValueEntry)nextEntry;
                        Object result = entry.getValue();
                        toRemove = entry;
                        nextEntry = entry.getSuccessorInValueSet();
                        return result;
                    }
                }

                public void remove()
                {
                    checkForComodification();
                    CollectPreconditions.checkRemove(toRemove != null);
                    ValueSet.this.remove(toRemove.getValue());
                    expectedModCount = modCount;
                    toRemove = null;
                }

                ValueSetLink nextEntry;
                ValueEntry toRemove;
                int expectedModCount;
                final ValueSet this$1;

                
                {
                    this.this$1 = ValueSet.this;
                    super();
                    nextEntry = firstEntry;
                    expectedModCount = modCount;
                }
            }
;
        }

        public int size()
        {
            return size;
        }

        public boolean contains(Object o)
        {
            int smearedHash = Hashing.smearedHash(o);
            for(ValueEntry entry = hashTable[smearedHash & mask()]; entry != null; entry = entry.nextInValueBucket)
                if(entry.matchesValue(o, smearedHash))
                    return true;

            return false;
        }

        public boolean add(Object value)
        {
            int smearedHash = Hashing.smearedHash(value);
            int bucket = smearedHash & mask();
            ValueEntry rowHead = hashTable[bucket];
            for(ValueEntry entry = rowHead; entry != null; entry = entry.nextInValueBucket)
                if(entry.matchesValue(value, smearedHash))
                    return false;

            ValueEntry newEntry = new ValueEntry(key, value, smearedHash, rowHead);
            LinkedHashMultimap.succeedsInValueSet(lastEntry, newEntry);
            LinkedHashMultimap.succeedsInValueSet(newEntry, this);
            LinkedHashMultimap.succeedsInMultimap(multimapHeaderEntry.getPredecessorInMultimap(), newEntry);
            LinkedHashMultimap.succeedsInMultimap(newEntry, multimapHeaderEntry);
            hashTable[bucket] = newEntry;
            size++;
            modCount++;
            rehashIfNecessary();
            return true;
        }

        private void rehashIfNecessary()
        {
            if(Hashing.needsResizing(size, this.hashTable.length, 1.0D))
            {
                ValueEntry hashTable[] = new ValueEntry[this.hashTable.length * 2];
                this.hashTable = hashTable;
                int mask = hashTable.length - 1;
                for(ValueSetLink entry = firstEntry; entry != this; entry = entry.getSuccessorInValueSet())
                {
                    ValueEntry valueEntry = (ValueEntry)entry;
                    int bucket = valueEntry.smearedValueHash & mask;
                    valueEntry.nextInValueBucket = hashTable[bucket];
                    hashTable[bucket] = valueEntry;
                }

            }
        }

        public boolean remove(Object o)
        {
            int smearedHash = Hashing.smearedHash(o);
            int bucket = smearedHash & mask();
            ValueEntry prev = null;
            for(ValueEntry entry = hashTable[bucket]; entry != null; entry = entry.nextInValueBucket)
            {
                if(entry.matchesValue(o, smearedHash))
                {
                    if(prev == null)
                        hashTable[bucket] = entry.nextInValueBucket;
                    else
                        prev.nextInValueBucket = entry.nextInValueBucket;
                    LinkedHashMultimap.deleteFromValueSet(entry);
                    LinkedHashMultimap.deleteFromMultimap(entry);
                    size--;
                    modCount++;
                    return true;
                }
                prev = entry;
            }

            return false;
        }

        public void clear()
        {
            Arrays.fill(hashTable, null);
            size = 0;
            for(ValueSetLink entry = firstEntry; entry != this; entry = entry.getSuccessorInValueSet())
            {
                ValueEntry valueEntry = (ValueEntry)entry;
                LinkedHashMultimap.deleteFromMultimap(valueEntry);
            }

            LinkedHashMultimap.succeedsInValueSet(this, this);
            modCount++;
        }

        private final Object key;
        ValueEntry hashTable[];
        private int size;
        private int modCount;
        private ValueSetLink firstEntry;
        private ValueSetLink lastEntry;
        final LinkedHashMultimap this$0;



        ValueSet(Object key, int expectedValues)
        {
            this.this$0 = LinkedHashMultimap.this;
            super();
            size = 0;
            modCount = 0;
            this.key = key;
            firstEntry = this;
            lastEntry = this;
            int tableSize = Hashing.closedTableSize(expectedValues, 1.0D);
            ValueEntry hashTable[] = new ValueEntry[tableSize];
            this.hashTable = hashTable;
        }
    }

    static final class ValueEntry extends ImmutableEntry
        implements ValueSetLink
    {

        boolean matchesValue(Object v, int smearedVHash)
        {
            return smearedValueHash == smearedVHash && Objects.equal(getValue(), v);
        }

        public ValueSetLink getPredecessorInValueSet()
        {
            return predecessorInValueSet;
        }

        public ValueSetLink getSuccessorInValueSet()
        {
            return successorInValueSet;
        }

        public void setPredecessorInValueSet(ValueSetLink entry)
        {
            predecessorInValueSet = entry;
        }

        public void setSuccessorInValueSet(ValueSetLink entry)
        {
            successorInValueSet = entry;
        }

        public ValueEntry getPredecessorInMultimap()
        {
            return predecessorInMultimap;
        }

        public ValueEntry getSuccessorInMultimap()
        {
            return successorInMultimap;
        }

        public void setSuccessorInMultimap(ValueEntry multimapSuccessor)
        {
            successorInMultimap = multimapSuccessor;
        }

        public void setPredecessorInMultimap(ValueEntry multimapPredecessor)
        {
            predecessorInMultimap = multimapPredecessor;
        }

        final int smearedValueHash;
        ValueEntry nextInValueBucket;
        ValueSetLink predecessorInValueSet;
        ValueSetLink successorInValueSet;
        ValueEntry predecessorInMultimap;
        ValueEntry successorInMultimap;

        ValueEntry(Object key, Object value, int smearedValueHash, ValueEntry nextInValueBucket)
        {
            super(key, value);
            this.smearedValueHash = smearedValueHash;
            this.nextInValueBucket = nextInValueBucket;
        }
    }

    private static interface ValueSetLink
    {

        public abstract ValueSetLink getPredecessorInValueSet();

        public abstract ValueSetLink getSuccessorInValueSet();

        public abstract void setPredecessorInValueSet(ValueSetLink valuesetlink);

        public abstract void setSuccessorInValueSet(ValueSetLink valuesetlink);
    }


    public static LinkedHashMultimap create()
    {
        return new LinkedHashMultimap(16, 2);
    }

    public static LinkedHashMultimap create(int expectedKeys, int expectedValuesPerKey)
    {
        return new LinkedHashMultimap(Maps.capacity(expectedKeys), Maps.capacity(expectedValuesPerKey));
    }

    public static LinkedHashMultimap create(Multimap multimap)
    {
        LinkedHashMultimap result = create(multimap.keySet().size(), 2);
        result.putAll(multimap);
        return result;
    }

    private static void succeedsInValueSet(ValueSetLink pred, ValueSetLink succ)
    {
        pred.setSuccessorInValueSet(succ);
        succ.setPredecessorInValueSet(pred);
    }

    private static void succeedsInMultimap(ValueEntry pred, ValueEntry succ)
    {
        pred.setSuccessorInMultimap(succ);
        succ.setPredecessorInMultimap(pred);
    }

    private static void deleteFromValueSet(ValueSetLink entry)
    {
        succeedsInValueSet(entry.getPredecessorInValueSet(), entry.getSuccessorInValueSet());
    }

    private static void deleteFromMultimap(ValueEntry entry)
    {
        succeedsInMultimap(entry.getPredecessorInMultimap(), entry.getSuccessorInMultimap());
    }

    private LinkedHashMultimap(int keyCapacity, int valueSetCapacity)
    {
        super(Platform.newLinkedHashMapWithExpectedSize(keyCapacity));
        this.valueSetCapacity = 2;
        CollectPreconditions.checkNonnegative(valueSetCapacity, "expectedValuesPerKey");
        this.valueSetCapacity = valueSetCapacity;
        multimapHeaderEntry = new ValueEntry(null, null, 0, null);
        succeedsInMultimap(multimapHeaderEntry, multimapHeaderEntry);
    }

    Set createCollection()
    {
        return Platform.newLinkedHashSetWithExpectedSize(valueSetCapacity);
    }

    Collection createCollection(Object key)
    {
        return new ValueSet(key, valueSetCapacity);
    }

    public Set replaceValues(Object key, Iterable values)
    {
        return super.replaceValues(key, values);
    }

    public Set entries()
    {
        return super.entries();
    }

    public Set keySet()
    {
        return super.keySet();
    }

    public Collection values()
    {
        return super.values();
    }

    Iterator entryIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return nextEntry != multimapHeaderEntry;
            }

            public java.util.Map.Entry next()
            {
                if(!hasNext())
                {
                    throw new NoSuchElementException();
                } else
                {
                    ValueEntry result = nextEntry;
                    toRemove = result;
                    nextEntry = nextEntry.successorInMultimap;
                    return result;
                }
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(toRemove != null);
                LinkedHashMultimap.this.remove(toRemove.getKey(), toRemove.getValue());
                toRemove = null;
            }

            public volatile Object next()
            {
                return next();
            }

            ValueEntry nextEntry;
            ValueEntry toRemove;
            final LinkedHashMultimap this$0;

            
            {
                this.this$0 = LinkedHashMultimap.this;
                super();
                nextEntry = multimapHeaderEntry.successorInMultimap;
            }
        }
;
    }

    Iterator valueIterator()
    {
        return Maps.valueIterator(entryIterator());
    }

    public void clear()
    {
        super.clear();
        succeedsInMultimap(multimapHeaderEntry, multimapHeaderEntry);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeInt(keySet().size());
        Object key;
        for(Iterator iterator = keySet().iterator(); iterator.hasNext(); stream.writeObject(key))
            key = iterator.next();

        stream.writeInt(size());
        java.util.Map.Entry entry;
        for(Iterator iterator1 = entries().iterator(); iterator1.hasNext(); stream.writeObject(entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator1.next();
            stream.writeObject(entry.getKey());
        }

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        multimapHeaderEntry = new ValueEntry(null, null, 0, null);
        succeedsInMultimap(multimapHeaderEntry, multimapHeaderEntry);
        valueSetCapacity = 2;
        int distinctKeys = stream.readInt();
        Map map = Platform.newLinkedHashMapWithExpectedSize(12);
        for(int i = 0; i < distinctKeys; i++)
        {
            Object key = stream.readObject();
            map.put(key, createCollection(key));
        }

        int entries = stream.readInt();
        for(int i = 0; i < entries; i++)
        {
            Object key = stream.readObject();
            Object value = stream.readObject();
            ((Collection)map.get(key)).add(value);
        }

        setMap(map);
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile boolean put(Object obj, Object obj1)
    {
        return super.put(obj, obj1);
    }

    public volatile Map asMap()
    {
        return super.asMap();
    }

    public volatile Set removeAll(Object obj)
    {
        return super.removeAll(obj);
    }

    public volatile Set get(Object obj)
    {
        return super.get(obj);
    }

    public volatile Collection entries()
    {
        return entries();
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile boolean containsKey(Object obj)
    {
        return super.containsKey(obj);
    }

    public volatile int size()
    {
        return super.size();
    }

    volatile Collection createCollection()
    {
        return createCollection();
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile Multiset keys()
    {
        return super.keys();
    }

    public volatile boolean putAll(Multimap multimap)
    {
        return super.putAll(multimap);
    }

    public volatile boolean putAll(Object obj, Iterable iterable)
    {
        return super.putAll(obj, iterable);
    }

    public volatile boolean remove(Object obj, Object obj1)
    {
        return super.remove(obj, obj1);
    }

    public volatile boolean containsEntry(Object obj, Object obj1)
    {
        return super.containsEntry(obj, obj1);
    }

    public volatile boolean containsValue(Object obj)
    {
        return super.containsValue(obj);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    private static final int DEFAULT_KEY_CAPACITY = 16;
    private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
    static final double VALUE_SET_LOAD_FACTOR = 1D;
    transient int valueSetCapacity;
    private transient ValueEntry multimapHeaderEntry;
    private static final long serialVersionUID = 1L;





}
