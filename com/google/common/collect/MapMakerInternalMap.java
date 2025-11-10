// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapMakerInternalMap.java

package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.*;
import java.lang.ref.*;
import java.util.*;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

// Referenced classes of package com.google.common.collect:
//            MapMaker, Iterators, ForwardingConcurrentMap, CollectPreconditions, 
//            AbstractMapEntry

class MapMakerInternalMap extends AbstractMap
    implements ConcurrentMap, Serializable
{
    private static final class SerializationProxy extends AbstractSerializationProxy
    {

        private void writeObject(ObjectOutputStream out)
            throws IOException
        {
            out.defaultWriteObject();
            writeMapTo(out);
        }

        private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException
        {
            in.defaultReadObject();
            MapMaker mapMaker = readMapMaker(in);
            _flddelegate = mapMaker.makeMap();
            readEntries(in);
        }

        private Object readResolve()
        {
            return _flddelegate;
        }

        private static final long serialVersionUID = 3L;

        SerializationProxy(Strength keyStrength, Strength valueStrength, Equivalence keyEquivalence, Equivalence valueEquivalence, int concurrencyLevel, ConcurrentMap delegate)
        {
            super(keyStrength, valueStrength, keyEquivalence, valueEquivalence, concurrencyLevel, delegate);
        }
    }

    static abstract class AbstractSerializationProxy extends ForwardingConcurrentMap
        implements Serializable
    {

        protected ConcurrentMap _mthdelegate()
        {
            return _flddelegate;
        }

        void writeMapTo(ObjectOutputStream out)
            throws IOException
        {
            out.writeInt(_flddelegate.size());
            java.util.Map.Entry entry;
            for(Iterator iterator = _flddelegate.entrySet().iterator(); iterator.hasNext(); out.writeObject(entry.getValue()))
            {
                entry = (java.util.Map.Entry)iterator.next();
                out.writeObject(entry.getKey());
            }

            out.writeObject(null);
        }

        MapMaker readMapMaker(ObjectInputStream in)
            throws IOException
        {
            int size = in.readInt();
            return (new MapMaker()).initialCapacity(size).setKeyStrength(keyStrength).setValueStrength(valueStrength).keyEquivalence(keyEquivalence).concurrencyLevel(concurrencyLevel);
        }

        void readEntries(ObjectInputStream in)
            throws IOException, ClassNotFoundException
        {
            do
            {
                Object key = in.readObject();
                if(key != null)
                {
                    Object value = in.readObject();
                    _flddelegate.put(key, value);
                } else
                {
                    return;
                }
            } while(true);
        }

        protected volatile Map _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 3L;
        final Strength keyStrength;
        final Strength valueStrength;
        final Equivalence keyEquivalence;
        final Equivalence valueEquivalence;
        final int concurrencyLevel;
        transient ConcurrentMap _flddelegate;

        AbstractSerializationProxy(Strength keyStrength, Strength valueStrength, Equivalence keyEquivalence, Equivalence valueEquivalence, int concurrencyLevel, ConcurrentMap delegate)
        {
            this.keyStrength = keyStrength;
            this.valueStrength = valueStrength;
            this.keyEquivalence = keyEquivalence;
            this.valueEquivalence = valueEquivalence;
            this.concurrencyLevel = concurrencyLevel;
            _flddelegate = delegate;
        }
    }

    private static abstract class SafeToArraySet extends AbstractSet
    {

        public Object[] toArray()
        {
            return MapMakerInternalMap.toArrayList(this).toArray();
        }

        public Object[] toArray(Object a[])
        {
            return MapMakerInternalMap.toArrayList(this).toArray(a);
        }

        private SafeToArraySet()
        {
        }

    }

    final class EntrySet extends SafeToArraySet
    {

        public Iterator iterator()
        {
            return new EntryIterator();
        }

        public boolean contains(Object o)
        {
            if(!(o instanceof java.util.Map.Entry))
                return false;
            java.util.Map.Entry e = (java.util.Map.Entry)o;
            Object key = e.getKey();
            if(key == null)
            {
                return false;
            } else
            {
                Object v = get(key);
                return v != null && valueEquivalence().equivalent(e.getValue(), v);
            }
        }

        public boolean remove(Object o)
        {
            if(!(o instanceof java.util.Map.Entry))
            {
                return false;
            } else
            {
                java.util.Map.Entry e = (java.util.Map.Entry)o;
                Object key = e.getKey();
                return key != null && MapMakerInternalMap.this.remove(key, e.getValue());
            }
        }

        public int size()
        {
            return MapMakerInternalMap.this.size();
        }

        public boolean isEmpty()
        {
            return MapMakerInternalMap.this.isEmpty();
        }

        public void clear()
        {
            MapMakerInternalMap.this.clear();
        }

        final MapMakerInternalMap this$0;

        EntrySet()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    final class Values extends AbstractCollection
    {

        public Iterator iterator()
        {
            return new ValueIterator();
        }

        public int size()
        {
            return MapMakerInternalMap.this.size();
        }

        public boolean isEmpty()
        {
            return MapMakerInternalMap.this.isEmpty();
        }

        public boolean contains(Object o)
        {
            return containsValue(o);
        }

        public void clear()
        {
            MapMakerInternalMap.this.clear();
        }

        public Object[] toArray()
        {
            return MapMakerInternalMap.toArrayList(this).toArray();
        }

        public Object[] toArray(Object a[])
        {
            return MapMakerInternalMap.toArrayList(this).toArray(a);
        }

        final MapMakerInternalMap this$0;

        Values()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    final class KeySet extends SafeToArraySet
    {

        public Iterator iterator()
        {
            return new KeyIterator();
        }

        public int size()
        {
            return MapMakerInternalMap.this.size();
        }

        public boolean isEmpty()
        {
            return MapMakerInternalMap.this.isEmpty();
        }

        public boolean contains(Object o)
        {
            return containsKey(o);
        }

        public boolean remove(Object o)
        {
            return MapMakerInternalMap.this.remove(o) != null;
        }

        public void clear()
        {
            MapMakerInternalMap.this.clear();
        }

        final MapMakerInternalMap this$0;

        KeySet()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    final class EntryIterator extends HashIterator
    {

        public java.util.Map.Entry next()
        {
            return nextEntry();
        }

        public volatile Object next()
        {
            return next();
        }

        final MapMakerInternalMap this$0;

        EntryIterator()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    final class WriteThroughEntry extends AbstractMapEntry
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public boolean equals(Object object)
        {
            if(object instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry that = (java.util.Map.Entry)object;
                return key.equals(that.getKey()) && value.equals(that.getValue());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return key.hashCode() ^ value.hashCode();
        }

        public Object setValue(Object newValue)
        {
            Object oldValue = put(key, newValue);
            value = newValue;
            return oldValue;
        }

        final Object key;
        Object value;
        final MapMakerInternalMap this$0;

        WriteThroughEntry(Object key, Object value)
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
            this.key = key;
            this.value = value;
        }
    }

    final class ValueIterator extends HashIterator
    {

        public Object next()
        {
            return nextEntry().getValue();
        }

        final MapMakerInternalMap this$0;

        ValueIterator()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    final class KeyIterator extends HashIterator
    {

        public Object next()
        {
            return nextEntry().getKey();
        }

        final MapMakerInternalMap this$0;

        KeyIterator()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
        }
    }

    abstract class HashIterator
        implements Iterator
    {

        public abstract Object next();

        final void advance()
        {
            nextExternal = null;
            if(nextInChain())
                return;
            if(nextInTable())
                return;
            while(nextSegmentIndex >= 0) 
            {
                currentSegment = segments[nextSegmentIndex--];
                if(currentSegment.count != 0)
                {
                    currentTable = currentSegment.table;
                    nextTableIndex = currentTable.length() - 1;
                    if(nextInTable())
                        return;
                }
            }
        }

        boolean nextInChain()
        {
            if(nextEntry != null)
                for(nextEntry = nextEntry.getNext(); nextEntry != null; nextEntry = nextEntry.getNext())
                    if(advanceTo(nextEntry))
                        return true;

            return false;
        }

        boolean nextInTable()
        {
            while(nextTableIndex >= 0) 
                if((nextEntry = (InternalEntry)currentTable.get(nextTableIndex--)) != null && (advanceTo(nextEntry) || nextInChain()))
                    return true;
            return false;
        }

        boolean advanceTo(InternalEntry entry)
        {
            boolean flag;
            Object key = entry.getKey();
            Object value = getLiveValue(entry);
            if(value == null)
                break MISSING_BLOCK_LABEL_50;
            nextExternal = new WriteThroughEntry(key, value);
            flag = true;
            currentSegment.postReadCleanup();
            return flag;
            flag = false;
            currentSegment.postReadCleanup();
            return flag;
            Exception exception;
            exception;
            currentSegment.postReadCleanup();
            throw exception;
        }

        public boolean hasNext()
        {
            return nextExternal != null;
        }

        WriteThroughEntry nextEntry()
        {
            if(nextExternal == null)
            {
                throw new NoSuchElementException();
            } else
            {
                lastReturned = nextExternal;
                advance();
                return lastReturned;
            }
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(lastReturned != null);
            MapMakerInternalMap.this.remove(lastReturned.getKey());
            lastReturned = null;
        }

        int nextSegmentIndex;
        int nextTableIndex;
        Segment currentSegment;
        AtomicReferenceArray currentTable;
        InternalEntry nextEntry;
        WriteThroughEntry nextExternal;
        WriteThroughEntry lastReturned;
        final MapMakerInternalMap this$0;

        HashIterator()
        {
            this.this$0 = MapMakerInternalMap.this;
            super();
            nextSegmentIndex = segments.length - 1;
            nextTableIndex = -1;
            advance();
        }
    }

    static final class CleanupMapTask
        implements Runnable
    {

        public void run()
        {
            MapMakerInternalMap map = (MapMakerInternalMap)mapReference.get();
            if(map == null)
                throw new CancellationException();
            Segment asegment[] = map.segments;
            int i = asegment.length;
            for(int j = 0; j < i; j++)
            {
                Segment segment = asegment[j];
                segment.runCleanup();
            }

        }

        final WeakReference mapReference;

        public CleanupMapTask(MapMakerInternalMap map)
        {
            mapReference = new WeakReference(map);
        }
    }

    static final class WeakKeyDummyValueSegment extends Segment
    {

        WeakKeyDummyValueSegment self()
        {
            return this;
        }

        ReferenceQueue getKeyReferenceQueueForTesting()
        {
            return queueForKeys;
        }

        public WeakKeyDummyValueEntry castForTesting(InternalEntry entry)
        {
            return (WeakKeyDummyValueEntry)entry;
        }

        void maybeDrainReferenceQueues()
        {
            drainKeyReferenceQueue(queueForKeys);
        }

        void maybeClearReferenceQueues()
        {
            clearReferenceQueue(queueForKeys);
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        private final ReferenceQueue queueForKeys = new ReferenceQueue();


        WeakKeyDummyValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static final class WeakKeyWeakValueSegment extends Segment
    {

        WeakKeyWeakValueSegment self()
        {
            return this;
        }

        ReferenceQueue getKeyReferenceQueueForTesting()
        {
            return queueForKeys;
        }

        ReferenceQueue getValueReferenceQueueForTesting()
        {
            return queueForValues;
        }

        public WeakKeyWeakValueEntry castForTesting(InternalEntry entry)
        {
            return (WeakKeyWeakValueEntry)entry;
        }

        public WeakValueReference getWeakValueReferenceForTesting(InternalEntry e)
        {
            return castForTesting(e).getValueReference();
        }

        public WeakValueReference newWeakValueReferenceForTesting(InternalEntry e, Object value)
        {
            return new WeakValueReferenceImpl(queueForValues, value, castForTesting(e));
        }

        public void setWeakValueReferenceForTesting(InternalEntry e, WeakValueReference valueReference)
        {
            WeakKeyWeakValueEntry entry = castForTesting(e);
            WeakValueReference newValueReference = valueReference;
            WeakValueReference previous = entry.valueReference;
            entry.valueReference = newValueReference;
            previous.clear();
        }

        void maybeDrainReferenceQueues()
        {
            drainKeyReferenceQueue(queueForKeys);
            drainValueReferenceQueue(queueForValues);
        }

        void maybeClearReferenceQueues()
        {
            clearReferenceQueue(queueForKeys);
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        private final ReferenceQueue queueForKeys = new ReferenceQueue();
        private final ReferenceQueue queueForValues = new ReferenceQueue();



        WeakKeyWeakValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static final class WeakKeyStrongValueSegment extends Segment
    {

        WeakKeyStrongValueSegment self()
        {
            return this;
        }

        ReferenceQueue getKeyReferenceQueueForTesting()
        {
            return queueForKeys;
        }

        public WeakKeyStrongValueEntry castForTesting(InternalEntry entry)
        {
            return (WeakKeyStrongValueEntry)entry;
        }

        void maybeDrainReferenceQueues()
        {
            drainKeyReferenceQueue(queueForKeys);
        }

        void maybeClearReferenceQueues()
        {
            clearReferenceQueue(queueForKeys);
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        private final ReferenceQueue queueForKeys = new ReferenceQueue();


        WeakKeyStrongValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static final class StrongKeyDummyValueSegment extends Segment
    {

        StrongKeyDummyValueSegment self()
        {
            return this;
        }

        public StrongKeyDummyValueEntry castForTesting(InternalEntry entry)
        {
            return (StrongKeyDummyValueEntry)entry;
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        StrongKeyDummyValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static final class StrongKeyWeakValueSegment extends Segment
    {

        StrongKeyWeakValueSegment self()
        {
            return this;
        }

        ReferenceQueue getValueReferenceQueueForTesting()
        {
            return queueForValues;
        }

        public StrongKeyWeakValueEntry castForTesting(InternalEntry entry)
        {
            return (StrongKeyWeakValueEntry)entry;
        }

        public WeakValueReference getWeakValueReferenceForTesting(InternalEntry e)
        {
            return castForTesting(e).getValueReference();
        }

        public WeakValueReference newWeakValueReferenceForTesting(InternalEntry e, Object value)
        {
            return new WeakValueReferenceImpl(queueForValues, value, castForTesting(e));
        }

        public void setWeakValueReferenceForTesting(InternalEntry e, WeakValueReference valueReference)
        {
            StrongKeyWeakValueEntry entry = castForTesting(e);
            WeakValueReference newValueReference = valueReference;
            WeakValueReference previous = entry.valueReference;
            entry.valueReference = newValueReference;
            previous.clear();
        }

        void maybeDrainReferenceQueues()
        {
            drainValueReferenceQueue(queueForValues);
        }

        void maybeClearReferenceQueues()
        {
            clearReferenceQueue(queueForValues);
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        private final ReferenceQueue queueForValues = new ReferenceQueue();


        StrongKeyWeakValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static final class StrongKeyStrongValueSegment extends Segment
    {

        StrongKeyStrongValueSegment self()
        {
            return this;
        }

        public StrongKeyStrongValueEntry castForTesting(InternalEntry entry)
        {
            return (StrongKeyStrongValueEntry)entry;
        }

        public volatile InternalEntry castForTesting(InternalEntry internalentry)
        {
            return castForTesting(internalentry);
        }

        volatile Segment self()
        {
            return self();
        }

        StrongKeyStrongValueSegment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            super(map, initialCapacity, maxSegmentSize);
        }
    }

    static abstract class Segment extends ReentrantLock
    {

        abstract Segment self();

        void maybeDrainReferenceQueues()
        {
        }

        void maybeClearReferenceQueues()
        {
        }

        void setValue(InternalEntry entry, Object value)
        {
            map.entryHelper.setValue(self(), entry, value);
        }

        InternalEntry copyEntry(InternalEntry original, InternalEntry newNext)
        {
            return map.entryHelper.copy(self(), original, newNext);
        }

        AtomicReferenceArray newEntryArray(int size)
        {
            return new AtomicReferenceArray(size);
        }

        void initTable(AtomicReferenceArray newTable)
        {
            threshold = (newTable.length() * 3) / 4;
            if(threshold == maxSegmentSize)
                threshold++;
            table = newTable;
        }

        abstract InternalEntry castForTesting(InternalEntry internalentry);

        ReferenceQueue getKeyReferenceQueueForTesting()
        {
            throw new AssertionError();
        }

        ReferenceQueue getValueReferenceQueueForTesting()
        {
            throw new AssertionError();
        }

        WeakValueReference getWeakValueReferenceForTesting(InternalEntry entry)
        {
            throw new AssertionError();
        }

        WeakValueReference newWeakValueReferenceForTesting(InternalEntry entry, Object value)
        {
            throw new AssertionError();
        }

        void setWeakValueReferenceForTesting(InternalEntry entry, WeakValueReference valueReference)
        {
            throw new AssertionError();
        }

        void setTableEntryForTesting(int i, InternalEntry entry)
        {
            table.set(i, castForTesting(entry));
        }

        InternalEntry copyForTesting(InternalEntry entry, InternalEntry newNext)
        {
            return map.entryHelper.copy(self(), castForTesting(entry), castForTesting(newNext));
        }

        void setValueForTesting(InternalEntry entry, Object value)
        {
            map.entryHelper.setValue(self(), castForTesting(entry), value);
        }

        InternalEntry newEntryForTesting(Object key, int hash, InternalEntry next)
        {
            return map.entryHelper.newEntry(self(), key, hash, castForTesting(next));
        }

        boolean removeTableEntryForTesting(InternalEntry entry)
        {
            return removeEntryForTesting(castForTesting(entry));
        }

        InternalEntry removeFromChainForTesting(InternalEntry first, InternalEntry entry)
        {
            return removeFromChain(castForTesting(first), castForTesting(entry));
        }

        Object getLiveValueForTesting(InternalEntry entry)
        {
            return getLiveValue(castForTesting(entry));
        }

        void tryDrainReferenceQueues()
        {
            if(!tryLock())
                break MISSING_BLOCK_LABEL_25;
            maybeDrainReferenceQueues();
            unlock();
            break MISSING_BLOCK_LABEL_25;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void drainKeyReferenceQueue(ReferenceQueue keyReferenceQueue)
        {
            int i = 0;
            do
            {
                Reference ref;
                if((ref = keyReferenceQueue.poll()) == null)
                    break;
                InternalEntry entry = (InternalEntry)ref;
                map.reclaimKey(entry);
            } while(++i != 16);
        }

        void drainValueReferenceQueue(ReferenceQueue valueReferenceQueue)
        {
            int i = 0;
            do
            {
                Reference ref;
                if((ref = valueReferenceQueue.poll()) == null)
                    break;
                WeakValueReference valueReference = (WeakValueReference)ref;
                map.reclaimValue(valueReference);
            } while(++i != 16);
        }

        void clearReferenceQueue(ReferenceQueue referenceQueue)
        {
            while(referenceQueue.poll() != null) ;
        }

        InternalEntry getFirst(int hash)
        {
            AtomicReferenceArray table = this.table;
            return (InternalEntry)table.get(hash & table.length() - 1);
        }

        InternalEntry getEntry(Object key, int hash)
        {
            if(count != 0)
            {
                for(InternalEntry e = getFirst(hash); e != null; e = e.getNext())
                {
                    if(e.getHash() != hash)
                        continue;
                    Object entryKey = e.getKey();
                    if(entryKey == null)
                    {
                        tryDrainReferenceQueues();
                        continue;
                    }
                    if(map.keyEquivalence.equivalent(key, entryKey))
                        return e;
                }

            }
            return null;
        }

        InternalEntry getLiveEntry(Object key, int hash)
        {
            return getEntry(key, hash);
        }

        Object get(Object key, int hash)
        {
            InternalEntry e;
            Object obj;
            e = getLiveEntry(key, hash);
            if(e != null)
                break MISSING_BLOCK_LABEL_21;
            obj = null;
            postReadCleanup();
            return obj;
            Object obj1;
            Object value = e.getValue();
            if(value == null)
                tryDrainReferenceQueues();
            obj1 = value;
            postReadCleanup();
            return obj1;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        boolean containsKey(Object key, int hash)
        {
            boolean flag1;
            if(count == 0)
                break MISSING_BLOCK_LABEL_41;
            InternalEntry e = getLiveEntry(key, hash);
            flag1 = e != null && e.getValue() != null;
            postReadCleanup();
            return flag1;
            boolean flag = false;
            postReadCleanup();
            return flag;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        boolean containsValue(Object value)
        {
            AtomicReferenceArray table;
            int length;
            int i;
            if(count == 0)
                break MISSING_BLOCK_LABEL_102;
            table = this.table;
            length = table.length();
            i = 0;
_L4:
            InternalEntry e;
            if(i >= length)
                break MISSING_BLOCK_LABEL_102;
            e = (InternalEntry)table.get(i);
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_96;
            entryValue = getLiveValue(e);
            if(entryValue == null || !map.valueEquivalence().equivalent(value, entryValue)) goto _L2; else goto _L1
_L1:
            boolean flag1 = true;
            postReadCleanup();
            return flag1;
_L2:
            e = e.getNext();
              goto _L3
            i++;
              goto _L4
            boolean flag = false;
            postReadCleanup();
            return flag;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        Object put(Object key, int hash, Object value, boolean onlyIfAbsent)
        {
            lock();
            int newCount;
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            preWriteCleanup();
            newCount = count + 1;
            if(newCount > threshold)
            {
                expand();
                newCount = count + 1;
            }
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_225;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_213;
            entryValue = e.getValue();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            Object obj1;
            modCount++;
            setValue(e, value);
            newCount = count;
            count = newCount;
            obj1 = null;
            unlock();
            return obj1;
_L2:
            if(!onlyIfAbsent)
                break MISSING_BLOCK_LABEL_185;
            obj1 = entryValue;
            unlock();
            return obj1;
            modCount++;
            setValue(e, value);
            obj1 = entryValue;
            unlock();
            return obj1;
            e = e.getNext();
              goto _L3
            Object obj;
            modCount++;
            InternalEntry newEntry = map.entryHelper.newEntry(self(), key, hash, first);
            setValue(newEntry, value);
            table.set(index, newEntry);
            count = newCount;
            obj = null;
            unlock();
            return obj;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void expand()
        {
            AtomicReferenceArray oldTable = table;
            int oldCapacity = oldTable.length();
            if(oldCapacity >= 0x40000000)
                return;
            int newCount = count;
            AtomicReferenceArray newTable = newEntryArray(oldCapacity << 1);
            threshold = (newTable.length() * 3) / 4;
            int newMask = newTable.length() - 1;
            for(int oldIndex = 0; oldIndex < oldCapacity; oldIndex++)
            {
                InternalEntry head = (InternalEntry)oldTable.get(oldIndex);
                if(head == null)
                    continue;
                InternalEntry next = head.getNext();
                int headIndex = head.getHash() & newMask;
                if(next == null)
                {
                    newTable.set(headIndex, head);
                    continue;
                }
                InternalEntry tail = head;
                int tailIndex = headIndex;
                for(InternalEntry e = next; e != null; e = e.getNext())
                {
                    int newIndex = e.getHash() & newMask;
                    if(newIndex != tailIndex)
                    {
                        tailIndex = newIndex;
                        tail = e;
                    }
                }

                newTable.set(tailIndex, tail);
                for(InternalEntry e = head; e != tail; e = e.getNext())
                {
                    int newIndex = e.getHash() & newMask;
                    InternalEntry newNext = (InternalEntry)newTable.get(newIndex);
                    InternalEntry newFirst = copyEntry(e, newNext);
                    if(newFirst != null)
                        newTable.set(newIndex, newFirst);
                    else
                        newCount--;
                }

            }

            table = newTable;
            count = newCount;
        }

        boolean replace(Object key, int hash, Object oldValue, Object newValue)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            preWriteCleanup();
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_236;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_224;
            entryValue = e.getValue();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            boolean flag1;
            if(isCollected(e))
            {
                int newCount = count - 1;
                modCount++;
                InternalEntry newFirst = removeFromChain(first, e);
                newCount = count - 1;
                table.set(index, newFirst);
                count = newCount;
            }
            flag1 = false;
            unlock();
            return flag1;
_L2:
            if(!map.valueEquivalence().equivalent(oldValue, entryValue))
                break MISSING_BLOCK_LABEL_214;
            modCount++;
            setValue(e, newValue);
            flag1 = true;
            unlock();
            return flag1;
            flag1 = false;
            unlock();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            return flag;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        Object replace(Object key, int hash, Object newValue)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            preWriteCleanup();
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_210;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_198;
            entryValue = e.getValue();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            Object obj;
            if(isCollected(e))
            {
                int newCount = count - 1;
                modCount++;
                InternalEntry newFirst = removeFromChain(first, e);
                newCount = count - 1;
                table.set(index, newFirst);
                count = newCount;
            }
            obj = null;
            unlock();
            return obj;
_L2:
            modCount++;
            setValue(e, newValue);
            obj = entryValue;
            unlock();
            return obj;
            e = e.getNext();
              goto _L3
            e = null;
            unlock();
            return e;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        Object remove(Object key, int hash)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            preWriteCleanup();
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_196;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_184;
            entryValue = e.getValue();
            if(entryValue == null && !isCollected(e)) goto _L2; else goto _L1
_L2:
            Object obj = null;
            unlock();
            return obj;
_L1:
            Object obj1;
            modCount++;
            InternalEntry newFirst = removeFromChain(first, e);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            obj1 = entryValue;
            unlock();
            return obj1;
            e = e.getNext();
              goto _L3
            e = null;
            unlock();
            return e;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        boolean remove(Object key, int hash, Object value)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            preWriteCleanup();
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L5:
            Object entryValue;
            boolean explicitRemoval;
            if(e == null)
                break MISSING_BLOCK_LABEL_216;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_204;
            entryValue = e.getValue();
            explicitRemoval = false;
            if(!map.valueEquivalence().equivalent(value, entryValue)) goto _L2; else goto _L1
_L1:
            explicitRemoval = true;
              goto _L3
_L2:
            if(!isCollected(e)) goto _L4; else goto _L3
_L4:
            boolean flag1 = false;
            unlock();
            return flag1;
_L3:
            boolean flag2;
            modCount++;
            InternalEntry newFirst = removeFromChain(first, e);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag2 = explicitRemoval;
            unlock();
            return flag2;
            e = e.getNext();
              goto _L5
            boolean flag = false;
            unlock();
            return flag;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void clear()
        {
            if(count == 0)
                break MISSING_BLOCK_LABEL_79;
            lock();
            AtomicReferenceArray table = this.table;
            for(int i = 0; i < table.length(); i++)
                table.set(i, null);

            maybeClearReferenceQueues();
            readCount.set(0);
            modCount++;
            count = 0;
            unlock();
            break MISSING_BLOCK_LABEL_79;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        InternalEntry removeFromChain(InternalEntry first, InternalEntry entry)
        {
            int newCount = count;
            InternalEntry newFirst = entry.getNext();
            for(InternalEntry e = first; e != entry; e = e.getNext())
            {
                InternalEntry next = copyEntry(e, newFirst);
                if(next != null)
                    newFirst = next;
                else
                    newCount--;
            }

            count = newCount;
            return newFirst;
        }

        boolean reclaimKey(InternalEntry entry, int hash)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L1:
            boolean flag1;
            if(e == null)
                break MISSING_BLOCK_LABEL_118;
            if(e != entry)
                break MISSING_BLOCK_LABEL_106;
            modCount++;
            InternalEntry newFirst = removeFromChain(first, e);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag1 = true;
            unlock();
            return flag1;
            e = e.getNext();
              goto _L1
            boolean flag = false;
            unlock();
            return flag;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        boolean reclaimValue(Object key, int hash, WeakValueReference valueReference)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            WeakValueReference v;
            if(e == null)
                break MISSING_BLOCK_LABEL_184;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_172;
            v = ((WeakValueEntry)e).getValueReference();
            if(v != valueReference) goto _L2; else goto _L1
_L1:
            boolean flag2;
            modCount++;
            InternalEntry newFirst = removeFromChain(first, e);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag2 = true;
            unlock();
            return flag2;
_L2:
            boolean flag1 = false;
            unlock();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            return flag;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        boolean clearValueForTesting(Object key, int hash, WeakValueReference valueReference)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            InternalEntry first;
            InternalEntry e;
            table = this.table;
            index = hash & table.length() - 1;
            first = (InternalEntry)table.get(index);
            e = first;
_L3:
            WeakValueReference v;
            if(e == null)
                break MISSING_BLOCK_LABEL_152;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_140;
            v = ((WeakValueEntry)e).getValueReference();
            if(v != valueReference) goto _L2; else goto _L1
_L1:
            boolean flag2;
            InternalEntry newFirst = removeFromChain(first, e);
            table.set(index, newFirst);
            flag2 = true;
            unlock();
            return flag2;
_L2:
            boolean flag1 = false;
            unlock();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            return flag;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        boolean removeEntryForTesting(InternalEntry entry)
        {
            int hash = entry.getHash();
            int newCount = count - 1;
            AtomicReferenceArray table = this.table;
            int index = hash & table.length() - 1;
            InternalEntry first = (InternalEntry)table.get(index);
            for(InternalEntry e = first; e != null; e = e.getNext())
                if(e == entry)
                {
                    modCount++;
                    InternalEntry newFirst = removeFromChain(first, e);
                    newCount = count - 1;
                    table.set(index, newFirst);
                    count = newCount;
                    return true;
                }

            return false;
        }

        static boolean isCollected(InternalEntry entry)
        {
            return entry.getValue() == null;
        }

        Object getLiveValue(InternalEntry entry)
        {
            if(entry.getKey() == null)
            {
                tryDrainReferenceQueues();
                return null;
            }
            Object value = entry.getValue();
            if(value == null)
            {
                tryDrainReferenceQueues();
                return null;
            } else
            {
                return value;
            }
        }

        void postReadCleanup()
        {
            if((readCount.incrementAndGet() & 0x3f) == 0)
                runCleanup();
        }

        void preWriteCleanup()
        {
            runLockedCleanup();
        }

        void runCleanup()
        {
            runLockedCleanup();
        }

        void runLockedCleanup()
        {
            if(!tryLock())
                break MISSING_BLOCK_LABEL_33;
            maybeDrainReferenceQueues();
            readCount.set(0);
            unlock();
            break MISSING_BLOCK_LABEL_33;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        final MapMakerInternalMap map;
        volatile int count;
        int modCount;
        int threshold;
        volatile AtomicReferenceArray table;
        final int maxSegmentSize;
        final AtomicInteger readCount = new AtomicInteger();

        Segment(MapMakerInternalMap map, int initialCapacity, int maxSegmentSize)
        {
            this.map = map;
            this.maxSegmentSize = maxSegmentSize;
            initTable(newEntryArray(initialCapacity));
        }
    }

    static final class WeakValueReferenceImpl extends WeakReference
        implements WeakValueReference
    {

        public InternalEntry getEntry()
        {
            return entry;
        }

        public WeakValueReference copyFor(ReferenceQueue queue, InternalEntry entry)
        {
            return new WeakValueReferenceImpl(queue, get(), entry);
        }

        final InternalEntry entry;

        WeakValueReferenceImpl(ReferenceQueue queue, Object referent, InternalEntry entry)
        {
            super(referent, queue);
            this.entry = entry;
        }
    }

    static final class DummyInternalEntry
        implements InternalEntry
    {

        public DummyInternalEntry getNext()
        {
            throw new AssertionError();
        }

        public int getHash()
        {
            throw new AssertionError();
        }

        public Object getKey()
        {
            throw new AssertionError();
        }

        public Object getValue()
        {
            throw new AssertionError();
        }

        public volatile InternalEntry getNext()
        {
            return getNext();
        }

        private DummyInternalEntry()
        {
            throw new AssertionError();
        }
    }

    static interface WeakValueReference
    {

        public abstract Object get();

        public abstract InternalEntry getEntry();

        public abstract void clear();

        public abstract WeakValueReference copyFor(ReferenceQueue referencequeue, InternalEntry internalentry);
    }

    static final class WeakKeyWeakValueEntry extends AbstractWeakKeyEntry
        implements WeakValueEntry
    {

        public Object getValue()
        {
            return valueReference.get();
        }

        WeakKeyWeakValueEntry copy(ReferenceQueue queueForKeys, ReferenceQueue queueForValues, WeakKeyWeakValueEntry newNext)
        {
            WeakKeyWeakValueEntry newEntry = new WeakKeyWeakValueEntry(queueForKeys, getKey(), hash, newNext);
            newEntry.valueReference = valueReference.copyFor(queueForValues, newEntry);
            return newEntry;
        }

        public void clearValue()
        {
            valueReference.clear();
        }

        void setValue(Object value, ReferenceQueue queueForValues)
        {
            WeakValueReference previous = valueReference;
            valueReference = new WeakValueReferenceImpl(queueForValues, value, this);
            previous.clear();
        }

        public WeakValueReference getValueReference()
        {
            return valueReference;
        }

        private volatile WeakValueReference valueReference;



        WeakKeyWeakValueEntry(ReferenceQueue queue, Object key, int hash, WeakKeyWeakValueEntry next)
        {
            super(queue, key, hash, next);
            valueReference = MapMakerInternalMap.unsetWeakValueReference();
        }
    }

    static final class WeakKeyStrongValueEntry extends AbstractWeakKeyEntry
        implements StrongValueEntry
    {

        public Object getValue()
        {
            return value;
        }

        void setValue(Object value)
        {
            this.value = value;
        }

        WeakKeyStrongValueEntry copy(ReferenceQueue queueForKeys, WeakKeyStrongValueEntry newNext)
        {
            WeakKeyStrongValueEntry newEntry = new WeakKeyStrongValueEntry(queueForKeys, getKey(), hash, newNext);
            newEntry.setValue(value);
            return newEntry;
        }

        private volatile Object value;

        WeakKeyStrongValueEntry(ReferenceQueue queue, Object key, int hash, WeakKeyStrongValueEntry next)
        {
            super(queue, key, hash, next);
            value = null;
        }
    }

    static final class WeakKeyDummyValueEntry extends AbstractWeakKeyEntry
        implements StrongValueEntry
    {

        public MapMaker.Dummy getValue()
        {
            return MapMaker.Dummy.VALUE;
        }

        void setValue(MapMaker.Dummy dummy)
        {
        }

        WeakKeyDummyValueEntry copy(ReferenceQueue queueForKeys, WeakKeyDummyValueEntry newNext)
        {
            return new WeakKeyDummyValueEntry(queueForKeys, getKey(), hash, newNext);
        }

        public volatile Object getValue()
        {
            return getValue();
        }

        WeakKeyDummyValueEntry(ReferenceQueue queue, Object key, int hash, WeakKeyDummyValueEntry next)
        {
            super(queue, key, hash, next);
        }
    }

    static abstract class AbstractWeakKeyEntry extends WeakReference
        implements InternalEntry
    {

        public Object getKey()
        {
            return get();
        }

        public int getHash()
        {
            return hash;
        }

        public InternalEntry getNext()
        {
            return next;
        }

        final int hash;
        final InternalEntry next;

        AbstractWeakKeyEntry(ReferenceQueue queue, Object key, int hash, InternalEntry next)
        {
            super(key, queue);
            this.hash = hash;
            this.next = next;
        }
    }

    static final class StrongKeyDummyValueEntry extends AbstractStrongKeyEntry
        implements StrongValueEntry
    {

        public MapMaker.Dummy getValue()
        {
            return MapMaker.Dummy.VALUE;
        }

        void setValue(MapMaker.Dummy dummy)
        {
        }

        StrongKeyDummyValueEntry copy(StrongKeyDummyValueEntry newNext)
        {
            return new StrongKeyDummyValueEntry(key, hash, newNext);
        }

        public volatile Object getValue()
        {
            return getValue();
        }

        StrongKeyDummyValueEntry(Object key, int hash, StrongKeyDummyValueEntry next)
        {
            super(key, hash, next);
        }
    }

    static final class StrongKeyWeakValueEntry extends AbstractStrongKeyEntry
        implements WeakValueEntry
    {

        public Object getValue()
        {
            return valueReference.get();
        }

        public void clearValue()
        {
            valueReference.clear();
        }

        void setValue(Object value, ReferenceQueue queueForValues)
        {
            WeakValueReference previous = valueReference;
            valueReference = new WeakValueReferenceImpl(queueForValues, value, this);
            previous.clear();
        }

        StrongKeyWeakValueEntry copy(ReferenceQueue queueForValues, StrongKeyWeakValueEntry newNext)
        {
            StrongKeyWeakValueEntry newEntry = new StrongKeyWeakValueEntry(key, hash, newNext);
            newEntry.valueReference = valueReference.copyFor(queueForValues, newEntry);
            return newEntry;
        }

        public WeakValueReference getValueReference()
        {
            return valueReference;
        }

        private volatile WeakValueReference valueReference;



        StrongKeyWeakValueEntry(Object key, int hash, StrongKeyWeakValueEntry next)
        {
            super(key, hash, next);
            valueReference = MapMakerInternalMap.unsetWeakValueReference();
        }
    }

    static final class StrongKeyStrongValueEntry extends AbstractStrongKeyEntry
        implements StrongValueEntry
    {

        public Object getValue()
        {
            return value;
        }

        void setValue(Object value)
        {
            this.value = value;
        }

        StrongKeyStrongValueEntry copy(StrongKeyStrongValueEntry newNext)
        {
            StrongKeyStrongValueEntry newEntry = new StrongKeyStrongValueEntry(key, hash, newNext);
            newEntry.value = value;
            return newEntry;
        }

        private volatile Object value;

        StrongKeyStrongValueEntry(Object key, int hash, StrongKeyStrongValueEntry next)
        {
            super(key, hash, next);
            value = null;
        }
    }

    static interface WeakValueEntry
        extends InternalEntry
    {

        public abstract WeakValueReference getValueReference();

        public abstract void clearValue();
    }

    static interface StrongValueEntry
        extends InternalEntry
    {
    }

    static abstract class AbstractStrongKeyEntry
        implements InternalEntry
    {

        public Object getKey()
        {
            return key;
        }

        public int getHash()
        {
            return hash;
        }

        public InternalEntry getNext()
        {
            return next;
        }

        final Object key;
        final int hash;
        final InternalEntry next;

        AbstractStrongKeyEntry(Object key, int hash, InternalEntry next)
        {
            this.key = key;
            this.hash = hash;
            this.next = next;
        }
    }

    static interface InternalEntry
    {

        public abstract InternalEntry getNext();

        public abstract int getHash();

        public abstract Object getKey();

        public abstract Object getValue();
    }

    static interface InternalEntryHelper
    {

        public abstract Strength keyStrength();

        public abstract Strength valueStrength();

        public abstract Segment newSegment(MapMakerInternalMap mapmakerinternalmap, int i, int j);

        public abstract InternalEntry newEntry(Segment segment, Object obj, int i, InternalEntry internalentry);

        public abstract InternalEntry copy(Segment segment, InternalEntry internalentry, InternalEntry internalentry1);

        public abstract void setValue(Segment segment, InternalEntry internalentry, Object obj);
    }

    static abstract class Strength extends Enum
    {

        public static Strength[] values()
        {
            return (Strength[])$VALUES.clone();
        }

        public static Strength valueOf(String name)
        {
            return (Strength)Enum.valueOf(com/google/common/collect/MapMakerInternalMap$Strength, name);
        }

        abstract Equivalence defaultEquivalence();

        public static final Strength STRONG;
        public static final Strength WEAK;
        private static final Strength $VALUES[];

        static 
        {
            STRONG = new Strength("STRONG", 0) {

                Equivalence defaultEquivalence()
                {
                    return Equivalence.equals();
                }

            }
;
            WEAK = new Strength("WEAK", 1) {

                Equivalence defaultEquivalence()
                {
                    return Equivalence.identity();
                }

            }
;
            $VALUES = (new Strength[] {
                STRONG, WEAK
            });
        }

        private Strength(String s, int i)
        {
            super(s, i);
        }

    }


    private MapMakerInternalMap(MapMaker builder, InternalEntryHelper entryHelper)
    {
        concurrencyLevel = Math.min(builder.getConcurrencyLevel(), 0x10000);
        keyEquivalence = builder.getKeyEquivalence();
        this.entryHelper = entryHelper;
        int initialCapacity = Math.min(builder.getInitialCapacity(), 0x40000000);
        int segmentShift = 0;
        int segmentCount;
        for(segmentCount = 1; segmentCount < concurrencyLevel; segmentCount <<= 1)
            segmentShift++;

        this.segmentShift = 32 - segmentShift;
        segmentMask = segmentCount - 1;
        segments = newSegmentArray(segmentCount);
        int segmentCapacity = initialCapacity / segmentCount;
        if(segmentCapacity * segmentCount < initialCapacity)
            segmentCapacity++;
        int segmentSize;
        for(segmentSize = 1; segmentSize < segmentCapacity; segmentSize <<= 1);
        for(int i = 0; i < segments.length; i++)
            segments[i] = createSegment(segmentSize, -1);

    }

    static MapMakerInternalMap create(MapMaker builder)
    {
        if(builder.getKeyStrength() == Strength.STRONG && builder.getValueStrength() == Strength.STRONG)
            return new MapMakerInternalMap(builder, StrongKeyStrongValueEntry.Helper.instance());
        if(builder.getKeyStrength() == Strength.STRONG && builder.getValueStrength() == Strength.WEAK)
            return new MapMakerInternalMap(builder, StrongKeyWeakValueEntry.Helper.instance());
        if(builder.getKeyStrength() == Strength.WEAK && builder.getValueStrength() == Strength.STRONG)
            return new MapMakerInternalMap(builder, WeakKeyStrongValueEntry.Helper.instance());
        if(builder.getKeyStrength() == Strength.WEAK && builder.getValueStrength() == Strength.WEAK)
            return new MapMakerInternalMap(builder, WeakKeyWeakValueEntry.Helper.instance());
        else
            throw new AssertionError();
    }

    static MapMakerInternalMap createWithDummyValues(MapMaker builder)
    {
        if(builder.getKeyStrength() == Strength.STRONG && builder.getValueStrength() == Strength.STRONG)
            return new MapMakerInternalMap(builder, StrongKeyDummyValueEntry.Helper.instance());
        if(builder.getKeyStrength() == Strength.WEAK && builder.getValueStrength() == Strength.STRONG)
            return new MapMakerInternalMap(builder, WeakKeyDummyValueEntry.Helper.instance());
        if(builder.getValueStrength() == Strength.WEAK)
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        else
            throw new AssertionError();
    }

    static WeakValueReference unsetWeakValueReference()
    {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    static int rehash(int h)
    {
        h += h << 15 ^ 0xffffcd7d;
        h ^= h >>> 10;
        h += h << 3;
        h ^= h >>> 6;
        h += (h << 2) + (h << 14);
        return h ^ h >>> 16;
    }

    InternalEntry copyEntry(InternalEntry original, InternalEntry newNext)
    {
        int hash = original.getHash();
        return segmentFor(hash).copyEntry(original, newNext);
    }

    int hash(Object key)
    {
        int h = keyEquivalence.hash(key);
        return rehash(h);
    }

    void reclaimValue(WeakValueReference valueReference)
    {
        InternalEntry entry = valueReference.getEntry();
        int hash = entry.getHash();
        segmentFor(hash).reclaimValue(entry.getKey(), hash, valueReference);
    }

    void reclaimKey(InternalEntry entry)
    {
        int hash = entry.getHash();
        segmentFor(hash).reclaimKey(entry, hash);
    }

    boolean isLiveForTesting(InternalEntry entry)
    {
        return segmentFor(entry.getHash()).getLiveValueForTesting(entry) != null;
    }

    Segment segmentFor(int hash)
    {
        return segments[hash >>> segmentShift & segmentMask];
    }

    Segment createSegment(int initialCapacity, int maxSegmentSize)
    {
        return entryHelper.newSegment(this, initialCapacity, maxSegmentSize);
    }

    Object getLiveValue(InternalEntry entry)
    {
        if(entry.getKey() == null)
            return null;
        Object value = entry.getValue();
        if(value == null)
            return null;
        else
            return value;
    }

    final Segment[] newSegmentArray(int ssize)
    {
        return new Segment[ssize];
    }

    Strength keyStrength()
    {
        return entryHelper.keyStrength();
    }

    Strength valueStrength()
    {
        return entryHelper.valueStrength();
    }

    Equivalence valueEquivalence()
    {
        return entryHelper.valueStrength().defaultEquivalence();
    }

    public boolean isEmpty()
    {
        long sum = 0L;
        Segment segments[] = this.segments;
        for(int i = 0; i < segments.length; i++)
        {
            if(segments[i].count != 0)
                return false;
            sum += segments[i].modCount;
        }

        if(sum != 0L)
        {
            for(int i = 0; i < segments.length; i++)
            {
                if(segments[i].count != 0)
                    return false;
                sum -= segments[i].modCount;
            }

            if(sum != 0L)
                return false;
        }
        return true;
    }

    public int size()
    {
        Segment segments[] = this.segments;
        long sum = 0L;
        for(int i = 0; i < segments.length; i++)
            sum += segments[i].count;

        return Ints.saturatedCast(sum);
    }

    public Object get(Object key)
    {
        if(key == null)
        {
            return null;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).get(key, hash);
        }
    }

    InternalEntry getEntry(Object key)
    {
        if(key == null)
        {
            return null;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).getEntry(key, hash);
        }
    }

    public boolean containsKey(Object key)
    {
        if(key == null)
        {
            return false;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).containsKey(key, hash);
        }
    }

    public boolean containsValue(Object value)
    {
        if(value == null)
            return false;
        Segment segments[] = this.segments;
        long last = -1L;
        int i = 0;
        do
        {
            if(i >= 3)
                break;
            long sum = 0L;
            Segment asegment[] = segments;
            int k = asegment.length;
            for(int l = 0; l < k; l++)
            {
                Segment segment = asegment[l];
                int unused = segment.count;
                AtomicReferenceArray table = segment.table;
                for(int j = 0; j < table.length(); j++)
                {
                    for(InternalEntry e = (InternalEntry)table.get(j); e != null; e = e.getNext())
                    {
                        Object v = segment.getLiveValue(e);
                        if(v != null && valueEquivalence().equivalent(value, v))
                            return true;
                    }

                }

                sum += segment.modCount;
            }

            if(sum == last)
                break;
            last = sum;
            i++;
        } while(true);
        return false;
    }

    public Object put(Object key, Object value)
    {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).put(key, hash, value, false);
    }

    public Object putIfAbsent(Object key, Object value)
    {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).put(key, hash, value, true);
    }

    public void putAll(Map m)
    {
        java.util.Map.Entry e;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); put(e.getKey(), e.getValue()))
            e = (java.util.Map.Entry)iterator.next();

    }

    public Object remove(Object key)
    {
        if(key == null)
        {
            return null;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).remove(key, hash);
        }
    }

    public boolean remove(Object key, Object value)
    {
        if(key == null || value == null)
        {
            return false;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).remove(key, hash, value);
        }
    }

    public boolean replace(Object key, Object oldValue, Object newValue)
    {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(newValue);
        if(oldValue == null)
        {
            return false;
        } else
        {
            int hash = hash(key);
            return segmentFor(hash).replace(key, hash, oldValue, newValue);
        }
    }

    public Object replace(Object key, Object value)
    {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).replace(key, hash, value);
    }

    public void clear()
    {
        Segment asegment[] = segments;
        int i = asegment.length;
        for(int j = 0; j < i; j++)
        {
            Segment segment = asegment[j];
            segment.clear();
        }

    }

    public Set keySet()
    {
        Set ks = keySet;
        return ks == null ? (keySet = new KeySet()) : ks;
    }

    public Collection values()
    {
        Collection vs = values;
        return vs == null ? (values = new Values()) : vs;
    }

    public Set entrySet()
    {
        Set es = entrySet;
        return es == null ? (entrySet = new EntrySet()) : es;
    }

    private static ArrayList toArrayList(Collection c)
    {
        ArrayList result = new ArrayList(c.size());
        Iterators.addAll(result, c.iterator());
        return result;
    }

    Object writeReplace()
    {
        return new SerializationProxy(entryHelper.keyStrength(), entryHelper.valueStrength(), keyEquivalence, entryHelper.valueStrength().defaultEquivalence(), concurrencyLevel, this);
    }

    static final int MAXIMUM_CAPACITY = 0x40000000;
    static final int MAX_SEGMENTS = 0x10000;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_THRESHOLD = 63;
    static final int DRAIN_MAX = 16;
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60L;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment segments[];
    final int concurrencyLevel;
    final Equivalence keyEquivalence;
    final transient InternalEntryHelper entryHelper;
    static final WeakValueReference UNSET_WEAK_VALUE_REFERENCE = new WeakValueReference() {

        public DummyInternalEntry getEntry()
        {
            return null;
        }

        public void clear()
        {
        }

        public Object get()
        {
            return null;
        }

        public WeakValueReference copyFor(ReferenceQueue queue, DummyInternalEntry entry)
        {
            return this;
        }

        public volatile WeakValueReference copyFor(ReferenceQueue referencequeue, InternalEntry internalentry)
        {
            return copyFor(referencequeue, (DummyInternalEntry)internalentry);
        }

        public volatile InternalEntry getEntry()
        {
            return getEntry();
        }

    }
;
    transient Set keySet;
    transient Collection values;
    transient Set entrySet;
    private static final long serialVersionUID = 5L;


}
