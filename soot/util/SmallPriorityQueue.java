// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmallPriorityQueue.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            PriorityQueue

class SmallPriorityQueue extends PriorityQueue
{

    SmallPriorityQueue(List universe, Map ordinalMap)
    {
        super(universe, ordinalMap);
        queue = 0L;
        if(!$assertionsDisabled && universe.size() > 64)
            throw new AssertionError();
        else
            return;
    }

    void addAll()
    {
        if(N == 0)
        {
            return;
        } else
        {
            queue = -1L >>> -N;
            min = 0;
            return;
        }
    }

    public void clear()
    {
        queue = 0L;
        min = 0x7fffffff;
    }

    public Iterator iterator()
    {
        return new PriorityQueue.Itr() {

            long getExpected()
            {
                return queue;
            }

            final SmallPriorityQueue this$0;

            
            {
                this.this$0 = SmallPriorityQueue.this;
                super(SmallPriorityQueue.this);
            }
        }
;
    }

    public int size()
    {
        return Long.bitCount(queue);
    }

    int nextSetBit(int fromIndex)
    {
        if(!$assertionsDisabled && fromIndex < 0)
            throw new AssertionError();
        if(fromIndex > N)
            return fromIndex;
        long m0 = -1L << fromIndex;
        long t0 = queue & m0;
        if((t0 & -m0) != 0L)
            return fromIndex;
        else
            return Long.numberOfTrailingZeros(t0);
    }

    boolean add(int ordinal)
    {
        long old = queue;
        queue |= 1L << ordinal;
        if(old == queue)
        {
            return false;
        } else
        {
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
            return (queue >>> ordinal & 1L) == 1L;
    }

    boolean remove(int index)
    {
        if(!$assertionsDisabled && index < 0)
            throw new AssertionError();
        if(!$assertionsDisabled && index >= N)
            throw new AssertionError();
        long old = queue;
        queue &= ~(1L << index);
        if(old == queue)
            return false;
        if(min == index)
            min = nextSetBit(min + 1);
        return true;
    }

    public boolean removeAll(Collection c)
    {
        long mask = 0L;
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            mask |= 1L << getOrdinal(o);
        }

        long old = queue;
        queue &= ~mask;
        min = nextSetBit(min);
        return old != queue;
    }

    public boolean retainAll(Collection c)
    {
        long mask = 0L;
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            mask |= 1L << getOrdinal(o);
        }

        long old = queue;
        queue &= mask;
        min = nextSetBit(min);
        return old != queue;
    }

    public boolean containsAll(Collection c)
    {
        long mask = 0L;
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            mask |= 1L << getOrdinal(o);
        }

        return (mask & ~queue) == 0L;
    }

    public boolean addAll(Collection c)
    {
        long mask = 0L;
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            mask |= 1L << getOrdinal(o);
        }

        long old = queue;
        queue |= mask;
        if(old == queue)
        {
            return false;
        } else
        {
            min = nextSetBit(0);
            return true;
        }
    }

    static final int MAX_CAPACITY = 64;
    private long queue;
    static final boolean $assertionsDisabled = !soot/util/SmallPriorityQueue.desiredAssertionStatus();


}
