// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Range.java

package com.google.common.collect;

import com.google.common.base.*;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            RangeGwtSerializationDependencies, Cut, BoundType, Ordering, 
//            Iterables, DiscreteDomain, ComparisonChain

public final class Range extends RangeGwtSerializationDependencies
    implements Predicate, Serializable
{
    private static class RangeLexOrdering extends Ordering
        implements Serializable
    {

        public int compare(Range left, Range right)
        {
            return ComparisonChain.start().compare(left.lowerBound, right.lowerBound).compare(left.upperBound, right.upperBound).result();
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Range)obj, (Range)obj1);
        }

        static final Ordering INSTANCE = new RangeLexOrdering();
        private static final long serialVersionUID = 0L;


        private RangeLexOrdering()
        {
        }
    }

    static class UpperBoundFn
        implements Function
    {

        public Cut apply(Range range)
        {
            return range.upperBound;
        }

        public volatile Object apply(Object obj)
        {
            return apply((Range)obj);
        }

        static final UpperBoundFn INSTANCE = new UpperBoundFn();


        UpperBoundFn()
        {
        }
    }

    static class LowerBoundFn
        implements Function
    {

        public Cut apply(Range range)
        {
            return range.lowerBound;
        }

        public volatile Object apply(Object obj)
        {
            return apply((Range)obj);
        }

        static final LowerBoundFn INSTANCE = new LowerBoundFn();


        LowerBoundFn()
        {
        }
    }


    static Function lowerBoundFn()
    {
        return LowerBoundFn.INSTANCE;
    }

    static Function upperBoundFn()
    {
        return UpperBoundFn.INSTANCE;
    }

    static Ordering rangeLexOrdering()
    {
        return RangeLexOrdering.INSTANCE;
    }

    static Range create(Cut lowerBound, Cut upperBound)
    {
        return new Range(lowerBound, upperBound);
    }

    public static Range open(Comparable lower, Comparable upper)
    {
        return create(Cut.aboveValue(lower), Cut.belowValue(upper));
    }

    public static Range closed(Comparable lower, Comparable upper)
    {
        return create(Cut.belowValue(lower), Cut.aboveValue(upper));
    }

    public static Range closedOpen(Comparable lower, Comparable upper)
    {
        return create(Cut.belowValue(lower), Cut.belowValue(upper));
    }

    public static Range openClosed(Comparable lower, Comparable upper)
    {
        return create(Cut.aboveValue(lower), Cut.aboveValue(upper));
    }

    public static Range range(Comparable lower, BoundType lowerType, Comparable upper, BoundType upperType)
    {
        Preconditions.checkNotNull(lowerType);
        Preconditions.checkNotNull(upperType);
        Cut lowerBound = lowerType != BoundType.OPEN ? Cut.belowValue(lower) : Cut.aboveValue(lower);
        Cut upperBound = upperType != BoundType.OPEN ? Cut.aboveValue(upper) : Cut.belowValue(upper);
        return create(lowerBound, upperBound);
    }

    public static Range lessThan(Comparable endpoint)
    {
        return create(Cut.belowAll(), Cut.belowValue(endpoint));
    }

    public static Range atMost(Comparable endpoint)
    {
        return create(Cut.belowAll(), Cut.aboveValue(endpoint));
    }

    public static Range upTo(Comparable endpoint, BoundType boundType)
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$common$collect$BoundType[];

            static 
            {
                $SwitchMap$com$google$common$collect$BoundType = new int[BoundType.values().length];
                try
                {
                    $SwitchMap$com$google$common$collect$BoundType[BoundType.OPEN.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$common$collect$BoundType[BoundType.CLOSED.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
        {
        case 1: // '\001'
            return lessThan(endpoint);

        case 2: // '\002'
            return atMost(endpoint);
        }
        throw new AssertionError();
    }

    public static Range greaterThan(Comparable endpoint)
    {
        return create(Cut.aboveValue(endpoint), Cut.aboveAll());
    }

    public static Range atLeast(Comparable endpoint)
    {
        return create(Cut.belowValue(endpoint), Cut.aboveAll());
    }

    public static Range downTo(Comparable endpoint, BoundType boundType)
    {
        switch(_cls1..SwitchMap.com.google.common.collect.BoundType[boundType.ordinal()])
        {
        case 1: // '\001'
            return greaterThan(endpoint);

        case 2: // '\002'
            return atLeast(endpoint);
        }
        throw new AssertionError();
    }

    public static Range all()
    {
        return ALL;
    }

    public static Range singleton(Comparable value)
    {
        return closed(value, value);
    }

    public static Range encloseAll(Iterable values)
    {
        Preconditions.checkNotNull(values);
        if(values instanceof SortedSet)
        {
            SortedSet set = cast(values);
            Comparator comparator = set.comparator();
            if(Ordering.natural().equals(comparator) || comparator == null)
                return closed((Comparable)set.first(), (Comparable)set.last());
        }
        Iterator valueIterator = values.iterator();
        Comparable min = (Comparable)Preconditions.checkNotNull(valueIterator.next());
        Comparable max;
        Comparable value;
        for(max = min; valueIterator.hasNext(); max = (Comparable)Ordering.natural().max(max, value))
        {
            value = (Comparable)Preconditions.checkNotNull(valueIterator.next());
            min = (Comparable)Ordering.natural().min(min, value);
        }

        return closed(min, max);
    }

    private Range(Cut lowerBound, Cut upperBound)
    {
        this.lowerBound = (Cut)Preconditions.checkNotNull(lowerBound);
        this.upperBound = (Cut)Preconditions.checkNotNull(upperBound);
        if(lowerBound.compareTo(upperBound) > 0 || lowerBound == Cut.aboveAll() || upperBound == Cut.belowAll())
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid range: ").append(toString(lowerBound, upperBound)).toString());
        else
            return;
    }

    public boolean hasLowerBound()
    {
        return lowerBound != Cut.belowAll();
    }

    public Comparable lowerEndpoint()
    {
        return lowerBound.endpoint();
    }

    public BoundType lowerBoundType()
    {
        return lowerBound.typeAsLowerBound();
    }

    public boolean hasUpperBound()
    {
        return upperBound != Cut.aboveAll();
    }

    public Comparable upperEndpoint()
    {
        return upperBound.endpoint();
    }

    public BoundType upperBoundType()
    {
        return upperBound.typeAsUpperBound();
    }

    public boolean isEmpty()
    {
        return lowerBound.equals(upperBound);
    }

    public boolean contains(Comparable value)
    {
        Preconditions.checkNotNull(value);
        return lowerBound.isLessThan(value) && !upperBound.isLessThan(value);
    }

    /**
     * @deprecated Method apply is deprecated
     */

    public boolean apply(Comparable input)
    {
        return contains(input);
    }

    public boolean containsAll(Iterable values)
    {
        if(Iterables.isEmpty(values))
            return true;
        if(values instanceof SortedSet)
        {
            SortedSet set = cast(values);
            Comparator comparator = set.comparator();
            if(Ordering.natural().equals(comparator) || comparator == null)
                return contains((Comparable)set.first()) && contains((Comparable)set.last());
        }
        for(Iterator iterator = values.iterator(); iterator.hasNext();)
        {
            Comparable value = (Comparable)iterator.next();
            if(!contains(value))
                return false;
        }

        return true;
    }

    public boolean encloses(Range other)
    {
        return lowerBound.compareTo(other.lowerBound) <= 0 && upperBound.compareTo(other.upperBound) >= 0;
    }

    public boolean isConnected(Range other)
    {
        return lowerBound.compareTo(other.upperBound) <= 0 && other.lowerBound.compareTo(upperBound) <= 0;
    }

    public Range intersection(Range connectedRange)
    {
        int lowerCmp = lowerBound.compareTo(connectedRange.lowerBound);
        int upperCmp = upperBound.compareTo(connectedRange.upperBound);
        if(lowerCmp >= 0 && upperCmp <= 0)
            return this;
        if(lowerCmp <= 0 && upperCmp >= 0)
        {
            return connectedRange;
        } else
        {
            Cut newLower = lowerCmp < 0 ? connectedRange.lowerBound : lowerBound;
            Cut newUpper = upperCmp > 0 ? connectedRange.upperBound : upperBound;
            return create(newLower, newUpper);
        }
    }

    public Range gap(Range otherRange)
    {
        boolean isThisFirst = lowerBound.compareTo(otherRange.lowerBound) < 0;
        Range firstRange = isThisFirst ? this : otherRange;
        Range secondRange = isThisFirst ? otherRange : this;
        return create(firstRange.upperBound, secondRange.lowerBound);
    }

    public Range span(Range other)
    {
        int lowerCmp = lowerBound.compareTo(other.lowerBound);
        int upperCmp = upperBound.compareTo(other.upperBound);
        if(lowerCmp <= 0 && upperCmp >= 0)
            return this;
        if(lowerCmp >= 0 && upperCmp <= 0)
        {
            return other;
        } else
        {
            Cut newLower = lowerCmp > 0 ? other.lowerBound : lowerBound;
            Cut newUpper = upperCmp < 0 ? other.upperBound : upperBound;
            return create(newLower, newUpper);
        }
    }

    public Range canonical(DiscreteDomain domain)
    {
        Preconditions.checkNotNull(domain);
        Cut lower = lowerBound.canonical(domain);
        Cut upper = upperBound.canonical(domain);
        return lower != lowerBound || upper != upperBound ? create(lower, upper) : this;
    }

    public boolean equals(Object object)
    {
        if(object instanceof Range)
        {
            Range other = (Range)object;
            return lowerBound.equals(other.lowerBound) && upperBound.equals(other.upperBound);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return lowerBound.hashCode() * 31 + upperBound.hashCode();
    }

    public String toString()
    {
        return toString(lowerBound, upperBound);
    }

    private static String toString(Cut lowerBound, Cut upperBound)
    {
        StringBuilder sb = new StringBuilder(16);
        lowerBound.describeAsLowerBound(sb);
        sb.append("..");
        upperBound.describeAsUpperBound(sb);
        return sb.toString();
    }

    private static SortedSet cast(Iterable iterable)
    {
        return (SortedSet)iterable;
    }

    Object readResolve()
    {
        if(equals(ALL))
            return all();
        else
            return this;
    }

    static int compareOrThrow(Comparable left, Comparable right)
    {
        return left.compareTo(right);
    }

    public volatile boolean apply(Object obj)
    {
        return apply((Comparable)obj);
    }

    private static final Range ALL = new Range(Cut.belowAll(), Cut.aboveAll());
    final Cut lowerBound;
    final Cut upperBound;
    private static final long serialVersionUID = 0L;

}
