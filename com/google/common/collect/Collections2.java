// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Collections2.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ObjectCountHashMap, CollectPreconditions, Ordering, ImmutableList, 
//            AbstractIterator, Lists, Iterators, Iterables

public final class Collections2
{
    private static class PermutationIterator extends AbstractIterator
    {

        protected List computeNext()
        {
            if(j <= 0)
            {
                return (List)endOfData();
            } else
            {
                ImmutableList next = ImmutableList.copyOf(list);
                calculateNextPermutation();
                return next;
            }
        }

        void calculateNextPermutation()
        {
label0:
            {
                j = list.size() - 1;
                int s = 0;
                if(j == -1)
                    return;
                int q;
                do
                {
                    q = c[j] + o[j];
                    if(q < 0)
                    {
                        switchDirection();
                        continue;
                    }
                    if(q != j + 1)
                        break;
                    if(j == 0)
                        break label0;
                    s++;
                    switchDirection();
                } while(true);
                Collections.swap(list, (j - c[j]) + s, (j - q) + s);
                c[j] = q;
            }
        }

        void switchDirection()
        {
            o[j] = -o[j];
            j--;
        }

        protected volatile Object computeNext()
        {
            return computeNext();
        }

        final List list;
        final int c[];
        final int o[];
        int j;

        PermutationIterator(List list)
        {
            this.list = new ArrayList(list);
            int n = list.size();
            c = new int[n];
            o = new int[n];
            Arrays.fill(c, 0);
            Arrays.fill(o, 1);
            j = 0x7fffffff;
        }
    }

    private static final class PermutationCollection extends AbstractCollection
    {

        public int size()
        {
            return IntMath.factorial(inputList.size());
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Iterator iterator()
        {
            return new PermutationIterator(inputList);
        }

        public boolean contains(Object obj)
        {
            if(obj instanceof List)
            {
                List list = (List)obj;
                return Collections2.isPermutation(inputList, list);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("permutations(").append(inputList).append(")").toString();
        }

        final ImmutableList inputList;

        PermutationCollection(ImmutableList input)
        {
            inputList = input;
        }
    }

    private static final class OrderedPermutationIterator extends AbstractIterator
    {

        protected List computeNext()
        {
            if(nextPermutation == null)
            {
                return (List)endOfData();
            } else
            {
                ImmutableList next = ImmutableList.copyOf(nextPermutation);
                calculateNextPermutation();
                return next;
            }
        }

        void calculateNextPermutation()
        {
            int j = findNextJ();
            if(j == -1)
            {
                nextPermutation = null;
                return;
            } else
            {
                int l = findNextL(j);
                Collections.swap(nextPermutation, j, l);
                int n = nextPermutation.size();
                Collections.reverse(nextPermutation.subList(j + 1, n));
                return;
            }
        }

        int findNextJ()
        {
            for(int k = nextPermutation.size() - 2; k >= 0; k--)
                if(comparator.compare(nextPermutation.get(k), nextPermutation.get(k + 1)) < 0)
                    return k;

            return -1;
        }

        int findNextL(int j)
        {
            Object ak = nextPermutation.get(j);
            for(int l = nextPermutation.size() - 1; l > j; l--)
                if(comparator.compare(ak, nextPermutation.get(l)) < 0)
                    return l;

            throw new AssertionError("this statement should be unreachable");
        }

        protected volatile Object computeNext()
        {
            return computeNext();
        }

        List nextPermutation;
        final Comparator comparator;

        OrderedPermutationIterator(List list, Comparator comparator)
        {
            nextPermutation = Lists.newArrayList(list);
            this.comparator = comparator;
        }
    }

    private static final class OrderedPermutationCollection extends AbstractCollection
    {

        private static int calculateSize(List sortedInputList, Comparator comparator)
        {
            int permutations = 1;
            int n = 1;
            int r;
            for(r = 1; n < sortedInputList.size(); r++)
            {
                int comparison = comparator.compare(sortedInputList.get(n - 1), sortedInputList.get(n));
                if(comparison < 0)
                {
                    permutations = IntMath.saturatedMultiply(permutations, IntMath.binomial(n, r));
                    r = 0;
                    if(permutations == 0x7fffffff)
                        return 0x7fffffff;
                }
                n++;
            }

            return IntMath.saturatedMultiply(permutations, IntMath.binomial(n, r));
        }

        public int size()
        {
            return size;
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Iterator iterator()
        {
            return new OrderedPermutationIterator(inputList, comparator);
        }

        public boolean contains(Object obj)
        {
            if(obj instanceof List)
            {
                List list = (List)obj;
                return Collections2.isPermutation(inputList, list);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("orderedPermutationCollection(").append(inputList).append(")").toString();
        }

        final ImmutableList inputList;
        final Comparator comparator;
        final int size;

        OrderedPermutationCollection(Iterable input, Comparator comparator)
        {
            inputList = ImmutableList.sortedCopyOf(comparator, input);
            this.comparator = comparator;
            size = calculateSize(inputList, comparator);
        }
    }

    static class TransformedCollection extends AbstractCollection
    {

        public void clear()
        {
            fromCollection.clear();
        }

        public boolean isEmpty()
        {
            return fromCollection.isEmpty();
        }

        public Iterator iterator()
        {
            return Iterators.transform(fromCollection.iterator(), function);
        }

        public int size()
        {
            return fromCollection.size();
        }

        final Collection fromCollection;
        final Function function;

        TransformedCollection(Collection fromCollection, Function function)
        {
            this.fromCollection = (Collection)Preconditions.checkNotNull(fromCollection);
            this.function = (Function)Preconditions.checkNotNull(function);
        }
    }

    static class FilteredCollection extends AbstractCollection
    {

        FilteredCollection createCombined(Predicate newPredicate)
        {
            return new FilteredCollection(unfiltered, Predicates.and(predicate, newPredicate));
        }

        public boolean add(Object element)
        {
            Preconditions.checkArgument(predicate.apply(element));
            return unfiltered.add(element);
        }

        public boolean addAll(Collection collection)
        {
            Object element;
            for(Iterator iterator1 = collection.iterator(); iterator1.hasNext(); Preconditions.checkArgument(predicate.apply(element)))
                element = iterator1.next();

            return unfiltered.addAll(collection);
        }

        public void clear()
        {
            Iterables.removeIf(unfiltered, predicate);
        }

        public boolean contains(Object element)
        {
            if(Collections2.safeContains(unfiltered, element))
            {
                Object e = element;
                return predicate.apply(e);
            } else
            {
                return false;
            }
        }

        public boolean containsAll(Collection collection)
        {
            return Collections2.containsAllImpl(this, collection);
        }

        public boolean isEmpty()
        {
            return !Iterables.any(unfiltered, predicate);
        }

        public Iterator iterator()
        {
            return Iterators.filter(unfiltered.iterator(), predicate);
        }

        public boolean remove(Object element)
        {
            return contains(element) && unfiltered.remove(element);
        }

        public boolean removeAll(Collection collection)
        {
            boolean changed = false;
            Iterator itr = unfiltered.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                Object e = itr.next();
                if(predicate.apply(e) && collection.contains(e))
                {
                    itr.remove();
                    changed = true;
                }
            } while(true);
            return changed;
        }

        public boolean retainAll(Collection collection)
        {
            boolean changed = false;
            Iterator itr = unfiltered.iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                Object e = itr.next();
                if(predicate.apply(e) && !collection.contains(e))
                {
                    itr.remove();
                    changed = true;
                }
            } while(true);
            return changed;
        }

        public int size()
        {
            int size = 0;
            Iterator iterator1 = unfiltered.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object e = iterator1.next();
                if(predicate.apply(e))
                    size++;
            } while(true);
            return size;
        }

        public Object[] toArray()
        {
            return Lists.newArrayList(iterator()).toArray();
        }

        public Object[] toArray(Object array[])
        {
            return Lists.newArrayList(iterator()).toArray(array);
        }

        final Collection unfiltered;
        final Predicate predicate;

        FilteredCollection(Collection unfiltered, Predicate predicate)
        {
            this.unfiltered = unfiltered;
            this.predicate = predicate;
        }
    }


    private Collections2()
    {
    }

    public static Collection filter(Collection unfiltered, Predicate predicate)
    {
        if(unfiltered instanceof FilteredCollection)
            return ((FilteredCollection)unfiltered).createCombined(predicate);
        else
            return new FilteredCollection((Collection)Preconditions.checkNotNull(unfiltered), (Predicate)Preconditions.checkNotNull(predicate));
    }

    static boolean safeContains(Collection collection, Object object)
    {
        Preconditions.checkNotNull(collection);
        try
        {
            return collection.contains(object);
        }
        catch(RuntimeException e)
        {
            return false;
        }
    }

    static boolean safeRemove(Collection collection, Object object)
    {
        Preconditions.checkNotNull(collection);
        try
        {
            return collection.remove(object);
        }
        catch(RuntimeException e)
        {
            return false;
        }
    }

    public static Collection transform(Collection fromCollection, Function function)
    {
        return new TransformedCollection(fromCollection, function);
    }

    static boolean containsAllImpl(Collection self, Collection c)
    {
        for(Iterator iterator = c.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(!self.contains(o))
                return false;
        }

        return true;
    }

    static String toStringImpl(Collection collection)
    {
        StringBuilder sb = newStringBuilderForCollection(collection.size()).append('[');
        boolean first = true;
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(!first)
                sb.append(", ");
            first = false;
            if(o == collection)
                sb.append("(this Collection)");
            else
                sb.append(o);
        }

        return sb.append(']').toString();
    }

    static StringBuilder newStringBuilderForCollection(int size)
    {
        CollectPreconditions.checkNonnegative(size, "size");
        return new StringBuilder((int)Math.min((long)size * 8L, 0x40000000L));
    }

    static Collection cast(Iterable iterable)
    {
        return (Collection)iterable;
    }

    public static Collection orderedPermutations(Iterable elements)
    {
        return orderedPermutations(elements, ((Comparator) (Ordering.natural())));
    }

    public static Collection orderedPermutations(Iterable elements, Comparator comparator)
    {
        return new OrderedPermutationCollection(elements, comparator);
    }

    public static Collection permutations(Collection elements)
    {
        return new PermutationCollection(ImmutableList.copyOf(elements));
    }

    private static boolean isPermutation(List first, List second)
    {
        if(first.size() != second.size())
            return false;
        ObjectCountHashMap firstCounts = counts(first);
        ObjectCountHashMap secondCounts = counts(second);
        if(first.size() != second.size())
            return false;
        for(int i = 0; i < first.size(); i++)
            if(firstCounts.getValue(i) != secondCounts.get(firstCounts.getKey(i)))
                return false;

        return true;
    }

    private static ObjectCountHashMap counts(Collection collection)
    {
        ObjectCountHashMap map = new ObjectCountHashMap();
        Object e;
        for(Iterator iterator = collection.iterator(); iterator.hasNext(); map.put(e, map.get(e) + 1))
            e = iterator.next();

        return map;
    }

}
