// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularContiguousSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            ContiguousSet, EmptyContiguousSet, Range, BoundType, 
//            DiscreteDomain, Cut, Collections2, Ordering, 
//            Sets, UnmodifiableIterator, ImmutableList, ImmutableSortedSet, 
//            AbstractSequentialIterator, ImmutableAsList, ImmutableCollection

final class RegularContiguousSet extends ContiguousSet
{
    private static final class SerializedForm
        implements Serializable
    {

        private Object readResolve()
        {
            return new RegularContiguousSet(range, domain);
        }

        final Range range;
        final DiscreteDomain domain;

        private SerializedForm(Range range, DiscreteDomain domain)
        {
            this.range = range;
            this.domain = domain;
        }

    }


    RegularContiguousSet(Range range, DiscreteDomain domain)
    {
        super(domain);
        this.range = range;
    }

    private ContiguousSet intersectionInCurrentDomain(Range other)
    {
        return ((ContiguousSet) (range.isConnected(other) ? ContiguousSet.create(range.intersection(other), domain) : new EmptyContiguousSet(domain)));
    }

    ContiguousSet headSetImpl(Comparable toElement, boolean inclusive)
    {
        return intersectionInCurrentDomain(Range.upTo(toElement, BoundType.forBoolean(inclusive)));
    }

    ContiguousSet subSetImpl(Comparable fromElement, boolean fromInclusive, Comparable toElement, boolean toInclusive)
    {
        if(fromElement.compareTo(toElement) == 0 && !fromInclusive && !toInclusive)
            return new EmptyContiguousSet(domain);
        else
            return intersectionInCurrentDomain(Range.range(fromElement, BoundType.forBoolean(fromInclusive), toElement, BoundType.forBoolean(toInclusive)));
    }

    ContiguousSet tailSetImpl(Comparable fromElement, boolean inclusive)
    {
        return intersectionInCurrentDomain(Range.downTo(fromElement, BoundType.forBoolean(inclusive)));
    }

    int indexOf(Object target)
    {
        return contains(target) ? (int)domain.distance(first(), (Comparable)target) : -1;
    }

    public UnmodifiableIterator iterator()
    {
        return new AbstractSequentialIterator(first()) {

            protected Comparable computeNext(Comparable previous)
            {
                return RegularContiguousSet.equalsOrThrow(previous, last) ? null : domain.next(previous);
            }

            protected volatile Object computeNext(Object obj)
            {
                return computeNext((Comparable)obj);
            }

            final Comparable last;
            final RegularContiguousSet this$0;

            
            {
                this.this$0 = RegularContiguousSet.this;
                super(firstOrNull);
                last = RegularContiguousSet.this.last();
            }
        }
;
    }

    public UnmodifiableIterator descendingIterator()
    {
        return new AbstractSequentialIterator(last()) {

            protected Comparable computeNext(Comparable previous)
            {
                return RegularContiguousSet.equalsOrThrow(previous, first) ? null : domain.previous(previous);
            }

            protected volatile Object computeNext(Object obj)
            {
                return computeNext((Comparable)obj);
            }

            final Comparable first;
            final RegularContiguousSet this$0;

            
            {
                this.this$0 = RegularContiguousSet.this;
                super(firstOrNull);
                first = RegularContiguousSet.this.first();
            }
        }
;
    }

    private static boolean equalsOrThrow(Comparable left, Comparable right)
    {
        return right != null && Range.compareOrThrow(left, right) == 0;
    }

    boolean isPartialView()
    {
        return false;
    }

    public Comparable first()
    {
        return range.lowerBound.leastValueAbove(domain);
    }

    public Comparable last()
    {
        return range.upperBound.greatestValueBelow(domain);
    }

    ImmutableList createAsList()
    {
        if(domain.supportsFastOffset)
            return new ImmutableAsList() {

                ImmutableSortedSet delegateCollection()
                {
                    return RegularContiguousSet.this;
                }

                public Comparable get(int i)
                {
                    Preconditions.checkElementIndex(i, size());
                    return domain.offset(first(), i);
                }

                volatile ImmutableCollection delegateCollection()
                {
                    return delegateCollection();
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final RegularContiguousSet this$0;

            
            {
                this.this$0 = RegularContiguousSet.this;
                super();
            }
            }
;
        else
            return super.createAsList();
    }

    public int size()
    {
        long distance = domain.distance(first(), last());
        return distance < 0x7fffffffL ? (int)distance + 1 : 0x7fffffff;
    }

    public boolean contains(Object object)
    {
        if(object == null)
            return false;
        try
        {
            return range.contains((Comparable)object);
        }
        catch(ClassCastException e)
        {
            return false;
        }
    }

    public boolean containsAll(Collection targets)
    {
        return Collections2.containsAllImpl(this, targets);
    }

    public boolean isEmpty()
    {
        return false;
    }

    public ContiguousSet intersection(ContiguousSet other)
    {
        Preconditions.checkNotNull(other);
        Preconditions.checkArgument(domain.equals(other.domain));
        if(other.isEmpty())
        {
            return other;
        } else
        {
            Comparable lowerEndpoint = (Comparable)Ordering.natural().max(first(), other.first());
            Comparable upperEndpoint = (Comparable)Ordering.natural().min(last(), other.last());
            return ((ContiguousSet) (lowerEndpoint.compareTo(upperEndpoint) > 0 ? new EmptyContiguousSet(domain) : ContiguousSet.create(Range.closed(lowerEndpoint, upperEndpoint), domain)));
        }
    }

    public Range range()
    {
        return range(BoundType.CLOSED, BoundType.CLOSED);
    }

    public Range range(BoundType lowerBoundType, BoundType upperBoundType)
    {
        return Range.create(range.lowerBound.withLowerBoundType(lowerBoundType, domain), range.upperBound.withUpperBoundType(upperBoundType, domain));
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof RegularContiguousSet)
        {
            RegularContiguousSet that = (RegularContiguousSet)object;
            if(domain.equals(that.domain))
                return first().equals(that.first()) && last().equals(that.last());
        }
        return super.equals(object);
    }

    public int hashCode()
    {
        return Sets.hashCodeImpl(this);
    }

    Object writeReplace()
    {
        return new SerializedForm(range, domain);
    }

    public volatile Object last()
    {
        return last();
    }

    public volatile Object first()
    {
        return first();
    }

    volatile ImmutableSortedSet tailSetImpl(Object obj, boolean flag)
    {
        return tailSetImpl((Comparable)obj, flag);
    }

    volatile ImmutableSortedSet subSetImpl(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subSetImpl((Comparable)obj, flag, (Comparable)obj1, flag1);
    }

    volatile ImmutableSortedSet headSetImpl(Object obj, boolean flag)
    {
        return headSetImpl((Comparable)obj, flag);
    }

    public volatile Iterator descendingIterator()
    {
        return descendingIterator();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final Range range;
    private static final long serialVersionUID = 0L;

}
