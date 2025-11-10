// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSortedSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableSortedSetFauxverideShim, RegularImmutableSortedSet, SortedIterable, ImmutableList, 
//            Ordering, SortedIterables, Iterables, ObjectArrays, 
//            Iterators, UnmodifiableIterator, ImmutableSet, ImmutableCollection

public abstract class ImmutableSortedSet extends ImmutableSortedSetFauxverideShim
    implements NavigableSet, SortedIterable
{
    private static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return (new Builder(comparator)).add((Object[])elements).build();
        }

        final Comparator comparator;
        final Object elements[];
        private static final long serialVersionUID = 0L;

        public SerializedForm(Comparator comparator, Object elements[])
        {
            this.comparator = comparator;
            this.elements = elements;
        }
    }

    public static final class Builder extends ImmutableSet.Builder
    {

        public Builder add(Object element)
        {
            super.add(element);
            return this;
        }

        public transient Builder add(Object elements[])
        {
            super.add(elements);
            return this;
        }

        public Builder addAll(Iterable elements)
        {
            super.addAll(elements);
            return this;
        }

        public Builder addAll(Iterator elements)
        {
            super.addAll(elements);
            return this;
        }

        public ImmutableSortedSet build()
        {
            Object contentsArray[] = (Object[])contents;
            ImmutableSortedSet result = ImmutableSortedSet.construct(comparator, size, contentsArray);
            size = result.size();
            forceCopy = true;
            return result;
        }

        public volatile ImmutableSet build()
        {
            return build();
        }

        public volatile ImmutableSet.Builder addAll(Iterator iterator1)
        {
            return addAll(iterator1);
        }

        public volatile ImmutableSet.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableSet.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableSet.Builder add(Object obj)
        {
            return add(obj);
        }

        public volatile ImmutableCollection.Builder addAll(Iterable iterable)
        {
            return addAll(iterable);
        }

        public volatile ImmutableCollection.Builder add(Object aobj[])
        {
            return add(aobj);
        }

        public volatile ImmutableCollection.ArrayBasedBuilder add(Object obj)
        {
            return add(obj);
        }

        public volatile ImmutableCollection build()
        {
            return build();
        }

        public volatile ImmutableCollection.Builder addAll(Iterator iterator1)
        {
            return addAll(iterator1);
        }

        public volatile ImmutableCollection.Builder add(Object obj)
        {
            return add(obj);
        }

        private final Comparator comparator;

        public Builder(Comparator comparator)
        {
            this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
        }
    }


    static RegularImmutableSortedSet emptySet(Comparator comparator)
    {
        if(Ordering.natural().equals(comparator))
            return RegularImmutableSortedSet.NATURAL_EMPTY_SET;
        else
            return new RegularImmutableSortedSet(ImmutableList.of(), comparator);
    }

    public static ImmutableSortedSet of()
    {
        return RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    }

    public static ImmutableSortedSet of(Comparable element)
    {
        return new RegularImmutableSortedSet(ImmutableList.of(element), Ordering.natural());
    }

    public static ImmutableSortedSet of(Comparable e1, Comparable e2)
    {
        return construct(Ordering.natural(), 2, new Comparable[] {
            e1, e2
        });
    }

    public static ImmutableSortedSet of(Comparable e1, Comparable e2, Comparable e3)
    {
        return construct(Ordering.natural(), 3, new Comparable[] {
            e1, e2, e3
        });
    }

    public static ImmutableSortedSet of(Comparable e1, Comparable e2, Comparable e3, Comparable e4)
    {
        return construct(Ordering.natural(), 4, new Comparable[] {
            e1, e2, e3, e4
        });
    }

    public static ImmutableSortedSet of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5)
    {
        return construct(Ordering.natural(), 5, new Comparable[] {
            e1, e2, e3, e4, e5
        });
    }

    public static transient ImmutableSortedSet of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5, Comparable e6, Comparable remaining[])
    {
        Comparable contents[] = new Comparable[6 + remaining.length];
        contents[0] = e1;
        contents[1] = e2;
        contents[2] = e3;
        contents[3] = e4;
        contents[4] = e5;
        contents[5] = e6;
        System.arraycopy(remaining, 0, contents, 6, remaining.length);
        return construct(Ordering.natural(), contents.length, (Comparable[])contents);
    }

    public static ImmutableSortedSet copyOf(Comparable elements[])
    {
        return construct(Ordering.natural(), elements.length, (Object[])elements.clone());
    }

    public static ImmutableSortedSet copyOf(Iterable elements)
    {
        Ordering naturalOrder = Ordering.natural();
        return copyOf(((Comparator) (naturalOrder)), elements);
    }

    public static ImmutableSortedSet copyOf(Collection elements)
    {
        Ordering naturalOrder = Ordering.natural();
        return copyOf(((Comparator) (naturalOrder)), elements);
    }

    public static ImmutableSortedSet copyOf(Iterator elements)
    {
        Ordering naturalOrder = Ordering.natural();
        return copyOf(((Comparator) (naturalOrder)), elements);
    }

    public static ImmutableSortedSet copyOf(Comparator comparator, Iterator elements)
    {
        return (new Builder(comparator)).addAll(elements).build();
    }

    public static ImmutableSortedSet copyOf(Comparator comparator, Iterable elements)
    {
        Preconditions.checkNotNull(comparator);
        boolean hasSameComparator = SortedIterables.hasSameComparator(comparator, elements);
        if(hasSameComparator && (elements instanceof ImmutableSortedSet))
        {
            ImmutableSortedSet original = (ImmutableSortedSet)elements;
            if(!original.isPartialView())
                return original;
        }
        Object array[] = (Object[])Iterables.toArray(elements);
        return construct(comparator, array.length, array);
    }

    public static ImmutableSortedSet copyOf(Comparator comparator, Collection elements)
    {
        return copyOf(comparator, ((Iterable) (elements)));
    }

    public static ImmutableSortedSet copyOfSorted(SortedSet sortedSet)
    {
        Comparator comparator = SortedIterables.comparator(sortedSet);
        ImmutableList list = ImmutableList.copyOf(sortedSet);
        if(list.isEmpty())
            return emptySet(comparator);
        else
            return new RegularImmutableSortedSet(list, comparator);
    }

    static transient ImmutableSortedSet construct(Comparator comparator, int n, Object contents[])
    {
        if(n == 0)
            return emptySet(comparator);
        ObjectArrays.checkElementsNotNull(contents, n);
        Arrays.sort(contents, 0, n, comparator);
        int uniques = 1;
        for(int i = 1; i < n; i++)
        {
            Object cur = contents[i];
            Object prev = contents[uniques - 1];
            if(comparator.compare(cur, prev) != 0)
                contents[uniques++] = cur;
        }

        Arrays.fill(contents, uniques, n, null);
        if(uniques < contents.length / 2)
            contents = Arrays.copyOf(contents, uniques);
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(contents, uniques), comparator);
    }

    public static Builder orderedBy(Comparator comparator)
    {
        return new Builder(comparator);
    }

    public static Builder reverseOrder()
    {
        return new Builder(Collections.reverseOrder());
    }

    public static Builder naturalOrder()
    {
        return new Builder(Ordering.natural());
    }

    int unsafeCompare(Object a, Object b)
    {
        return unsafeCompare(comparator, a, b);
    }

    static int unsafeCompare(Comparator comparator, Object a, Object b)
    {
        Comparator unsafeComparator = comparator;
        return unsafeComparator.compare(a, b);
    }

    ImmutableSortedSet(Comparator comparator)
    {
        this.comparator = comparator;
    }

    public Comparator comparator()
    {
        return comparator;
    }

    public abstract UnmodifiableIterator iterator();

    public ImmutableSortedSet headSet(Object toElement)
    {
        return headSet(toElement, false);
    }

    public ImmutableSortedSet headSet(Object toElement, boolean inclusive)
    {
        return headSetImpl(Preconditions.checkNotNull(toElement), inclusive);
    }

    public ImmutableSortedSet subSet(Object fromElement, Object toElement)
    {
        return subSet(fromElement, true, toElement, false);
    }

    public ImmutableSortedSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
    {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(toElement);
        Preconditions.checkArgument(comparator.compare(fromElement, toElement) <= 0);
        return subSetImpl(fromElement, fromInclusive, toElement, toInclusive);
    }

    public ImmutableSortedSet tailSet(Object fromElement)
    {
        return tailSet(fromElement, true);
    }

    public ImmutableSortedSet tailSet(Object fromElement, boolean inclusive)
    {
        return tailSetImpl(Preconditions.checkNotNull(fromElement), inclusive);
    }

    abstract ImmutableSortedSet headSetImpl(Object obj, boolean flag);

    abstract ImmutableSortedSet subSetImpl(Object obj, boolean flag, Object obj1, boolean flag1);

    abstract ImmutableSortedSet tailSetImpl(Object obj, boolean flag);

    public Object lower(Object e)
    {
        return Iterators.getNext(headSet(e, false).descendingIterator(), null);
    }

    public Object floor(Object e)
    {
        return Iterators.getNext(headSet(e, true).descendingIterator(), null);
    }

    public Object ceiling(Object e)
    {
        return Iterables.getFirst(tailSet(e, true), null);
    }

    public Object higher(Object e)
    {
        return Iterables.getFirst(tailSet(e, false), null);
    }

    public Object first()
    {
        return iterator().next();
    }

    public Object last()
    {
        return descendingIterator().next();
    }

    /**
     * @deprecated Method pollFirst is deprecated
     */

    public final Object pollFirst()
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method pollLast is deprecated
     */

    public final Object pollLast()
    {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet descendingSet()
    {
        ImmutableSortedSet result = descendingSet;
        if(result == null)
        {
            result = descendingSet = createDescendingSet();
            result.descendingSet = this;
        }
        return result;
    }

    abstract ImmutableSortedSet createDescendingSet();

    public abstract UnmodifiableIterator descendingIterator();

    abstract int indexOf(Object obj);

    private void readObject(ObjectInputStream unused)
        throws InvalidObjectException
    {
        throw new InvalidObjectException("Use SerializedForm");
    }

    Object writeReplace()
    {
        return new SerializedForm(comparator, toArray());
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile SortedSet tailSet(Object obj)
    {
        return tailSet(obj);
    }

    public volatile SortedSet headSet(Object obj)
    {
        return headSet(obj);
    }

    public volatile SortedSet subSet(Object obj, Object obj1)
    {
        return subSet(obj, obj1);
    }

    public volatile NavigableSet tailSet(Object obj, boolean flag)
    {
        return tailSet(obj, flag);
    }

    public volatile NavigableSet headSet(Object obj, boolean flag)
    {
        return headSet(obj, flag);
    }

    public volatile NavigableSet subSet(Object obj, boolean flag, Object obj1, boolean flag1)
    {
        return subSet(obj, flag, obj1, flag1);
    }

    public volatile Iterator descendingIterator()
    {
        return descendingIterator();
    }

    public volatile NavigableSet descendingSet()
    {
        return descendingSet();
    }

    final transient Comparator comparator;
    transient ImmutableSortedSet descendingSet;
}
