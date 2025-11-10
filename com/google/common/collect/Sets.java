// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sets.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

// Referenced classes of package com.google.common.collect:
//            ImmutableEnumSet, ImmutableCollection, Multiset, ImmutableMap, 
//            Range, ImmutableSet, Iterators, Iterables, 
//            Collections2, Maps, Lists, CollectPreconditions, 
//            Synchronized, Ordering, BoundType, ForwardingNavigableSet, 
//            ForwardingSortedSet, AbstractIndexedListIterator, UnmodifiableIterator, ImmutableList, 
//            ForwardingCollection, CartesianList, AbstractIterator

public final class Sets
{
    static class DescendingSet extends ForwardingNavigableSet
    {

        protected NavigableSet _mthdelegate()
        {
            return forward;
        }

        public Object lower(Object e)
        {
            return forward.higher(e);
        }

        public Object floor(Object e)
        {
            return forward.ceiling(e);
        }

        public Object ceiling(Object e)
        {
            return forward.floor(e);
        }

        public Object higher(Object e)
        {
            return forward.lower(e);
        }

        public Object pollFirst()
        {
            return forward.pollLast();
        }

        public Object pollLast()
        {
            return forward.pollFirst();
        }

        public NavigableSet descendingSet()
        {
            return forward;
        }

        public Iterator descendingIterator()
        {
            return forward.iterator();
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return forward.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return standardSubSet(fromElement, toElement);
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return forward.tailSet(toElement, inclusive).descendingSet();
        }

        public SortedSet headSet(Object toElement)
        {
            return standardHeadSet(toElement);
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return forward.headSet(fromElement, inclusive).descendingSet();
        }

        public SortedSet tailSet(Object fromElement)
        {
            return standardTailSet(fromElement);
        }

        public Comparator comparator()
        {
            Comparator forwardComparator = forward.comparator();
            if(forwardComparator == null)
                return Ordering.natural().reverse();
            else
                return reverse(forwardComparator);
        }

        private static Ordering reverse(Comparator forward)
        {
            return Ordering.from(forward).reverse();
        }

        public Object first()
        {
            return forward.last();
        }

        public Object last()
        {
            return forward.first();
        }

        public Iterator iterator()
        {
            return forward.descendingIterator();
        }

        public Object[] toArray()
        {
            return standardToArray();
        }

        public Object[] toArray(Object array[])
        {
            return standardToArray(array);
        }

        public String toString()
        {
            return standardToString();
        }

        protected volatile SortedSet _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Set _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final NavigableSet forward;

        DescendingSet(NavigableSet forward)
        {
            this.forward = forward;
        }
    }

    static final class UnmodifiableNavigableSet extends ForwardingSortedSet
        implements NavigableSet, Serializable
    {

        protected SortedSet _mthdelegate()
        {
            return unmodifiableDelegate;
        }

        public Object lower(Object e)
        {
            return _flddelegate.lower(e);
        }

        public Object floor(Object e)
        {
            return _flddelegate.floor(e);
        }

        public Object ceiling(Object e)
        {
            return _flddelegate.ceiling(e);
        }

        public Object higher(Object e)
        {
            return _flddelegate.higher(e);
        }

        public Object pollFirst()
        {
            throw new UnsupportedOperationException();
        }

        public Object pollLast()
        {
            throw new UnsupportedOperationException();
        }

        public NavigableSet descendingSet()
        {
            UnmodifiableNavigableSet result = descendingSet;
            if(result == null)
            {
                result = descendingSet = new UnmodifiableNavigableSet(_flddelegate.descendingSet());
                result.descendingSet = this;
            }
            return result;
        }

        public Iterator descendingIterator()
        {
            return Iterators.unmodifiableIterator(_flddelegate.descendingIterator());
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return Sets.unmodifiableNavigableSet(_flddelegate.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return Sets.unmodifiableNavigableSet(_flddelegate.headSet(toElement, inclusive));
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return Sets.unmodifiableNavigableSet(_flddelegate.tailSet(fromElement, inclusive));
        }

        protected volatile Set _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final NavigableSet _flddelegate;
        private final SortedSet unmodifiableDelegate;
        private transient UnmodifiableNavigableSet descendingSet;
        private static final long serialVersionUID = 0L;

        UnmodifiableNavigableSet(NavigableSet delegate)
        {
            _flddelegate = (NavigableSet)Preconditions.checkNotNull(delegate);
            unmodifiableDelegate = Collections.unmodifiableSortedSet(delegate);
        }
    }

    private static final class PowerSet extends AbstractSet
    {

        public int size()
        {
            return 1 << inputSet.size();
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Iterator iterator()
        {
            return new AbstractIndexedListIterator(size()) {

                protected Set get(int setBits)
                {
                    return new SubSet(inputSet, setBits);
                }

                protected volatile Object get(int i)
                {
                    return get(i);
                }

                final PowerSet this$0;

                
                {
                    this.this$0 = PowerSet.this;
                    super(size);
                }
            }
;
        }

        public boolean contains(Object obj)
        {
            if(obj instanceof Set)
            {
                Set set = (Set)obj;
                return inputSet.keySet().containsAll(set);
            } else
            {
                return false;
            }
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof PowerSet)
            {
                PowerSet that = (PowerSet)obj;
                return inputSet.equals(that.inputSet);
            } else
            {
                return super.equals(obj);
            }
        }

        public int hashCode()
        {
            return inputSet.keySet().hashCode() << inputSet.size() - 1;
        }

        public String toString()
        {
            return (new StringBuilder()).append("powerSet(").append(inputSet).append(")").toString();
        }

        final ImmutableMap inputSet;

        PowerSet(Set input)
        {
            Preconditions.checkArgument(input.size() <= 30, "Too many elements to create power set: %s > 30", input.size());
            inputSet = Maps.indexMap(input);
        }
    }

    private static final class SubSet extends AbstractSet
    {

        public Iterator iterator()
        {
            return new UnmodifiableIterator() {

                public boolean hasNext()
                {
                    return remainingSetBits != 0;
                }

                public Object next()
                {
                    int index = Integer.numberOfTrailingZeros(remainingSetBits);
                    if(index == 32)
                    {
                        throw new NoSuchElementException();
                    } else
                    {
                        remainingSetBits &= ~(1 << index);
                        return elements.get(index);
                    }
                }

                final ImmutableList elements;
                int remainingSetBits;
                final SubSet this$0;

                
                {
                    this.this$0 = SubSet.this;
                    super();
                    elements = inputSet.keySet().asList();
                    remainingSetBits = mask;
                }
            }
;
        }

        public int size()
        {
            return Integer.bitCount(mask);
        }

        public boolean contains(Object o)
        {
            Integer index = (Integer)inputSet.get(o);
            return index != null && (mask & 1 << index.intValue()) != 0;
        }

        private final ImmutableMap inputSet;
        private final int mask;



        SubSet(ImmutableMap inputSet, int mask)
        {
            this.inputSet = inputSet;
            this.mask = mask;
        }
    }

    private static final class CartesianSet extends ForwardingCollection
        implements Set
    {

        static Set create(List sets)
        {
            ImmutableList.Builder axesBuilder = new ImmutableList.Builder(sets.size());
            ImmutableSet copy;
            for(Iterator iterator = sets.iterator(); iterator.hasNext(); axesBuilder.add(copy))
            {
                Set set = (Set)iterator.next();
                copy = ImmutableSet.copyOf(set);
                if(copy.isEmpty())
                    return ImmutableSet.of();
            }

            ImmutableList axes = axesBuilder.build();
            ImmutableList listAxes = new ImmutableList(axes) {

                public int size()
                {
                    return axes.size();
                }

                public List get(int index)
                {
                    return ((ImmutableSet)axes.get(index)).asList();
                }

                boolean isPartialView()
                {
                    return true;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final ImmutableList val$axes;

                
                {
                    axes = immutablelist;
                    super();
                }
            }
;
            return new CartesianSet(axes, new CartesianList(listAxes));
        }

        protected Collection _mthdelegate()
        {
            return _flddelegate;
        }

        public boolean equals(Object object)
        {
            if(object instanceof CartesianSet)
            {
                CartesianSet that = (CartesianSet)object;
                return axes.equals(that.axes);
            } else
            {
                return super.equals(object);
            }
        }

        public int hashCode()
        {
            int adjust = size() - 1;
            for(int i = 0; i < axes.size(); i++)
            {
                adjust *= 31;
                adjust = ~~adjust;
            }

            int hash = 1;
            for(UnmodifiableIterator unmodifiableiterator = axes.iterator(); unmodifiableiterator.hasNext();)
            {
                Set axis = (Set)unmodifiableiterator.next();
                hash = 31 * hash + (size() / axis.size()) * axis.hashCode();
                hash = ~~hash;
            }

            hash += adjust;
            return ~~hash;
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final transient ImmutableList axes;
        private final transient CartesianList _flddelegate;

        private CartesianSet(ImmutableList axes, CartesianList delegate)
        {
            this.axes = axes;
            _flddelegate = delegate;
        }
    }

    private static class FilteredNavigableSet extends FilteredSortedSet
        implements NavigableSet
    {

        NavigableSet unfiltered()
        {
            return (NavigableSet)unfiltered;
        }

        public Object lower(Object e)
        {
            return Iterators.find(unfiltered().headSet(e, false).descendingIterator(), predicate, null);
        }

        public Object floor(Object e)
        {
            return Iterators.find(unfiltered().headSet(e, true).descendingIterator(), predicate, null);
        }

        public Object ceiling(Object e)
        {
            return Iterables.find(unfiltered().tailSet(e, true), predicate, null);
        }

        public Object higher(Object e)
        {
            return Iterables.find(unfiltered().tailSet(e, false), predicate, null);
        }

        public Object pollFirst()
        {
            return Iterables.removeFirstMatching(unfiltered(), predicate);
        }

        public Object pollLast()
        {
            return Iterables.removeFirstMatching(unfiltered().descendingSet(), predicate);
        }

        public NavigableSet descendingSet()
        {
            return Sets.filter(unfiltered().descendingSet(), predicate);
        }

        public Iterator descendingIterator()
        {
            return Iterators.filter(unfiltered().descendingIterator(), predicate);
        }

        public Object last()
        {
            return Iterators.find(unfiltered().descendingIterator(), predicate);
        }

        public NavigableSet subSet(Object fromElement, boolean fromInclusive, Object toElement, boolean toInclusive)
        {
            return Sets.filter(unfiltered().subSet(fromElement, fromInclusive, toElement, toInclusive), predicate);
        }

        public NavigableSet headSet(Object toElement, boolean inclusive)
        {
            return Sets.filter(unfiltered().headSet(toElement, inclusive), predicate);
        }

        public NavigableSet tailSet(Object fromElement, boolean inclusive)
        {
            return Sets.filter(unfiltered().tailSet(fromElement, inclusive), predicate);
        }

        FilteredNavigableSet(NavigableSet unfiltered, Predicate predicate)
        {
            super(unfiltered, predicate);
        }
    }

    private static class FilteredSortedSet extends FilteredSet
        implements SortedSet
    {

        public Comparator comparator()
        {
            return ((SortedSet)unfiltered).comparator();
        }

        public SortedSet subSet(Object fromElement, Object toElement)
        {
            return new FilteredSortedSet(((SortedSet)unfiltered).subSet(fromElement, toElement), predicate);
        }

        public SortedSet headSet(Object toElement)
        {
            return new FilteredSortedSet(((SortedSet)unfiltered).headSet(toElement), predicate);
        }

        public SortedSet tailSet(Object fromElement)
        {
            return new FilteredSortedSet(((SortedSet)unfiltered).tailSet(fromElement), predicate);
        }

        public Object first()
        {
            return Iterators.find(unfiltered.iterator(), predicate);
        }

        public Object last()
        {
            SortedSet sortedUnfiltered = (SortedSet)unfiltered;
            do
            {
                Object element = sortedUnfiltered.last();
                if(predicate.apply(element))
                    return element;
                sortedUnfiltered = sortedUnfiltered.headSet(element);
            } while(true);
        }

        FilteredSortedSet(SortedSet unfiltered, Predicate predicate)
        {
            super(unfiltered, predicate);
        }
    }

    private static class FilteredSet extends Collections2.FilteredCollection
        implements Set
    {

        public boolean equals(Object object)
        {
            return Sets.equalsImpl(this, object);
        }

        public int hashCode()
        {
            return Sets.hashCodeImpl(this);
        }

        FilteredSet(Set unfiltered, Predicate predicate)
        {
            super(unfiltered, predicate);
        }
    }

    public static abstract class SetView extends AbstractSet
    {

        public ImmutableSet immutableCopy()
        {
            return ImmutableSet.copyOf(this);
        }

        public Set copyInto(Set set)
        {
            set.addAll(this);
            return set;
        }

        /**
         * @deprecated Method add is deprecated
         */

        public final boolean add(Object e)
        {
            throw new UnsupportedOperationException();
        }

        /**
         * @deprecated Method remove is deprecated
         */

        public final boolean remove(Object object)
        {
            throw new UnsupportedOperationException();
        }

        /**
         * @deprecated Method addAll is deprecated
         */

        public final boolean addAll(Collection newElements)
        {
            throw new UnsupportedOperationException();
        }

        /**
         * @deprecated Method removeAll is deprecated
         */

        public final boolean removeAll(Collection oldElements)
        {
            throw new UnsupportedOperationException();
        }

        /**
         * @deprecated Method retainAll is deprecated
         */

        public final boolean retainAll(Collection elementsToKeep)
        {
            throw new UnsupportedOperationException();
        }

        /**
         * @deprecated Method clear is deprecated
         */

        public final void clear()
        {
            throw new UnsupportedOperationException();
        }

        public abstract UnmodifiableIterator iterator();

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private SetView()
        {
        }

    }

    static abstract class ImprovedAbstractSet extends AbstractSet
    {

        public boolean removeAll(Collection c)
        {
            return Sets.removeAllImpl(this, c);
        }

        public boolean retainAll(Collection c)
        {
            return super.retainAll((Collection)Preconditions.checkNotNull(c));
        }

        ImprovedAbstractSet()
        {
        }
    }


    private Sets()
    {
    }

    public static transient ImmutableSet immutableEnumSet(Enum anElement, Enum otherElements[])
    {
        return ImmutableEnumSet.asImmutable(EnumSet.of(anElement, otherElements));
    }

    public static ImmutableSet immutableEnumSet(Iterable elements)
    {
        if(elements instanceof ImmutableEnumSet)
            return (ImmutableEnumSet)elements;
        if(elements instanceof Collection)
        {
            Collection collection = (Collection)elements;
            if(collection.isEmpty())
                return ImmutableSet.of();
            else
                return ImmutableEnumSet.asImmutable(EnumSet.copyOf(collection));
        }
        Iterator itr = elements.iterator();
        if(itr.hasNext())
        {
            EnumSet enumSet = EnumSet.of((Enum)itr.next());
            Iterators.addAll(enumSet, itr);
            return ImmutableEnumSet.asImmutable(enumSet);
        } else
        {
            return ImmutableSet.of();
        }
    }

    public static EnumSet newEnumSet(Iterable iterable, Class elementType)
    {
        EnumSet set = EnumSet.noneOf(elementType);
        Iterables.addAll(set, iterable);
        return set;
    }

    public static HashSet newHashSet()
    {
        return new HashSet();
    }

    public static transient HashSet newHashSet(Object elements[])
    {
        HashSet set = newHashSetWithExpectedSize(elements.length);
        Collections.addAll(set, elements);
        return set;
    }

    public static HashSet newHashSet(Iterable elements)
    {
        return (elements instanceof Collection) ? new HashSet(Collections2.cast(elements)) : newHashSet(elements.iterator());
    }

    public static HashSet newHashSet(Iterator elements)
    {
        HashSet set = newHashSet();
        Iterators.addAll(set, elements);
        return set;
    }

    public static HashSet newHashSetWithExpectedSize(int expectedSize)
    {
        return new HashSet(Maps.capacity(expectedSize));
    }

    public static Set newConcurrentHashSet()
    {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static Set newConcurrentHashSet(Iterable elements)
    {
        Set set = newConcurrentHashSet();
        Iterables.addAll(set, elements);
        return set;
    }

    public static LinkedHashSet newLinkedHashSet()
    {
        return new LinkedHashSet();
    }

    public static LinkedHashSet newLinkedHashSet(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new LinkedHashSet(Collections2.cast(elements));
        } else
        {
            LinkedHashSet set = newLinkedHashSet();
            Iterables.addAll(set, elements);
            return set;
        }
    }

    public static LinkedHashSet newLinkedHashSetWithExpectedSize(int expectedSize)
    {
        return new LinkedHashSet(Maps.capacity(expectedSize));
    }

    public static TreeSet newTreeSet()
    {
        return new TreeSet();
    }

    public static TreeSet newTreeSet(Iterable elements)
    {
        TreeSet set = newTreeSet();
        Iterables.addAll(set, elements);
        return set;
    }

    public static TreeSet newTreeSet(Comparator comparator)
    {
        return new TreeSet((Comparator)Preconditions.checkNotNull(comparator));
    }

    public static Set newIdentityHashSet()
    {
        return Collections.newSetFromMap(Maps.newIdentityHashMap());
    }

    public static CopyOnWriteArraySet newCopyOnWriteArraySet()
    {
        return new CopyOnWriteArraySet();
    }

    public static CopyOnWriteArraySet newCopyOnWriteArraySet(Iterable elements)
    {
        Collection elementsCollection = ((Collection) ((elements instanceof Collection) ? Collections2.cast(elements) : ((Collection) (Lists.newArrayList(elements)))));
        return new CopyOnWriteArraySet(elementsCollection);
    }

    public static EnumSet complementOf(Collection collection)
    {
        if(collection instanceof EnumSet)
        {
            return EnumSet.complementOf((EnumSet)collection);
        } else
        {
            Preconditions.checkArgument(!collection.isEmpty(), "collection is empty; use the other version of this method");
            Class type = ((Enum)collection.iterator().next()).getDeclaringClass();
            return makeComplementByHand(collection, type);
        }
    }

    public static EnumSet complementOf(Collection collection, Class type)
    {
        Preconditions.checkNotNull(collection);
        return (collection instanceof EnumSet) ? EnumSet.complementOf((EnumSet)collection) : makeComplementByHand(collection, type);
    }

    private static EnumSet makeComplementByHand(Collection collection, Class type)
    {
        EnumSet result = EnumSet.allOf(type);
        result.removeAll(collection);
        return result;
    }

    /**
     * @deprecated Method newSetFromMap is deprecated
     */

    public static Set newSetFromMap(Map map)
    {
        return Collections.newSetFromMap(map);
    }

    public static SetView union(Set set1, Set set2)
    {
        Preconditions.checkNotNull(set1, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new SetView(set1, set2) {

            public int size()
            {
                int size = set1.size();
                Iterator iterator1 = set2.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object e = iterator1.next();
                    if(!set1.contains(e))
                        size++;
                } while(true);
                return size;
            }

            public boolean isEmpty()
            {
                return set1.isEmpty() && set2.isEmpty();
            }

            public UnmodifiableIterator iterator()
            {
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        if(itr1.hasNext())
                            return itr1.next();
                        while(itr2.hasNext()) 
                        {
                            Object e = itr2.next();
                            if(!set1.contains(e))
                                return e;
                        }
                        return endOfData();
                    }

                    final Iterator itr1;
                    final Iterator itr2;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                        itr1 = set1.iterator();
                        itr2 = set2.iterator();
                    }
                }
;
            }

            public boolean contains(Object object)
            {
                return set1.contains(object) || set2.contains(object);
            }

            public Set copyInto(Set set)
            {
                set.addAll(set1);
                set.addAll(set2);
                return set;
            }

            public ImmutableSet immutableCopy()
            {
                return (new ImmutableSet.Builder()).addAll(set1).addAll(set2).build();
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Set val$set1;
            final Set val$set2;

            
            {
                set1 = set;
                set2 = set3;
                super();
            }
        }
;
    }

    public static SetView intersection(Set set1, Set set2)
    {
        Preconditions.checkNotNull(set1, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new SetView(set1, set2) {

            public UnmodifiableIterator iterator()
            {
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(itr.hasNext()) 
                        {
                            Object e = itr.next();
                            if(set2.contains(e))
                                return e;
                        }
                        return endOfData();
                    }

                    final Iterator itr;
                    final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
                        super();
                        itr = set1.iterator();
                    }
                }
;
            }

            public int size()
            {
                int size = 0;
                Iterator iterator1 = set1.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object e = iterator1.next();
                    if(set2.contains(e))
                        size++;
                } while(true);
                return size;
            }

            public boolean isEmpty()
            {
                return Collections.disjoint(set2, set1);
            }

            public boolean contains(Object object)
            {
                return set1.contains(object) && set2.contains(object);
            }

            public boolean containsAll(Collection collection)
            {
                return set1.containsAll(collection) && set2.containsAll(collection);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Set val$set1;
            final Set val$set2;

            
            {
                set1 = set;
                set2 = set3;
                super();
            }
        }
;
    }

    public static SetView difference(Set set1, Set set2)
    {
        Preconditions.checkNotNull(set1, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new SetView(set1, set2) {

            public UnmodifiableIterator iterator()
            {
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(itr.hasNext()) 
                        {
                            Object e = itr.next();
                            if(!set2.contains(e))
                                return e;
                        }
                        return endOfData();
                    }

                    final Iterator itr;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        super();
                        itr = set1.iterator();
                    }
                }
;
            }

            public int size()
            {
                int size = 0;
                Iterator iterator1 = set1.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object e = iterator1.next();
                    if(!set2.contains(e))
                        size++;
                } while(true);
                return size;
            }

            public boolean isEmpty()
            {
                return set2.containsAll(set1);
            }

            public boolean contains(Object element)
            {
                return set1.contains(element) && !set2.contains(element);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Set val$set1;
            final Set val$set2;

            
            {
                set1 = set;
                set2 = set3;
                super();
            }
        }
;
    }

    public static SetView symmetricDifference(Set set1, Set set2)
    {
        Preconditions.checkNotNull(set1, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new SetView(set1, set2) {

            public UnmodifiableIterator iterator()
            {
                final Iterator itr1 = set1.iterator();
                final Iterator itr2 = set2.iterator();
                return new AbstractIterator() {

                    public Object computeNext()
                    {
                        while(itr1.hasNext()) 
                        {
                            Object elem1 = itr1.next();
                            if(!set2.contains(elem1))
                                return elem1;
                        }
                        while(itr2.hasNext()) 
                        {
                            Object elem2 = itr2.next();
                            if(!set1.contains(elem2))
                                return elem2;
                        }
                        return endOfData();
                    }

                    final Iterator val$itr1;
                    final Iterator val$itr2;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        itr1 = iterator1;
                        itr2 = iterator2;
                        super();
                    }
                }
;
            }

            public int size()
            {
                int size = 0;
                Iterator iterator1 = set1.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object e = iterator1.next();
                    if(!set2.contains(e))
                        size++;
                } while(true);
                iterator1 = set2.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object e = iterator1.next();
                    if(!set1.contains(e))
                        size++;
                } while(true);
                return size;
            }

            public boolean isEmpty()
            {
                return set1.equals(set2);
            }

            public boolean contains(Object element)
            {
                return set1.contains(element) ^ set2.contains(element);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Set val$set1;
            final Set val$set2;

            
            {
                set1 = set;
                set2 = set3;
                super();
            }
        }
;
    }

    public static Set filter(Set unfiltered, Predicate predicate)
    {
        if(unfiltered instanceof SortedSet)
            return filter((SortedSet)unfiltered, predicate);
        if(unfiltered instanceof FilteredSet)
        {
            FilteredSet filtered = (FilteredSet)unfiltered;
            Predicate combinedPredicate = Predicates.and(filtered.predicate, predicate);
            return new FilteredSet((Set)filtered.unfiltered, combinedPredicate);
        } else
        {
            return new FilteredSet((Set)Preconditions.checkNotNull(unfiltered), (Predicate)Preconditions.checkNotNull(predicate));
        }
    }

    public static SortedSet filter(SortedSet unfiltered, Predicate predicate)
    {
        if(unfiltered instanceof FilteredSet)
        {
            FilteredSet filtered = (FilteredSet)unfiltered;
            Predicate combinedPredicate = Predicates.and(filtered.predicate, predicate);
            return new FilteredSortedSet((SortedSet)filtered.unfiltered, combinedPredicate);
        } else
        {
            return new FilteredSortedSet((SortedSet)Preconditions.checkNotNull(unfiltered), (Predicate)Preconditions.checkNotNull(predicate));
        }
    }

    public static NavigableSet filter(NavigableSet unfiltered, Predicate predicate)
    {
        if(unfiltered instanceof FilteredSet)
        {
            FilteredSet filtered = (FilteredSet)unfiltered;
            Predicate combinedPredicate = Predicates.and(filtered.predicate, predicate);
            return new FilteredNavigableSet((NavigableSet)filtered.unfiltered, combinedPredicate);
        } else
        {
            return new FilteredNavigableSet((NavigableSet)Preconditions.checkNotNull(unfiltered), (Predicate)Preconditions.checkNotNull(predicate));
        }
    }

    public static Set cartesianProduct(List sets)
    {
        return CartesianSet.create(sets);
    }

    public static transient Set cartesianProduct(Set sets[])
    {
        return cartesianProduct(Arrays.asList(sets));
    }

    public static Set powerSet(Set set)
    {
        return new PowerSet(set);
    }

    public static Set combinations(Set set, int size)
    {
        ImmutableMap index = Maps.indexMap(set);
        CollectPreconditions.checkNonnegative(size, "size");
        Preconditions.checkArgument(size <= index.size(), "size (%s) must be <= set.size() (%s)", size, index.size());
        if(size == 0)
            return ImmutableSet.of(ImmutableSet.of());
        if(size == index.size())
            return ImmutableSet.of(index.keySet());
        else
            return new AbstractSet(size, index) {

                public boolean contains(Object o)
                {
                    if(o instanceof Set)
                    {
                        Set s = (Set)o;
                        return s.size() == size && index.keySet().containsAll(s);
                    } else
                    {
                        return false;
                    }
                }

                public Iterator iterator()
                {
                    return new AbstractIterator() {

                        protected Set computeNext()
                        {
                            if(bits.isEmpty())
                            {
                                bits.set(0, size);
                            } else
                            {
                                int firstSetBit = bits.nextSetBit(0);
                                int bitToFlip = bits.nextClearBit(firstSetBit);
                                if(bitToFlip == index.size())
                                    return (Set)endOfData();
                                bits.set(0, bitToFlip - firstSetBit - 1);
                                bits.clear(bitToFlip - firstSetBit - 1, bitToFlip);
                                bits.set(bitToFlip);
                            }
                            final BitSet copy = (BitSet)bits.clone();
                            return new AbstractSet() {

                                public boolean contains(Object o)
                                {
                                    Integer i = (Integer)index.get(o);
                                    return i != null && copy.get(i.intValue());
                                }

                                public Iterator iterator()
                                {
                                    return new AbstractIterator() {

                                        protected Object computeNext()
                                        {
                                            i = copy.nextSetBit(i + 1);
                                            if(i == -1)
                                                return endOfData();
                                            else
                                                return index.keySet().asList().get(i);
                                        }

                                        int i;
                                        final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                                i = -1;
                            }
                                    }
;
                                }

                                public int size()
                                {
                                    return _fld0.size;
                                }

                                final BitSet val$copy;
                                final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            copy = bitset;
                            super();
                        }
                            }
;
                        }

                        protected volatile Object computeNext()
                        {
                            return computeNext();
                        }

                        final BitSet bits;
                        final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        super();
                        bits = new BitSet(index.size());
                    }
                    }
;
                }

                public int size()
                {
                    return IntMath.binomial(index.size(), size);
                }

                public String toString()
                {
                    return (new StringBuilder()).append("Sets.combinations(").append(index.keySet()).append(", ").append(size).append(")").toString();
                }

                final int val$size;
                final ImmutableMap val$index;

            
            {
                size = i;
                index = immutablemap;
                super();
            }
            }
;
    }

    static int hashCodeImpl(Set s)
    {
        int hashCode = 0;
        for(Iterator iterator = s.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            hashCode += o == null ? 0 : o.hashCode();
            hashCode = ~~hashCode;
        }

        return hashCode;
    }

    static boolean equalsImpl(Set s, Object object)
    {
        Set o;
        if(s == object)
            return true;
        if(!(object instanceof Set))
            break MISSING_BLOCK_LABEL_53;
        o = (Set)object;
        try
        {
            return s.size() == o.size() && s.containsAll(o);
        }
        catch(RuntimeException ignored)
        {
            return false;
        }
        return false;
    }

    public static NavigableSet unmodifiableNavigableSet(NavigableSet set)
    {
        if((set instanceof ImmutableCollection) || (set instanceof UnmodifiableNavigableSet))
            return set;
        else
            return new UnmodifiableNavigableSet(set);
    }

    public static NavigableSet synchronizedNavigableSet(NavigableSet navigableSet)
    {
        return Synchronized.navigableSet(navigableSet);
    }

    static boolean removeAllImpl(Set set, Iterator iterator)
    {
        boolean changed;
        for(changed = false; iterator.hasNext(); changed |= set.remove(iterator.next()));
        return changed;
    }

    static boolean removeAllImpl(Set set, Collection collection)
    {
        Preconditions.checkNotNull(collection);
        if(collection instanceof Multiset)
            collection = ((Multiset)collection).elementSet();
        if((collection instanceof Set) && collection.size() > set.size())
            return Iterators.removeAll(set.iterator(), collection);
        else
            return removeAllImpl(set, collection.iterator());
    }

    public static NavigableSet subSet(NavigableSet set, Range range)
    {
        if(set.comparator() != null && set.comparator() != Ordering.natural() && range.hasLowerBound() && range.hasUpperBound())
            Preconditions.checkArgument(set.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        if(range.hasLowerBound() && range.hasUpperBound())
            return set.subSet(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED, range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        if(range.hasLowerBound())
            return set.tailSet(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED);
        if(range.hasUpperBound())
            return set.headSet(range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        else
            return (NavigableSet)Preconditions.checkNotNull(set);
    }
}
