// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MediumPriorityQueue.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            PriorityQueue, SmallPriorityQueue

class MediumPriorityQueue extends PriorityQueue
{

    MediumPriorityQueue(List universe, Map ordinalMap)
    {
        super(universe, ordinalMap);
        size = 0;
        modCount = 0L;
        lookup = 0L;
        data = new long[(N + 64) - 1 >>> 6];
        if(!$assertionsDisabled && N <= 64)
            throw new AssertionError();
        if(!$assertionsDisabled && N > 4096)
            throw new AssertionError();
        else
            return;
    }

    void addAll()
    {
        size = N;
        Arrays.fill(data, -1L);
        data[data.length - 1] = -1L >>> -size;
        lookup = -1L >>> -data.length;
        min = 0;
        modCount++;
    }

    public void clear()
    {
        size = 0;
        Arrays.fill(data, 0L);
        lookup = 0L;
        min = 0x7fffffff;
        modCount++;
    }

    int nextSetBit(int fromIndex)
    {
        if(!$assertionsDisabled && fromIndex < 0)
            throw new AssertionError();
        int bb = fromIndex >>> 6;
        for(; fromIndex < N; fromIndex = bb << 6)
        {
            long m1 = -1L << fromIndex;
            long t1 = data[bb] & m1;
            if((t1 & -m1) != 0L)
                return fromIndex;
            if(t1 != 0L)
                return (bb << 6) + Long.numberOfTrailingZeros(t1);
            long m0 = -1L << ++bb;
            long t0 = lookup & m0;
            if((t0 & -m0) == 0L)
                bb = Long.numberOfTrailingZeros(t0);
        }

        return fromIndex;
    }

    boolean add(int ordinal)
    {
        int bucket = ordinal >>> 6;
        long prv = data[bucket];
        long now = prv | 1L << ordinal;
        if(prv == now)
        {
            return false;
        } else
        {
            data[bucket] = now;
            lookup |= 1L << bucket;
            size++;
            modCount++;
            min = Math.min(min, ordinal);
            return true;
        }
    }

    boolean contains(int ordinal)
    {
        if(!$assertionsDisabled && ordinal < 0)
            throw new AssertionError();
        if(!$assertionsDisabled && ordinal >= N)
            throw new AssertionError();
        else
            return (data[ordinal >>> 6] >>> ordinal & 1L) == 1L;
    }

    boolean remove(int index)
    {
        if(!$assertionsDisabled && index < 0)
            throw new AssertionError();
        if(!$assertionsDisabled && index >= N)
            throw new AssertionError();
        int bucket = index >>> 6;
        long old = data[bucket];
        long now = old & ~(1L << index);
        if(old == now)
            return false;
        if(0L == now)
            lookup &= ~(1L << bucket);
        size--;
        modCount++;
        data[bucket] = now;
        if(min == index)
            min = nextSetBit(min + 1);
        return true;
    }

    public Iterator iterator()
    {
        return new PriorityQueue.Itr() {

            long getExpected()
            {
                return modCount;
            }

            final MediumPriorityQueue this$0;

            
            {
                this.this$0 = MediumPriorityQueue.this;
                super(MediumPriorityQueue.this);
            }
        }
;
    }

    public int size()
    {
        return size;
    }

    static final int MAX_CAPACITY = 4096;
    private final long data[];
    private int size;
    private long modCount;
    private long lookup;
    static final boolean $assertionsDisabled = !soot/util/MediumPriorityQueue.desiredAssertionStatus();


}
