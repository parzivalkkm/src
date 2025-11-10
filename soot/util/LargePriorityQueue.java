// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LargePriorityQueue.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            PriorityQueue

class LargePriorityQueue extends PriorityQueue
{

    LargePriorityQueue(List universe, Map ordinalMap)
    {
        super(universe, ordinalMap);
        modCount = 0L;
        queue = new BitSet(N);
    }

    boolean add(int ordinal)
    {
        if(contains(ordinal))
        {
            return false;
        } else
        {
            queue.set(ordinal);
            min = Math.min(min, ordinal);
            modCount++;
            return true;
        }
    }

    void addAll()
    {
        queue.set(0, N);
        min = 0;
        modCount++;
    }

    int nextSetBit(int fromIndex)
    {
        int i = queue.nextSetBit(fromIndex);
        return i >= 0 ? i : 0x7fffffff;
    }

    boolean remove(int ordinal)
    {
        if(!contains(ordinal))
            return false;
        queue.clear(ordinal);
        if(min == ordinal)
            min = nextSetBit(min + 1);
        modCount++;
        return true;
    }

    boolean contains(int ordinal)
    {
        return queue.get(ordinal);
    }

    public Iterator iterator()
    {
        return new PriorityQueue.Itr() {

            long getExpected()
            {
                return modCount;
            }

            final LargePriorityQueue this$0;

            
            {
                this.this$0 = LargePriorityQueue.this;
                super(LargePriorityQueue.this);
            }
        }
;
    }

    public int size()
    {
        return queue.cardinality();
    }

    private final BitSet queue;
    private long modCount;

}
