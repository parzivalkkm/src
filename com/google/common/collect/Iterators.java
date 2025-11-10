// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterators.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.primitives.Ints;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            UnmodifiableIterator, PeekingIterator, Lists, Iterables, 
//            UnmodifiableListIterator, CollectPreconditions, AbstractIndexedListIterator, TransformedIterator, 
//            AbstractIterator

public final class Iterators
{
    private static class ConcatenatedIterator
        implements Iterator
    {

        private Iterator getTopMetaIterator()
        {
            while(topMetaIterator == null || !topMetaIterator.hasNext()) 
                if(metaIterators != null && !metaIterators.isEmpty())
                    topMetaIterator = (Iterator)metaIterators.removeFirst();
                else
                    return null;
            return topMetaIterator;
        }

        public boolean hasNext()
        {
            do
            {
                if(((Iterator)Preconditions.checkNotNull(iterator)).hasNext())
                    break;
                topMetaIterator = getTopMetaIterator();
                if(topMetaIterator == null)
                    return false;
                iterator = (Iterator)topMetaIterator.next();
                if(iterator instanceof ConcatenatedIterator)
                {
                    ConcatenatedIterator topConcat = (ConcatenatedIterator)iterator;
                    iterator = topConcat.iterator;
                    if(metaIterators == null)
                        metaIterators = new ArrayDeque();
                    metaIterators.addFirst(topMetaIterator);
                    if(topConcat.metaIterators != null)
                        for(; !topConcat.metaIterators.isEmpty(); metaIterators.addFirst(topConcat.metaIterators.removeLast()));
                    topMetaIterator = topConcat.topMetaIterator;
                }
            } while(true);
            return true;
        }

        public Object next()
        {
            if(hasNext())
            {
                toRemove = iterator;
                return iterator.next();
            } else
            {
                throw new NoSuchElementException();
            }
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(toRemove != null);
            toRemove.remove();
            toRemove = null;
        }

        private Iterator toRemove;
        private Iterator iterator;
        private Iterator topMetaIterator;
        private Deque metaIterators;

        ConcatenatedIterator(Iterator metaIterator)
        {
            iterator = Iterators.emptyIterator();
            topMetaIterator = (Iterator)Preconditions.checkNotNull(metaIterator);
        }
    }

    private static class MergingIterator extends UnmodifiableIterator
    {

        public boolean hasNext()
        {
            return !queue.isEmpty();
        }

        public Object next()
        {
            PeekingIterator nextIter = (PeekingIterator)queue.remove();
            Object next = nextIter.next();
            if(nextIter.hasNext())
                queue.add(nextIter);
            return next;
        }

        final Queue queue;

        public MergingIterator(Iterable iterators, final Comparator itemComparator)
        {
            Comparator heapComparator = new Comparator() {

                public int compare(PeekingIterator o1, PeekingIterator o2)
                {
                    return itemComparator.compare(o1.peek(), o2.peek());
                }

                public volatile int compare(Object obj, Object obj1)
                {
                    return compare((PeekingIterator)obj, (PeekingIterator)obj1);
                }

                final Comparator val$itemComparator;
                final MergingIterator this$0;

                
                {
                    this.this$0 = MergingIterator.this;
                    itemComparator = comparator;
                    super();
                }
            }
;
            queue = new PriorityQueue(2, heapComparator);
            Iterator iterator1 = iterators.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Iterator iterator = (Iterator)iterator1.next();
                if(iterator.hasNext())
                    queue.add(Iterators.peekingIterator(iterator));
            } while(true);
        }
    }

    private static class PeekingImpl
        implements PeekingIterator
    {

        public boolean hasNext()
        {
            return hasPeeked || iterator.hasNext();
        }

        public Object next()
        {
            if(!hasPeeked)
            {
                return iterator.next();
            } else
            {
                Object result = peekedElement;
                hasPeeked = false;
                peekedElement = null;
                return result;
            }
        }

        public void remove()
        {
            Preconditions.checkState(!hasPeeked, "Can't remove after you've peeked at next");
            iterator.remove();
        }

        public Object peek()
        {
            if(!hasPeeked)
            {
                peekedElement = iterator.next();
                hasPeeked = true;
            }
            return peekedElement;
        }

        private final Iterator iterator;
        private boolean hasPeeked;
        private Object peekedElement;

        public PeekingImpl(Iterator iterator)
        {
            this.iterator = (Iterator)Preconditions.checkNotNull(iterator);
        }
    }

    private static final class ArrayItr extends AbstractIndexedListIterator
    {

        protected Object get(int index)
        {
            return array[offset + index];
        }

        static final UnmodifiableListIterator EMPTY = new ArrayItr(new Object[0], 0, 0, 0);
        private final Object array[];
        private final int offset;


        ArrayItr(Object array[], int offset, int length, int index)
        {
            super(length, index);
            this.array = array;
            this.offset = offset;
        }
    }

    private static final class EmptyModifiableIterator extends Enum
        implements Iterator
    {

        public static EmptyModifiableIterator[] values()
        {
            return (EmptyModifiableIterator[])$VALUES.clone();
        }

        public static EmptyModifiableIterator valueOf(String name)
        {
            return (EmptyModifiableIterator)Enum.valueOf(com/google/common/collect/Iterators$EmptyModifiableIterator, name);
        }

        public boolean hasNext()
        {
            return false;
        }

        public Object next()
        {
            throw new NoSuchElementException();
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(false);
        }

        public static final EmptyModifiableIterator INSTANCE;
        private static final EmptyModifiableIterator $VALUES[];

        static 
        {
            INSTANCE = new EmptyModifiableIterator("INSTANCE", 0);
            $VALUES = (new EmptyModifiableIterator[] {
                INSTANCE
            });
        }

        private EmptyModifiableIterator(String s, int i)
        {
            super(s, i);
        }
    }


    private Iterators()
    {
    }

    static UnmodifiableIterator emptyIterator()
    {
        return emptyListIterator();
    }

    static UnmodifiableListIterator emptyListIterator()
    {
        return ArrayItr.EMPTY;
    }

    static Iterator emptyModifiableIterator()
    {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static UnmodifiableIterator unmodifiableIterator(Iterator iterator)
    {
        Preconditions.checkNotNull(iterator);
        if(iterator instanceof UnmodifiableIterator)
        {
            UnmodifiableIterator result = (UnmodifiableIterator)iterator;
            return result;
        } else
        {
            return new UnmodifiableIterator(iterator) {

                public boolean hasNext()
                {
                    return iterator.hasNext();
                }

                public Object next()
                {
                    return iterator.next();
                }

                final Iterator val$iterator;

            
            {
                iterator = iterator1;
                super();
            }
            }
;
        }
    }

    /**
     * @deprecated Method unmodifiableIterator is deprecated
     */

    public static UnmodifiableIterator unmodifiableIterator(UnmodifiableIterator iterator)
    {
        return (UnmodifiableIterator)Preconditions.checkNotNull(iterator);
    }

    public static int size(Iterator iterator)
    {
        long count;
        for(count = 0L; iterator.hasNext(); count++)
            iterator.next();

        return Ints.saturatedCast(count);
    }

    public static boolean contains(Iterator iterator, Object element)
    {
label0:
        {
            if(element == null)
            {
                do
                    if(!iterator.hasNext())
                        break label0;
                while(iterator.next() != null);
                return true;
            }
            do
                if(!iterator.hasNext())
                    break label0;
            while(!element.equals(iterator.next()));
            return true;
        }
        return false;
    }

    public static boolean removeAll(Iterator removeFrom, Collection elementsToRemove)
    {
        Preconditions.checkNotNull(elementsToRemove);
        boolean result = false;
        do
        {
            if(!removeFrom.hasNext())
                break;
            if(elementsToRemove.contains(removeFrom.next()))
            {
                removeFrom.remove();
                result = true;
            }
        } while(true);
        return result;
    }

    public static boolean removeIf(Iterator removeFrom, Predicate predicate)
    {
        Preconditions.checkNotNull(predicate);
        boolean modified = false;
        do
        {
            if(!removeFrom.hasNext())
                break;
            if(predicate.apply(removeFrom.next()))
            {
                removeFrom.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public static boolean retainAll(Iterator removeFrom, Collection elementsToRetain)
    {
        Preconditions.checkNotNull(elementsToRetain);
        boolean result = false;
        do
        {
            if(!removeFrom.hasNext())
                break;
            if(!elementsToRetain.contains(removeFrom.next()))
            {
                removeFrom.remove();
                result = true;
            }
        } while(true);
        return result;
    }

    public static boolean elementsEqual(Iterator iterator1, Iterator iterator2)
    {
        while(iterator1.hasNext()) 
        {
            if(!iterator2.hasNext())
                return false;
            Object o1 = iterator1.next();
            Object o2 = iterator2.next();
            if(!Objects.equal(o1, o2))
                return false;
        }
        return !iterator2.hasNext();
    }

    public static String toString(Iterator iterator)
    {
        StringBuilder sb = (new StringBuilder()).append('[');
        boolean first = true;
        for(; iterator.hasNext(); sb.append(iterator.next()))
        {
            if(!first)
                sb.append(", ");
            first = false;
        }

        return sb.append(']').toString();
    }

    public static Object getOnlyElement(Iterator iterator)
    {
        Object first = iterator.next();
        if(!iterator.hasNext())
            return first;
        StringBuilder sb = (new StringBuilder()).append("expected one element but was: <").append(first);
        for(int i = 0; i < 4 && iterator.hasNext(); i++)
            sb.append(", ").append(iterator.next());

        if(iterator.hasNext())
            sb.append(", ...");
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static Object getOnlyElement(Iterator iterator, Object defaultValue)
    {
        return iterator.hasNext() ? getOnlyElement(iterator) : defaultValue;
    }

    public static Object[] toArray(Iterator iterator, Class type)
    {
        List list = Lists.newArrayList(iterator);
        return Iterables.toArray(list, type);
    }

    public static boolean addAll(Collection addTo, Iterator iterator)
    {
        Preconditions.checkNotNull(addTo);
        Preconditions.checkNotNull(iterator);
        boolean wasModified;
        for(wasModified = false; iterator.hasNext(); wasModified |= addTo.add(iterator.next()));
        return wasModified;
    }

    public static int frequency(Iterator iterator, Object element)
    {
        int count;
        for(count = 0; contains(iterator, element); count++);
        return count;
    }

    public static Iterator cycle(Iterable iterable)
    {
        Preconditions.checkNotNull(iterable);
        return new Iterator(iterable) {

            public boolean hasNext()
            {
                return iterator.hasNext() || iterable.iterator().hasNext();
            }

            public Object next()
            {
                if(!iterator.hasNext())
                {
                    iterator = iterable.iterator();
                    if(!iterator.hasNext())
                        throw new NoSuchElementException();
                }
                return iterator.next();
            }

            public void remove()
            {
                iterator.remove();
            }

            Iterator iterator;
            final Iterable val$iterable;

            
            {
                iterable = iterable1;
                super();
                iterator = Iterators.emptyModifiableIterator();
            }
        }
;
    }

    public static transient Iterator cycle(Object elements[])
    {
        return cycle(((Iterable) (Lists.newArrayList(elements))));
    }

    private static transient Iterator consumingForArray(Object elements[])
    {
        return new UnmodifiableIterator(elements) {

            public boolean hasNext()
            {
                return index < elements.length;
            }

            public Object next()
            {
                if(!hasNext())
                {
                    throw new NoSuchElementException();
                } else
                {
                    Object result = elements[index];
                    elements[index] = null;
                    index++;
                    return result;
                }
            }

            int index;
            final Object val$elements[];

            
            {
                elements = aobj;
                super();
                index = 0;
            }
        }
;
    }

    public static Iterator concat(Iterator a, Iterator b)
    {
        Preconditions.checkNotNull(a);
        Preconditions.checkNotNull(b);
        return concat(consumingForArray(new Iterator[] {
            a, b
        }));
    }

    public static Iterator concat(Iterator a, Iterator b, Iterator c)
    {
        Preconditions.checkNotNull(a);
        Preconditions.checkNotNull(b);
        Preconditions.checkNotNull(c);
        return concat(consumingForArray(new Iterator[] {
            a, b, c
        }));
    }

    public static Iterator concat(Iterator a, Iterator b, Iterator c, Iterator d)
    {
        Preconditions.checkNotNull(a);
        Preconditions.checkNotNull(b);
        Preconditions.checkNotNull(c);
        Preconditions.checkNotNull(d);
        return concat(consumingForArray(new Iterator[] {
            a, b, c, d
        }));
    }

    public static transient Iterator concat(Iterator inputs[])
    {
        return concatNoDefensiveCopy((Iterator[])Arrays.copyOf(inputs, inputs.length));
    }

    public static Iterator concat(Iterator inputs)
    {
        return new ConcatenatedIterator(inputs);
    }

    static transient Iterator concatNoDefensiveCopy(Iterator inputs[])
    {
        Iterator aiterator[] = (Iterator[])Preconditions.checkNotNull(inputs);
        int i = aiterator.length;
        for(int j = 0; j < i; j++)
        {
            Iterator input = aiterator[j];
            Preconditions.checkNotNull(input);
        }

        return concat(consumingForArray(inputs));
    }

    public static UnmodifiableIterator partition(Iterator iterator, int size)
    {
        return partitionImpl(iterator, size, false);
    }

    public static UnmodifiableIterator paddedPartition(Iterator iterator, int size)
    {
        return partitionImpl(iterator, size, true);
    }

    private static UnmodifiableIterator partitionImpl(Iterator iterator, int size, boolean pad)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkArgument(size > 0);
        return new UnmodifiableIterator(iterator, size, pad) {

            public boolean hasNext()
            {
                return iterator.hasNext();
            }

            public List next()
            {
                if(!hasNext())
                    throw new NoSuchElementException();
                Object array[] = new Object[size];
                int count;
                for(count = 0; count < size && iterator.hasNext(); count++)
                    array[count] = iterator.next();

                for(int i = count; i < size; i++)
                    array[i] = null;

                List list = Collections.unmodifiableList(Arrays.asList(array));
                return !pad && count != size ? list.subList(0, count) : list;
            }

            public volatile Object next()
            {
                return next();
            }

            final Iterator val$iterator;
            final int val$size;
            final boolean val$pad;

            
            {
                iterator = iterator1;
                size = i;
                pad = flag;
                super();
            }
        }
;
    }

    public static UnmodifiableIterator filter(Iterator unfiltered, Predicate retainIfTrue)
    {
        Preconditions.checkNotNull(unfiltered);
        Preconditions.checkNotNull(retainIfTrue);
        return new AbstractIterator(unfiltered, retainIfTrue) {

            protected Object computeNext()
            {
                while(unfiltered.hasNext()) 
                {
                    Object element = unfiltered.next();
                    if(retainIfTrue.apply(element))
                        return element;
                }
                return endOfData();
            }

            final Iterator val$unfiltered;
            final Predicate val$retainIfTrue;

            
            {
                unfiltered = iterator;
                retainIfTrue = predicate;
                super();
            }
        }
;
    }

    public static UnmodifiableIterator filter(Iterator unfiltered, Class desiredType)
    {
        return filter(unfiltered, Predicates.instanceOf(desiredType));
    }

    public static boolean any(Iterator iterator, Predicate predicate)
    {
        return indexOf(iterator, predicate) != -1;
    }

    public static boolean all(Iterator iterator, Predicate predicate)
    {
        Preconditions.checkNotNull(predicate);
        while(iterator.hasNext()) 
        {
            Object element = iterator.next();
            if(!predicate.apply(element))
                return false;
        }
        return true;
    }

    public static Object find(Iterator iterator, Predicate predicate)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkNotNull(predicate);
        while(iterator.hasNext()) 
        {
            Object t = iterator.next();
            if(predicate.apply(t))
                return t;
        }
        throw new NoSuchElementException();
    }

    public static Object find(Iterator iterator, Predicate predicate, Object defaultValue)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkNotNull(predicate);
        while(iterator.hasNext()) 
        {
            Object t = iterator.next();
            if(predicate.apply(t))
                return t;
        }
        return defaultValue;
    }

    public static Optional tryFind(Iterator iterator, Predicate predicate)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkNotNull(predicate);
        while(iterator.hasNext()) 
        {
            Object t = iterator.next();
            if(predicate.apply(t))
                return Optional.of(t);
        }
        return Optional.absent();
    }

    public static int indexOf(Iterator iterator, Predicate predicate)
    {
        Preconditions.checkNotNull(predicate, "predicate");
        for(int i = 0; iterator.hasNext(); i++)
        {
            Object current = iterator.next();
            if(predicate.apply(current))
                return i;
        }

        return -1;
    }

    public static Iterator transform(Iterator fromIterator, Function function)
    {
        Preconditions.checkNotNull(function);
        return new TransformedIterator(fromIterator, function) {

            Object transform(Object from)
            {
                return function.apply(from);
            }

            final Function val$function;

            
            {
                function = function1;
                super(backingIterator);
            }
        }
;
    }

    public static Object get(Iterator iterator, int position)
    {
        checkNonnegative(position);
        int skipped = advance(iterator, position);
        if(!iterator.hasNext())
            throw new IndexOutOfBoundsException((new StringBuilder()).append("position (").append(position).append(") must be less than the number of elements that remained (").append(skipped).append(")").toString());
        else
            return iterator.next();
    }

    public static Object get(Iterator iterator, int position, Object defaultValue)
    {
        checkNonnegative(position);
        advance(iterator, position);
        return getNext(iterator, defaultValue);
    }

    static void checkNonnegative(int position)
    {
        if(position < 0)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("position (").append(position).append(") must not be negative").toString());
        else
            return;
    }

    public static Object getNext(Iterator iterator, Object defaultValue)
    {
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    public static Object getLast(Iterator iterator)
    {
        Object current;
        do
            current = iterator.next();
        while(iterator.hasNext());
        return current;
    }

    public static Object getLast(Iterator iterator, Object defaultValue)
    {
        return iterator.hasNext() ? getLast(iterator) : defaultValue;
    }

    public static int advance(Iterator iterator, int numberToAdvance)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkArgument(numberToAdvance >= 0, "numberToAdvance must be nonnegative");
        int i;
        for(i = 0; i < numberToAdvance && iterator.hasNext(); i++)
            iterator.next();

        return i;
    }

    public static Iterator limit(Iterator iterator, int limitSize)
    {
        Preconditions.checkNotNull(iterator);
        Preconditions.checkArgument(limitSize >= 0, "limit is negative");
        return new Iterator(limitSize, iterator) {

            public boolean hasNext()
            {
                return count < limitSize && iterator.hasNext();
            }

            public Object next()
            {
                if(!hasNext())
                {
                    throw new NoSuchElementException();
                } else
                {
                    count++;
                    return iterator.next();
                }
            }

            public void remove()
            {
                iterator.remove();
            }

            private int count;
            final int val$limitSize;
            final Iterator val$iterator;

            
            {
                limitSize = i;
                iterator = iterator1;
                super();
            }
        }
;
    }

    public static Iterator consumingIterator(Iterator iterator)
    {
        Preconditions.checkNotNull(iterator);
        return new UnmodifiableIterator(iterator) {

            public boolean hasNext()
            {
                return iterator.hasNext();
            }

            public Object next()
            {
                Object next = iterator.next();
                iterator.remove();
                return next;
            }

            public String toString()
            {
                return "Iterators.consumingIterator(...)";
            }

            final Iterator val$iterator;

            
            {
                iterator = iterator1;
                super();
            }
        }
;
    }

    static Object pollNext(Iterator iterator)
    {
        if(iterator.hasNext())
        {
            Object result = iterator.next();
            iterator.remove();
            return result;
        } else
        {
            return null;
        }
    }

    static void clear(Iterator iterator)
    {
        Preconditions.checkNotNull(iterator);
        for(; iterator.hasNext(); iterator.remove())
            iterator.next();

    }

    public static transient UnmodifiableIterator forArray(Object array[])
    {
        return forArray(array, 0, array.length, 0);
    }

    static UnmodifiableListIterator forArray(Object array[], int offset, int length, int index)
    {
        Preconditions.checkArgument(length >= 0);
        int end = offset + length;
        Preconditions.checkPositionIndexes(offset, end, array.length);
        Preconditions.checkPositionIndex(index, length);
        if(length == 0)
            return emptyListIterator();
        else
            return new ArrayItr(array, offset, length, index);
    }

    public static UnmodifiableIterator singletonIterator(Object value)
    {
        return new UnmodifiableIterator(value) {

            public boolean hasNext()
            {
                return !done;
            }

            public Object next()
            {
                if(done)
                {
                    throw new NoSuchElementException();
                } else
                {
                    done = true;
                    return value;
                }
            }

            boolean done;
            final Object val$value;

            
            {
                value = obj;
                super();
            }
        }
;
    }

    public static UnmodifiableIterator forEnumeration(Enumeration enumeration)
    {
        Preconditions.checkNotNull(enumeration);
        return new UnmodifiableIterator(enumeration) {

            public boolean hasNext()
            {
                return enumeration.hasMoreElements();
            }

            public Object next()
            {
                return enumeration.nextElement();
            }

            final Enumeration val$enumeration;

            
            {
                enumeration = enumeration1;
                super();
            }
        }
;
    }

    public static Enumeration asEnumeration(Iterator iterator)
    {
        Preconditions.checkNotNull(iterator);
        return new Enumeration(iterator) {

            public boolean hasMoreElements()
            {
                return iterator.hasNext();
            }

            public Object nextElement()
            {
                return iterator.next();
            }

            final Iterator val$iterator;

            
            {
                iterator = iterator1;
                super();
            }
        }
;
    }

    public static PeekingIterator peekingIterator(Iterator iterator)
    {
        if(iterator instanceof PeekingImpl)
        {
            PeekingImpl peeking = (PeekingImpl)iterator;
            return peeking;
        } else
        {
            return new PeekingImpl(iterator);
        }
    }

    /**
     * @deprecated Method peekingIterator is deprecated
     */

    public static PeekingIterator peekingIterator(PeekingIterator iterator)
    {
        return (PeekingIterator)Preconditions.checkNotNull(iterator);
    }

    public static UnmodifiableIterator mergeSorted(Iterable iterators, Comparator comparator)
    {
        Preconditions.checkNotNull(iterators, "iterators");
        Preconditions.checkNotNull(comparator, "comparator");
        return new MergingIterator(iterators, comparator);
    }

    static ListIterator cast(Iterator iterator)
    {
        return (ListIterator)iterator;
    }
}
