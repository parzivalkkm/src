// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneralRange.java

package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

// Referenced classes of package com.google.common.collect:
//            BoundType, Range, Ordering

final class GeneralRange
    implements Serializable
{

    static GeneralRange from(Range range)
    {
        Comparable lowerEndpoint = range.hasLowerBound() ? range.lowerEndpoint() : null;
        BoundType lowerBoundType = range.hasLowerBound() ? range.lowerBoundType() : BoundType.OPEN;
        Comparable upperEndpoint = range.hasUpperBound() ? range.upperEndpoint() : null;
        BoundType upperBoundType = range.hasUpperBound() ? range.upperBoundType() : BoundType.OPEN;
        return new GeneralRange(Ordering.natural(), range.hasLowerBound(), lowerEndpoint, lowerBoundType, range.hasUpperBound(), upperEndpoint, upperBoundType);
    }

    static GeneralRange all(Comparator comparator)
    {
        return new GeneralRange(comparator, false, null, BoundType.OPEN, false, null, BoundType.OPEN);
    }

    static GeneralRange downTo(Comparator comparator, Object endpoint, BoundType boundType)
    {
        return new GeneralRange(comparator, true, endpoint, boundType, false, null, BoundType.OPEN);
    }

    static GeneralRange upTo(Comparator comparator, Object endpoint, BoundType boundType)
    {
        return new GeneralRange(comparator, false, null, BoundType.OPEN, true, endpoint, boundType);
    }

    static GeneralRange range(Comparator comparator, Object lower, BoundType lowerType, Object upper, BoundType upperType)
    {
        return new GeneralRange(comparator, true, lower, lowerType, true, upper, upperType);
    }

    private GeneralRange(Comparator comparator, boolean hasLowerBound, Object lowerEndpoint, BoundType lowerBoundType, boolean hasUpperBound, Object upperEndpoint, BoundType upperBoundType)
    {
        this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
        this.hasLowerBound = hasLowerBound;
        this.hasUpperBound = hasUpperBound;
        this.lowerEndpoint = lowerEndpoint;
        this.lowerBoundType = (BoundType)Preconditions.checkNotNull(lowerBoundType);
        this.upperEndpoint = upperEndpoint;
        this.upperBoundType = (BoundType)Preconditions.checkNotNull(upperBoundType);
        if(hasLowerBound)
            comparator.compare(lowerEndpoint, lowerEndpoint);
        if(hasUpperBound)
            comparator.compare(upperEndpoint, upperEndpoint);
        if(hasLowerBound && hasUpperBound)
        {
            int cmp = comparator.compare(lowerEndpoint, upperEndpoint);
            Preconditions.checkArgument(cmp <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", lowerEndpoint, upperEndpoint);
            if(cmp == 0)
                Preconditions.checkArgument((lowerBoundType != BoundType.OPEN) | (upperBoundType != BoundType.OPEN));
        }
    }

    Comparator comparator()
    {
        return comparator;
    }

    boolean hasLowerBound()
    {
        return hasLowerBound;
    }

    boolean hasUpperBound()
    {
        return hasUpperBound;
    }

    boolean isEmpty()
    {
        return hasUpperBound() && tooLow(getUpperEndpoint()) || hasLowerBound() && tooHigh(getLowerEndpoint());
    }

    boolean tooLow(Object t)
    {
        if(!hasLowerBound())
        {
            return false;
        } else
        {
            Object lbound = getLowerEndpoint();
            int cmp = comparator.compare(t, lbound);
            return (cmp < 0) | (cmp == 0) & (getLowerBoundType() == BoundType.OPEN);
        }
    }

    boolean tooHigh(Object t)
    {
        if(!hasUpperBound())
        {
            return false;
        } else
        {
            Object ubound = getUpperEndpoint();
            int cmp = comparator.compare(t, ubound);
            return (cmp > 0) | (cmp == 0) & (getUpperBoundType() == BoundType.OPEN);
        }
    }

    boolean contains(Object t)
    {
        return !tooLow(t) && !tooHigh(t);
    }

    GeneralRange intersect(GeneralRange other)
    {
        Preconditions.checkNotNull(other);
        Preconditions.checkArgument(comparator.equals(other.comparator));
        boolean hasLowBound = hasLowerBound;
        Object lowEnd = getLowerEndpoint();
        BoundType lowType = getLowerBoundType();
        if(!hasLowerBound())
        {
            hasLowBound = other.hasLowerBound;
            lowEnd = other.getLowerEndpoint();
            lowType = other.getLowerBoundType();
        } else
        if(other.hasLowerBound())
        {
            int cmp = comparator.compare(getLowerEndpoint(), other.getLowerEndpoint());
            if(cmp < 0 || cmp == 0 && other.getLowerBoundType() == BoundType.OPEN)
            {
                lowEnd = other.getLowerEndpoint();
                lowType = other.getLowerBoundType();
            }
        }
        boolean hasUpBound = hasUpperBound;
        Object upEnd = getUpperEndpoint();
        BoundType upType = getUpperBoundType();
        if(!hasUpperBound())
        {
            hasUpBound = other.hasUpperBound;
            upEnd = other.getUpperEndpoint();
            upType = other.getUpperBoundType();
        } else
        if(other.hasUpperBound())
        {
            int cmp = comparator.compare(getUpperEndpoint(), other.getUpperEndpoint());
            if(cmp > 0 || cmp == 0 && other.getUpperBoundType() == BoundType.OPEN)
            {
                upEnd = other.getUpperEndpoint();
                upType = other.getUpperBoundType();
            }
        }
        if(hasLowBound && hasUpBound)
        {
            int cmp = comparator.compare(lowEnd, upEnd);
            if(cmp > 0 || cmp == 0 && lowType == BoundType.OPEN && upType == BoundType.OPEN)
            {
                lowEnd = upEnd;
                lowType = BoundType.OPEN;
                upType = BoundType.CLOSED;
            }
        }
        return new GeneralRange(comparator, hasLowBound, lowEnd, lowType, hasUpBound, upEnd, upType);
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof GeneralRange)
        {
            GeneralRange r = (GeneralRange)obj;
            return comparator.equals(r.comparator) && hasLowerBound == r.hasLowerBound && hasUpperBound == r.hasUpperBound && getLowerBoundType().equals(r.getLowerBoundType()) && getUpperBoundType().equals(r.getUpperBoundType()) && Objects.equal(getLowerEndpoint(), r.getLowerEndpoint()) && Objects.equal(getUpperEndpoint(), r.getUpperEndpoint());
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            comparator, getLowerEndpoint(), getLowerBoundType(), getUpperEndpoint(), getUpperBoundType()
        });
    }

    GeneralRange reverse()
    {
        GeneralRange result = reverse;
        if(result == null)
        {
            result = new GeneralRange(Ordering.from(comparator).reverse(), hasUpperBound, getUpperEndpoint(), getUpperBoundType(), hasLowerBound, getLowerEndpoint(), getLowerBoundType());
            result.reverse = this;
            return reverse = result;
        } else
        {
            return result;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(comparator).append(":").append(lowerBoundType != BoundType.CLOSED ? '(' : '[').append(hasLowerBound ? lowerEndpoint : "-\u221E").append(',').append(hasUpperBound ? upperEndpoint : "\u221E").append(upperBoundType != BoundType.CLOSED ? ')' : ']').toString();
    }

    Object getLowerEndpoint()
    {
        return lowerEndpoint;
    }

    BoundType getLowerBoundType()
    {
        return lowerBoundType;
    }

    Object getUpperEndpoint()
    {
        return upperEndpoint;
    }

    BoundType getUpperBoundType()
    {
        return upperBoundType;
    }

    private final Comparator comparator;
    private final boolean hasLowerBound;
    private final Object lowerEndpoint;
    private final BoundType lowerBoundType;
    private final boolean hasUpperBound;
    private final Object upperEndpoint;
    private final BoundType upperBoundType;
    private transient GeneralRange reverse;
}
