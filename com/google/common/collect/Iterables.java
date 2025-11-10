// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterables.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableCollection, Multiset, Iterators, Collections2, 
//            ObjectArrays, Lists, FluentIterable, ConsumingQueueIterator, 
//            CollectPreconditions

public final class Iterables
{
    private static final class UnmodifiableIterable extends FluentIterable
    {

        public Iterator iterator()
        {
            return Iterators.unmodifiableIterator(iterable.iterator());
        }

        public String toString()
        {
            return iterable.toString();
        }

        private final Iterable iterable;

        private UnmodifiableIterable(Iterable iterable)
        {
            this.iterable = iterable;
        }

    }


    private Iterables()
    {
    }

    public static Iterable unmodifiableIterable(Iterable iterable)
    {
        Preconditions.checkNotNull(iterable);
        if((iterable instanceof UnmodifiableIterable) || (iterable instanceof ImmutableCollection))
        {
            Iterable result = iterable;
            return result;
        } else
        {
            return new UnmodifiableIterable(iterable);
        }
    }

    /**
     * @deprecated Method unmodifiableIterable is deprecated
     */

    public static Iterable unmodifiableIterable(ImmutableCollection iterable)
    {
        return (Iterable)Preconditions.checkNotNull(iterable);
    }

    public static int size(Iterable iterable)
    {
        return (iterable instanceof Collection) ? ((Collection)iterable).size() : Iterators.size(iterable.iterator());
    }

    public static boolean contains(Iterable iterable, Object element)
    {
        if(iterable instanceof Collection)
        {
            Collection collection = (Collection)iterable;
            return Collections2.safeContains(collection, element);
        } else
        {
            return Iterators.contains(iterable.iterator(), element);
        }
    }

    public static boolean removeAll(Iterable removeFrom, Collection elementsToRemove)
    {
        return (removeFrom instanceof Collection) ? ((Collection)removeFrom).removeAll((Collection)Preconditions.checkNotNull(elementsToRemove)) : Iterators.removeAll(removeFrom.iterator(), elementsToRemove);
    }

    public static boolean retainAll(Iterable removeFrom, Collection elementsToRetain)
    {
        return (removeFrom instanceof Collection) ? ((Collection)removeFrom).retainAll((Collection)Preconditions.checkNotNull(elementsToRetain)) : Iterators.retainAll(removeFrom.iterator(), elementsToRetain);
    }

    public static boolean removeIf(Iterable removeFrom, Predicate predicate)
    {
        if((removeFrom instanceof RandomAccess) && (removeFrom instanceof List))
            return removeIfFromRandomAccessList((List)removeFrom, (Predicate)Preconditions.checkNotNull(predicate));
        else
            return Iterators.removeIf(removeFrom.iterator(), predicate);
    }

    private static boolean removeIfFromRandomAccessList(List list, Predicate predicate)
    {
        int from = 0;
        int to = 0;
        for(; from < list.size(); from++)
        {
            Object element = list.get(from);
            if(predicate.apply(element))
                continue;
            if(from > to)
                try
                {
                    list.set(to, element);
                }
                catch(UnsupportedOperationException e)
                {
                    slowRemoveIfForRemainingElements(list, predicate, to, from);
                    return true;
                }
                catch(IllegalArgumentException e)
                {
                    slowRemoveIfForRemainingElements(list, predicate, to, from);
                    return true;
                }
            to++;
        }

        list.subList(to, list.size()).clear();
        return from != to;
    }

    private static void slowRemoveIfForRemainingElements(List list, Predicate predicate, int to, int from)
    {
        for(int n = list.size() - 1; n > from; n--)
            if(predicate.apply(list.get(n)))
                list.remove(n);

        for(int n = from - 1; n >= to; n--)
            list.remove(n);

    }

    static Object removeFirstMatching(Iterable removeFrom, Predicate predicate)
    {
        Preconditions.checkNotNull(predicate);
        for(Iterator iterator = removeFrom.iterator(); iterator.hasNext();)
        {
            Object next = iterator.next();
            if(predicate.apply(next))
            {
                iterator.remove();
                return next;
            }
        }

        return null;
    }

    public static boolean elementsEqual(Iterable iterable1, Iterable iterable2)
    {
        if((iterable1 instanceof Collection) && (iterable2 instanceof Collection))
        {
            Collection collection1 = (Collection)iterable1;
            Collection collection2 = (Collection)iterable2;
            if(collection1.size() != collection2.size())
                return false;
        }
        return Iterators.elementsEqual(iterable1.iterator(), iterable2.iterator());
    }

    public static String toString(Iterable iterable)
    {
        return Iterators.toString(iterable.iterator());
    }

    public static Object getOnlyElement(Iterable iterable)
    {
        return Iterators.getOnlyElement(iterable.iterator());
    }

    public static Object getOnlyElement(Iterable iterable, Object defaultValue)
    {
        return Iterators.getOnlyElement(iterable.iterator(), defaultValue);
    }

    public static Object[] toArray(Iterable iterable, Class type)
    {
        return toArray(iterable, ObjectArrays.newArray(type, 0));
    }

    static Object[] toArray(Iterable iterable, Object array[])
    {
        Collection collection = castOrCopyToCollection(iterable);
        return collection.toArray(array);
    }

    static Object[] toArray(Iterable iterable)
    {
        return castOrCopyToCollection(iterable).toArray();
    }

    private static Collection castOrCopyToCollection(Iterable iterable)
    {
        return ((Collection) ((iterable instanceof Collection) ? (Collection)iterable : Lists.newArrayList(iterable.iterator())));
    }

    public static boolean addAll(Collection addTo, Iterable elementsToAdd)
    {
        if(elementsToAdd instanceof Collection)
        {
            Collection c = Collections2.cast(elementsToAdd);
            return addTo.addAll(c);
        } else
        {
            return Iterators.addAll(addTo, ((Iterable)Preconditions.checkNotNull(elementsToAdd)).iterator());
        }
    }

    public static int frequency(Iterable iterable, Object element)
    {
        if(iterable instanceof Multiset)
            return ((Multiset)iterable).count(element);
        if(iterable instanceof Set)
            return ((Set)iterable).contains(element) ? 1 : 0;
        else
            return Iterators.frequency(iterable.iterator(), element);
    }

    public static Iterable cycle(Iterable iterable)
    {
        Preconditions.checkNotNull(iterable);
        return new FluentIterable(iterable) {

            public Iterator iterator()
            {
                return Iterators.cycle(iterable);
            }

            public String toString()
            {
                return (new StringBuilder()).append(iterable.toString()).append(" (cycled)").toString();
            }

            final Iterable val$iterable;

            
            {
                iterable = iterable1;
                super();
            }
        }
;
    }

    public static transient Iterable cycle(Object elements[])
    {
        return cycle(((Iterable) (Lists.newArrayList(elements))));
    }

    public static Iterable concat(Iterable a, Iterable b)
    {
        return FluentIterable.concat(a, b);
    }

    public static Iterable concat(Iterable a, Iterable b, Iterable c)
    {
        return FluentIterable.concat(a, b, c);
    }

    public static Iterable concat(Iterable a, Iterable b, Iterable c, Iterable d)
    {
        return FluentIterable.concat(a, b, c, d);
    }

    public static transient Iterable concat(Iterable inputs[])
    {
        return FluentIterable.concat(inputs);
    }

    public static Iterable concat(Iterable inputs)
    {
        return FluentIterable.concat(inputs);
    }

    public static Iterable partition(Iterable iterable, int size)
    {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(size > 0);
        return new FluentIterable(iterable, size) {

            public Iterator iterator()
            {
                return Iterators.partition(iterable.iterator(), size);
            }

            final Iterable val$iterable;
            final int val$size;

            
            {
                iterable = iterable1;
                size = i;
                super();
            }
        }
;
    }

    public static Iterable paddedPartition(Iterable iterable, int size)
    {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(size > 0);
        return new FluentIterable(iterable, size) {

            public Iterator iterator()
            {
                return Iterators.paddedPartition(iterable.iterator(), size);
            }

            final Iterable val$iterable;
            final int val$size;

            
            {
                iterable = iterable1;
                size = i;
                super();
            }
        }
;
    }

    public static Iterable filter(Iterable unfiltered, Predicate retainIfTrue)
    {
        Preconditions.checkNotNull(unfiltered);
        Preconditions.checkNotNull(retainIfTrue);
        return new FluentIterable(unfiltered, retainIfTrue) {

            public Iterator iterator()
            {
                return Iterators.filter(unfiltered.iterator(), retainIfTrue);
            }

            final Iterable val$unfiltered;
            final Predicate val$retainIfTrue;

            
            {
                unfiltered = iterable;
                retainIfTrue = predicate;
                super();
            }
        }
;
    }

    public static Iterable filter(Iterable unfiltered, Class desiredType)
    {
        Preconditions.checkNotNull(unfiltered);
        Preconditions.checkNotNull(desiredType);
        return filter(unfiltered, Predicates.instanceOf(desiredType));
    }

    public static boolean any(Iterable iterable, Predicate predicate)
    {
        return Iterators.any(iterable.iterator(), predicate);
    }

    public static boolean all(Iterable iterable, Predicate predicate)
    {
        return Iterators.all(iterable.iterator(), predicate);
    }

    public static Object find(Iterable iterable, Predicate predicate)
    {
        return Iterators.find(iterable.iterator(), predicate);
    }

    public static Object find(Iterable iterable, Predicate predicate, Object defaultValue)
    {
        return Iterators.find(iterable.iterator(), predicate, defaultValue);
    }

    public static Optional tryFind(Iterable iterable, Predicate predicate)
    {
        return Iterators.tryFind(iterable.iterator(), predicate);
    }

    public static int indexOf(Iterable iterable, Predicate predicate)
    {
        return Iterators.indexOf(iterable.iterator(), predicate);
    }

    public static Iterable transform(Iterable fromIterable, Function function)
    {
        Preconditions.checkNotNull(fromIterable);
        Preconditions.checkNotNull(function);
        return new FluentIterable(fromIterable, function) {

            public Iterator iterator()
            {
                return Iterators.transform(fromIterable.iterator(), function);
            }

            final Iterable val$fromIterable;
            final Function val$function;

            
            {
                fromIterable = iterable;
                function = function1;
                super();
            }
        }
;
    }

    public static Object get(Iterable iterable, int position)
    {
        Preconditions.checkNotNull(iterable);
        return (iterable instanceof List) ? ((List)iterable).get(position) : Iterators.get(iterable.iterator(), position);
    }

    public static Object get(Iterable iterable, int position, Object defaultValue)
    {
        Preconditions.checkNotNull(iterable);
        Iterators.checkNonnegative(position);
        if(iterable instanceof List)
        {
            List list = Lists.cast(iterable);
            return position >= list.size() ? defaultValue : list.get(position);
        } else
        {
            Iterator iterator = iterable.iterator();
            Iterators.advance(iterator, position);
            return Iterators.getNext(iterator, defaultValue);
        }
    }

    public static Object getFirst(Iterable iterable, Object defaultValue)
    {
        return Iterators.getNext(iterable.iterator(), defaultValue);
    }

    public static Object getLast(Iterable iterable)
    {
        if(iterable instanceof List)
        {
            List list = (List)iterable;
            if(list.isEmpty())
                throw new NoSuchElementException();
            else
                return getLastInNonemptyList(list);
        } else
        {
            return Iterators.getLast(iterable.iterator());
        }
    }

    public static Object getLast(Iterable iterable, Object defaultValue)
    {
        if(iterable instanceof Collection)
        {
            Collection c = Collections2.cast(iterable);
            if(c.isEmpty())
                return defaultValue;
            if(iterable instanceof List)
                return getLastInNonemptyList(Lists.cast(iterable));
        }
        return Iterators.getLast(iterable.iterator(), defaultValue);
    }

    private static Object getLastInNonemptyList(List list)
    {
        return list.get(list.size() - 1);
    }

    public static Iterable skip(Iterable iterable, int numberToSkip)
    {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(numberToSkip >= 0, "number to skip cannot be negative");
        return new FluentIterable(iterable, numberToSkip) {

            public Iterator iterator()
            {
                if(iterable instanceof List)
                {
                    List list = (List)iterable;
                    int toSkip = Math.min(list.size(), numberToSkip);
                    return list.subList(toSkip, list.size()).iterator();
                } else
                {
                    final Iterator iterator = iterable.iterator();
                    Iterators.advance(iterator, numberToSkip);
                    return new Iterator() {

                        public boolean hasNext()
                        {
                            return iterator.hasNext();
                        }

                        public Object next()
                        {
                            Object result = iterator.next();
                            atStart = false;
                            return result;
                        }

                        public void remove()
                        {
                            CollectPreconditions.checkRemove(!atStart);
                            iterator.remove();
                        }

                        boolean atStart;
                        final Iterator val$iterator;
                        final _cls6 this$0;

                    
                    {
                        this.this$0 = _cls6.this;
                        iterator = iterator1;
                        super();
                        atStart = true;
                    }
                    }
;
                }
            }

            final Iterable val$iterable;
            final int val$numberToSkip;

            
            {
                iterable = iterable1;
                numberToSkip = i;
                super();
            }
        }
;
    }

    public static Iterable limit(Iterable iterable, int limitSize)
    {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(limitSize >= 0, "limit is negative");
        return new FluentIterable(iterable, limitSize) {

            public Iterator iterator()
            {
                return Iterators.limit(iterable.iterator(), limitSize);
            }

            final Iterable val$iterable;
            final int val$limitSize;

            
            {
                iterable = iterable1;
                limitSize = i;
                super();
            }
        }
;
    }

    public static Iterable consumingIterable(Iterable iterable)
    {
        Preconditions.checkNotNull(iterable);
        return new FluentIterable(iterable) {

            public Iterator iterator()
            {
                return ((Iterator) ((iterable instanceof Queue) ? new ConsumingQueueIterator((Queue)iterable) : Iterators.consumingIterator(iterable.iterator())));
            }

            public String toString()
            {
                return "Iterables.consumingIterable(...)";
            }

            final Iterable val$iterable;

            
            {
                iterable = iterable1;
                super();
            }
        }
;
    }

    public static boolean isEmpty(Iterable iterable)
    {
        if(iterable instanceof Collection)
            return ((Collection)iterable).isEmpty();
        else
            return !iterable.iterator().hasNext();
    }

    public static Iterable mergeSorted(Iterable iterables, Comparator comparator)
    {
        Preconditions.checkNotNull(iterables, "iterables");
        Preconditions.checkNotNull(comparator, "comparator");
        Iterable iterable = new FluentIterable(iterables, comparator) {

            public Iterator iterator()
            {
                return Iterators.mergeSorted(Iterables.transform(iterables, Iterables.toIterator()), comparator);
            }

            final Iterable val$iterables;
            final Comparator val$comparator;

            
            {
                iterables = iterable;
                comparator = comparator1;
                super();
            }
        }
;
        return new UnmodifiableIterable(iterable);
    }

    static Function toIterator()
    {
        return new Function() {

            public Iterator apply(Iterable iterable)
            {
                return iterable.iterator();
            }

            public volatile Object apply(Object obj)
            {
                return apply((Iterable)obj);
            }

        }
;
    }
}
