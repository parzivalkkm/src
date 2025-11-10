// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRangeSet.java

package com.google.common.collect;

import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            Range, RangeSet

abstract class AbstractRangeSet
    implements RangeSet
{

    AbstractRangeSet()
    {
    }

    public boolean contains(Comparable value)
    {
        return rangeContaining(value) != null;
    }

    public abstract Range rangeContaining(Comparable comparable);

    public boolean isEmpty()
    {
        return asRanges().isEmpty();
    }

    public void add(Range range)
    {
        throw new UnsupportedOperationException();
    }

    public void remove(Range range)
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        remove(Range.all());
    }

    public boolean enclosesAll(RangeSet other)
    {
        return enclosesAll(((Iterable) (other.asRanges())));
    }

    public boolean enclosesAll(Iterable ranges)
    {
        for(Iterator iterator = ranges.iterator(); iterator.hasNext();)
        {
            Range range = (Range)iterator.next();
            if(!encloses(range))
                return false;
        }

        return true;
    }

    public void addAll(RangeSet other)
    {
        addAll(((Iterable) (other.asRanges())));
    }

    public void addAll(Iterable ranges)
    {
        Range range;
        for(Iterator iterator = ranges.iterator(); iterator.hasNext(); add(range))
            range = (Range)iterator.next();

    }

    public void removeAll(RangeSet other)
    {
        removeAll(((Iterable) (other.asRanges())));
    }

    public void removeAll(Iterable ranges)
    {
        Range range;
        for(Iterator iterator = ranges.iterator(); iterator.hasNext(); remove(range))
            range = (Range)iterator.next();

    }

    public boolean intersects(Range otherRange)
    {
        return !subRangeSet(otherRange).isEmpty();
    }

    public abstract boolean encloses(Range range);

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof RangeSet)
        {
            RangeSet other = (RangeSet)obj;
            return asRanges().equals(other.asRanges());
        } else
        {
            return false;
        }
    }

    public final int hashCode()
    {
        return asRanges().hashCode();
    }

    public final String toString()
    {
        return asRanges().toString();
    }
}
