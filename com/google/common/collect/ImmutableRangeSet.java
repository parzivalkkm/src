// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableRangeSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractRangeSet, Range, RegularImmutableSortedSet, ImmutableList, 
//            RangeSet, TreeRangeSet, Ordering, SortedLists, 
//            Cut, ImmutableSet, Iterables, ImmutableSortedSet, 
//            DiscreteDomain, PeekingIterator, Lists, Iterators, 
//            DescendingImmutableSortedSet, ContiguousSet, BoundType, UnmodifiableIterator, 
//            AbstractIterator

public final class ImmutableRangeSet extends AbstractRangeSet
    implements Serializable
{
    private static final class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            if(ranges.isEmpty())
                return ImmutableRangeSet.of();
            if(ranges.equals(ImmutableList.of(Range.all())))
                return ImmutableRangeSet.all();
            else
                return new ImmutableRangeSet(ranges);
        }

        private final ImmutableList ranges;

        SerializedForm(ImmutableList ranges)
        {
            this.ranges = ranges;
        }
    }

    public static class Builder
    {

        public Builder add(Range range)
        {
            Preconditions.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
            ranges.add(range);
            return this;
        }

        public Builder addAll(RangeSet ranges)
        {
            return addAll(((Iterable) (ranges.asRanges())));
        }

        public Builder addAll(Iterable ranges)
        {
            Range range;
            for(Iterator iterator = ranges.iterator(); iterator.hasNext(); add(range))
                range = (Range)iterator.next();

            return this;
        }

        public ImmutableRangeSet build()
        {
            ImmutableList.Builder mergedRangesBuilder = new ImmutableList.Builder(ranges.size());
            Collections.sort(ranges, Range.rangeLexOrdering());
            Range range;
label0:
            for(PeekingIterator peekingItr = Iterators.peekingIterator(ranges.iterator()); peekingItr.hasNext(); mergedRangesBuilder.add(range))
            {
                range = (Range)peekingItr.next();
                do
                {
                    if(!peekingItr.hasNext())
                        continue label0;
                    Range nextRange = (Range)peekingItr.peek();
                    if(!range.isConnected(nextRange))
                        continue label0;
                    Preconditions.checkArgument(range.intersection(nextRange).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", range, nextRange);
                    range = range.span((Range)peekingItr.next());
                } while(true);
            }

            ImmutableList mergedRanges = mergedRangesBuilder.build();
            if(mergedRanges.isEmpty())
                return ImmutableRangeSet.of();
            if(mergedRanges.size() == 1 && ((Range)Iterables.getOnlyElement(mergedRanges)).equals(Range.all()))
                return ImmutableRangeSet.all();
            else
                return new ImmutableRangeSet(mergedRanges);
        }

        private final List ranges = Lists.newArrayList();

        public Builder()
        {
        }
    }

    private static class AsSetSerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return (new ImmutableRangeSet(ranges)).asSet(domain);
        }

        private final ImmutableList ranges;
        private final DiscreteDomain domain;

        AsSetSerializedForm(ImmutableList ranges, DiscreteDomain domain)
        {
            this.ranges = ranges;
            this.domain = domain;
        }
    }

    private final class AsSet extends ImmutableSortedSet
    {

        public int size()
        {
            Integer result = size;
            if(result == null)
            {
                long total = 0L;
                UnmodifiableIterator unmodifiableiterator = ranges.iterator();
                do
                {
                    if(!unmodifiableiterator.hasNext())
                        break;
                    Range range = (Range)unmodifiableiterator.next();
                    total += ContiguousSet.create(range, domain).size();
                } while(total < 0x7fffffffL);
                result = size = Integer.valueOf(Ints.saturatedCast(total));
            }
            return result.intValue();
        }

        public UnmodifiableIterator iterator()
        {
            return new AbstractIterator() {

                protected Comparable computeNext()
                {
                    while(!elemItr.hasNext()) 
                        if(rangeItr.hasNext())
                            elemItr = ContiguousSet.create((Range)rangeItr.next(), domain).iterator();
                        else
                            return (Comparable)endOfData();
                    return (Comparable)elemItr.next();
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                final Iterator rangeItr;
                Iterator elemItr;
                final AsSet this$1;

                
                {
                    this.this$1 = AsSet.this;
                    super();
                    rangeItr = ranges.iterator();
                    elemItr = Iterators.emptyIterator();
                }
            }
;
        }

        public UnmodifiableIterator descendingIterator()
        {
            return new AbstractIterator() {

                protected Comparable computeNext()
                {
                    while(!elemItr.hasNext()) 
                        if(rangeItr.hasNext())
                            elemItr = ContiguousSet.create((Range)rangeItr.next(), domain).descendingIterator();
                        else
                            return (Comparable)endOfData();
                    return (Comparable)elemItr.next();
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                final Iterator rangeItr;
                Iterator elemItr;
                final AsSet this$1;

                
                {
                    this.this$1 = AsSet.this;
                    super();
                    rangeItr = ranges.reverse().iterator();
                    elemItr = Iterators.emptyIterator();
                }
            }
;
        }

        ImmutableSortedSet subSet(Range range)
        {
            return subRangeSet(range).asSet(domain);
        }

        ImmutableSortedSet headSetImpl(Comparable toElement, boolean inclusive)
        {
            return subSet(Range.upTo(toElement, BoundType.forBoolean(inclusive)));
        }

        ImmutableSortedSet subSetImpl(Comparable fromElement, boolean fromInclusive, Comparable toElement, boolean toInclusive)
        {
            if(!fromInclusive && !toInclusive && Range.compareOrThrow(fromElement, toElement) == 0)
                return ImmutableSortedSet.of();
            else
                return subSet(Range.range(fromElement, BoundType.forBoolean(fromInclusive), toElement, BoundType.forBoolean(toInclusive)));
        }

        ImmutableSortedSet tailSetImpl(Comparable fromElement, boolean inclusive)
        {
            return subSet(Range.downTo(fromElement, BoundType.forBoolean(inclusive)));
        }

        public boolean contains(Object o)
        {
            if(o == null)
                return false;
            try
            {
                Comparable c = (Comparable)o;
                return ImmutableRangeSet.this.contains(c);
            }
            catch(ClassCastException e)
            {
                return false;
            }
        }

        int indexOf(Object target)
        {
            if(contains(target))
            {
                Comparable c = (Comparable)target;
                long total = 0L;
                for(UnmodifiableIterator unmodifiableiterator = ranges.iterator(); unmodifiableiterator.hasNext();)
                {
                    Range range = (Range)unmodifiableiterator.next();
                    if(range.contains(c))
                        return Ints.saturatedCast(total + (long)ContiguousSet.create(range, domain).indexOf(c));
                    total += ContiguousSet.create(range, domain).size();
                }

                throw new AssertionError("impossible");
            } else
            {
                return -1;
            }
        }

        ImmutableSortedSet createDescendingSet()
        {
            return new DescendingImmutableSortedSet(this);
        }

        boolean isPartialView()
        {
            return ranges.isPartialView();
        }

        public String toString()
        {
            return ranges.toString();
        }

        Object writeReplace()
        {
            return new AsSetSerializedForm(ranges, domain);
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

        private final DiscreteDomain domain;
        private transient Integer size;
        final ImmutableRangeSet this$0;


        AsSet(DiscreteDomain domain)
        {
            this$0 = ImmutableRangeSet.this;
            super(Ordering.natural());
            this.domain = domain;
        }
    }

    private final class ComplementRanges extends ImmutableList
    {

        public int size()
        {
            return size;
        }

        public Range get(int index)
        {
            Preconditions.checkElementIndex(index, size);
            Cut lowerBound;
            if(positiveBoundedBelow)
                lowerBound = index != 0 ? ((Range)ranges.get(index - 1)).upperBound : Cut.belowAll();
            else
                lowerBound = ((Range)ranges.get(index)).upperBound;
            Cut upperBound;
            if(positiveBoundedAbove && index == size - 1)
                upperBound = Cut.aboveAll();
            else
                upperBound = ((Range)ranges.get(index + (positiveBoundedBelow ? 0 : 1))).lowerBound;
            return Range.create(lowerBound, upperBound);
        }

        boolean isPartialView()
        {
            return true;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final boolean positiveBoundedBelow;
        private final boolean positiveBoundedAbove;
        private final int size;
        final ImmutableRangeSet this$0;

        ComplementRanges()
        {
            this$0 = ImmutableRangeSet.this;
            super();
            positiveBoundedBelow = ((Range)ranges.get(0)).hasLowerBound();
            positiveBoundedAbove = ((Range)Iterables.getLast(ranges)).hasUpperBound();
            int size = ranges.size() - 1;
            if(positiveBoundedBelow)
                size++;
            if(positiveBoundedAbove)
                size++;
            this.size = size;
        }
    }


    public static ImmutableRangeSet of()
    {
        return EMPTY;
    }

    public static ImmutableRangeSet of(Range range)
    {
        Preconditions.checkNotNull(range);
        if(range.isEmpty())
            return of();
        if(range.equals(Range.all()))
            return all();
        else
            return new ImmutableRangeSet(ImmutableList.of(range));
    }

    static ImmutableRangeSet all()
    {
        return ALL;
    }

    public static ImmutableRangeSet copyOf(RangeSet rangeSet)
    {
        Preconditions.checkNotNull(rangeSet);
        if(rangeSet.isEmpty())
            return of();
        if(rangeSet.encloses(Range.all()))
            return all();
        if(rangeSet instanceof ImmutableRangeSet)
        {
            ImmutableRangeSet immutableRangeSet = (ImmutableRangeSet)rangeSet;
            if(!immutableRangeSet.isPartialView())
                return immutableRangeSet;
        }
        return new ImmutableRangeSet(ImmutableList.copyOf(rangeSet.asRanges()));
    }

    public static ImmutableRangeSet copyOf(Iterable ranges)
    {
        return (new Builder()).addAll(ranges).build();
    }

    public static ImmutableRangeSet unionOf(Iterable ranges)
    {
        return copyOf(TreeRangeSet.create(ranges));
    }

    ImmutableRangeSet(ImmutableList ranges)
    {
        this.ranges = ranges;
    }

    private ImmutableRangeSet(ImmutableList ranges, ImmutableRangeSet complement)
    {
        this.ranges = ranges;
        this.complement = complement;
    }

    public boolean intersects(Range otherRange)
    {
        int ceilingIndex = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), otherRange.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if(ceilingIndex < ranges.size() && ((Range)ranges.get(ceilingIndex)).isConnected(otherRange) && !((Range)ranges.get(ceilingIndex)).intersection(otherRange).isEmpty())
            return true;
        else
            return ceilingIndex > 0 && ((Range)ranges.get(ceilingIndex - 1)).isConnected(otherRange) && !((Range)ranges.get(ceilingIndex - 1)).intersection(otherRange).isEmpty();
    }

    public boolean encloses(Range otherRange)
    {
        int index = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), otherRange.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return index != -1 && ((Range)ranges.get(index)).encloses(otherRange);
    }

    public Range rangeContaining(Comparable value)
    {
        int index = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), Cut.belowValue(value), Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(index != -1)
        {
            Range range = (Range)ranges.get(index);
            return range.contains(value) ? range : null;
        } else
        {
            return null;
        }
    }

    public Range span()
    {
        if(ranges.isEmpty())
            throw new NoSuchElementException();
        else
            return Range.create(((Range)ranges.get(0)).lowerBound, ((Range)ranges.get(ranges.size() - 1)).upperBound);
    }

    public boolean isEmpty()
    {
        return ranges.isEmpty();
    }

    /**
     * @deprecated Method add is deprecated
     */

    public void add(Range range)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method addAll is deprecated
     */

    public void addAll(RangeSet other)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method addAll is deprecated
     */

    public void addAll(Iterable other)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method remove is deprecated
     */

    public void remove(Range range)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public void removeAll(RangeSet other)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method removeAll is deprecated
     */

    public void removeAll(Iterable other)
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableSet asRanges()
    {
        if(ranges.isEmpty())
            return ImmutableSet.of();
        else
            return new RegularImmutableSortedSet(ranges, Range.rangeLexOrdering());
    }

    public ImmutableSet asDescendingSetOfRanges()
    {
        if(ranges.isEmpty())
            return ImmutableSet.of();
        else
            return new RegularImmutableSortedSet(ranges.reverse(), Range.rangeLexOrdering().reverse());
    }

    public ImmutableRangeSet complement()
    {
        ImmutableRangeSet result = complement;
        if(result != null)
            return result;
        if(ranges.isEmpty())
            return complement = all();
        if(ranges.size() == 1 && ((Range)ranges.get(0)).equals(Range.all()))
        {
            return complement = of();
        } else
        {
            ImmutableList complementRanges = new ComplementRanges();
            result = complement = new ImmutableRangeSet(complementRanges, this);
            return result;
        }
    }

    public ImmutableRangeSet union(RangeSet other)
    {
        return unionOf(Iterables.concat(asRanges(), other.asRanges()));
    }

    public ImmutableRangeSet intersection(RangeSet other)
    {
        RangeSet copy = TreeRangeSet.create(this);
        copy.removeAll(other.complement());
        return copyOf(copy);
    }

    public ImmutableRangeSet difference(RangeSet other)
    {
        RangeSet copy = TreeRangeSet.create(this);
        copy.removeAll(other);
        return copyOf(copy);
    }

    private ImmutableList intersectRanges(final Range range)
    {
        if(ranges.isEmpty() || range.isEmpty())
            return ImmutableList.of();
        if(range.encloses(span()))
            return ranges;
        final int fromIndex;
        if(range.hasLowerBound())
            fromIndex = SortedLists.binarySearch(ranges, Range.upperBoundFn(), range.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        else
            fromIndex = 0;
        int toIndex;
        if(range.hasUpperBound())
            toIndex = SortedLists.binarySearch(ranges, Range.lowerBoundFn(), range.upperBound, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        else
            toIndex = ranges.size();
        final int length = toIndex - fromIndex;
        if(length == 0)
            return ImmutableList.of();
        else
            return new ImmutableList() {

                public int size()
                {
                    return length;
                }

                public Range get(int index)
                {
                    Preconditions.checkElementIndex(index, length);
                    if(index == 0 || index == length - 1)
                        return ((Range)ranges.get(index + fromIndex)).intersection(range);
                    else
                        return (Range)ranges.get(index + fromIndex);
                }

                boolean isPartialView()
                {
                    return true;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final int val$length;
                final int val$fromIndex;
                final Range val$range;
                final ImmutableRangeSet this$0;

            
            {
                this.this$0 = ImmutableRangeSet.this;
                length = i;
                fromIndex = j;
                range = range1;
                super();
            }
            }
;
    }

    public ImmutableRangeSet subRangeSet(Range range)
    {
        if(!isEmpty())
        {
            Range span = span();
            if(range.encloses(span))
                return this;
            if(range.isConnected(span))
                return new ImmutableRangeSet(intersectRanges(range));
        }
        return of();
    }

    public ImmutableSortedSet asSet(DiscreteDomain domain)
    {
        Preconditions.checkNotNull(domain);
        if(isEmpty())
            return ImmutableSortedSet.of();
        Range span = span().canonical(domain);
        if(!span.hasLowerBound())
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        if(!span.hasUpperBound())
            try
            {
                domain.maxValue();
            }
            catch(NoSuchElementException e)
            {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        return new AsSet(domain);
    }

    boolean isPartialView()
    {
        return ranges.isPartialView();
    }

    public static Builder builder()
    {
        return new Builder();
    }

    Object writeReplace()
    {
        return new SerializedForm(ranges);
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile boolean enclosesAll(Iterable iterable)
    {
        return super.enclosesAll(iterable);
    }

    public volatile boolean enclosesAll(RangeSet rangeset)
    {
        return super.enclosesAll(rangeset);
    }

    public volatile void clear()
    {
        super.clear();
    }

    public volatile boolean contains(Comparable comparable)
    {
        return super.contains(comparable);
    }

    public volatile RangeSet subRangeSet(Range range)
    {
        return subRangeSet(range);
    }

    public volatile RangeSet complement()
    {
        return complement();
    }

    public volatile Set asDescendingSetOfRanges()
    {
        return asDescendingSetOfRanges();
    }

    public volatile Set asRanges()
    {
        return asRanges();
    }

    private static final ImmutableRangeSet EMPTY = new ImmutableRangeSet(ImmutableList.of());
    private static final ImmutableRangeSet ALL = new ImmutableRangeSet(ImmutableList.of(Range.all()));
    private final transient ImmutableList ranges;
    private transient ImmutableRangeSet complement;


}
