// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FluentIterable.java

package com.google.common.collect;

import com.google.common.base.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableList, Lists, Iterables, Ordering, 
//            ImmutableSet, ImmutableSortedSet, ImmutableMultiset, Maps, 
//            Multimaps, Collections2, ImmutableMap, ImmutableListMultimap, 
//            Iterators, AbstractIndexedListIterator

public abstract class FluentIterable
    implements Iterable
{
    private static class FromIterableFunction
        implements Function
    {

        public FluentIterable apply(Iterable fromObject)
        {
            return FluentIterable.from(fromObject);
        }

        public volatile Object apply(Object obj)
        {
            return apply((Iterable)obj);
        }

        private FromIterableFunction()
        {
        }
    }


    protected FluentIterable()
    {
        iterableDelegate = Optional.absent();
    }

    FluentIterable(Iterable iterable)
    {
        Preconditions.checkNotNull(iterable);
        iterableDelegate = Optional.fromNullable(this == iterable ? null : ((Object) (iterable)));
    }

    private Iterable getDelegate()
    {
        return (Iterable)iterableDelegate.or(this);
    }

    public static FluentIterable from(Iterable iterable)
    {
        return ((FluentIterable) ((iterable instanceof FluentIterable) ? (FluentIterable)iterable : new FluentIterable(iterable, iterable) {

            public Iterator iterator()
            {
                return iterable.iterator();
            }

            final Iterable val$iterable;

            
            {
                iterable = iterable1;
                super(iterable);
            }
        }
));
    }

    public static FluentIterable from(Object elements[])
    {
        return from(((Iterable) (Arrays.asList(elements))));
    }

    /**
     * @deprecated Method from is deprecated
     */

    public static FluentIterable from(FluentIterable iterable)
    {
        return (FluentIterable)Preconditions.checkNotNull(iterable);
    }

    public static FluentIterable concat(Iterable a, Iterable b)
    {
        return concatNoDefensiveCopy(new Iterable[] {
            a, b
        });
    }

    public static FluentIterable concat(Iterable a, Iterable b, Iterable c)
    {
        return concatNoDefensiveCopy(new Iterable[] {
            a, b, c
        });
    }

    public static FluentIterable concat(Iterable a, Iterable b, Iterable c, Iterable d)
    {
        return concatNoDefensiveCopy(new Iterable[] {
            a, b, c, d
        });
    }

    public static transient FluentIterable concat(Iterable inputs[])
    {
        return concatNoDefensiveCopy((Iterable[])Arrays.copyOf(inputs, inputs.length));
    }

    public static FluentIterable concat(Iterable inputs)
    {
        Preconditions.checkNotNull(inputs);
        return new FluentIterable(inputs) {

            public Iterator iterator()
            {
                return Iterators.concat(Iterators.transform(inputs.iterator(), Iterables.toIterator()));
            }

            final Iterable val$inputs;

            
            {
                inputs = iterable;
                super();
            }
        }
;
    }

    private static transient FluentIterable concatNoDefensiveCopy(Iterable inputs[])
    {
        Iterable aiterable[] = inputs;
        int i = aiterable.length;
        for(int j = 0; j < i; j++)
        {
            Iterable input = aiterable[j];
            Preconditions.checkNotNull(input);
        }

        return new FluentIterable(inputs) {

            public Iterator iterator()
            {
                return Iterators.concat(new AbstractIndexedListIterator(inputs.length) {

                    public Iterator get(int i)
                    {
                        return inputs[i].iterator();
                    }

                    public volatile Object get(int k)
                    {
                        return get(k);
                    }

                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        super(size);
                    }
                }
);
            }

            final Iterable val$inputs[];

            
            {
                inputs = aiterable;
                super();
            }
        }
;
    }

    public static FluentIterable of()
    {
        return from(ImmutableList.of());
    }

    public static transient FluentIterable of(Object element, Object elements[])
    {
        return from(Lists.asList(element, elements));
    }

    public String toString()
    {
        return Iterables.toString(getDelegate());
    }

    public final int size()
    {
        return Iterables.size(getDelegate());
    }

    public final boolean contains(Object target)
    {
        return Iterables.contains(getDelegate(), target);
    }

    public final FluentIterable cycle()
    {
        return from(Iterables.cycle(getDelegate()));
    }

    public final FluentIterable append(Iterable other)
    {
        return concat(getDelegate(), other);
    }

    public final transient FluentIterable append(Object elements[])
    {
        return concat(getDelegate(), Arrays.asList(elements));
    }

    public final FluentIterable filter(Predicate predicate)
    {
        return from(Iterables.filter(getDelegate(), predicate));
    }

    public final FluentIterable filter(Class type)
    {
        return from(Iterables.filter(getDelegate(), type));
    }

    public final boolean anyMatch(Predicate predicate)
    {
        return Iterables.any(getDelegate(), predicate);
    }

    public final boolean allMatch(Predicate predicate)
    {
        return Iterables.all(getDelegate(), predicate);
    }

    public final Optional firstMatch(Predicate predicate)
    {
        return Iterables.tryFind(getDelegate(), predicate);
    }

    public final FluentIterable transform(Function function)
    {
        return from(Iterables.transform(getDelegate(), function));
    }

    public FluentIterable transformAndConcat(Function function)
    {
        return concat(transform(function));
    }

    public final Optional first()
    {
        Iterator iterator = getDelegate().iterator();
        return iterator.hasNext() ? Optional.of(iterator.next()) : Optional.absent();
    }

    public final Optional last()
    {
        Iterable iterable = getDelegate();
        if(iterable instanceof List)
        {
            List list = (List)iterable;
            if(list.isEmpty())
                return Optional.absent();
            else
                return Optional.of(list.get(list.size() - 1));
        }
        Iterator iterator = iterable.iterator();
        if(!iterator.hasNext())
            return Optional.absent();
        if(iterable instanceof SortedSet)
        {
            SortedSet sortedSet = (SortedSet)iterable;
            return Optional.of(sortedSet.last());
        }
        Object current;
        do
            current = iterator.next();
        while(iterator.hasNext());
        return Optional.of(current);
    }

    public final FluentIterable skip(int numberToSkip)
    {
        return from(Iterables.skip(getDelegate(), numberToSkip));
    }

    public final FluentIterable limit(int maxSize)
    {
        return from(Iterables.limit(getDelegate(), maxSize));
    }

    public final boolean isEmpty()
    {
        return !getDelegate().iterator().hasNext();
    }

    public final ImmutableList toList()
    {
        return ImmutableList.copyOf(getDelegate());
    }

    public final ImmutableList toSortedList(Comparator comparator)
    {
        return Ordering.from(comparator).immutableSortedCopy(getDelegate());
    }

    public final ImmutableSet toSet()
    {
        return ImmutableSet.copyOf(getDelegate());
    }

    public final ImmutableSortedSet toSortedSet(Comparator comparator)
    {
        return ImmutableSortedSet.copyOf(comparator, getDelegate());
    }

    public final ImmutableMultiset toMultiset()
    {
        return ImmutableMultiset.copyOf(getDelegate());
    }

    public final ImmutableMap toMap(Function valueFunction)
    {
        return Maps.toMap(getDelegate(), valueFunction);
    }

    public final ImmutableListMultimap index(Function keyFunction)
    {
        return Multimaps.index(getDelegate(), keyFunction);
    }

    public final ImmutableMap uniqueIndex(Function keyFunction)
    {
        return Maps.uniqueIndex(getDelegate(), keyFunction);
    }

    public final Object[] toArray(Class type)
    {
        return Iterables.toArray(getDelegate(), type);
    }

    public final Collection copyInto(Collection collection)
    {
        Preconditions.checkNotNull(collection);
        Iterable iterable = getDelegate();
        if(iterable instanceof Collection)
        {
            collection.addAll(Collections2.cast(iterable));
        } else
        {
            Object item;
            for(Iterator iterator = iterable.iterator(); iterator.hasNext(); collection.add(item))
                item = iterator.next();

        }
        return collection;
    }

    public final String join(Joiner joiner)
    {
        return joiner.join(this);
    }

    public final Object get(int position)
    {
        return Iterables.get(getDelegate(), position);
    }

    private final Optional iterableDelegate;
}
