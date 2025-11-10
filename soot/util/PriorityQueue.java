// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PriorityQueue.java

package soot.util;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.util:
//            Numberable, SmallPriorityQueue, MediumPriorityQueue, LargePriorityQueue

public abstract class PriorityQueue extends AbstractQueue
{
    abstract class Itr
        implements Iterator
    {

        abstract long getExpected();

        public boolean hasNext()
        {
            return next < N;
        }

        public Object next()
        {
            if(expected != getExpected())
                throw new ConcurrentModificationException();
            if(next >= N)
            {
                throw new NoSuchElementException();
            } else
            {
                now = next;
                next = nextSetBit(next + 1);
                return universe.get(now);
            }
        }

        public void remove()
        {
            if(now >= N)
                throw new IllegalStateException();
            if(expected != getExpected())
            {
                throw new ConcurrentModificationException();
            } else
            {
                PriorityQueue.this.remove(now);
                expected = getExpected();
                now = 0x7fffffff;
                return;
            }
        }

        long expected;
        int next;
        int now;
        final PriorityQueue this$0;

        Itr()
        {
            this.this$0 = PriorityQueue.this;
            super();
            expected = getExpected();
            next = min;
            now = 0x7fffffff;
        }
    }


    PriorityQueue(List universe, Map ordinalMap)
    {
        min = 0x7fffffff;
        if(!$assertionsDisabled && ordinalMap.size() != universe.size())
        {
            throw new AssertionError();
        } else
        {
            this.universe = universe;
            this.ordinalMap = ordinalMap;
            N = universe.size();
            return;
        }
    }

    int getOrdinal(Object o)
    {
        if(o == null)
            throw new NullPointerException();
        Integer i = (Integer)ordinalMap.get(o);
        if(i == null)
            throw new NoSuchElementException();
        else
            return i.intValue();
    }

    abstract void addAll();

    abstract int nextSetBit(int i);

    abstract boolean remove(int i);

    abstract boolean add(int i);

    abstract boolean contains(int i);

    public final Object peek()
    {
        return isEmpty() ? null : universe.get(min);
    }

    public final Object poll()
    {
        if(isEmpty())
        {
            return null;
        } else
        {
            Object e = universe.get(min);
            remove(min);
            return e;
        }
    }

    public final boolean add(Object e)
    {
        return offer(e);
    }

    public final boolean offer(Object e)
    {
        return add(getOrdinal(e));
    }

    public final boolean remove(Object o)
    {
        if(o == null || isEmpty())
            return false;
        if(o.equals(peek()))
        {
            remove(min);
            return true;
        }
        try
        {
            return remove(getOrdinal(o));
        }
        catch(NoSuchElementException e)
        {
            logger.debug(e.getMessage());
        }
        return false;
    }

    public final boolean contains(Object o)
    {
        if(o == null)
            return false;
        if(o.equals(peek()))
            return true;
        try
        {
            return contains(getOrdinal(o));
        }
        catch(NoSuchElementException e)
        {
            logger.debug(e.getMessage());
        }
        return false;
    }

    public boolean isEmpty()
    {
        return min >= N;
    }

    public static PriorityQueue of(Object universe[])
    {
        return of(Arrays.asList(universe));
    }

    public static PriorityQueue noneOf(Object universe[])
    {
        return noneOf(Arrays.asList(universe));
    }

    public static PriorityQueue of(List universe)
    {
        PriorityQueue q = noneOf(universe);
        q.addAll();
        return q;
    }

    public static PriorityQueue noneOf(List universe)
    {
        Map ordinalMap = new HashMap((2 * universe.size()) / 3);
        int i = 0;
        for(Iterator iterator = universe.iterator(); iterator.hasNext();)
        {
            Object e = iterator.next();
            if(e == null)
                throw new NullPointerException("null is not allowed");
            if(ordinalMap.put(e, Integer.valueOf(i++)) != null)
                throw new IllegalArgumentException("duplicate key found");
        }

        return newPriorityQueue(universe, ordinalMap);
    }

    public static PriorityQueue of(List universe, boolean useNumberInterface)
    {
        PriorityQueue q = noneOf(universe, useNumberInterface);
        q.addAll();
        return q;
    }

    public static PriorityQueue noneOf(List universe, boolean useNumberInterface)
    {
        if(!useNumberInterface)
            return noneOf(universe);
        int i = 0;
        Numberable e;
        for(Iterator iterator = universe.iterator(); iterator.hasNext(); e.setNumber(i++))
            e = (Numberable)iterator.next();

        return newPriorityQueue(universe, new AbstractMap(universe) {

            public Integer get(Object key)
            {
                return Integer.valueOf(((Numberable)key).getNumber());
            }

            public int size()
            {
                return universe.size();
            }

            public Set entrySet()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object get(Object obj)
            {
                return get(obj);
            }

            final List val$universe;

            
            {
                universe = list;
                super();
            }
        }
);
    }

    private static PriorityQueue newPriorityQueue(List universe, Map ordinalMap)
    {
        int universeSize = universe.size();
        if(universeSize <= 64)
            return new SmallPriorityQueue(universe, ordinalMap);
        if(universeSize <= 4096)
            return new MediumPriorityQueue(universe, ordinalMap);
        else
            return new LargePriorityQueue(universe, ordinalMap);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/PriorityQueue);
    private final List universe;
    private final Map ordinalMap;
    final int N;
    int min;
    static final boolean $assertionsDisabled = !soot/util/PriorityQueue.desiredAssertionStatus();


}
