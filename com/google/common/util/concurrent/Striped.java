// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Striped.java

package com.google.common.util.concurrent;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.lang.ref.*;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ForwardingCondition, ForwardingLock

public abstract class Striped
{
    private static class PaddedSemaphore extends Semaphore
    {

        long unused1;
        long unused2;
        long unused3;

        PaddedSemaphore(int permits)
        {
            super(permits, false);
        }
    }

    private static class PaddedLock extends ReentrantLock
    {

        long unused1;
        long unused2;
        long unused3;

        PaddedLock()
        {
            super(false);
        }
    }

    static class LargeLazyStriped extends PowerOfTwoStriped
    {

        public Object getAt(int index)
        {
            if(size != 0x7fffffff)
                Preconditions.checkElementIndex(index, size());
            Object existing = locks.get(Integer.valueOf(index));
            if(existing != null)
            {
                return existing;
            } else
            {
                Object created = supplier.get();
                existing = locks.putIfAbsent(Integer.valueOf(index), created);
                return MoreObjects.firstNonNull(existing, created);
            }
        }

        public int size()
        {
            return size;
        }

        final ConcurrentMap locks = (new MapMaker()).weakValues().makeMap();
        final Supplier supplier;
        final int size;

        LargeLazyStriped(int stripes, Supplier supplier)
        {
            super(stripes);
            size = mask != -1 ? mask + 1 : 0x7fffffff;
            this.supplier = supplier;
        }
    }

    static class SmallLazyStriped extends PowerOfTwoStriped
    {
        private static final class ArrayReference extends WeakReference
        {

            final int index;

            ArrayReference(Object referent, int index, ReferenceQueue queue)
            {
                super(referent, queue);
                this.index = index;
            }
        }


        public Object getAt(int index)
        {
            if(size != 0x7fffffff)
                Preconditions.checkElementIndex(index, size());
            ArrayReference existingRef = (ArrayReference)locks.get(index);
            Object existing = existingRef != null ? existingRef.get() : null;
            if(existing != null)
                return existing;
            Object created = supplier.get();
            for(ArrayReference newRef = new ArrayReference(created, index, queue); !locks.compareAndSet(index, existingRef, newRef);)
            {
                existingRef = (ArrayReference)locks.get(index);
                existing = existingRef != null ? existingRef.get() : null;
                if(existing != null)
                    return existing;
            }

            drainQueue();
            return created;
        }

        private void drainQueue()
        {
            Reference ref;
            while((ref = queue.poll()) != null) 
            {
                ArrayReference arrayRef = (ArrayReference)ref;
                locks.compareAndSet(arrayRef.index, arrayRef, null);
            }
        }

        public int size()
        {
            return size;
        }

        final AtomicReferenceArray locks;
        final Supplier supplier;
        final int size;
        final ReferenceQueue queue = new ReferenceQueue();

        SmallLazyStriped(int stripes, Supplier supplier)
        {
            super(stripes);
            size = mask != -1 ? mask + 1 : 0x7fffffff;
            locks = new AtomicReferenceArray(size);
            this.supplier = supplier;
        }
    }

    private static class CompactStriped extends PowerOfTwoStriped
    {

        public Object getAt(int index)
        {
            return array[index];
        }

        public int size()
        {
            return array.length;
        }

        private final Object array[];

        private CompactStriped(int stripes, Supplier supplier)
        {
            super(stripes);
            Preconditions.checkArgument(stripes <= 0x40000000, "Stripes must be <= 2^30)");
            array = new Object[mask + 1];
            for(int i = 0; i < array.length; i++)
                array[i] = supplier.get();

        }

    }

    private static abstract class PowerOfTwoStriped extends Striped
    {

        final int indexFor(Object key)
        {
            int hash = Striped.smear(key.hashCode());
            return hash & mask;
        }

        public final Object get(Object key)
        {
            return getAt(indexFor(key));
        }

        final int mask;

        PowerOfTwoStriped(int stripes)
        {
            Preconditions.checkArgument(stripes > 0, "Stripes must be positive");
            mask = stripes <= 0x40000000 ? Striped.ceilToPowerOfTwo(stripes) - 1 : -1;
        }
    }

    private static final class WeakSafeCondition extends ForwardingCondition
    {

        Condition _mthdelegate()
        {
            return _flddelegate;
        }

        private final Condition _flddelegate;
        private final WeakSafeReadWriteLock strongReference;

        WeakSafeCondition(Condition delegate, WeakSafeReadWriteLock strongReference)
        {
            _flddelegate = delegate;
            this.strongReference = strongReference;
        }
    }

    private static final class WeakSafeLock extends ForwardingLock
    {

        Lock _mthdelegate()
        {
            return _flddelegate;
        }

        public Condition newCondition()
        {
            return new WeakSafeCondition(_flddelegate.newCondition(), strongReference);
        }

        private final Lock _flddelegate;
        private final WeakSafeReadWriteLock strongReference;

        WeakSafeLock(Lock delegate, WeakSafeReadWriteLock strongReference)
        {
            _flddelegate = delegate;
            this.strongReference = strongReference;
        }
    }

    private static final class WeakSafeReadWriteLock
        implements ReadWriteLock
    {

        public Lock readLock()
        {
            return new WeakSafeLock(_flddelegate.readLock(), this);
        }

        public Lock writeLock()
        {
            return new WeakSafeLock(_flddelegate.writeLock(), this);
        }

        private final ReadWriteLock _flddelegate = new ReentrantReadWriteLock();

        WeakSafeReadWriteLock()
        {
        }
    }


    private Striped()
    {
    }

    public abstract Object get(Object obj);

    public abstract Object getAt(int i);

    abstract int indexFor(Object obj);

    public abstract int size();

    public Iterable bulkGet(Iterable keys)
    {
        Object array[] = Iterables.toArray(keys, java/lang/Object);
        if(array.length == 0)
            return ImmutableList.of();
        int stripes[] = new int[array.length];
        for(int i = 0; i < array.length; i++)
            stripes[i] = indexFor(array[i]);

        Arrays.sort(stripes);
        int previousStripe = stripes[0];
        array[0] = getAt(previousStripe);
        for(int i = 1; i < array.length; i++)
        {
            int currentStripe = stripes[i];
            if(currentStripe == previousStripe)
            {
                array[i] = array[i - 1];
            } else
            {
                array[i] = getAt(currentStripe);
                previousStripe = currentStripe;
            }
        }

        java.util.List asList = Arrays.asList(array);
        return Collections.unmodifiableList(asList);
    }

    static Striped custom(int stripes, Supplier supplier)
    {
        return new CompactStriped(stripes, supplier);
    }

    public static Striped lock(int stripes)
    {
        return custom(stripes, new Supplier() {

            public Lock get()
            {
                return new PaddedLock();
            }

            public volatile Object get()
            {
                return get();
            }

        }
);
    }

    public static Striped lazyWeakLock(int stripes)
    {
        return lazy(stripes, new Supplier() {

            public Lock get()
            {
                return new ReentrantLock(false);
            }

            public volatile Object get()
            {
                return get();
            }

        }
);
    }

    private static Striped lazy(int stripes, Supplier supplier)
    {
        return ((Striped) (stripes >= 1024 ? new LargeLazyStriped(stripes, supplier) : new SmallLazyStriped(stripes, supplier)));
    }

    public static Striped semaphore(int stripes, int permits)
    {
        return custom(stripes, new Supplier(permits) {

            public Semaphore get()
            {
                return new PaddedSemaphore(permits);
            }

            public volatile Object get()
            {
                return get();
            }

            final int val$permits;

            
            {
                permits = i;
                super();
            }
        }
);
    }

    public static Striped lazyWeakSemaphore(int stripes, int permits)
    {
        return lazy(stripes, new Supplier(permits) {

            public Semaphore get()
            {
                return new Semaphore(permits, false);
            }

            public volatile Object get()
            {
                return get();
            }

            final int val$permits;

            
            {
                permits = i;
                super();
            }
        }
);
    }

    public static Striped readWriteLock(int stripes)
    {
        return custom(stripes, READ_WRITE_LOCK_SUPPLIER);
    }

    public static Striped lazyWeakReadWriteLock(int stripes)
    {
        return lazy(stripes, WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER);
    }

    private static int ceilToPowerOfTwo(int x)
    {
        return 1 << IntMath.log2(x, RoundingMode.CEILING);
    }

    private static int smear(int hashCode)
    {
        hashCode ^= hashCode >>> 20 ^ hashCode >>> 12;
        return hashCode ^ hashCode >>> 7 ^ hashCode >>> 4;
    }


    private static final int LARGE_LAZY_CUTOFF = 1024;
    private static final Supplier READ_WRITE_LOCK_SUPPLIER = new Supplier() {

        public ReadWriteLock get()
        {
            return new ReentrantReadWriteLock();
        }

        public volatile Object get()
        {
            return get();
        }

    }
;
    private static final Supplier WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER = new Supplier() {

        public ReadWriteLock get()
        {
            return new WeakSafeReadWriteLock();
        }

        public volatile Object get()
        {
            return get();
        }

    }
;
    private static final int ALL_SET = -1;



}
