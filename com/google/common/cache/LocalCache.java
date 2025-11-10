// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalCache.java

package com.google.common.cache;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.*;
import java.io.*;
import java.lang.ref.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.cache:
//            CacheBuilder, RemovalNotification, ReferenceEntry, CacheLoader, 
//            AbstractCache, RemovalListener, Weigher, LoadingCache, 
//            Cache, CacheStats, RemovalCause, ForwardingCache

class LocalCache extends AbstractMap
    implements ConcurrentMap
{
    static class LocalLoadingCache extends LocalManualCache
        implements LoadingCache
    {

        public Object get(Object key)
            throws ExecutionException
        {
            return localCache.getOrLoad(key);
        }

        public Object getUnchecked(Object key)
        {
            try
            {
                return get(key);
            }
            catch(ExecutionException e)
            {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        public ImmutableMap getAll(Iterable keys)
            throws ExecutionException
        {
            return localCache.getAll(keys);
        }

        public void refresh(Object key)
        {
            localCache.refresh(key);
        }

        public final Object apply(Object key)
        {
            return getUnchecked(key);
        }

        Object writeReplace()
        {
            return new LoadingSerializationProxy(localCache);
        }

        private static final long serialVersionUID = 1L;

        LocalLoadingCache(CacheBuilder builder, CacheLoader loader)
        {
            super(new LocalCache(builder, (CacheLoader)Preconditions.checkNotNull(loader)));
        }
    }

    static class LocalManualCache
        implements Cache, Serializable
    {

        public Object getIfPresent(Object key)
        {
            return localCache.getIfPresent(key);
        }

        public Object get(Object key, final Callable valueLoader)
            throws ExecutionException
        {
            Preconditions.checkNotNull(valueLoader);
            return localCache.get(key, new CacheLoader() {

                public Object load(Object key)
                    throws Exception
                {
                    return valueLoader.call();
                }

                final Callable val$valueLoader;
                final LocalManualCache this$0;

                
                {
                    this.this$0 = LocalManualCache.this;
                    valueLoader = callable;
                    super();
                }
            }
);
        }

        public ImmutableMap getAllPresent(Iterable keys)
        {
            return localCache.getAllPresent(keys);
        }

        public void put(Object key, Object value)
        {
            localCache.put(key, value);
        }

        public void putAll(Map m)
        {
            localCache.putAll(m);
        }

        public void invalidate(Object key)
        {
            Preconditions.checkNotNull(key);
            localCache.remove(key);
        }

        public void invalidateAll(Iterable keys)
        {
            localCache.invalidateAll(keys);
        }

        public void invalidateAll()
        {
            localCache.clear();
        }

        public long size()
        {
            return localCache.longSize();
        }

        public ConcurrentMap asMap()
        {
            return localCache;
        }

        public CacheStats stats()
        {
            AbstractCache.SimpleStatsCounter aggregator = new AbstractCache.SimpleStatsCounter();
            aggregator.incrementBy(localCache.globalStatsCounter);
            Segment asegment[] = localCache.segments;
            int i = asegment.length;
            for(int j = 0; j < i; j++)
            {
                Segment segment = asegment[j];
                aggregator.incrementBy(segment.statsCounter);
            }

            return aggregator.snapshot();
        }

        public void cleanUp()
        {
            localCache.cleanUp();
        }

        Object writeReplace()
        {
            return new ManualSerializationProxy(localCache);
        }

        final LocalCache localCache;
        private static final long serialVersionUID = 1L;

        LocalManualCache(CacheBuilder builder)
        {
            this(new LocalCache(builder, null));
        }

        private LocalManualCache(LocalCache localCache)
        {
            this.localCache = localCache;
        }

    }

    static final class LoadingSerializationProxy extends ManualSerializationProxy
        implements LoadingCache, Serializable
    {

        private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException
        {
            in.defaultReadObject();
            CacheBuilder builder = recreateCacheBuilder();
            autoDelegate = builder.build(loader);
        }

        public Object get(Object key)
            throws ExecutionException
        {
            return autoDelegate.get(key);
        }

        public Object getUnchecked(Object key)
        {
            return autoDelegate.getUnchecked(key);
        }

        public ImmutableMap getAll(Iterable keys)
            throws ExecutionException
        {
            return autoDelegate.getAll(keys);
        }

        public final Object apply(Object key)
        {
            return autoDelegate.apply(key);
        }

        public void refresh(Object key)
        {
            autoDelegate.refresh(key);
        }

        private Object readResolve()
        {
            return autoDelegate;
        }

        private static final long serialVersionUID = 1L;
        transient LoadingCache autoDelegate;

        LoadingSerializationProxy(LocalCache cache)
        {
            super(cache);
        }
    }

    static class ManualSerializationProxy extends ForwardingCache
        implements Serializable
    {

        CacheBuilder recreateCacheBuilder()
        {
            CacheBuilder builder = CacheBuilder.newBuilder().setKeyStrength(keyStrength).setValueStrength(valueStrength).keyEquivalence(keyEquivalence).valueEquivalence(valueEquivalence).concurrencyLevel(concurrencyLevel).removalListener(removalListener);
            builder.strictParsing = false;
            if(expireAfterWriteNanos > 0L)
                builder.expireAfterWrite(expireAfterWriteNanos, TimeUnit.NANOSECONDS);
            if(expireAfterAccessNanos > 0L)
                builder.expireAfterAccess(expireAfterAccessNanos, TimeUnit.NANOSECONDS);
            if(weigher != CacheBuilder.OneWeigher.INSTANCE)
            {
                builder.weigher(weigher);
                if(maxWeight != -1L)
                    builder.maximumWeight(maxWeight);
            } else
            if(maxWeight != -1L)
                builder.maximumSize(maxWeight);
            if(ticker != null)
                builder.ticker(ticker);
            return builder;
        }

        private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException
        {
            in.defaultReadObject();
            CacheBuilder builder = recreateCacheBuilder();
            _flddelegate = builder.build();
        }

        private Object readResolve()
        {
            return _flddelegate;
        }

        protected Cache _mthdelegate()
        {
            return _flddelegate;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private static final long serialVersionUID = 1L;
        final Strength keyStrength;
        final Strength valueStrength;
        final Equivalence keyEquivalence;
        final Equivalence valueEquivalence;
        final long expireAfterWriteNanos;
        final long expireAfterAccessNanos;
        final long maxWeight;
        final Weigher weigher;
        final int concurrencyLevel;
        final RemovalListener removalListener;
        final Ticker ticker;
        final CacheLoader loader;
        transient Cache _flddelegate;

        ManualSerializationProxy(LocalCache cache)
        {
            this(cache.keyStrength, cache.valueStrength, cache.keyEquivalence, cache.valueEquivalence, cache.expireAfterWriteNanos, cache.expireAfterAccessNanos, cache.maxWeight, cache.weigher, cache.concurrencyLevel, cache.removalListener, cache.ticker, cache.defaultLoader);
        }

        private ManualSerializationProxy(Strength keyStrength, Strength valueStrength, Equivalence keyEquivalence, Equivalence valueEquivalence, long expireAfterWriteNanos, long expireAfterAccessNanos, long maxWeight, Weigher weigher, int concurrencyLevel, RemovalListener removalListener, Ticker ticker, 
                CacheLoader loader)
        {
            this.keyStrength = keyStrength;
            this.valueStrength = valueStrength;
            this.keyEquivalence = keyEquivalence;
            this.valueEquivalence = valueEquivalence;
            this.expireAfterWriteNanos = expireAfterWriteNanos;
            this.expireAfterAccessNanos = expireAfterAccessNanos;
            this.maxWeight = maxWeight;
            this.weigher = weigher;
            this.concurrencyLevel = concurrencyLevel;
            this.removalListener = removalListener;
            this.ticker = ticker != Ticker.systemTicker() && ticker != CacheBuilder.NULL_TICKER ? ticker : null;
            this.loader = loader;
        }
    }

    final class EntrySet extends AbstractCacheSet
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
                return v != null && valueEquivalence.equivalent(e.getValue(), v);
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
                return key != null && LocalCache.this.remove(key, e.getValue());
            }
        }

        final LocalCache this$0;

        EntrySet(ConcurrentMap map)
        {
            this.this$0 = LocalCache.this;
            super(map);
        }
    }

    final class Values extends AbstractCollection
    {

        public int size()
        {
            return map.size();
        }

        public boolean isEmpty()
        {
            return map.isEmpty();
        }

        public void clear()
        {
            map.clear();
        }

        public Iterator iterator()
        {
            return new ValueIterator();
        }

        public boolean contains(Object o)
        {
            return map.containsValue(o);
        }

        public Object[] toArray()
        {
            return LocalCache.toArrayList(this).toArray();
        }

        public Object[] toArray(Object a[])
        {
            return LocalCache.toArrayList(this).toArray(a);
        }

        private final ConcurrentMap map;
        final LocalCache this$0;

        Values(ConcurrentMap map)
        {
            this.this$0 = LocalCache.this;
            super();
            this.map = map;
        }
    }

    final class KeySet extends AbstractCacheSet
    {

        public Iterator iterator()
        {
            return new KeyIterator();
        }

        public boolean contains(Object o)
        {
            return map.containsKey(o);
        }

        public boolean remove(Object o)
        {
            return map.remove(o) != null;
        }

        final LocalCache this$0;

        KeySet(ConcurrentMap map)
        {
            this.this$0 = LocalCache.this;
            super(map);
        }
    }

    abstract class AbstractCacheSet extends AbstractSet
    {

        public int size()
        {
            return map.size();
        }

        public boolean isEmpty()
        {
            return map.isEmpty();
        }

        public void clear()
        {
            map.clear();
        }

        public Object[] toArray()
        {
            return LocalCache.toArrayList(this).toArray();
        }

        public Object[] toArray(Object a[])
        {
            return LocalCache.toArrayList(this).toArray(a);
        }

        final ConcurrentMap map;
        final LocalCache this$0;

        AbstractCacheSet(ConcurrentMap map)
        {
            this.this$0 = LocalCache.this;
            super();
            this.map = map;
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

        final LocalCache this$0;

        EntryIterator()
        {
            this.this$0 = LocalCache.this;
            super();
        }
    }

    final class WriteThroughEntry
        implements java.util.Map.Entry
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

        public String toString()
        {
            return (new StringBuilder()).append(getKey()).append("=").append(getValue()).toString();
        }

        final Object key;
        Object value;
        final LocalCache this$0;

        WriteThroughEntry(Object key, Object value)
        {
            this.this$0 = LocalCache.this;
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

        final LocalCache this$0;

        ValueIterator()
        {
            this.this$0 = LocalCache.this;
            super();
        }
    }

    final class KeyIterator extends HashIterator
    {

        public Object next()
        {
            return nextEntry().getKey();
        }

        final LocalCache this$0;

        KeyIterator()
        {
            this.this$0 = LocalCache.this;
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
                if((nextEntry = (ReferenceEntry)currentTable.get(nextTableIndex--)) != null && (advanceTo(nextEntry) || nextInChain()))
                    return true;
            return false;
        }

        boolean advanceTo(ReferenceEntry entry)
        {
            boolean flag;
            long now = ticker.read();
            Object key = entry.getKey();
            Object value = getLiveValue(entry, now);
            if(value == null)
                break MISSING_BLOCK_LABEL_67;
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
            Preconditions.checkState(lastReturned != null);
            LocalCache.this.remove(lastReturned.getKey());
            lastReturned = null;
        }

        int nextSegmentIndex;
        int nextTableIndex;
        Segment currentSegment;
        AtomicReferenceArray currentTable;
        ReferenceEntry nextEntry;
        WriteThroughEntry nextExternal;
        WriteThroughEntry lastReturned;
        final LocalCache this$0;

        HashIterator()
        {
            this.this$0 = LocalCache.this;
            super();
            nextSegmentIndex = segments.length - 1;
            nextTableIndex = -1;
            advance();
        }
    }

    static final class AccessQueue extends AbstractQueue
    {

        public boolean offer(ReferenceEntry entry)
        {
            LocalCache.connectAccessOrder(entry.getPreviousInAccessQueue(), entry.getNextInAccessQueue());
            LocalCache.connectAccessOrder(head.getPreviousInAccessQueue(), entry);
            LocalCache.connectAccessOrder(entry, head);
            return true;
        }

        public ReferenceEntry peek()
        {
            ReferenceEntry next = head.getNextInAccessQueue();
            return next != head ? next : null;
        }

        public ReferenceEntry poll()
        {
            ReferenceEntry next = head.getNextInAccessQueue();
            if(next == head)
            {
                return null;
            } else
            {
                remove(next);
                return next;
            }
        }

        public boolean remove(Object o)
        {
            ReferenceEntry e = (ReferenceEntry)o;
            ReferenceEntry previous = e.getPreviousInAccessQueue();
            ReferenceEntry next = e.getNextInAccessQueue();
            LocalCache.connectAccessOrder(previous, next);
            LocalCache.nullifyAccessOrder(e);
            return next != NullEntry.INSTANCE;
        }

        public boolean contains(Object o)
        {
            ReferenceEntry e = (ReferenceEntry)o;
            return e.getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        public boolean isEmpty()
        {
            return head.getNextInAccessQueue() == head;
        }

        public int size()
        {
            int size = 0;
            for(ReferenceEntry e = head.getNextInAccessQueue(); e != head; e = e.getNextInAccessQueue())
                size++;

            return size;
        }

        public void clear()
        {
            ReferenceEntry next;
            for(ReferenceEntry e = head.getNextInAccessQueue(); e != head; e = next)
            {
                next = e.getNextInAccessQueue();
                LocalCache.nullifyAccessOrder(e);
            }

            head.setNextInAccessQueue(head);
            head.setPreviousInAccessQueue(head);
        }

        public Iterator iterator()
        {
            return new AbstractSequentialIterator(peek()) {

                protected ReferenceEntry computeNext(ReferenceEntry previous)
                {
                    ReferenceEntry next = previous.getNextInAccessQueue();
                    return next != head ? next : null;
                }

                protected volatile Object computeNext(Object obj)
                {
                    return computeNext((ReferenceEntry)obj);
                }

                final AccessQueue this$0;

                
                {
                    this.this$0 = AccessQueue.this;
                    super(firstOrNull);
                }
            }
;
        }

        public volatile Object peek()
        {
            return peek();
        }

        public volatile Object poll()
        {
            return poll();
        }

        public volatile boolean offer(Object obj)
        {
            return offer((ReferenceEntry)obj);
        }

        final ReferenceEntry head = new AbstractReferenceEntry() {

            public long getAccessTime()
            {
                return 0x7fffffffffffffffL;
            }

            public void setAccessTime(long l)
            {
            }

            public ReferenceEntry getNextInAccessQueue()
            {
                return nextAccess;
            }

            public void setNextInAccessQueue(ReferenceEntry next)
            {
                nextAccess = next;
            }

            public ReferenceEntry getPreviousInAccessQueue()
            {
                return previousAccess;
            }

            public void setPreviousInAccessQueue(ReferenceEntry previous)
            {
                previousAccess = previous;
            }

            ReferenceEntry nextAccess;
            ReferenceEntry previousAccess;
            final AccessQueue this$0;

                
                {
                    this.this$0 = AccessQueue.this;
                    super();
                    nextAccess = this;
                    previousAccess = this;
                }
        }
;

        AccessQueue()
        {
        }
    }

    static final class WriteQueue extends AbstractQueue
    {

        public boolean offer(ReferenceEntry entry)
        {
            LocalCache.connectWriteOrder(entry.getPreviousInWriteQueue(), entry.getNextInWriteQueue());
            LocalCache.connectWriteOrder(head.getPreviousInWriteQueue(), entry);
            LocalCache.connectWriteOrder(entry, head);
            return true;
        }

        public ReferenceEntry peek()
        {
            ReferenceEntry next = head.getNextInWriteQueue();
            return next != head ? next : null;
        }

        public ReferenceEntry poll()
        {
            ReferenceEntry next = head.getNextInWriteQueue();
            if(next == head)
            {
                return null;
            } else
            {
                remove(next);
                return next;
            }
        }

        public boolean remove(Object o)
        {
            ReferenceEntry e = (ReferenceEntry)o;
            ReferenceEntry previous = e.getPreviousInWriteQueue();
            ReferenceEntry next = e.getNextInWriteQueue();
            LocalCache.connectWriteOrder(previous, next);
            LocalCache.nullifyWriteOrder(e);
            return next != NullEntry.INSTANCE;
        }

        public boolean contains(Object o)
        {
            ReferenceEntry e = (ReferenceEntry)o;
            return e.getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        public boolean isEmpty()
        {
            return head.getNextInWriteQueue() == head;
        }

        public int size()
        {
            int size = 0;
            for(ReferenceEntry e = head.getNextInWriteQueue(); e != head; e = e.getNextInWriteQueue())
                size++;

            return size;
        }

        public void clear()
        {
            ReferenceEntry next;
            for(ReferenceEntry e = head.getNextInWriteQueue(); e != head; e = next)
            {
                next = e.getNextInWriteQueue();
                LocalCache.nullifyWriteOrder(e);
            }

            head.setNextInWriteQueue(head);
            head.setPreviousInWriteQueue(head);
        }

        public Iterator iterator()
        {
            return new AbstractSequentialIterator(peek()) {

                protected ReferenceEntry computeNext(ReferenceEntry previous)
                {
                    ReferenceEntry next = previous.getNextInWriteQueue();
                    return next != head ? next : null;
                }

                protected volatile Object computeNext(Object obj)
                {
                    return computeNext((ReferenceEntry)obj);
                }

                final WriteQueue this$0;

                
                {
                    this.this$0 = WriteQueue.this;
                    super(firstOrNull);
                }
            }
;
        }

        public volatile Object peek()
        {
            return peek();
        }

        public volatile Object poll()
        {
            return poll();
        }

        public volatile boolean offer(Object obj)
        {
            return offer((ReferenceEntry)obj);
        }

        final ReferenceEntry head = new AbstractReferenceEntry() {

            public long getWriteTime()
            {
                return 0x7fffffffffffffffL;
            }

            public void setWriteTime(long l)
            {
            }

            public ReferenceEntry getNextInWriteQueue()
            {
                return nextWrite;
            }

            public void setNextInWriteQueue(ReferenceEntry next)
            {
                nextWrite = next;
            }

            public ReferenceEntry getPreviousInWriteQueue()
            {
                return previousWrite;
            }

            public void setPreviousInWriteQueue(ReferenceEntry previous)
            {
                previousWrite = previous;
            }

            ReferenceEntry nextWrite;
            ReferenceEntry previousWrite;
            final WriteQueue this$0;

                
                {
                    this.this$0 = WriteQueue.this;
                    super();
                    nextWrite = this;
                    previousWrite = this;
                }
        }
;

        WriteQueue()
        {
        }
    }

    static class LoadingValueReference
        implements ValueReference
    {

        public boolean isLoading()
        {
            return true;
        }

        public boolean isActive()
        {
            return oldValue.isActive();
        }

        public int getWeight()
        {
            return oldValue.getWeight();
        }

        public boolean set(Object newValue)
        {
            return futureValue.set(newValue);
        }

        public boolean setException(Throwable t)
        {
            return futureValue.setException(t);
        }

        private ListenableFuture fullyFailedFuture(Throwable t)
        {
            return Futures.immediateFailedFuture(t);
        }

        public void notifyNewValue(Object newValue)
        {
            if(newValue != null)
                set(newValue);
            else
                oldValue = LocalCache.unset();
        }

        public ListenableFuture loadFuture(Object key, CacheLoader loader)
        {
            Object previousValue;
            ListenableFuture newValue;
            try
            {
                stopwatch.start();
                previousValue = oldValue.get();
                if(previousValue == null)
                {
                    newValue = ((ListenableFuture) (loader.load(key)));
                    return ((ListenableFuture) (set(newValue) ? futureValue : Futures.immediateFuture(newValue)));
                }
            }
            catch(Throwable t)
            {
                ListenableFuture result = ((ListenableFuture) (setException(t) ? ((ListenableFuture) (futureValue)) : fullyFailedFuture(t)));
                if(t instanceof InterruptedException)
                    Thread.currentThread().interrupt();
                return result;
            }
            newValue = loader.reload(key, previousValue);
            if(newValue == null)
                return Futures.immediateFuture(null);
            return Futures.transform(newValue, new Function() {

                public Object apply(Object newValue)
                {
                    set(newValue);
                    return newValue;
                }

                final LoadingValueReference this$0;

                
                {
                    this.this$0 = LoadingValueReference.this;
                    super();
                }
            }
, MoreExecutors.directExecutor());
        }

        public long elapsedNanos()
        {
            return stopwatch.elapsed(TimeUnit.NANOSECONDS);
        }

        public Object waitForValue()
            throws ExecutionException
        {
            return Uninterruptibles.getUninterruptibly(futureValue);
        }

        public Object get()
        {
            return oldValue.get();
        }

        public ValueReference getOldValue()
        {
            return oldValue;
        }

        public ReferenceEntry getEntry()
        {
            return null;
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return this;
        }

        volatile ValueReference oldValue;
        final SettableFuture futureValue;
        final Stopwatch stopwatch;

        public LoadingValueReference()
        {
            this(LocalCache.unset());
        }

        public LoadingValueReference(ValueReference oldValue)
        {
            futureValue = SettableFuture.create();
            stopwatch = Stopwatch.createUnstarted();
            this.oldValue = oldValue;
        }
    }

    static class Segment extends ReentrantLock
    {

        AtomicReferenceArray newEntryArray(int size)
        {
            return new AtomicReferenceArray(size);
        }

        void initTable(AtomicReferenceArray newTable)
        {
            threshold = (newTable.length() * 3) / 4;
            if(!map.customWeigher() && (long)threshold == maxSegmentWeight)
                threshold++;
            table = newTable;
        }

        ReferenceEntry newEntry(Object key, int hash, ReferenceEntry next)
        {
            return map.entryFactory.newEntry(this, Preconditions.checkNotNull(key), hash, next);
        }

        ReferenceEntry copyEntry(ReferenceEntry original, ReferenceEntry newNext)
        {
            if(original.getKey() == null)
                return null;
            ValueReference valueReference = original.getValueReference();
            Object value = valueReference.get();
            if(value == null && valueReference.isActive())
            {
                return null;
            } else
            {
                ReferenceEntry newEntry = map.entryFactory.copyEntry(this, original, newNext);
                newEntry.setValueReference(valueReference.copyFor(valueReferenceQueue, value, newEntry));
                return newEntry;
            }
        }

        void setValue(ReferenceEntry entry, Object key, Object value, long now)
        {
            ValueReference previous = entry.getValueReference();
            int weight = map.weigher.weigh(key, value);
            Preconditions.checkState(weight >= 0, "Weights must be non-negative");
            ValueReference valueReference = map.valueStrength.referenceValue(this, entry, value, weight);
            entry.setValueReference(valueReference);
            recordWrite(entry, weight, now);
            previous.notifyNewValue(value);
        }

        Object get(Object key, int hash, CacheLoader loader)
            throws ExecutionException
        {
            Preconditions.checkNotNull(key);
            Preconditions.checkNotNull(loader);
            ReferenceEntry e;
            Object obj1;
            if(count == 0)
                break MISSING_BLOCK_LABEL_134;
            e = getEntry(key, hash);
            if(e == null)
                break MISSING_BLOCK_LABEL_134;
            long now = map.ticker.read();
            Object value = getLiveValue(e, now);
            if(value == null)
                break MISSING_BLOCK_LABEL_97;
            recordRead(e, now);
            statsCounter.recordHits(1);
            obj1 = scheduleRefresh(e, key, hash, value, now, loader);
            postReadCleanup();
            return obj1;
            Object obj2;
            ValueReference valueReference = e.getValueReference();
            if(!valueReference.isLoading())
                break MISSING_BLOCK_LABEL_134;
            obj2 = waitForLoadingValue(e, key, valueReference);
            postReadCleanup();
            return obj2;
            Object obj;
            try
            {
                obj = lockedGetOrLoad(key, hash, loader);
            }
            catch(ExecutionException ee)
            {
                Throwable cause = ee.getCause();
                if(cause instanceof Error)
                    throw new ExecutionError((Error)cause);
                if(cause instanceof RuntimeException)
                    throw new UncheckedExecutionException(cause);
                else
                    throw ee;
            }
            postReadCleanup();
            return obj;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        Object get(Object key, int hash)
        {
            long now;
            ReferenceEntry e;
            Object obj1;
            if(count == 0)
                break MISSING_BLOCK_LABEL_105;
            now = map.ticker.read();
            e = getLiveEntry(key, hash, now);
            if(e != null)
                break MISSING_BLOCK_LABEL_42;
            obj1 = null;
            postReadCleanup();
            return obj1;
            Object obj2;
            Object value = e.getValueReference().get();
            if(value == null)
                break MISSING_BLOCK_LABEL_101;
            recordRead(e, now);
            obj2 = scheduleRefresh(e, e.getKey(), hash, value, now, map.defaultLoader);
            postReadCleanup();
            return obj2;
            tryDrainReferenceQueues();
            Object obj = null;
            postReadCleanup();
            return obj;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        Object lockedGetOrLoad(Object key, int hash, CacheLoader loader)
            throws ExecutionException
        {
            ValueReference valueReference;
            LoadingValueReference loadingValueReference;
            boolean createNewEntry;
            valueReference = null;
            loadingValueReference = null;
            createNewEntry = true;
            lock();
            ReferenceEntry e;
            long now;
            int newCount;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            now = map.ticker.read();
            preWriteCleanup(now);
            newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L6:
            Object entryKey;
            Object value;
            if(e == null)
                break MISSING_BLOCK_LABEL_293;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_281;
            valueReference = e.getValueReference();
            if(valueReference.isLoading())
            {
                createNewEntry = false;
                break MISSING_BLOCK_LABEL_293;
            }
            value = valueReference.get();
            if(value != null) goto _L2; else goto _L1
_L1:
            enqueueNotification(entryKey, hash, value, valueReference.getWeight(), RemovalCause.COLLECTED);
              goto _L3
_L2:
            if(!map.isExpired(e, now)) goto _L5; else goto _L4
_L4:
            enqueueNotification(entryKey, hash, value, valueReference.getWeight(), RemovalCause.EXPIRED);
              goto _L3
_L5:
            Object obj1;
            recordLockedRead(e, now);
            statsCounter.recordHits(1);
            obj1 = value;
            unlock();
            postWriteCleanup();
            return obj1;
_L3:
            writeQueue.remove(e);
            accessQueue.remove(e);
            count = newCount;
            break MISSING_BLOCK_LABEL_293;
            e = e.getNext();
              goto _L6
            if(createNewEntry)
            {
                loadingValueReference = new LoadingValueReference();
                if(e == null)
                {
                    e = newEntry(key, hash, first);
                    e.setValueReference(loadingValueReference);
                    table.set(index, e);
                } else
                {
                    e.setValueReference(loadingValueReference);
                }
            }
            unlock();
            postWriteCleanup();
            break MISSING_BLOCK_LABEL_376;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
            if(!createNewEntry)
                break MISSING_BLOCK_LABEL_437;
            Object obj;
            synchronized(e)
            {
                obj = loadSync(key, hash, loadingValueReference, loader);
            }
            statsCounter.recordMisses(1);
            return obj;
            Exception exception2;
            exception2;
            statsCounter.recordMisses(1);
            throw exception2;
            return waitForLoadingValue(e, key, valueReference);
        }

        Object waitForLoadingValue(ReferenceEntry e, Object key, ValueReference valueReference)
            throws ExecutionException
        {
            if(!valueReference.isLoading())
                throw new AssertionError();
            Preconditions.checkState(!Thread.holdsLock(e), "Recursive load of: %s", key);
            Object obj;
            Object value = valueReference.waitForValue();
            if(value == null)
                throw new CacheLoader.InvalidCacheLoadException((new StringBuilder()).append("CacheLoader returned null for key ").append(key).append(".").toString());
            long now = map.ticker.read();
            recordRead(e, now);
            obj = value;
            statsCounter.recordMisses(1);
            return obj;
            Exception exception;
            exception;
            statsCounter.recordMisses(1);
            throw exception;
        }

        Object loadSync(Object key, int hash, LoadingValueReference loadingValueReference, CacheLoader loader)
            throws ExecutionException
        {
            ListenableFuture loadingFuture = loadingValueReference.loadFuture(key, loader);
            return getAndRecordStats(key, hash, loadingValueReference, loadingFuture);
        }

        ListenableFuture loadAsync(final Object key, final int hash, final LoadingValueReference loadingValueReference, CacheLoader loader)
        {
            final ListenableFuture loadingFuture = loadingValueReference.loadFuture(key, loader);
            loadingFuture.addListener(new Runnable() {

                public void run()
                {
                    try
                    {
                        getAndRecordStats(key, hash, loadingValueReference, loadingFuture);
                    }
                    catch(Throwable t)
                    {
                        LocalCache.logger.log(Level.WARNING, "Exception thrown during refresh", t);
                        loadingValueReference.setException(t);
                    }
                }

                final Object val$key;
                final int val$hash;
                final LoadingValueReference val$loadingValueReference;
                final ListenableFuture val$loadingFuture;
                final Segment this$0;

                
                {
                    this.this$0 = Segment.this;
                    key = obj;
                    hash = i;
                    loadingValueReference = loadingvaluereference;
                    loadingFuture = listenablefuture;
                    super();
                }
            }
, MoreExecutors.directExecutor());
            return loadingFuture;
        }

        Object getAndRecordStats(Object key, int hash, LoadingValueReference loadingValueReference, ListenableFuture newValue)
            throws ExecutionException
        {
            Object value = null;
            Object obj;
            value = Uninterruptibles.getUninterruptibly(newValue);
            if(value == null)
                throw new CacheLoader.InvalidCacheLoadException((new StringBuilder()).append("CacheLoader returned null for key ").append(key).append(".").toString());
            statsCounter.recordLoadSuccess(loadingValueReference.elapsedNanos());
            storeLoadedValue(key, hash, loadingValueReference, value);
            obj = value;
            if(value == null)
            {
                statsCounter.recordLoadException(loadingValueReference.elapsedNanos());
                removeLoadingValue(key, hash, loadingValueReference);
            }
            return obj;
            Exception exception;
            exception;
            if(value == null)
            {
                statsCounter.recordLoadException(loadingValueReference.elapsedNanos());
                removeLoadingValue(key, hash, loadingValueReference);
            }
            throw exception;
        }

        Object scheduleRefresh(ReferenceEntry entry, Object key, int hash, Object oldValue, long now, CacheLoader loader)
        {
            if(map.refreshes() && now - entry.getWriteTime() > map.refreshNanos && !entry.getValueReference().isLoading())
            {
                Object newValue = refresh(key, hash, loader, true);
                if(newValue != null)
                    return newValue;
            }
            return oldValue;
        }

        Object refresh(Object key, int hash, CacheLoader loader, boolean checkTime)
        {
            LoadingValueReference loadingValueReference = insertLoadingValueReference(key, hash, checkTime);
            if(loadingValueReference == null)
                return null;
            ListenableFuture result = loadAsync(key, hash, loadingValueReference, loader);
            if(result.isDone())
                try
                {
                    return Uninterruptibles.getUninterruptibly(result);
                }
                catch(Throwable throwable) { }
            return null;
        }

        LoadingValueReference insertLoadingValueReference(Object key, int hash, boolean checkTime)
        {
            ReferenceEntry e;
            e = null;
            lock();
            long now;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            now = map.ticker.read();
            preWriteCleanup(now);
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            ValueReference valueReference;
            if(e == null)
                break MISSING_BLOCK_LABEL_219;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_207;
            valueReference = e.getValueReference();
            if(!valueReference.isLoading() && (!checkTime || now - e.getWriteTime() >= map.refreshNanos)) goto _L2; else goto _L1
_L1:
            LoadingValueReference loadingvaluereference = null;
            unlock();
            postWriteCleanup();
            return loadingvaluereference;
_L2:
            LoadingValueReference loadingvaluereference1;
            modCount++;
            LoadingValueReference loadingValueReference = new LoadingValueReference(valueReference);
            e.setValueReference(loadingValueReference);
            loadingvaluereference1 = loadingValueReference;
            unlock();
            postWriteCleanup();
            return loadingvaluereference1;
            e = e.getNext();
              goto _L3
            modCount++;
            LoadingValueReference loadingValueReference = new LoadingValueReference();
            e = newEntry(key, hash, first);
            e.setValueReference(loadingValueReference);
            table.set(index, e);
            valueReference = loadingValueReference;
            unlock();
            postWriteCleanup();
            return valueReference;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        void tryDrainReferenceQueues()
        {
            if(!tryLock())
                break MISSING_BLOCK_LABEL_25;
            drainReferenceQueues();
            unlock();
            break MISSING_BLOCK_LABEL_25;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void drainReferenceQueues()
        {
            if(map.usesKeyReferences())
                drainKeyReferenceQueue();
            if(map.usesValueReferences())
                drainValueReferenceQueue();
        }

        void drainKeyReferenceQueue()
        {
            int i = 0;
            do
            {
                Reference ref;
                if((ref = keyReferenceQueue.poll()) == null)
                    break;
                ReferenceEntry entry = (ReferenceEntry)ref;
                map.reclaimKey(entry);
            } while(++i != 16);
        }

        void drainValueReferenceQueue()
        {
            int i = 0;
            do
            {
                Reference ref;
                if((ref = valueReferenceQueue.poll()) == null)
                    break;
                ValueReference valueReference = (ValueReference)ref;
                map.reclaimValue(valueReference);
            } while(++i != 16);
        }

        void clearReferenceQueues()
        {
            if(map.usesKeyReferences())
                clearKeyReferenceQueue();
            if(map.usesValueReferences())
                clearValueReferenceQueue();
        }

        void clearKeyReferenceQueue()
        {
            while(keyReferenceQueue.poll() != null) ;
        }

        void clearValueReferenceQueue()
        {
            while(valueReferenceQueue.poll() != null) ;
        }

        void recordRead(ReferenceEntry entry, long now)
        {
            if(map.recordsAccess())
                entry.setAccessTime(now);
            recencyQueue.add(entry);
        }

        void recordLockedRead(ReferenceEntry entry, long now)
        {
            if(map.recordsAccess())
                entry.setAccessTime(now);
            accessQueue.add(entry);
        }

        void recordWrite(ReferenceEntry entry, int weight, long now)
        {
            drainRecencyQueue();
            totalWeight += weight;
            if(map.recordsAccess())
                entry.setAccessTime(now);
            if(map.recordsWrite())
                entry.setWriteTime(now);
            accessQueue.add(entry);
            writeQueue.add(entry);
        }

        void drainRecencyQueue()
        {
            do
            {
                ReferenceEntry e;
                if((e = (ReferenceEntry)recencyQueue.poll()) == null)
                    break;
                if(accessQueue.contains(e))
                    accessQueue.add(e);
            } while(true);
        }

        void tryExpireEntries(long now)
        {
            if(!tryLock())
                break MISSING_BLOCK_LABEL_26;
            expireEntries(now);
            unlock();
            break MISSING_BLOCK_LABEL_26;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void expireEntries(long now)
        {
            drainRecencyQueue();
            ReferenceEntry e;
            while((e = (ReferenceEntry)writeQueue.peek()) != null && map.isExpired(e, now)) 
                if(!removeEntry(e, e.getHash(), RemovalCause.EXPIRED))
                    throw new AssertionError();
            while((e = (ReferenceEntry)accessQueue.peek()) != null && map.isExpired(e, now)) 
                if(!removeEntry(e, e.getHash(), RemovalCause.EXPIRED))
                    throw new AssertionError();
        }

        void enqueueNotification(Object key, int hash, Object value, int weight, RemovalCause cause)
        {
            totalWeight -= weight;
            if(cause.wasEvicted())
                statsCounter.recordEviction();
            if(map.removalNotificationQueue != LocalCache.DISCARDING_QUEUE)
            {
                RemovalNotification notification = RemovalNotification.create(key, value, cause);
                map.removalNotificationQueue.offer(notification);
            }
        }

        void evictEntries(ReferenceEntry newest)
        {
            if(!map.evictsBySize())
                return;
            drainRecencyQueue();
            if((long)newest.getValueReference().getWeight() > maxSegmentWeight && !removeEntry(newest, newest.getHash(), RemovalCause.SIZE))
                throw new AssertionError();
            while(totalWeight > maxSegmentWeight) 
            {
                ReferenceEntry e = getNextEvictable();
                if(!removeEntry(e, e.getHash(), RemovalCause.SIZE))
                    throw new AssertionError();
            }
        }

        ReferenceEntry getNextEvictable()
        {
            for(Iterator iterator = accessQueue.iterator(); iterator.hasNext();)
            {
                ReferenceEntry e = (ReferenceEntry)iterator.next();
                int weight = e.getValueReference().getWeight();
                if(weight > 0)
                    return e;
            }

            throw new AssertionError();
        }

        ReferenceEntry getFirst(int hash)
        {
            AtomicReferenceArray table = this.table;
            return (ReferenceEntry)table.get(hash & table.length() - 1);
        }

        ReferenceEntry getEntry(Object key, int hash)
        {
            for(ReferenceEntry e = getFirst(hash); e != null; e = e.getNext())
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

            return null;
        }

        ReferenceEntry getLiveEntry(Object key, int hash, long now)
        {
            ReferenceEntry e = getEntry(key, hash);
            if(e == null)
                return null;
            if(map.isExpired(e, now))
            {
                tryExpireEntries(now);
                return null;
            } else
            {
                return e;
            }
        }

        Object getLiveValue(ReferenceEntry entry, long now)
        {
            if(entry.getKey() == null)
            {
                tryDrainReferenceQueues();
                return null;
            }
            Object value = entry.getValueReference().get();
            if(value == null)
            {
                tryDrainReferenceQueues();
                return null;
            }
            if(map.isExpired(entry, now))
            {
                tryExpireEntries(now);
                return null;
            } else
            {
                return value;
            }
        }

        boolean containsKey(Object key, int hash)
        {
            ReferenceEntry e;
            boolean flag1;
            if(count == 0)
                break MISSING_BLOCK_LABEL_71;
            long now = map.ticker.read();
            e = getLiveEntry(key, hash, now);
            if(e != null)
                break MISSING_BLOCK_LABEL_42;
            flag1 = false;
            postReadCleanup();
            return flag1;
            flag1 = e.getValueReference().get() != null;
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
            long now;
            AtomicReferenceArray table;
            int length;
            int i;
            if(count == 0)
                break MISSING_BLOCK_LABEL_119;
            now = map.ticker.read();
            table = this.table;
            length = table.length();
            i = 0;
_L4:
            ReferenceEntry e;
            if(i >= length)
                break MISSING_BLOCK_LABEL_119;
            e = (ReferenceEntry)table.get(i);
_L3:
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_113;
            entryValue = getLiveValue(e, now);
            if(entryValue == null || !map.valueEquivalence.equivalent(value, entryValue)) goto _L2; else goto _L1
_L1:
            boolean flag = true;
            postReadCleanup();
            return flag;
_L2:
            e = e.getNext();
              goto _L3
            i++;
              goto _L4
            now = 0;
            postReadCleanup();
            return now;
            Exception exception;
            exception;
            postReadCleanup();
            throw exception;
        }

        Object put(Object key, int hash, Object value, boolean onlyIfAbsent)
        {
            lock();
            long now;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            now = map.ticker.read();
            preWriteCleanup(now);
            int newCount = count + 1;
            if(newCount > threshold)
            {
                expand();
                newCount = count + 1;
            }
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_353;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_341;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            Object obj1;
            modCount++;
            int newCount;
            if(valueReference.isActive())
            {
                enqueueNotification(key, hash, entryValue, valueReference.getWeight(), RemovalCause.COLLECTED);
                setValue(e, key, value, now);
                newCount = count;
            } else
            {
                setValue(e, key, value, now);
                newCount = count + 1;
            }
            count = newCount;
            evictEntries(e);
            obj1 = null;
            unlock();
            postWriteCleanup();
            return obj1;
_L2:
            if(!onlyIfAbsent)
                break MISSING_BLOCK_LABEL_282;
            recordLockedRead(e, now);
            obj1 = entryValue;
            unlock();
            postWriteCleanup();
            return obj1;
            modCount++;
            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), RemovalCause.REPLACED);
            setValue(e, key, value, now);
            evictEntries(e);
            obj1 = entryValue;
            unlock();
            postWriteCleanup();
            return obj1;
            e = e.getNext();
              goto _L3
            Object obj;
            modCount++;
            ReferenceEntry newEntry = newEntry(key, hash, first);
            setValue(newEntry, key, value, now);
            table.set(index, newEntry);
            int newCount = count + 1;
            count = newCount;
            evictEntries(newEntry);
            obj = null;
            unlock();
            postWriteCleanup();
            return obj;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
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
                ReferenceEntry head = (ReferenceEntry)oldTable.get(oldIndex);
                if(head == null)
                    continue;
                ReferenceEntry next = head.getNext();
                int headIndex = head.getHash() & newMask;
                if(next == null)
                {
                    newTable.set(headIndex, head);
                    continue;
                }
                ReferenceEntry tail = head;
                int tailIndex = headIndex;
                for(ReferenceEntry e = next; e != null; e = e.getNext())
                {
                    int newIndex = e.getHash() & newMask;
                    if(newIndex != tailIndex)
                    {
                        tailIndex = newIndex;
                        tail = e;
                    }
                }

                newTable.set(tailIndex, tail);
                for(ReferenceEntry e = head; e != tail; e = e.getNext())
                {
                    int newIndex = e.getHash() & newMask;
                    ReferenceEntry newNext = (ReferenceEntry)newTable.get(newIndex);
                    ReferenceEntry newFirst = copyEntry(e, newNext);
                    if(newFirst != null)
                    {
                        newTable.set(newIndex, newFirst);
                    } else
                    {
                        removeCollectedEntry(e);
                        newCount--;
                    }
                }

            }

            table = newTable;
            count = newCount;
        }

        boolean replace(Object key, int hash, Object oldValue, Object newValue)
        {
            lock();
            long now;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            now = map.ticker.read();
            preWriteCleanup(now);
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            Object entryKey;
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_318;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_306;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            boolean flag1;
            if(valueReference.isActive())
            {
                int newCount = count - 1;
                modCount++;
                ReferenceEntry newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, RemovalCause.COLLECTED);
                newCount = count - 1;
                table.set(index, newFirst);
                count = newCount;
            }
            flag1 = false;
            unlock();
            postWriteCleanup();
            return flag1;
_L2:
            if(!map.valueEquivalence.equivalent(oldValue, entryValue))
                break MISSING_BLOCK_LABEL_284;
            modCount++;
            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), RemovalCause.REPLACED);
            setValue(e, key, newValue, now);
            evictEntries(e);
            flag1 = true;
            unlock();
            postWriteCleanup();
            return flag1;
            recordLockedRead(e, now);
            flag1 = false;
            unlock();
            postWriteCleanup();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        Object replace(Object key, int hash, Object newValue)
        {
            lock();
            long now;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            now = map.ticker.read();
            preWriteCleanup(now);
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            Object entryKey;
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_280;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_268;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(entryValue != null) goto _L2; else goto _L1
_L1:
            Object obj;
            if(valueReference.isActive())
            {
                int newCount = count - 1;
                modCount++;
                ReferenceEntry newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, RemovalCause.COLLECTED);
                newCount = count - 1;
                table.set(index, newFirst);
                count = newCount;
            }
            obj = null;
            unlock();
            postWriteCleanup();
            return obj;
_L2:
            modCount++;
            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), RemovalCause.REPLACED);
            setValue(e, key, newValue, now);
            evictEntries(e);
            obj = entryValue;
            unlock();
            postWriteCleanup();
            return obj;
            e = e.getNext();
              goto _L3
            e = null;
            unlock();
            postWriteCleanup();
            return e;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        Object remove(Object key, int hash)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            long now = map.ticker.read();
            preWriteCleanup(now);
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L6:
            Object entryKey;
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_249;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_237;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(entryValue == null) goto _L2; else goto _L1
_L1:
            RemovalCause cause = RemovalCause.EXPLICIT;
              goto _L3
_L2:
            if(!valueReference.isActive()) goto _L5; else goto _L4
_L4:
            cause = RemovalCause.COLLECTED;
              goto _L3
_L5:
            Object obj = null;
            unlock();
            postWriteCleanup();
            return obj;
_L3:
            Object obj1;
            modCount++;
            ReferenceEntry newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, cause);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            obj1 = entryValue;
            unlock();
            postWriteCleanup();
            return obj1;
            e = e.getNext();
              goto _L6
            e = null;
            unlock();
            postWriteCleanup();
            return e;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        boolean remove(Object key, int hash, Object value)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            long now = map.ticker.read();
            preWriteCleanup(now);
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L6:
            Object entryKey;
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_278;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_266;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(!map.valueEquivalence.equivalent(value, entryValue)) goto _L2; else goto _L1
_L1:
            RemovalCause cause = RemovalCause.EXPLICIT;
              goto _L3
_L2:
            if(entryValue != null || !valueReference.isActive()) goto _L5; else goto _L4
_L4:
            cause = RemovalCause.COLLECTED;
              goto _L3
_L5:
            boolean flag1 = false;
            unlock();
            postWriteCleanup();
            return flag1;
_L3:
            boolean flag2;
            modCount++;
            ReferenceEntry newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, cause);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag2 = cause == RemovalCause.EXPLICIT;
            unlock();
            postWriteCleanup();
            return flag2;
            e = e.getNext();
              goto _L6
            boolean flag = false;
            unlock();
            postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        boolean storeLoadedValue(Object key, int hash, LoadingValueReference oldValueReference, Object newValue)
        {
            lock();
            long now;
            int newCount;
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            now = map.ticker.read();
            preWriteCleanup(now);
            newCount = count + 1;
            if(newCount > threshold)
            {
                expand();
                newCount = count + 1;
            }
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            ValueReference valueReference;
            Object entryValue;
            if(e == null)
                break MISSING_BLOCK_LABEL_292;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_280;
            valueReference = e.getValueReference();
            entryValue = valueReference.get();
            if(oldValueReference != valueReference && (entryValue != null || valueReference == LocalCache.UNSET)) goto _L2; else goto _L1
_L1:
            boolean flag1;
            modCount++;
            if(oldValueReference.isActive())
            {
                RemovalCause cause = entryValue != null ? RemovalCause.REPLACED : RemovalCause.COLLECTED;
                enqueueNotification(key, hash, entryValue, oldValueReference.getWeight(), cause);
                newCount--;
            }
            setValue(e, key, newValue, now);
            count = newCount;
            evictEntries(e);
            flag1 = true;
            unlock();
            postWriteCleanup();
            return flag1;
_L2:
            enqueueNotification(key, hash, newValue, 0, RemovalCause.REPLACED);
            flag1 = false;
            unlock();
            postWriteCleanup();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag;
            modCount++;
            ReferenceEntry newEntry = newEntry(key, hash, first);
            setValue(newEntry, key, newValue, now);
            table.set(index, newEntry);
            count = newCount;
            evictEntries(newEntry);
            flag = true;
            unlock();
            postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        void clear()
        {
            if(count == 0)
                break MISSING_BLOCK_LABEL_260;
            lock();
            long now = map.ticker.read();
            preWriteCleanup(now);
            AtomicReferenceArray table = this.table;
            for(int i = 0; i < table.length(); i++)
            {
                for(ReferenceEntry e = (ReferenceEntry)table.get(i); e != null; e = e.getNext())
                    if(e.getValueReference().isActive())
                    {
                        Object key = e.getKey();
                        Object value = e.getValueReference().get();
                        RemovalCause cause = key != null && value != null ? RemovalCause.EXPLICIT : RemovalCause.COLLECTED;
                        enqueueNotification(key, e.getHash(), value, e.getValueReference().getWeight(), cause);
                    }

            }

            for(int i = 0; i < table.length(); i++)
                table.set(i, null);

            clearReferenceQueues();
            writeQueue.clear();
            accessQueue.clear();
            readCount.set(0);
            modCount++;
            count = 0;
            unlock();
            postWriteCleanup();
            break MISSING_BLOCK_LABEL_260;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        ReferenceEntry removeValueFromChain(ReferenceEntry first, ReferenceEntry entry, Object key, int hash, Object value, ValueReference valueReference, RemovalCause cause)
        {
            enqueueNotification(key, hash, value, valueReference.getWeight(), cause);
            writeQueue.remove(entry);
            accessQueue.remove(entry);
            if(valueReference.isLoading())
            {
                valueReference.notifyNewValue(null);
                return first;
            } else
            {
                return removeEntryFromChain(first, entry);
            }
        }

        ReferenceEntry removeEntryFromChain(ReferenceEntry first, ReferenceEntry entry)
        {
            int newCount = count;
            ReferenceEntry newFirst = entry.getNext();
            for(ReferenceEntry e = first; e != entry; e = e.getNext())
            {
                ReferenceEntry next = copyEntry(e, newFirst);
                if(next != null)
                {
                    newFirst = next;
                } else
                {
                    removeCollectedEntry(e);
                    newCount--;
                }
            }

            count = newCount;
            return newFirst;
        }

        void removeCollectedEntry(ReferenceEntry entry)
        {
            enqueueNotification(entry.getKey(), entry.getHash(), entry.getValueReference().get(), entry.getValueReference().getWeight(), RemovalCause.COLLECTED);
            writeQueue.remove(entry);
            accessQueue.remove(entry);
        }

        boolean reclaimKey(ReferenceEntry entry, int hash)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L1:
            boolean flag1;
            if(e == null)
                break MISSING_BLOCK_LABEL_152;
            if(e != entry)
                break MISSING_BLOCK_LABEL_140;
            modCount++;
            ReferenceEntry newFirst = removeValueFromChain(first, e, e.getKey(), hash, e.getValueReference().get(), e.getValueReference(), RemovalCause.COLLECTED);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag1 = true;
            unlock();
            postWriteCleanup();
            return flag1;
            e = e.getNext();
              goto _L1
            boolean flag = false;
            unlock();
            postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        boolean reclaimValue(Object key, int hash, ValueReference valueReference)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            int newCount = count - 1;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            Object entryKey;
            ValueReference v;
            if(e == null)
                break MISSING_BLOCK_LABEL_216;
            entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_204;
            v = e.getValueReference();
            if(v != valueReference) goto _L2; else goto _L1
_L1:
            boolean flag2;
            modCount++;
            ReferenceEntry newFirst = removeValueFromChain(first, e, entryKey, hash, valueReference.get(), valueReference, RemovalCause.COLLECTED);
            int newCount = count - 1;
            table.set(index, newFirst);
            count = newCount;
            flag2 = true;
            unlock();
            if(!isHeldByCurrentThread())
                postWriteCleanup();
            return flag2;
_L2:
            boolean flag1 = false;
            unlock();
            if(!isHeldByCurrentThread())
                postWriteCleanup();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            if(!isHeldByCurrentThread())
                postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            if(!isHeldByCurrentThread())
                postWriteCleanup();
            throw exception;
        }

        boolean removeLoadingValue(Object key, int hash, LoadingValueReference valueReference)
        {
            lock();
            AtomicReferenceArray table;
            int index;
            ReferenceEntry first;
            ReferenceEntry e;
            table = this.table;
            index = hash & table.length() - 1;
            first = (ReferenceEntry)table.get(index);
            e = first;
_L3:
            ValueReference v;
            if(e == null)
                break MISSING_BLOCK_LABEL_178;
            Object entryKey = e.getKey();
            if(e.getHash() != hash || entryKey == null || !map.keyEquivalence.equivalent(key, entryKey))
                break MISSING_BLOCK_LABEL_166;
            v = e.getValueReference();
            if(v != valueReference) goto _L2; else goto _L1
_L1:
            boolean flag1;
            if(valueReference.isActive())
            {
                e.setValueReference(valueReference.getOldValue());
            } else
            {
                ReferenceEntry newFirst = removeEntryFromChain(first, e);
                table.set(index, newFirst);
            }
            flag1 = true;
            unlock();
            postWriteCleanup();
            return flag1;
_L2:
            flag1 = false;
            unlock();
            postWriteCleanup();
            return flag1;
            e = e.getNext();
              goto _L3
            boolean flag = false;
            unlock();
            postWriteCleanup();
            return flag;
            Exception exception;
            exception;
            unlock();
            postWriteCleanup();
            throw exception;
        }

        boolean removeEntry(ReferenceEntry entry, int hash, RemovalCause cause)
        {
            int newCount = count - 1;
            AtomicReferenceArray table = this.table;
            int index = hash & table.length() - 1;
            ReferenceEntry first = (ReferenceEntry)table.get(index);
            for(ReferenceEntry e = first; e != null; e = e.getNext())
                if(e == entry)
                {
                    modCount++;
                    ReferenceEntry newFirst = removeValueFromChain(first, e, e.getKey(), hash, e.getValueReference().get(), e.getValueReference(), cause);
                    newCount = count - 1;
                    table.set(index, newFirst);
                    count = newCount;
                    return true;
                }

            return false;
        }

        void postReadCleanup()
        {
            if((readCount.incrementAndGet() & 0x3f) == 0)
                cleanUp();
        }

        void preWriteCleanup(long now)
        {
            runLockedCleanup(now);
        }

        void postWriteCleanup()
        {
            runUnlockedCleanup();
        }

        void cleanUp()
        {
            long now = map.ticker.read();
            runLockedCleanup(now);
            runUnlockedCleanup();
        }

        void runLockedCleanup(long now)
        {
            if(!tryLock())
                break MISSING_BLOCK_LABEL_38;
            drainReferenceQueues();
            expireEntries(now);
            readCount.set(0);
            unlock();
            break MISSING_BLOCK_LABEL_38;
            Exception exception;
            exception;
            unlock();
            throw exception;
        }

        void runUnlockedCleanup()
        {
            if(!isHeldByCurrentThread())
                map.processPendingNotifications();
        }

        final LocalCache map;
        volatile int count;
        long totalWeight;
        int modCount;
        int threshold;
        volatile AtomicReferenceArray table;
        final long maxSegmentWeight;
        final ReferenceQueue keyReferenceQueue;
        final ReferenceQueue valueReferenceQueue;
        final Queue recencyQueue;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue writeQueue;
        final Queue accessQueue;
        final AbstractCache.StatsCounter statsCounter;

        Segment(LocalCache map, int initialCapacity, long maxSegmentWeight, AbstractCache.StatsCounter statsCounter)
        {
            this.map = map;
            this.maxSegmentWeight = maxSegmentWeight;
            this.statsCounter = (AbstractCache.StatsCounter)Preconditions.checkNotNull(statsCounter);
            initTable(newEntryArray(initialCapacity));
            keyReferenceQueue = map.usesKeyReferences() ? new ReferenceQueue() : null;
            valueReferenceQueue = map.usesValueReferences() ? new ReferenceQueue() : null;
            recencyQueue = ((Queue) (map.usesAccessQueue() ? ((Queue) (new ConcurrentLinkedQueue())) : LocalCache.discardingQueue()));
            writeQueue = ((Queue) (map.usesWriteQueue() ? ((Queue) (new WriteQueue())) : LocalCache.discardingQueue()));
            accessQueue = ((Queue) (map.usesAccessQueue() ? ((Queue) (new AccessQueue())) : LocalCache.discardingQueue()));
        }
    }

    static final class WeightedStrongValueReference extends StrongValueReference
    {

        public int getWeight()
        {
            return weight;
        }

        final int weight;

        WeightedStrongValueReference(Object referent, int weight)
        {
            super(referent);
            this.weight = weight;
        }
    }

    static final class WeightedSoftValueReference extends SoftValueReference
    {

        public int getWeight()
        {
            return weight;
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return new WeightedSoftValueReference(queue, value, entry, weight);
        }

        final int weight;

        WeightedSoftValueReference(ReferenceQueue queue, Object referent, ReferenceEntry entry, int weight)
        {
            super(queue, referent, entry);
            this.weight = weight;
        }
    }

    static final class WeightedWeakValueReference extends WeakValueReference
    {

        public int getWeight()
        {
            return weight;
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return new WeightedWeakValueReference(queue, value, entry, weight);
        }

        final int weight;

        WeightedWeakValueReference(ReferenceQueue queue, Object referent, ReferenceEntry entry, int weight)
        {
            super(queue, referent, entry);
            this.weight = weight;
        }
    }

    static class StrongValueReference
        implements ValueReference
    {

        public Object get()
        {
            return referent;
        }

        public int getWeight()
        {
            return 1;
        }

        public ReferenceEntry getEntry()
        {
            return null;
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return this;
        }

        public boolean isLoading()
        {
            return false;
        }

        public boolean isActive()
        {
            return true;
        }

        public Object waitForValue()
        {
            return get();
        }

        public void notifyNewValue(Object obj)
        {
        }

        final Object referent;

        StrongValueReference(Object referent)
        {
            this.referent = referent;
        }
    }

    static class SoftValueReference extends SoftReference
        implements ValueReference
    {

        public int getWeight()
        {
            return 1;
        }

        public ReferenceEntry getEntry()
        {
            return entry;
        }

        public void notifyNewValue(Object obj)
        {
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return new SoftValueReference(queue, value, entry);
        }

        public boolean isLoading()
        {
            return false;
        }

        public boolean isActive()
        {
            return true;
        }

        public Object waitForValue()
        {
            return get();
        }

        final ReferenceEntry entry;

        SoftValueReference(ReferenceQueue queue, Object referent, ReferenceEntry entry)
        {
            super(referent, queue);
            this.entry = entry;
        }
    }

    static class WeakValueReference extends WeakReference
        implements ValueReference
    {

        public int getWeight()
        {
            return 1;
        }

        public ReferenceEntry getEntry()
        {
            return entry;
        }

        public void notifyNewValue(Object obj)
        {
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return new WeakValueReference(queue, value, entry);
        }

        public boolean isLoading()
        {
            return false;
        }

        public boolean isActive()
        {
            return true;
        }

        public Object waitForValue()
        {
            return get();
        }

        final ReferenceEntry entry;

        WeakValueReference(ReferenceQueue queue, Object referent, ReferenceEntry entry)
        {
            super(referent, queue);
            this.entry = entry;
        }
    }

    static final class WeakAccessWriteEntry extends WeakEntry
    {

        public long getAccessTime()
        {
            return accessTime;
        }

        public void setAccessTime(long time)
        {
            accessTime = time;
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            return nextAccess;
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            nextAccess = next;
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            return previousAccess;
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            previousAccess = previous;
        }

        public long getWriteTime()
        {
            return writeTime;
        }

        public void setWriteTime(long time)
        {
            writeTime = time;
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            return nextWrite;
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            nextWrite = next;
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            return previousWrite;
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            previousWrite = previous;
        }

        volatile long accessTime;
        ReferenceEntry nextAccess;
        ReferenceEntry previousAccess;
        volatile long writeTime;
        ReferenceEntry nextWrite;
        ReferenceEntry previousWrite;

        WeakAccessWriteEntry(ReferenceQueue queue, Object key, int hash, ReferenceEntry next)
        {
            super(queue, key, hash, next);
            accessTime = 0x7fffffffffffffffL;
            nextAccess = LocalCache.nullEntry();
            previousAccess = LocalCache.nullEntry();
            writeTime = 0x7fffffffffffffffL;
            nextWrite = LocalCache.nullEntry();
            previousWrite = LocalCache.nullEntry();
        }
    }

    static final class WeakWriteEntry extends WeakEntry
    {

        public long getWriteTime()
        {
            return writeTime;
        }

        public void setWriteTime(long time)
        {
            writeTime = time;
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            return nextWrite;
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            nextWrite = next;
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            return previousWrite;
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            previousWrite = previous;
        }

        volatile long writeTime;
        ReferenceEntry nextWrite;
        ReferenceEntry previousWrite;

        WeakWriteEntry(ReferenceQueue queue, Object key, int hash, ReferenceEntry next)
        {
            super(queue, key, hash, next);
            writeTime = 0x7fffffffffffffffL;
            nextWrite = LocalCache.nullEntry();
            previousWrite = LocalCache.nullEntry();
        }
    }

    static final class WeakAccessEntry extends WeakEntry
    {

        public long getAccessTime()
        {
            return accessTime;
        }

        public void setAccessTime(long time)
        {
            accessTime = time;
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            return nextAccess;
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            nextAccess = next;
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            return previousAccess;
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            previousAccess = previous;
        }

        volatile long accessTime;
        ReferenceEntry nextAccess;
        ReferenceEntry previousAccess;

        WeakAccessEntry(ReferenceQueue queue, Object key, int hash, ReferenceEntry next)
        {
            super(queue, key, hash, next);
            accessTime = 0x7fffffffffffffffL;
            nextAccess = LocalCache.nullEntry();
            previousAccess = LocalCache.nullEntry();
        }
    }

    static class WeakEntry extends WeakReference
        implements ReferenceEntry
    {

        public Object getKey()
        {
            return get();
        }

        public long getAccessTime()
        {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long time)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            throw new UnsupportedOperationException();
        }

        public long getWriteTime()
        {
            throw new UnsupportedOperationException();
        }

        public void setWriteTime(long time)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            throw new UnsupportedOperationException();
        }

        public ValueReference getValueReference()
        {
            return valueReference;
        }

        public void setValueReference(ValueReference valueReference)
        {
            this.valueReference = valueReference;
        }

        public int getHash()
        {
            return hash;
        }

        public ReferenceEntry getNext()
        {
            return next;
        }

        final int hash;
        final ReferenceEntry next;
        volatile ValueReference valueReference;

        WeakEntry(ReferenceQueue queue, Object key, int hash, ReferenceEntry next)
        {
            super(key, queue);
            valueReference = LocalCache.unset();
            this.hash = hash;
            this.next = next;
        }
    }

    static final class StrongAccessWriteEntry extends StrongEntry
    {

        public long getAccessTime()
        {
            return accessTime;
        }

        public void setAccessTime(long time)
        {
            accessTime = time;
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            return nextAccess;
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            nextAccess = next;
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            return previousAccess;
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            previousAccess = previous;
        }

        public long getWriteTime()
        {
            return writeTime;
        }

        public void setWriteTime(long time)
        {
            writeTime = time;
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            return nextWrite;
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            nextWrite = next;
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            return previousWrite;
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            previousWrite = previous;
        }

        volatile long accessTime;
        ReferenceEntry nextAccess;
        ReferenceEntry previousAccess;
        volatile long writeTime;
        ReferenceEntry nextWrite;
        ReferenceEntry previousWrite;

        StrongAccessWriteEntry(Object key, int hash, ReferenceEntry next)
        {
            super(key, hash, next);
            accessTime = 0x7fffffffffffffffL;
            nextAccess = LocalCache.nullEntry();
            previousAccess = LocalCache.nullEntry();
            writeTime = 0x7fffffffffffffffL;
            nextWrite = LocalCache.nullEntry();
            previousWrite = LocalCache.nullEntry();
        }
    }

    static final class StrongWriteEntry extends StrongEntry
    {

        public long getWriteTime()
        {
            return writeTime;
        }

        public void setWriteTime(long time)
        {
            writeTime = time;
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            return nextWrite;
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            nextWrite = next;
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            return previousWrite;
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            previousWrite = previous;
        }

        volatile long writeTime;
        ReferenceEntry nextWrite;
        ReferenceEntry previousWrite;

        StrongWriteEntry(Object key, int hash, ReferenceEntry next)
        {
            super(key, hash, next);
            writeTime = 0x7fffffffffffffffL;
            nextWrite = LocalCache.nullEntry();
            previousWrite = LocalCache.nullEntry();
        }
    }

    static final class StrongAccessEntry extends StrongEntry
    {

        public long getAccessTime()
        {
            return accessTime;
        }

        public void setAccessTime(long time)
        {
            accessTime = time;
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            return nextAccess;
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            nextAccess = next;
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            return previousAccess;
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            previousAccess = previous;
        }

        volatile long accessTime;
        ReferenceEntry nextAccess;
        ReferenceEntry previousAccess;

        StrongAccessEntry(Object key, int hash, ReferenceEntry next)
        {
            super(key, hash, next);
            accessTime = 0x7fffffffffffffffL;
            nextAccess = LocalCache.nullEntry();
            previousAccess = LocalCache.nullEntry();
        }
    }

    static class StrongEntry extends AbstractReferenceEntry
    {

        public Object getKey()
        {
            return key;
        }

        public ValueReference getValueReference()
        {
            return valueReference;
        }

        public void setValueReference(ValueReference valueReference)
        {
            this.valueReference = valueReference;
        }

        public int getHash()
        {
            return hash;
        }

        public ReferenceEntry getNext()
        {
            return next;
        }

        final Object key;
        final int hash;
        final ReferenceEntry next;
        volatile ValueReference valueReference;

        StrongEntry(Object key, int hash, ReferenceEntry next)
        {
            valueReference = LocalCache.unset();
            this.key = key;
            this.hash = hash;
            this.next = next;
        }
    }

    static abstract class AbstractReferenceEntry
        implements ReferenceEntry
    {

        public ValueReference getValueReference()
        {
            throw new UnsupportedOperationException();
        }

        public void setValueReference(ValueReference valueReference)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNext()
        {
            throw new UnsupportedOperationException();
        }

        public int getHash()
        {
            throw new UnsupportedOperationException();
        }

        public Object getKey()
        {
            throw new UnsupportedOperationException();
        }

        public long getAccessTime()
        {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long time)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(ReferenceEntry next)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(ReferenceEntry previous)
        {
            throw new UnsupportedOperationException();
        }

        public long getWriteTime()
        {
            throw new UnsupportedOperationException();
        }

        public void setWriteTime(long time)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(ReferenceEntry next)
        {
            throw new UnsupportedOperationException();
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(ReferenceEntry previous)
        {
            throw new UnsupportedOperationException();
        }

        AbstractReferenceEntry()
        {
        }
    }

    private static final class NullEntry extends Enum
        implements ReferenceEntry
    {

        public static NullEntry[] values()
        {
            return (NullEntry[])$VALUES.clone();
        }

        public static NullEntry valueOf(String name)
        {
            return (NullEntry)Enum.valueOf(com/google/common/cache/LocalCache$NullEntry, name);
        }

        public ValueReference getValueReference()
        {
            return null;
        }

        public void setValueReference(ValueReference valuereference)
        {
        }

        public ReferenceEntry getNext()
        {
            return null;
        }

        public int getHash()
        {
            return 0;
        }

        public Object getKey()
        {
            return null;
        }

        public long getAccessTime()
        {
            return 0L;
        }

        public void setAccessTime(long l)
        {
        }

        public ReferenceEntry getNextInAccessQueue()
        {
            return this;
        }

        public void setNextInAccessQueue(ReferenceEntry referenceentry)
        {
        }

        public ReferenceEntry getPreviousInAccessQueue()
        {
            return this;
        }

        public void setPreviousInAccessQueue(ReferenceEntry referenceentry)
        {
        }

        public long getWriteTime()
        {
            return 0L;
        }

        public void setWriteTime(long l)
        {
        }

        public ReferenceEntry getNextInWriteQueue()
        {
            return this;
        }

        public void setNextInWriteQueue(ReferenceEntry referenceentry)
        {
        }

        public ReferenceEntry getPreviousInWriteQueue()
        {
            return this;
        }

        public void setPreviousInWriteQueue(ReferenceEntry referenceentry)
        {
        }

        public static final NullEntry INSTANCE;
        private static final NullEntry $VALUES[];

        static 
        {
            INSTANCE = new NullEntry("INSTANCE", 0);
            $VALUES = (new NullEntry[] {
                INSTANCE
            });
        }

        private NullEntry(String s, int i)
        {
            super(s, i);
        }
    }

    static interface ValueReference
    {

        public abstract Object get();

        public abstract Object waitForValue()
            throws ExecutionException;

        public abstract int getWeight();

        public abstract ReferenceEntry getEntry();

        public abstract ValueReference copyFor(ReferenceQueue referencequeue, Object obj, ReferenceEntry referenceentry);

        public abstract void notifyNewValue(Object obj);

        public abstract boolean isLoading();

        public abstract boolean isActive();
    }

    static abstract class EntryFactory extends Enum
    {

        public static EntryFactory[] values()
        {
            return (EntryFactory[])$VALUES.clone();
        }

        public static EntryFactory valueOf(String name)
        {
            return (EntryFactory)Enum.valueOf(com/google/common/cache/LocalCache$EntryFactory, name);
        }

        static EntryFactory getFactory(Strength keyStrength, boolean usesAccessQueue, boolean usesWriteQueue)
        {
            int flags = (keyStrength != Strength.WEAK ? 0 : 4) | (usesAccessQueue ? 1 : 0) | (usesWriteQueue ? 2 : 0);
            return factories[flags];
        }

        abstract ReferenceEntry newEntry(Segment segment, Object obj, int i, ReferenceEntry referenceentry);

        ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
        {
            return newEntry(segment, original.getKey(), original.getHash(), newNext);
        }

        void copyAccessEntry(ReferenceEntry original, ReferenceEntry newEntry)
        {
            newEntry.setAccessTime(original.getAccessTime());
            LocalCache.connectAccessOrder(original.getPreviousInAccessQueue(), newEntry);
            LocalCache.connectAccessOrder(newEntry, original.getNextInAccessQueue());
            LocalCache.nullifyAccessOrder(original);
        }

        void copyWriteEntry(ReferenceEntry original, ReferenceEntry newEntry)
        {
            newEntry.setWriteTime(original.getWriteTime());
            LocalCache.connectWriteOrder(original.getPreviousInWriteQueue(), newEntry);
            LocalCache.connectWriteOrder(newEntry, original.getNextInWriteQueue());
            LocalCache.nullifyWriteOrder(original);
        }

        public static final EntryFactory STRONG;
        public static final EntryFactory STRONG_ACCESS;
        public static final EntryFactory STRONG_WRITE;
        public static final EntryFactory STRONG_ACCESS_WRITE;
        public static final EntryFactory WEAK;
        public static final EntryFactory WEAK_ACCESS;
        public static final EntryFactory WEAK_WRITE;
        public static final EntryFactory WEAK_ACCESS_WRITE;
        static final int ACCESS_MASK = 1;
        static final int WRITE_MASK = 2;
        static final int WEAK_MASK = 4;
        static final EntryFactory factories[];
        private static final EntryFactory $VALUES[];

        static 
        {
            STRONG = new EntryFactory("STRONG", 0) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new StrongEntry(key, hash, next);
                }

            }
;
            STRONG_ACCESS = new EntryFactory("STRONG_ACCESS", 1) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new StrongAccessEntry(key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyAccessEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            STRONG_WRITE = new EntryFactory("STRONG_WRITE", 2) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new StrongWriteEntry(key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyWriteEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            STRONG_ACCESS_WRITE = new EntryFactory("STRONG_ACCESS_WRITE", 3) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new StrongAccessWriteEntry(key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyAccessEntry(original, newEntry);
                    copyWriteEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            WEAK = new EntryFactory("WEAK", 4) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new WeakEntry(segment.keyReferenceQueue, key, hash, next);
                }

            }
;
            WEAK_ACCESS = new EntryFactory("WEAK_ACCESS", 5) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new WeakAccessEntry(segment.keyReferenceQueue, key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyAccessEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            WEAK_WRITE = new EntryFactory("WEAK_WRITE", 6) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new WeakWriteEntry(segment.keyReferenceQueue, key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyWriteEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            WEAK_ACCESS_WRITE = new EntryFactory("WEAK_ACCESS_WRITE", 7) {

                ReferenceEntry newEntry(Segment segment, Object key, int hash, ReferenceEntry next)
                {
                    return new WeakAccessWriteEntry(segment.keyReferenceQueue, key, hash, next);
                }

                ReferenceEntry copyEntry(Segment segment, ReferenceEntry original, ReferenceEntry newNext)
                {
                    ReferenceEntry newEntry = copyEntry(segment, original, newNext);
                    copyAccessEntry(original, newEntry);
                    copyWriteEntry(original, newEntry);
                    return newEntry;
                }

            }
;
            $VALUES = (new EntryFactory[] {
                STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE
            });
            factories = (new EntryFactory[] {
                STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE
            });
        }

        private EntryFactory(String s, int i)
        {
            super(s, i);
        }

    }

    static abstract class Strength extends Enum
    {

        public static Strength[] values()
        {
            return (Strength[])$VALUES.clone();
        }

        public static Strength valueOf(String name)
        {
            return (Strength)Enum.valueOf(com/google/common/cache/LocalCache$Strength, name);
        }

        abstract ValueReference referenceValue(Segment segment, ReferenceEntry referenceentry, Object obj, int i);

        abstract Equivalence defaultEquivalence();

        public static final Strength STRONG;
        public static final Strength SOFT;
        public static final Strength WEAK;
        private static final Strength $VALUES[];

        static 
        {
            STRONG = new Strength("STRONG", 0) {

                ValueReference referenceValue(Segment segment, ReferenceEntry entry, Object value, int weight)
                {
                    return ((ValueReference) (weight != 1 ? new WeightedStrongValueReference(value, weight) : new StrongValueReference(value)));
                }

                Equivalence defaultEquivalence()
                {
                    return Equivalence.equals();
                }

            }
;
            SOFT = new Strength("SOFT", 1) {

                ValueReference referenceValue(Segment segment, ReferenceEntry entry, Object value, int weight)
                {
                    return ((ValueReference) (weight != 1 ? new WeightedSoftValueReference(segment.valueReferenceQueue, value, entry, weight) : new SoftValueReference(segment.valueReferenceQueue, value, entry)));
                }

                Equivalence defaultEquivalence()
                {
                    return Equivalence.identity();
                }

            }
;
            WEAK = new Strength("WEAK", 2) {

                ValueReference referenceValue(Segment segment, ReferenceEntry entry, Object value, int weight)
                {
                    return ((ValueReference) (weight != 1 ? new WeightedWeakValueReference(segment.valueReferenceQueue, value, entry, weight) : new WeakValueReference(segment.valueReferenceQueue, value, entry)));
                }

                Equivalence defaultEquivalence()
                {
                    return Equivalence.identity();
                }

            }
;
            $VALUES = (new Strength[] {
                STRONG, SOFT, WEAK
            });
        }

        private Strength(String s, int i)
        {
            super(s, i);
        }

    }


    LocalCache(CacheBuilder builder, CacheLoader loader)
    {
        concurrencyLevel = Math.min(builder.getConcurrencyLevel(), 0x10000);
        keyStrength = builder.getKeyStrength();
        valueStrength = builder.getValueStrength();
        keyEquivalence = builder.getKeyEquivalence();
        valueEquivalence = builder.getValueEquivalence();
        maxWeight = builder.getMaximumWeight();
        weigher = builder.getWeigher();
        expireAfterAccessNanos = builder.getExpireAfterAccessNanos();
        expireAfterWriteNanos = builder.getExpireAfterWriteNanos();
        refreshNanos = builder.getRefreshNanos();
        removalListener = builder.getRemovalListener();
        removalNotificationQueue = ((Queue) (removalListener != CacheBuilder.NullListener.INSTANCE ? ((Queue) (new ConcurrentLinkedQueue())) : discardingQueue()));
        ticker = builder.getTicker(recordsTime());
        entryFactory = EntryFactory.getFactory(keyStrength, usesAccessEntries(), usesWriteEntries());
        globalStatsCounter = (AbstractCache.StatsCounter)builder.getStatsCounterSupplier().get();
        defaultLoader = loader;
        int initialCapacity = Math.min(builder.getInitialCapacity(), 0x40000000);
        if(evictsBySize() && !customWeigher())
            initialCapacity = (int)Math.min(initialCapacity, maxWeight);
        int segmentShift = 0;
        int segmentCount;
        for(segmentCount = 1; segmentCount < concurrencyLevel && (!evictsBySize() || (long)(segmentCount * 20) <= maxWeight); segmentCount <<= 1)
            segmentShift++;

        this.segmentShift = 32 - segmentShift;
        segmentMask = segmentCount - 1;
        segments = newSegmentArray(segmentCount);
        int segmentCapacity = initialCapacity / segmentCount;
        if(segmentCapacity * segmentCount < initialCapacity)
            segmentCapacity++;
        int segmentSize;
        for(segmentSize = 1; segmentSize < segmentCapacity; segmentSize <<= 1);
        if(evictsBySize())
        {
            long maxSegmentWeight = maxWeight / (long)segmentCount + 1L;
            long remainder = maxWeight % (long)segmentCount;
            for(int i = 0; i < segments.length; i++)
            {
                if((long)i == remainder)
                    maxSegmentWeight--;
                segments[i] = createSegment(segmentSize, maxSegmentWeight, (AbstractCache.StatsCounter)builder.getStatsCounterSupplier().get());
            }

        } else
        {
            for(int i = 0; i < segments.length; i++)
                segments[i] = createSegment(segmentSize, -1L, (AbstractCache.StatsCounter)builder.getStatsCounterSupplier().get());

        }
    }

    boolean evictsBySize()
    {
        return maxWeight >= 0L;
    }

    boolean customWeigher()
    {
        return weigher != CacheBuilder.OneWeigher.INSTANCE;
    }

    boolean expires()
    {
        return expiresAfterWrite() || expiresAfterAccess();
    }

    boolean expiresAfterWrite()
    {
        return expireAfterWriteNanos > 0L;
    }

    boolean expiresAfterAccess()
    {
        return expireAfterAccessNanos > 0L;
    }

    boolean refreshes()
    {
        return refreshNanos > 0L;
    }

    boolean usesAccessQueue()
    {
        return expiresAfterAccess() || evictsBySize();
    }

    boolean usesWriteQueue()
    {
        return expiresAfterWrite();
    }

    boolean recordsWrite()
    {
        return expiresAfterWrite() || refreshes();
    }

    boolean recordsAccess()
    {
        return expiresAfterAccess();
    }

    boolean recordsTime()
    {
        return recordsWrite() || recordsAccess();
    }

    boolean usesWriteEntries()
    {
        return usesWriteQueue() || recordsWrite();
    }

    boolean usesAccessEntries()
    {
        return usesAccessQueue() || recordsAccess();
    }

    boolean usesKeyReferences()
    {
        return keyStrength != Strength.STRONG;
    }

    boolean usesValueReferences()
    {
        return valueStrength != Strength.STRONG;
    }

    static ValueReference unset()
    {
        return UNSET;
    }

    static ReferenceEntry nullEntry()
    {
        return NullEntry.INSTANCE;
    }

    static Queue discardingQueue()
    {
        return DISCARDING_QUEUE;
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

    ReferenceEntry newEntry(Object key, int hash, ReferenceEntry next)
    {
        Segment segment;
        segment = segmentFor(hash);
        segment.lock();
        ReferenceEntry referenceentry = segment.newEntry(key, hash, next);
        segment.unlock();
        return referenceentry;
        Exception exception;
        exception;
        segment.unlock();
        throw exception;
    }

    ReferenceEntry copyEntry(ReferenceEntry original, ReferenceEntry newNext)
    {
        int hash = original.getHash();
        return segmentFor(hash).copyEntry(original, newNext);
    }

    ValueReference newValueReference(ReferenceEntry entry, Object value, int weight)
    {
        int hash = entry.getHash();
        return valueStrength.referenceValue(segmentFor(hash), entry, Preconditions.checkNotNull(value), weight);
    }

    int hash(Object key)
    {
        int h = keyEquivalence.hash(key);
        return rehash(h);
    }

    void reclaimValue(ValueReference valueReference)
    {
        ReferenceEntry entry = valueReference.getEntry();
        int hash = entry.getHash();
        segmentFor(hash).reclaimValue(entry.getKey(), hash, valueReference);
    }

    void reclaimKey(ReferenceEntry entry)
    {
        int hash = entry.getHash();
        segmentFor(hash).reclaimKey(entry, hash);
    }

    boolean isLive(ReferenceEntry entry, long now)
    {
        return segmentFor(entry.getHash()).getLiveValue(entry, now) != null;
    }

    Segment segmentFor(int hash)
    {
        return segments[hash >>> segmentShift & segmentMask];
    }

    Segment createSegment(int initialCapacity, long maxSegmentWeight, AbstractCache.StatsCounter statsCounter)
    {
        return new Segment(this, initialCapacity, maxSegmentWeight, statsCounter);
    }

    Object getLiveValue(ReferenceEntry entry, long now)
    {
        if(entry.getKey() == null)
            return null;
        Object value = entry.getValueReference().get();
        if(value == null)
            return null;
        if(isExpired(entry, now))
            return null;
        else
            return value;
    }

    boolean isExpired(ReferenceEntry entry, long now)
    {
        Preconditions.checkNotNull(entry);
        if(expiresAfterAccess() && now - entry.getAccessTime() >= expireAfterAccessNanos)
            return true;
        return expiresAfterWrite() && now - entry.getWriteTime() >= expireAfterWriteNanos;
    }

    static void connectAccessOrder(ReferenceEntry previous, ReferenceEntry next)
    {
        previous.setNextInAccessQueue(next);
        next.setPreviousInAccessQueue(previous);
    }

    static void nullifyAccessOrder(ReferenceEntry nulled)
    {
        ReferenceEntry nullEntry = nullEntry();
        nulled.setNextInAccessQueue(nullEntry);
        nulled.setPreviousInAccessQueue(nullEntry);
    }

    static void connectWriteOrder(ReferenceEntry previous, ReferenceEntry next)
    {
        previous.setNextInWriteQueue(next);
        next.setPreviousInWriteQueue(previous);
    }

    static void nullifyWriteOrder(ReferenceEntry nulled)
    {
        ReferenceEntry nullEntry = nullEntry();
        nulled.setNextInWriteQueue(nullEntry);
        nulled.setPreviousInWriteQueue(nullEntry);
    }

    void processPendingNotifications()
    {
        RemovalNotification notification;
        while((notification = (RemovalNotification)removalNotificationQueue.poll()) != null) 
            try
            {
                removalListener.onRemoval(notification);
            }
            catch(Throwable e)
            {
                logger.log(Level.WARNING, "Exception thrown by removal listener", e);
            }
    }

    final Segment[] newSegmentArray(int ssize)
    {
        return new Segment[ssize];
    }

    public void cleanUp()
    {
        Segment asegment[] = segments;
        int i = asegment.length;
        for(int j = 0; j < i; j++)
        {
            Segment segment = asegment[j];
            segment.cleanUp();
        }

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

    long longSize()
    {
        Segment segments[] = this.segments;
        long sum = 0L;
        for(int i = 0; i < segments.length; i++)
            sum += Math.max(0, segments[i].count);

        return sum;
    }

    public int size()
    {
        return Ints.saturatedCast(longSize());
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

    Object get(Object key, CacheLoader loader)
        throws ExecutionException
    {
        int hash = hash(Preconditions.checkNotNull(key));
        return segmentFor(hash).get(key, hash, loader);
    }

    public Object getIfPresent(Object key)
    {
        int hash = hash(Preconditions.checkNotNull(key));
        Object value = segmentFor(hash).get(key, hash);
        if(value == null)
            globalStatsCounter.recordMisses(1);
        else
            globalStatsCounter.recordHits(1);
        return value;
    }

    public Object getOrDefault(Object key, Object defaultValue)
    {
        Object result = get(key);
        return result == null ? defaultValue : result;
    }

    Object getOrLoad(Object key)
        throws ExecutionException
    {
        return get(key, defaultLoader);
    }

    ImmutableMap getAllPresent(Iterable keys)
    {
        int hits = 0;
        int misses = 0;
        Map result = Maps.newLinkedHashMap();
        for(Iterator iterator = keys.iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            Object value = get(key);
            if(value == null)
            {
                misses++;
            } else
            {
                Object castKey = key;
                result.put(castKey, value);
                hits++;
            }
        }

        globalStatsCounter.recordHits(hits);
        globalStatsCounter.recordMisses(misses);
        return ImmutableMap.copyOf(result);
    }

    ImmutableMap getAll(Iterable keys)
        throws ExecutionException
    {
        int hits;
        int misses;
        Map result;
        Set keysToLoad;
        hits = 0;
        misses = 0;
        result = Maps.newLinkedHashMap();
        keysToLoad = Sets.newLinkedHashSet();
        Iterator iterator = keys.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object key = iterator.next();
            Object value = get(key);
            if(!result.containsKey(key))
            {
                result.put(key, value);
                if(value == null)
                {
                    misses++;
                    keysToLoad.add(key);
                } else
                {
                    hits++;
                }
            }
        } while(true);
        ImmutableMap immutablemap;
        if(!keysToLoad.isEmpty())
            try
            {
                Map newEntries = loadAll(keysToLoad, defaultLoader);
                Object key;
                Object value;
                for(Iterator iterator1 = keysToLoad.iterator(); iterator1.hasNext(); result.put(key, value))
                {
                    key = iterator1.next();
                    value = newEntries.get(key);
                    if(value == null)
                        throw new CacheLoader.InvalidCacheLoadException((new StringBuilder()).append("loadAll failed to return a value for ").append(key).toString());
                }

            }
            catch(CacheLoader.UnsupportedLoadingOperationException e)
            {
                Object key;
                for(Iterator iterator2 = keysToLoad.iterator(); iterator2.hasNext(); result.put(key, get(key, defaultLoader)))
                {
                    key = iterator2.next();
                    misses--;
                }

            }
        immutablemap = ImmutableMap.copyOf(result);
        globalStatsCounter.recordHits(hits);
        globalStatsCounter.recordMisses(misses);
        return immutablemap;
        Exception exception;
        exception;
        globalStatsCounter.recordHits(hits);
        globalStatsCounter.recordMisses(misses);
        throw exception;
    }

    Map loadAll(Set keys, CacheLoader loader)
        throws ExecutionException
    {
        Stopwatch stopwatch;
        boolean success;
        Preconditions.checkNotNull(loader);
        Preconditions.checkNotNull(keys);
        stopwatch = Stopwatch.createStarted();
        success = false;
        Map result;
        try
        {
            Map map = loader.loadAll(keys);
            result = map;
            success = true;
        }
        catch(CacheLoader.UnsupportedLoadingOperationException e)
        {
            success = true;
            throw e;
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw new ExecutionException(e);
        }
        catch(RuntimeException e)
        {
            throw new UncheckedExecutionException(e);
        }
        catch(Exception e)
        {
            throw new ExecutionException(e);
        }
        catch(Error e)
        {
            throw new ExecutionError(e);
        }
        if(!success)
            globalStatsCounter.recordLoadException(stopwatch.elapsed(TimeUnit.NANOSECONDS));
        break MISSING_BLOCK_LABEL_143;
        Exception exception;
        exception;
        if(!success)
            globalStatsCounter.recordLoadException(stopwatch.elapsed(TimeUnit.NANOSECONDS));
        throw exception;
        if(result == null)
        {
            globalStatsCounter.recordLoadException(stopwatch.elapsed(TimeUnit.NANOSECONDS));
            throw new CacheLoader.InvalidCacheLoadException((new StringBuilder()).append(loader).append(" returned null map from loadAll").toString());
        }
        stopwatch.stop();
        boolean nullsPresent = false;
        for(Iterator iterator = result.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if(key == null || value == null)
                nullsPresent = true;
            else
                put(key, value);
        }

        if(nullsPresent)
        {
            globalStatsCounter.recordLoadException(stopwatch.elapsed(TimeUnit.NANOSECONDS));
            throw new CacheLoader.InvalidCacheLoadException((new StringBuilder()).append(loader).append(" returned null keys or values from loadAll").toString());
        } else
        {
            globalStatsCounter.recordLoadSuccess(stopwatch.elapsed(TimeUnit.NANOSECONDS));
            return result;
        }
    }

    ReferenceEntry getEntry(Object key)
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

    void refresh(Object key)
    {
        int hash = hash(Preconditions.checkNotNull(key));
        segmentFor(hash).refresh(key, hash, defaultLoader, false);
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
        long now = ticker.read();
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
                    for(ReferenceEntry e = (ReferenceEntry)table.get(j); e != null; e = e.getNext())
                    {
                        Object v = segment.getLiveValue(e, now);
                        if(v != null && valueEquivalence.equivalent(value, v))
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

    void invalidateAll(Iterable keys)
    {
        Object key;
        for(Iterator iterator = keys.iterator(); iterator.hasNext(); remove(key))
            key = iterator.next();

    }

    public Set keySet()
    {
        Set ks = keySet;
        return ks == null ? (keySet = new KeySet(this)) : ks;
    }

    public Collection values()
    {
        Collection vs = values;
        return vs == null ? (values = new Values(this)) : vs;
    }

    public Set entrySet()
    {
        Set es = entrySet;
        return es == null ? (entrySet = new EntrySet(this)) : es;
    }

    private static ArrayList toArrayList(Collection c)
    {
        ArrayList result = new ArrayList(c.size());
        Iterators.addAll(result, c.iterator());
        return result;
    }

    static final int MAXIMUM_CAPACITY = 0x40000000;
    static final int MAX_SEGMENTS = 0x10000;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_THRESHOLD = 63;
    static final int DRAIN_MAX = 16;
    static final Logger logger = Logger.getLogger(com/google/common/cache/LocalCache.getName());
    final int segmentMask;
    final int segmentShift;
    final Segment segments[];
    final int concurrencyLevel;
    final Equivalence keyEquivalence;
    final Equivalence valueEquivalence;
    final Strength keyStrength;
    final Strength valueStrength;
    final long maxWeight;
    final Weigher weigher;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final long refreshNanos;
    final Queue removalNotificationQueue;
    final RemovalListener removalListener;
    final Ticker ticker;
    final EntryFactory entryFactory;
    final AbstractCache.StatsCounter globalStatsCounter;
    final CacheLoader defaultLoader;
    static final ValueReference UNSET = new ValueReference() {

        public Object get()
        {
            return null;
        }

        public int getWeight()
        {
            return 0;
        }

        public ReferenceEntry getEntry()
        {
            return null;
        }

        public ValueReference copyFor(ReferenceQueue queue, Object value, ReferenceEntry entry)
        {
            return this;
        }

        public boolean isLoading()
        {
            return false;
        }

        public boolean isActive()
        {
            return false;
        }

        public Object waitForValue()
        {
            return null;
        }

        public void notifyNewValue(Object obj)
        {
        }

    }
;
    static final Queue DISCARDING_QUEUE = new AbstractQueue() {

        public boolean offer(Object o)
        {
            return true;
        }

        public Object peek()
        {
            return null;
        }

        public Object poll()
        {
            return null;
        }

        public int size()
        {
            return 0;
        }

        public Iterator iterator()
        {
            return ImmutableSet.of().iterator();
        }

    }
;
    Set keySet;
    Collection values;
    Set entrySet;


}
