// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordering.java

package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

// Referenced classes of package com.google.common.collect:
//            ComparatorOrdering, ExplicitOrdering, ReverseOrdering, NullsFirstOrdering, 
//            NullsLastOrdering, ByFunctionOrdering, CompoundOrdering, LexicographicalOrdering, 
//            NaturalOrdering, Lists, AllEqualOrdering, UsingToStringOrdering, 
//            Maps, CollectPreconditions, TopKSelector, Iterables, 
//            ImmutableList, MapMaker, Platform

public abstract class Ordering
    implements Comparator
{
    static class IncomparableValueException extends ClassCastException
    {

        final Object value;
        private static final long serialVersionUID = 0L;

        IncomparableValueException(Object value)
        {
            super((new StringBuilder()).append("Cannot compare value: ").append(value).toString());
            this.value = value;
        }
    }

    static class ArbitraryOrdering extends Ordering
    {

        private Integer getUid(Object obj)
        {
            Integer uid = (Integer)uids.get(obj);
            if(uid == null)
            {
                uid = Integer.valueOf(counter.getAndIncrement());
                Integer alreadySet = (Integer)uids.putIfAbsent(obj, uid);
                if(alreadySet != null)
                    uid = alreadySet;
            }
            return uid;
        }

        public int compare(Object left, Object right)
        {
            if(left == right)
                return 0;
            if(left == null)
                return -1;
            if(right == null)
                return 1;
            int leftCode = identityHashCode(left);
            int rightCode = identityHashCode(right);
            if(leftCode != rightCode)
                return leftCode >= rightCode ? 1 : -1;
            int result = getUid(left).compareTo(getUid(right));
            if(result == 0)
                throw new AssertionError();
            else
                return result;
        }

        public String toString()
        {
            return "Ordering.arbitrary()";
        }

        int identityHashCode(Object object)
        {
            return System.identityHashCode(object);
        }

        private final AtomicInteger counter = new AtomicInteger(0);
        private final ConcurrentMap uids = Platform.tryWeakKeys(new MapMaker()).makeMap();

        ArbitraryOrdering()
        {
        }
    }

    private static class ArbitraryOrderingHolder
    {

        static final Ordering ARBITRARY_ORDERING = new ArbitraryOrdering();


        private ArbitraryOrderingHolder()
        {
        }
    }


    public static Ordering natural()
    {
        return NaturalOrdering.INSTANCE;
    }

    public static Ordering from(Comparator comparator)
    {
        return ((Ordering) ((comparator instanceof Ordering) ? (Ordering)comparator : new ComparatorOrdering(comparator)));
    }

    /**
     * @deprecated Method from is deprecated
     */

    public static Ordering from(Ordering ordering)
    {
        return (Ordering)Preconditions.checkNotNull(ordering);
    }

    public static Ordering explicit(List valuesInOrder)
    {
        return new ExplicitOrdering(valuesInOrder);
    }

    public static transient Ordering explicit(Object leastValue, Object remainingValuesInOrder[])
    {
        return explicit(Lists.asList(leastValue, remainingValuesInOrder));
    }

    public static Ordering allEqual()
    {
        return AllEqualOrdering.INSTANCE;
    }

    public static Ordering usingToString()
    {
        return UsingToStringOrdering.INSTANCE;
    }

    public static Ordering arbitrary()
    {
        return ArbitraryOrderingHolder.ARBITRARY_ORDERING;
    }

    protected Ordering()
    {
    }

    public Ordering reverse()
    {
        return new ReverseOrdering(this);
    }

    public Ordering nullsFirst()
    {
        return new NullsFirstOrdering(this);
    }

    public Ordering nullsLast()
    {
        return new NullsLastOrdering(this);
    }

    public Ordering onResultOf(Function function)
    {
        return new ByFunctionOrdering(function, this);
    }

    Ordering onKeys()
    {
        return onResultOf(Maps.keyFunction());
    }

    public Ordering compound(Comparator secondaryComparator)
    {
        return new CompoundOrdering(this, (Comparator)Preconditions.checkNotNull(secondaryComparator));
    }

    public static Ordering compound(Iterable comparators)
    {
        return new CompoundOrdering(comparators);
    }

    public Ordering lexicographical()
    {
        return new LexicographicalOrdering(this);
    }

    public abstract int compare(Object obj, Object obj1);

    public Object min(Iterator iterator)
    {
        Object minSoFar;
        for(minSoFar = iterator.next(); iterator.hasNext(); minSoFar = min(minSoFar, iterator.next()));
        return minSoFar;
    }

    public Object min(Iterable iterable)
    {
        return min(iterable.iterator());
    }

    public Object min(Object a, Object b)
    {
        return compare(a, b) > 0 ? b : a;
    }

    public transient Object min(Object a, Object b, Object c, Object rest[])
    {
        Object minSoFar = min(min(a, b), c);
        Object aobj[] = rest;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object r = aobj[j];
            minSoFar = min(minSoFar, r);
        }

        return minSoFar;
    }

    public Object max(Iterator iterator)
    {
        Object maxSoFar;
        for(maxSoFar = iterator.next(); iterator.hasNext(); maxSoFar = max(maxSoFar, iterator.next()));
        return maxSoFar;
    }

    public Object max(Iterable iterable)
    {
        return max(iterable.iterator());
    }

    public Object max(Object a, Object b)
    {
        return compare(a, b) < 0 ? b : a;
    }

    public transient Object max(Object a, Object b, Object c, Object rest[])
    {
        Object maxSoFar = max(max(a, b), c);
        Object aobj[] = rest;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object r = aobj[j];
            maxSoFar = max(maxSoFar, r);
        }

        return maxSoFar;
    }

    public List leastOf(Iterable iterable, int k)
    {
        if(iterable instanceof Collection)
        {
            Collection collection = (Collection)iterable;
            if((long)collection.size() <= 2L * (long)k)
            {
                Object array[] = (Object[])collection.toArray();
                Arrays.sort(array, this);
                if(array.length > k)
                    array = Arrays.copyOf(array, k);
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), k);
    }

    public List leastOf(Iterator iterator, int k)
    {
        Preconditions.checkNotNull(iterator);
        CollectPreconditions.checkNonnegative(k, "k");
        if(k == 0 || !iterator.hasNext())
            return Collections.emptyList();
        if(k >= 0x3fffffff)
        {
            ArrayList list = Lists.newArrayList(iterator);
            Collections.sort(list, this);
            if(list.size() > k)
                list.subList(k, list.size()).clear();
            list.trimToSize();
            return Collections.unmodifiableList(list);
        } else
        {
            TopKSelector selector = TopKSelector.least(k, this);
            selector.offerAll(iterator);
            return selector.topK();
        }
    }

    public List greatestOf(Iterable iterable, int k)
    {
        return reverse().leastOf(iterable, k);
    }

    public List greatestOf(Iterator iterator, int k)
    {
        return reverse().leastOf(iterator, k);
    }

    public List sortedCopy(Iterable elements)
    {
        Object array[] = (Object[])Iterables.toArray(elements);
        Arrays.sort(array, this);
        return Lists.newArrayList(Arrays.asList(array));
    }

    public ImmutableList immutableSortedCopy(Iterable elements)
    {
        return ImmutableList.sortedCopyOf(this, elements);
    }

    public boolean isOrdered(Iterable iterable)
    {
        Iterator it = iterable.iterator();
        if(it.hasNext())
        {
            Object next;
            for(Object prev = it.next(); it.hasNext(); prev = next)
            {
                next = it.next();
                if(compare(prev, next) > 0)
                    return false;
            }

        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable iterable)
    {
        Iterator it = iterable.iterator();
        if(it.hasNext())
        {
            Object next;
            for(Object prev = it.next(); it.hasNext(); prev = next)
            {
                next = it.next();
                if(compare(prev, next) >= 0)
                    return false;
            }

        }
        return true;
    }

    /**
     * @deprecated Method binarySearch is deprecated
     */

    public int binarySearch(List sortedList, Object key)
    {
        return Collections.binarySearch(sortedList, key, this);
    }

    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;
}
