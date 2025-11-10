// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lists.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

// Referenced classes of package com.google.common.collect:
//            ImmutableList, Collections2, Iterators, CollectPreconditions, 
//            Iterables, CartesianList, TransformedListIterator

public final class Lists
{
    private static class RandomAccessListWrapper extends AbstractListWrapper
        implements RandomAccess
    {

        RandomAccessListWrapper(List backingList)
        {
            super(backingList);
        }
    }

    private static class AbstractListWrapper extends AbstractList
    {

        public void add(int index, Object element)
        {
            backingList.add(index, element);
        }

        public boolean addAll(int index, Collection c)
        {
            return backingList.addAll(index, c);
        }

        public Object get(int index)
        {
            return backingList.get(index);
        }

        public Object remove(int index)
        {
            return backingList.remove(index);
        }

        public Object set(int index, Object element)
        {
            return backingList.set(index, element);
        }

        public boolean contains(Object o)
        {
            return backingList.contains(o);
        }

        public int size()
        {
            return backingList.size();
        }

        final List backingList;

        AbstractListWrapper(List backingList)
        {
            this.backingList = (List)Preconditions.checkNotNull(backingList);
        }
    }

    private static class RandomAccessReverseList extends ReverseList
        implements RandomAccess
    {

        RandomAccessReverseList(List forwardList)
        {
            super(forwardList);
        }
    }

    private static class ReverseList extends AbstractList
    {

        List getForwardList()
        {
            return forwardList;
        }

        private int reverseIndex(int index)
        {
            int size = size();
            Preconditions.checkElementIndex(index, size);
            return size - 1 - index;
        }

        private int reversePosition(int index)
        {
            int size = size();
            Preconditions.checkPositionIndex(index, size);
            return size - index;
        }

        public void add(int index, Object element)
        {
            forwardList.add(reversePosition(index), element);
        }

        public void clear()
        {
            forwardList.clear();
        }

        public Object remove(int index)
        {
            return forwardList.remove(reverseIndex(index));
        }

        protected void removeRange(int fromIndex, int toIndex)
        {
            subList(fromIndex, toIndex).clear();
        }

        public Object set(int index, Object element)
        {
            return forwardList.set(reverseIndex(index), element);
        }

        public Object get(int index)
        {
            return forwardList.get(reverseIndex(index));
        }

        public int size()
        {
            return forwardList.size();
        }

        public List subList(int fromIndex, int toIndex)
        {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return Lists.reverse(forwardList.subList(reversePosition(toIndex), reversePosition(fromIndex)));
        }

        public Iterator iterator()
        {
            return listIterator();
        }

        public ListIterator listIterator(int index)
        {
            int start = reversePosition(index);
            final ListIterator forwardIterator = forwardList.listIterator(start);
            return new ListIterator() {

                public void add(Object e)
                {
                    forwardIterator.add(e);
                    forwardIterator.previous();
                    canRemoveOrSet = false;
                }

                public boolean hasNext()
                {
                    return forwardIterator.hasPrevious();
                }

                public boolean hasPrevious()
                {
                    return forwardIterator.hasNext();
                }

                public Object next()
                {
                    if(!hasNext())
                    {
                        throw new NoSuchElementException();
                    } else
                    {
                        canRemoveOrSet = true;
                        return forwardIterator.previous();
                    }
                }

                public int nextIndex()
                {
                    return reversePosition(forwardIterator.nextIndex());
                }

                public Object previous()
                {
                    if(!hasPrevious())
                    {
                        throw new NoSuchElementException();
                    } else
                    {
                        canRemoveOrSet = true;
                        return forwardIterator.next();
                    }
                }

                public int previousIndex()
                {
                    return nextIndex() - 1;
                }

                public void remove()
                {
                    CollectPreconditions.checkRemove(canRemoveOrSet);
                    forwardIterator.remove();
                    canRemoveOrSet = false;
                }

                public void set(Object e)
                {
                    Preconditions.checkState(canRemoveOrSet);
                    forwardIterator.set(e);
                }

                boolean canRemoveOrSet;
                final ListIterator val$forwardIterator;
                final ReverseList this$0;

                
                {
                    this.this$0 = ReverseList.this;
                    forwardIterator = listiterator;
                    super();
                }
            }
;
        }

        private final List forwardList;


        ReverseList(List forwardList)
        {
            this.forwardList = (List)Preconditions.checkNotNull(forwardList);
        }
    }

    private static final class CharSequenceAsList extends AbstractList
    {

        public Character get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Character.valueOf(sequence.charAt(index));
        }

        public int size()
        {
            return sequence.length();
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final CharSequence sequence;

        CharSequenceAsList(CharSequence sequence)
        {
            this.sequence = sequence;
        }
    }

    private static final class StringAsImmutableList extends ImmutableList
    {

        public int indexOf(Object object)
        {
            return (object instanceof Character) ? string.indexOf(((Character)object).charValue()) : -1;
        }

        public int lastIndexOf(Object object)
        {
            return (object instanceof Character) ? string.lastIndexOf(((Character)object).charValue()) : -1;
        }

        public ImmutableList subList(int fromIndex, int toIndex)
        {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return Lists.charactersOf(string.substring(fromIndex, toIndex));
        }

        boolean isPartialView()
        {
            return false;
        }

        public Character get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return Character.valueOf(string.charAt(index));
        }

        public int size()
        {
            return string.length();
        }

        public volatile List subList(int i, int j)
        {
            return subList(i, j);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        private final String string;

        StringAsImmutableList(String string)
        {
            this.string = string;
        }
    }

    private static class RandomAccessPartition extends Partition
        implements RandomAccess
    {

        RandomAccessPartition(List list, int size)
        {
            super(list, size);
        }
    }

    private static class Partition extends AbstractList
    {

        public List get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            int start = index * size;
            int end = Math.min(start + size, list.size());
            return list.subList(start, end);
        }

        public int size()
        {
            return IntMath.divide(list.size(), size, RoundingMode.CEILING);
        }

        public boolean isEmpty()
        {
            return list.isEmpty();
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final List list;
        final int size;

        Partition(List list, int size)
        {
            this.list = list;
            this.size = size;
        }
    }

    private static class TransformingRandomAccessList extends AbstractList
        implements RandomAccess, Serializable
    {

        public void clear()
        {
            fromList.clear();
        }

        public Object get(int index)
        {
            return function.apply(fromList.get(index));
        }

        public Iterator iterator()
        {
            return listIterator();
        }

        public ListIterator listIterator(int index)
        {
            return new TransformedListIterator(fromList.listIterator(index)) {

                Object transform(Object from)
                {
                    return function.apply(from);
                }

                final TransformingRandomAccessList this$0;

                
                {
                    this.this$0 = TransformingRandomAccessList.this;
                    super(backingIterator);
                }
            }
;
        }

        public boolean isEmpty()
        {
            return fromList.isEmpty();
        }

        public Object remove(int index)
        {
            return function.apply(fromList.remove(index));
        }

        public int size()
        {
            return fromList.size();
        }

        final List fromList;
        final Function function;
        private static final long serialVersionUID = 0L;

        TransformingRandomAccessList(List fromList, Function function)
        {
            this.fromList = (List)Preconditions.checkNotNull(fromList);
            this.function = (Function)Preconditions.checkNotNull(function);
        }
    }

    private static class TransformingSequentialList extends AbstractSequentialList
        implements Serializable
    {

        public void clear()
        {
            fromList.clear();
        }

        public int size()
        {
            return fromList.size();
        }

        public ListIterator listIterator(int index)
        {
            return new TransformedListIterator(fromList.listIterator(index)) {

                Object transform(Object from)
                {
                    return function.apply(from);
                }

                final TransformingSequentialList this$0;

                
                {
                    this.this$0 = TransformingSequentialList.this;
                    super(backingIterator);
                }
            }
;
        }

        final List fromList;
        final Function function;
        private static final long serialVersionUID = 0L;

        TransformingSequentialList(List fromList, Function function)
        {
            this.fromList = (List)Preconditions.checkNotNull(fromList);
            this.function = (Function)Preconditions.checkNotNull(function);
        }
    }

    private static class TwoPlusArrayList extends AbstractList
        implements Serializable, RandomAccess
    {

        public int size()
        {
            return IntMath.saturatedAdd(rest.length, 2);
        }

        public Object get(int index)
        {
            switch(index)
            {
            case 0: // '\0'
                return first;

            case 1: // '\001'
                return second;
            }
            Preconditions.checkElementIndex(index, size());
            return rest[index - 2];
        }

        final Object first;
        final Object second;
        final Object rest[];
        private static final long serialVersionUID = 0L;

        TwoPlusArrayList(Object first, Object second, Object rest[])
        {
            this.first = first;
            this.second = second;
            this.rest = (Object[])Preconditions.checkNotNull(((Object) (rest)));
        }
    }

    private static class OnePlusArrayList extends AbstractList
        implements Serializable, RandomAccess
    {

        public int size()
        {
            return IntMath.saturatedAdd(rest.length, 1);
        }

        public Object get(int index)
        {
            Preconditions.checkElementIndex(index, size());
            return index != 0 ? rest[index - 1] : first;
        }

        final Object first;
        final Object rest[];
        private static final long serialVersionUID = 0L;

        OnePlusArrayList(Object first, Object rest[])
        {
            this.first = first;
            this.rest = (Object[])Preconditions.checkNotNull(((Object) (rest)));
        }
    }


    private Lists()
    {
    }

    public static ArrayList newArrayList()
    {
        return new ArrayList();
    }

    public static transient ArrayList newArrayList(Object elements[])
    {
        Preconditions.checkNotNull(((Object) (elements)));
        int capacity = computeArrayListCapacity(elements.length);
        ArrayList list = new ArrayList(capacity);
        Collections.addAll(list, elements);
        return list;
    }

    public static ArrayList newArrayList(Iterable elements)
    {
        Preconditions.checkNotNull(elements);
        return (elements instanceof Collection) ? new ArrayList(Collections2.cast(elements)) : newArrayList(elements.iterator());
    }

    public static ArrayList newArrayList(Iterator elements)
    {
        ArrayList list = newArrayList();
        Iterators.addAll(list, elements);
        return list;
    }

    static int computeArrayListCapacity(int arraySize)
    {
        CollectPreconditions.checkNonnegative(arraySize, "arraySize");
        return Ints.saturatedCast(5L + (long)arraySize + (long)(arraySize / 10));
    }

    public static ArrayList newArrayListWithCapacity(int initialArraySize)
    {
        CollectPreconditions.checkNonnegative(initialArraySize, "initialArraySize");
        return new ArrayList(initialArraySize);
    }

    public static ArrayList newArrayListWithExpectedSize(int estimatedSize)
    {
        return new ArrayList(computeArrayListCapacity(estimatedSize));
    }

    public static LinkedList newLinkedList()
    {
        return new LinkedList();
    }

    public static LinkedList newLinkedList(Iterable elements)
    {
        LinkedList list = newLinkedList();
        Iterables.addAll(list, elements);
        return list;
    }

    public static CopyOnWriteArrayList newCopyOnWriteArrayList()
    {
        return new CopyOnWriteArrayList();
    }

    public static CopyOnWriteArrayList newCopyOnWriteArrayList(Iterable elements)
    {
        Collection elementsCollection = ((Collection) ((elements instanceof Collection) ? Collections2.cast(elements) : ((Collection) (newArrayList(elements)))));
        return new CopyOnWriteArrayList(elementsCollection);
    }

    public static List asList(Object first, Object rest[])
    {
        return new OnePlusArrayList(first, rest);
    }

    public static List asList(Object first, Object second, Object rest[])
    {
        return new TwoPlusArrayList(first, second, rest);
    }

    public static List cartesianProduct(List lists)
    {
        return CartesianList.create(lists);
    }

    public static transient List cartesianProduct(List lists[])
    {
        return cartesianProduct(Arrays.asList(lists));
    }

    public static List transform(List fromList, Function function)
    {
        return ((List) ((fromList instanceof RandomAccess) ? new TransformingRandomAccessList(fromList, function) : new TransformingSequentialList(fromList, function)));
    }

    public static List partition(List list, int size)
    {
        Preconditions.checkNotNull(list);
        Preconditions.checkArgument(size > 0);
        return ((List) ((list instanceof RandomAccess) ? new RandomAccessPartition(list, size) : new Partition(list, size)));
    }

    public static ImmutableList charactersOf(String string)
    {
        return new StringAsImmutableList((String)Preconditions.checkNotNull(string));
    }

    public static List charactersOf(CharSequence sequence)
    {
        return new CharSequenceAsList((CharSequence)Preconditions.checkNotNull(sequence));
    }

    public static List reverse(List list)
    {
        if(list instanceof ImmutableList)
            return ((ImmutableList)list).reverse();
        if(list instanceof ReverseList)
            return ((ReverseList)list).getForwardList();
        if(list instanceof RandomAccess)
            return new RandomAccessReverseList(list);
        else
            return new ReverseList(list);
    }

    static int hashCodeImpl(List list)
    {
        int hashCode = 1;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            hashCode = 31 * hashCode + (o != null ? o.hashCode() : 0);
            hashCode = ~~hashCode;
        }

        return hashCode;
    }

    static boolean equalsImpl(List thisList, Object other)
    {
        if(other == Preconditions.checkNotNull(thisList))
            return true;
        if(!(other instanceof List))
            return false;
        List otherList = (List)other;
        int size = thisList.size();
        if(size != otherList.size())
            return false;
        if((thisList instanceof RandomAccess) && (otherList instanceof RandomAccess))
        {
            for(int i = 0; i < size; i++)
                if(!Objects.equal(thisList.get(i), otherList.get(i)))
                    return false;

            return true;
        } else
        {
            return Iterators.elementsEqual(thisList.iterator(), otherList.iterator());
        }
    }

    static boolean addAllImpl(List list, int index, Iterable elements)
    {
        boolean changed = false;
        ListIterator listIterator = list.listIterator(index);
        for(Iterator iterator = elements.iterator(); iterator.hasNext();)
        {
            Object e = iterator.next();
            listIterator.add(e);
            changed = true;
        }

        return changed;
    }

    static int indexOfImpl(List list, Object element)
    {
        if(list instanceof RandomAccess)
            return indexOfRandomAccess(list, element);
        for(ListIterator listIterator = list.listIterator(); listIterator.hasNext();)
            if(Objects.equal(element, listIterator.next()))
                return listIterator.previousIndex();

        return -1;
    }

    private static int indexOfRandomAccess(List list, Object element)
    {
        int size = list.size();
        if(element == null)
        {
            for(int i = 0; i < size; i++)
                if(list.get(i) == null)
                    return i;

        } else
        {
            for(int i = 0; i < size; i++)
                if(element.equals(list.get(i)))
                    return i;

        }
        return -1;
    }

    static int lastIndexOfImpl(List list, Object element)
    {
        if(list instanceof RandomAccess)
            return lastIndexOfRandomAccess(list, element);
        for(ListIterator listIterator = list.listIterator(list.size()); listIterator.hasPrevious();)
            if(Objects.equal(element, listIterator.previous()))
                return listIterator.nextIndex();

        return -1;
    }

    private static int lastIndexOfRandomAccess(List list, Object element)
    {
        if(element == null)
        {
            for(int i = list.size() - 1; i >= 0; i--)
                if(list.get(i) == null)
                    return i;

        } else
        {
            for(int i = list.size() - 1; i >= 0; i--)
                if(element.equals(list.get(i)))
                    return i;

        }
        return -1;
    }

    static ListIterator listIteratorImpl(List list, int index)
    {
        return (new AbstractListWrapper(list)).listIterator(index);
    }

    static List subListImpl(List list, int fromIndex, int toIndex)
    {
        List wrapper;
        if(list instanceof RandomAccess)
            wrapper = new RandomAccessListWrapper(list) {

                public ListIterator listIterator(int index)
                {
                    return backingList.listIterator(index);
                }

                private static final long serialVersionUID = 0L;

            }
;
        else
            wrapper = new AbstractListWrapper(list) {

                public ListIterator listIterator(int index)
                {
                    return backingList.listIterator(index);
                }

                private static final long serialVersionUID = 0L;

            }
;
        return wrapper.subList(fromIndex, toIndex);
    }

    static List cast(Iterable iterable)
    {
        return (List)iterable;
    }
}
