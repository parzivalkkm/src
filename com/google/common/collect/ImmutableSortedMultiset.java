// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSortedMultiset.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedMultisetFauxverideShim, RegularImmutableSortedSet, RegularImmutableSortedMultiset, DescendingImmutableSortedMultiset, 
//            SortedMultiset, ImmutableSortedSet, Ordering, Lists, 
//            ImmutableSet, ImmutableList, Multiset, BoundType, 
//            ImmutableCollection, CollectPreconditions, ImmutableMultiset

public abstract class ImmutableSortedMultiset extends ImmutableSortedMultisetFauxverideShim
    implements SortedMultiset
{
    private static final class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            int n = elements.length;
            Builder builder = new Builder(comparator);
            for(int i = 0; i < n; i++)
                builder.addCopies(elements[i], counts[i]);

            return builder.build();
        }

        final Comparator comparator;
        final Object elements[];
        final int counts[];

        SerializedForm(SortedMultiset multiset)
        {
            comparator = multiset.comparator();
            int n = multiset.entrySet().size();
            elements = (Object[])new Object[n];
            counts = new int[n];
            int i = 0;
            for(Iterator iterator = multiset.entrySet().iterator(); iterator.hasNext();)
            {
                Multiset.Entry entry = (Multiset.Entry)iterator.next();
                elements[i] = entry.getElement();
                counts[i] = entry.getCount();
                i++;
            }

        }
    }

    public static class Builder extends ImmutableMultiset.Builder
    {

        private void maintenance()
        {
            if(length == elements.length)
                dedupAndCoalesce(true);
            else
            if(forceCopyElements)
                elements = Arrays.copyOf(elements, elements.length);
            forceCopyElements = false;
        }

        private void dedupAndCoalesce(boolean maybeExpand)
        {
            if(length == 0)
                return;
            Object sortedElements[] = Arrays.copyOf(elements, length);
            Arrays.sort(sortedElements, comparator);
            int uniques = 1;
            for(int i = 1; i < sortedElements.length; i++)
                if(comparator.compare(sortedElements[uniques - 1], sortedElements[i]) < 0)
                {
                    sortedElements[uniques] = sortedElements[i];
                    uniques++;
                }

            Arrays.fill(sortedElements, uniques, length, null);
            if(maybeExpand && uniques * 4 > length * 3)
                sortedElements = Arrays.copyOf(sortedElements, IntMath.saturatedAdd(length, length / 2 + 1));
            int sortedCounts[] = new int[sortedElements.length];
            for(int i = 0; i < length; i++)
            {
                int index = Arrays.binarySearch(sortedElements, 0, uniques, elements[i], comparator);
                if(counts[i] >= 0)
                    sortedCounts[index] += counts[i];
                else
                    sortedCounts[index] = ~counts[i];
            }

            elements = sortedElements;
            counts = sortedCounts;
            length = uniques;
        }

        public Builder add(Object element)
        {
            return addCopies(element, 1);
        }

        public transient Builder add(Object elements[])
        {
            Object aobj[] = elements;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object element = aobj[j];
                add(element);
            }

            return this;
        }

        public Builder addCopies(Object element, int occurrences)
        {
            Preconditions.checkNotNull(element);
            CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if(occurrences == 0)
            {
                return this;
            } else
            {
                maintenance();
                elements[length] = element;
                counts[length] = occurrences;
                length++;
                return this;
            }
        }

        public Builder setCount(Object element, int count)
        {
            Preconditions.checkNotNull(element);
            CollectPreconditions.checkNonnegative(count, "count");
            maintenance();
            elements[length] = element;
            counts[length] = ~count;
            length++;
            return this;
        }

        public Builder addAll(Iterable elements)
        {
            if(elements instanceof Multiset)
            {
                Multiset.Entry entry;
                for(Iterator iterator = ((Multiset)elements).entrySet().iterator(); iterator.hasNext(); addCopies(entry.getElement(), entry.getCount()))
                    entry = (Multiset.Entry)iterator.next();

            } else
            {
                Object e;
                for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); add(e))
                    e = iterator1.next();

            }
            return this;
        }

        public Builder addAll(Iterator elements)
        {
            for(; elements.hasNext(); add(elements.next()));
            return this;
        }

        private void dedupAndCoalesceAndDeleteEmpty()
        {
            dedupAndCoalesce(false);
            int size = 0;
            for(int i = 0; i < length; i++)
                if(counts[i] > 0)
                {
                    elements[size] = elements[i];
                    counts[size] = counts[i];
                    size++;
                }

            Arrays.fill(elements, size, length, null);
            Arrays.fill(counts, size, length, 0);
            length = size;
        }

        public ImmutableSortedMultiset build()
        {
            dedupAndCoalesceAndDeleteEmpty();
            if(length == 0)
                return ImmutableSortedMultiset.emptyMultiset(comparator);
            RegularImmutableSortedSet elementSet = (RegularImmutableSortedSet)ImmutableSortedSet.construct(comparator, length, elements);
            long cumulativeCounts[] = new long[length + 1];
            for(int i = 0; i < length; i++)
                cumulativeCounts[i + 1] = cumulativeCounts[i] + (long)counts[i];

            forceCopyElements = true;
            return new RegularImmutableSortedMultiset(elementSet, cumulativeCounts, 0, length);
        }

        public volatile ImmutableMultiset build()
        {
            return build();
        }

        public volatile ImmutableMultiset.Builder addAll(Iterator iterator)
        {
            return addAll(iterator);
        }

        public volatile ImmutableMultiset.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableMultiset.Builder setCount(Object obj, int i)
        {
            return setCount(obj, i);
        }

        public volatile ImmutableMultiset.Builder addCopies(Object obj, int i)
        {
            return addCopies(obj, i);
        }

        public volatile ImmutableMultiset.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableMultiset.Builder add(Object obj)
        {
            return add(obj);
        }

        public volatile ImmutableCollection build()
        {
            return build();
        }

        public volatile ImmutableCollection.Builder addAll(Iterator iterator)
        {
            return addAll(iterator);
        }

        public volatile ImmutableCollection.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableCollection.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableCollection.Builder add(Object obj)
        {
            return add(obj);
        }

        private final Comparator comparator;
        Object elements[];
        private int counts[];
        private int length;
        private boolean forceCopyElements;

        public Builder(Comparator comparator)
        {
            super(true);
            this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
            elements = (Object[])new Object[4];
            counts = new int[4];
        }
    }


    public static ImmutableSortedMultiset of()
    {
        return RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    public static ImmutableSortedMultiset of(Comparable element)
    {
        RegularImmutableSortedSet elementSet = (RegularImmutableSortedSet)ImmutableSortedSet.of(element);
        long cumulativeCounts[] = {
            0L, 1L
        };
        return new RegularImmutableSortedMultiset(elementSet, cumulativeCounts, 0, 1);
    }

    public static ImmutableSortedMultiset of(Comparable e1, Comparable e2)
    {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[] {
            e1, e2
        }));
    }

    public static ImmutableSortedMultiset of(Comparable e1, Comparable e2, Comparable e3)
    {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[] {
            e1, e2, e3
        }));
    }

    public static ImmutableSortedMultiset of(Comparable e1, Comparable e2, Comparable e3, Comparable e4)
    {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[] {
            e1, e2, e3, e4
        }));
    }

    public static ImmutableSortedMultiset of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5)
    {
        return copyOf(Ordering.natural(), Arrays.asList(new Comparable[] {
            e1, e2, e3, e4, e5
        }));
    }

    public static transient ImmutableSortedMultiset of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5, Comparable e6, Comparable remaining[])
    {
        int size = remaining.length + 6;
        java.util.List all = Lists.newArrayListWithCapacity(size);
        Collections.addAll(all, new Comparable[] {
            e1, e2, e3, e4, e5, e6
        });
        Collections.addAll(all, remaining);
        return copyOf(Ordering.natural(), all);
    }

    public static ImmutableSortedMultiset copyOf(Comparable elements[])
    {
        return copyOf(((Comparator) (Ordering.natural())), ((Iterable) (Arrays.asList(elements))));
    }

    public static ImmutableSortedMultiset copyOf(Iterable elements)
    {
        Ordering naturalOrder = Ordering.natural();
        return copyOf(((Comparator) (naturalOrder)), elements);
    }

    public static ImmutableSortedMultiset copyOf(Iterator elements)
    {
        Ordering naturalOrder = Ordering.natural();
        return copyOf(((Comparator) (naturalOrder)), elements);
    }

    public static ImmutableSortedMultiset copyOf(Comparator comparator, Iterator elements)
    {
        Preconditions.checkNotNull(comparator);
        return (new Builder(comparator)).addAll(elements).build();
    }

    public static ImmutableSortedMultiset copyOf(Comparator comparator, Iterable elements)
    {
        if(elements instanceof ImmutableSortedMultiset)
        {
            ImmutableSortedMultiset multiset = (ImmutableSortedMultiset)elements;
            if(comparator.equals(multiset.comparator()))
                if(multiset.isPartialView())
                    return copyOfSortedEntries(comparator, multiset.entrySet().asList());
                else
                    return multiset;
        }
        return (new Builder(comparator)).addAll(elements).build();
    }

    public static ImmutableSortedMultiset copyOfSorted(SortedMultiset sortedMultiset)
    {
        return copyOfSortedEntries(sortedMultiset.comparator(), Lists.newArrayList(sortedMultiset.entrySet()));
    }

    private static ImmutableSortedMultiset copyOfSortedEntries(Comparator comparator, Collection entries)
    {
        if(entries.isEmpty())
            return emptyMultiset(comparator);
        ImmutableList.Builder elementsBuilder = new ImmutableList.Builder(entries.size());
        long cumulativeCounts[] = new long[entries.size() + 1];
        int i = 0;
        for(Iterator iterator = entries.iterator(); iterator.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)iterator.next();
            elementsBuilder.add(entry.getElement());
            cumulativeCounts[i + 1] = cumulativeCounts[i] + (long)entry.getCount();
            i++;
        }

        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(elementsBuilder.build(), comparator), cumulativeCounts, 0, entries.size());
    }

    static ImmutableSortedMultiset emptyMultiset(Comparator comparator)
    {
        if(Ordering.natural().equals(comparator))
            return RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
        else
            return new RegularImmutableSortedMultiset(comparator);
    }

    ImmutableSortedMultiset()
    {
    }

    public final Comparator comparator()
    {
        return elementSet().comparator();
    }

    public abstract ImmutableSortedSet elementSet();

    public ImmutableSortedMultiset descendingMultiset()
    {
        ImmutableSortedMultiset result = descendingMultiset;
        if(result == null)
            return descendingMultiset = ((ImmutableSortedMultiset) (isEmpty() ? emptyMultiset(Ordering.from(comparator()).reverse()) : ((ImmutableSortedMultiset) (new DescendingImmutableSortedMultiset(this)))));
        else
            return result;
    }

    /**
     * @deprecated Method pollFirstEntry is deprecated
     */

    public final Multiset.Entry pollFirstEntry()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method pollLastEntry is deprecated
     */

    public final Multiset.Entry pollLastEntry()
    {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableSortedMultiset headMultiset(Object obj, BoundType boundtype);

    public ImmutableSortedMultiset subMultiset(Object lowerBound, BoundType lowerBoundType, Object upperBound, BoundType upperBoundType)
    {
        Preconditions.checkArgument(comparator().compare(lowerBound, upperBound) <= 0, "Expected lowerBound <= upperBound but %s > %s", lowerBound, upperBound);
        return tailMultiset(lowerBound, lowerBoundType).headMultiset(upperBound, upperBoundType);
    }

    public abstract ImmutableSortedMultiset tailMultiset(Object obj, BoundType boundtype);

    public static Builder orderedBy(Comparator comparator)
    {
        return new Builder(comparator);
    }

    public static Builder reverseOrder()
    {
        return new Builder(Ordering.natural().reverse());
    }

    public static Builder naturalOrder()
    {
        return new Builder(Ordering.natural());
    }

    Object writeReplace()
    {
        return new SerializedForm(this);
    }

    public volatile ImmutableSet elementSet()
    {
        return elementSet();
    }

    public volatile Set elementSet()
    {
        return elementSet();
    }

    public volatile SortedMultiset tailMultiset(Object obj, BoundType boundtype)
    {
        return tailMultiset(obj, boundtype);
    }

    public volatile SortedMultiset subMultiset(Object obj, BoundType boundtype, Object obj1, BoundType boundtype1)
    {
        return subMultiset(obj, boundtype, obj1, boundtype1);
    }

    public volatile SortedMultiset headMultiset(Object obj, BoundType boundtype)
    {
        return headMultiset(obj, boundtype);
    }

    public volatile SortedMultiset descendingMultiset()
    {
        return descendingMultiset();
    }

    public volatile NavigableSet elementSet()
    {
        return elementSet();
    }

    public volatile SortedSet elementSet()
    {
        return elementSet();
    }

    transient ImmutableSortedMultiset descendingMultiset;
}
