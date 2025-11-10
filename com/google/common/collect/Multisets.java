// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Multisets.java

package com.google.common.collect;

import com.google.common.base.*;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableMultiset, Multiset, UnmodifiableSortedMultiset, SortedMultiset, 
//            AbstractMapBasedMultiset, Iterators, CollectPreconditions, AbstractMultiset, 
//            Sets, AbstractIterator, UnmodifiableIterator, ForwardingMultiset, 
//            TransformedIterator

public final class Multisets
{
    private static abstract class ViewMultiset extends AbstractMultiset
    {

        public int size()
        {
            return Multisets.linearTimeSizeImpl(this);
        }

        public void clear()
        {
            elementSet().clear();
        }

        public Iterator iterator()
        {
            return Multisets.iteratorImpl(this);
        }

        int distinctElements()
        {
            return elementSet().size();
        }

        private ViewMultiset()
        {
        }

    }

    private static final class DecreasingCount
        implements Comparator
    {

        public int compare(Multiset.Entry entry1, Multiset.Entry entry2)
        {
            return entry2.getCount() - entry1.getCount();
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Multiset.Entry)obj, (Multiset.Entry)obj1);
        }

        static final DecreasingCount INSTANCE = new DecreasingCount();


        private DecreasingCount()
        {
        }
    }

    static final class MultisetIteratorImpl
        implements Iterator
    {

        public boolean hasNext()
        {
            return laterCount > 0 || entryIterator.hasNext();
        }

        public Object next()
        {
            if(!hasNext())
                throw new NoSuchElementException();
            if(laterCount == 0)
            {
                currentEntry = (Multiset.Entry)entryIterator.next();
                totalCount = laterCount = currentEntry.getCount();
            }
            laterCount--;
            canRemove = true;
            return currentEntry.getElement();
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(canRemove);
            if(totalCount == 1)
                entryIterator.remove();
            else
                multiset.remove(currentEntry.getElement());
            totalCount--;
            canRemove = false;
        }

        private final Multiset multiset;
        private final Iterator entryIterator;
        private Multiset.Entry currentEntry;
        private int laterCount;
        private int totalCount;
        private boolean canRemove;

        MultisetIteratorImpl(Multiset multiset, Iterator entryIterator)
        {
            this.multiset = multiset;
            this.entryIterator = entryIterator;
        }
    }

    static abstract class EntrySet extends Sets.ImprovedAbstractSet
    {

        abstract Multiset multiset();

        public boolean contains(Object o)
        {
            if(o instanceof Multiset.Entry)
            {
                Multiset.Entry entry = (Multiset.Entry)o;
                if(entry.getCount() <= 0)
                {
                    return false;
                } else
                {
                    int count = multiset().count(entry.getElement());
                    return count == entry.getCount();
                }
            } else
            {
                return false;
            }
        }

        public boolean remove(Object object)
        {
            if(object instanceof Multiset.Entry)
            {
                Multiset.Entry entry = (Multiset.Entry)object;
                Object element = entry.getElement();
                int entryCount = entry.getCount();
                if(entryCount != 0)
                {
                    Multiset multiset = multiset();
                    return multiset.setCount(element, entryCount, 0);
                }
            }
            return false;
        }

        public void clear()
        {
            multiset().clear();
        }

        EntrySet()
        {
        }
    }

    static abstract class ElementSet extends Sets.ImprovedAbstractSet
    {

        abstract Multiset multiset();

        public void clear()
        {
            multiset().clear();
        }

        public boolean contains(Object o)
        {
            return multiset().contains(o);
        }

        public boolean containsAll(Collection c)
        {
            return multiset().containsAll(c);
        }

        public boolean isEmpty()
        {
            return multiset().isEmpty();
        }

        public abstract Iterator iterator();

        public boolean remove(Object o)
        {
            return multiset().remove(o, 0x7fffffff) > 0;
        }

        public int size()
        {
            return multiset().entrySet().size();
        }

        ElementSet()
        {
        }
    }

    static abstract class AbstractEntry
        implements Multiset.Entry
    {

        public boolean equals(Object object)
        {
            if(object instanceof Multiset.Entry)
            {
                Multiset.Entry that = (Multiset.Entry)object;
                return getCount() == that.getCount() && Objects.equal(getElement(), that.getElement());
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            Object e = getElement();
            return (e != null ? e.hashCode() : 0) ^ getCount();
        }

        public String toString()
        {
            String text = String.valueOf(getElement());
            int n = getCount();
            return n != 1 ? (new StringBuilder()).append(text).append(" x ").append(n).toString() : text;
        }

        AbstractEntry()
        {
        }
    }

    private static final class FilteredMultiset extends ViewMultiset
    {

        public UnmodifiableIterator iterator()
        {
            return Iterators.filter(unfiltered.iterator(), predicate);
        }

        Set createElementSet()
        {
            return Sets.filter(unfiltered.elementSet(), predicate);
        }

        Iterator elementIterator()
        {
            throw new AssertionError("should never be called");
        }

        Set createEntrySet()
        {
            return Sets.filter(unfiltered.entrySet(), new Predicate() {

                public boolean apply(Multiset.Entry entry)
                {
                    return predicate.apply(entry.getElement());
                }

                public volatile boolean apply(Object obj)
                {
                    return apply((Multiset.Entry)obj);
                }

                final FilteredMultiset this$0;

                
                {
                    this.this$0 = FilteredMultiset.this;
                    super();
                }
            }
);
        }

        Iterator entryIterator()
        {
            throw new AssertionError("should never be called");
        }

        public int count(Object element)
        {
            int count = unfiltered.count(element);
            if(count > 0)
            {
                Object e = element;
                return predicate.apply(e) ? count : 0;
            } else
            {
                return 0;
            }
        }

        public int add(Object element, int occurrences)
        {
            Preconditions.checkArgument(predicate.apply(element), "Element %s does not match predicate %s", element, predicate);
            return unfiltered.add(element, occurrences);
        }

        public int remove(Object element, int occurrences)
        {
            CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if(occurrences == 0)
                return count(element);
            else
                return contains(element) ? unfiltered.remove(element, occurrences) : 0;
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        final Multiset unfiltered;
        final Predicate predicate;

        FilteredMultiset(Multiset unfiltered, Predicate predicate)
        {
            this.unfiltered = (Multiset)Preconditions.checkNotNull(unfiltered);
            this.predicate = (Predicate)Preconditions.checkNotNull(predicate);
        }
    }

    static class ImmutableEntry extends AbstractEntry
        implements Serializable
    {

        public final Object getElement()
        {
            return element;
        }

        public final int getCount()
        {
            return count;
        }

        public ImmutableEntry nextInBucket()
        {
            return null;
        }

        private final Object element;
        private final int count;
        private static final long serialVersionUID = 0L;

        ImmutableEntry(Object element, int count)
        {
            this.element = element;
            this.count = count;
            CollectPreconditions.checkNonnegative(count, "count");
        }
    }

    static class UnmodifiableMultiset extends ForwardingMultiset
        implements Serializable
    {

        protected Multiset _mthdelegate()
        {
            return _flddelegate;
        }

        Set createElementSet()
        {
            return Collections.unmodifiableSet(_flddelegate.elementSet());
        }

        public Set elementSet()
        {
            Set es = elementSet;
            return es != null ? es : (elementSet = createElementSet());
        }

        public Set entrySet()
        {
            Set es = entrySet;
            return es != null ? es : (entrySet = Collections.unmodifiableSet(_flddelegate.entrySet()));
        }

        public Iterator iterator()
        {
            return Iterators.unmodifiableIterator(_flddelegate.iterator());
        }

        public boolean add(Object element)
        {
            throw new UnsupportedOperationException();
        }

        public int add(Object element, int occurences)
        {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection elementsToAdd)
        {
            throw new UnsupportedOperationException();
        }

        public boolean remove(Object element)
        {
            throw new UnsupportedOperationException();
        }

        public int remove(Object element, int occurrences)
        {
            throw new UnsupportedOperationException();
        }

        public boolean removeAll(Collection elementsToRemove)
        {
            throw new UnsupportedOperationException();
        }

        public boolean retainAll(Collection elementsToRetain)
        {
            throw new UnsupportedOperationException();
        }

        public void clear()
        {
            throw new UnsupportedOperationException();
        }

        public int setCount(Object element, int count)
        {
            throw new UnsupportedOperationException();
        }

        public boolean setCount(Object element, int oldCount, int newCount)
        {
            throw new UnsupportedOperationException();
        }

        protected volatile Collection _mthdelegate()
        {
            return _mthdelegate();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Multiset _flddelegate;
        transient Set elementSet;
        transient Set entrySet;
        private static final long serialVersionUID = 0L;

        UnmodifiableMultiset(Multiset delegate)
        {
            _flddelegate = delegate;
        }
    }


    private Multisets()
    {
    }

    public static Multiset unmodifiableMultiset(Multiset multiset)
    {
        if((multiset instanceof UnmodifiableMultiset) || (multiset instanceof ImmutableMultiset))
        {
            Multiset result = multiset;
            return result;
        } else
        {
            return new UnmodifiableMultiset((Multiset)Preconditions.checkNotNull(multiset));
        }
    }

    /**
     * @deprecated Method unmodifiableMultiset is deprecated
     */

    public static Multiset unmodifiableMultiset(ImmutableMultiset multiset)
    {
        return (Multiset)Preconditions.checkNotNull(multiset);
    }

    public static SortedMultiset unmodifiableSortedMultiset(SortedMultiset sortedMultiset)
    {
        return new UnmodifiableSortedMultiset((SortedMultiset)Preconditions.checkNotNull(sortedMultiset));
    }

    public static Multiset.Entry immutableEntry(Object e, int n)
    {
        return new ImmutableEntry(e, n);
    }

    public static Multiset filter(Multiset unfiltered, Predicate predicate)
    {
        if(unfiltered instanceof FilteredMultiset)
        {
            FilteredMultiset filtered = (FilteredMultiset)unfiltered;
            Predicate combinedPredicate = Predicates.and(filtered.predicate, predicate);
            return new FilteredMultiset(filtered.unfiltered, combinedPredicate);
        } else
        {
            return new FilteredMultiset(unfiltered, predicate);
        }
    }

    static int inferDistinctElements(Iterable elements)
    {
        if(elements instanceof Multiset)
            return ((Multiset)elements).elementSet().size();
        else
            return 11;
    }

    public static Multiset union(Multiset multiset1, Multiset multiset2)
    {
        Preconditions.checkNotNull(multiset1);
        Preconditions.checkNotNull(multiset2);
        return new ViewMultiset(multiset1, multiset2) {

            public boolean contains(Object element)
            {
                return multiset1.contains(element) || multiset2.contains(element);
            }

            public boolean isEmpty()
            {
                return multiset1.isEmpty() && multiset2.isEmpty();
            }

            public int count(Object element)
            {
                return Math.max(multiset1.count(element), multiset2.count(element));
            }

            Set createElementSet()
            {
                return Sets.union(multiset1.elementSet(), multiset2.elementSet());
            }

            Iterator elementIterator()
            {
                throw new AssertionError("should never be called");
            }

            Iterator entryIterator()
            {
                final Iterator iterator1 = multiset1.entrySet().iterator();
                final Iterator iterator2 = multiset2.entrySet().iterator();
                return new AbstractIterator() {

                    protected Multiset.Entry computeNext()
                    {
                        if(iterator1.hasNext())
                        {
                            Multiset.Entry entry1 = (Multiset.Entry)iterator1.next();
                            Object element = entry1.getElement();
                            int count = Math.max(entry1.getCount(), multiset2.count(element));
                            return Multisets.immutableEntry(element, count);
                        }
                        while(iterator2.hasNext()) 
                        {
                            Multiset.Entry entry2 = (Multiset.Entry)iterator2.next();
                            Object element = entry2.getElement();
                            if(!multiset1.contains(element))
                                return Multisets.immutableEntry(element, entry2.getCount());
                        }
                        return (Multiset.Entry)endOfData();
                    }

                    protected volatile Object computeNext()
                    {
                        return computeNext();
                    }

                    final Iterator val$iterator1;
                    final Iterator val$iterator2;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        iterator1 = iterator;
                        iterator2 = iterator3;
                        super();
                    }
                }
;
            }

            final Multiset val$multiset1;
            final Multiset val$multiset2;

            
            {
                multiset1 = multiset;
                multiset2 = multiset3;
                super();
            }
        }
;
    }

    public static Multiset intersection(Multiset multiset1, Multiset multiset2)
    {
        Preconditions.checkNotNull(multiset1);
        Preconditions.checkNotNull(multiset2);
        return new ViewMultiset(multiset1, multiset2) {

            public int count(Object element)
            {
                int count1 = multiset1.count(element);
                return count1 != 0 ? Math.min(count1, multiset2.count(element)) : 0;
            }

            Set createElementSet()
            {
                return Sets.intersection(multiset1.elementSet(), multiset2.elementSet());
            }

            Iterator elementIterator()
            {
                throw new AssertionError("should never be called");
            }

            Iterator entryIterator()
            {
                final Iterator iterator1 = multiset1.entrySet().iterator();
                return new AbstractIterator() {

                    protected Multiset.Entry computeNext()
                    {
                        while(iterator1.hasNext()) 
                        {
                            Multiset.Entry entry1 = (Multiset.Entry)iterator1.next();
                            Object element = entry1.getElement();
                            int count = Math.min(entry1.getCount(), multiset2.count(element));
                            if(count > 0)
                                return Multisets.immutableEntry(element, count);
                        }
                        return (Multiset.Entry)endOfData();
                    }

                    protected volatile Object computeNext()
                    {
                        return computeNext();
                    }

                    final Iterator val$iterator1;
                    final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
                        iterator1 = iterator;
                        super();
                    }
                }
;
            }

            final Multiset val$multiset1;
            final Multiset val$multiset2;

            
            {
                multiset1 = multiset;
                multiset2 = multiset3;
                super();
            }
        }
;
    }

    public static Multiset sum(Multiset multiset1, Multiset multiset2)
    {
        Preconditions.checkNotNull(multiset1);
        Preconditions.checkNotNull(multiset2);
        return new ViewMultiset(multiset1, multiset2) {

            public boolean contains(Object element)
            {
                return multiset1.contains(element) || multiset2.contains(element);
            }

            public boolean isEmpty()
            {
                return multiset1.isEmpty() && multiset2.isEmpty();
            }

            public int size()
            {
                return IntMath.saturatedAdd(multiset1.size(), multiset2.size());
            }

            public int count(Object element)
            {
                return multiset1.count(element) + multiset2.count(element);
            }

            Set createElementSet()
            {
                return Sets.union(multiset1.elementSet(), multiset2.elementSet());
            }

            Iterator elementIterator()
            {
                throw new AssertionError("should never be called");
            }

            Iterator entryIterator()
            {
                final Iterator iterator1 = multiset1.entrySet().iterator();
                final Iterator iterator2 = multiset2.entrySet().iterator();
                return new AbstractIterator() {

                    protected Multiset.Entry computeNext()
                    {
                        if(iterator1.hasNext())
                        {
                            Multiset.Entry entry1 = (Multiset.Entry)iterator1.next();
                            Object element = entry1.getElement();
                            int count = entry1.getCount() + multiset2.count(element);
                            return Multisets.immutableEntry(element, count);
                        }
                        while(iterator2.hasNext()) 
                        {
                            Multiset.Entry entry2 = (Multiset.Entry)iterator2.next();
                            Object element = entry2.getElement();
                            if(!multiset1.contains(element))
                                return Multisets.immutableEntry(element, entry2.getCount());
                        }
                        return (Multiset.Entry)endOfData();
                    }

                    protected volatile Object computeNext()
                    {
                        return computeNext();
                    }

                    final Iterator val$iterator1;
                    final Iterator val$iterator2;
                    final _cls3 this$0;

                    
                    {
                        this.this$0 = _cls3.this;
                        iterator1 = iterator;
                        iterator2 = iterator3;
                        super();
                    }
                }
;
            }

            final Multiset val$multiset1;
            final Multiset val$multiset2;

            
            {
                multiset1 = multiset;
                multiset2 = multiset3;
                super();
            }
        }
;
    }

    public static Multiset difference(Multiset multiset1, Multiset multiset2)
    {
        Preconditions.checkNotNull(multiset1);
        Preconditions.checkNotNull(multiset2);
        return new ViewMultiset(multiset1, multiset2) {

            public int count(Object element)
            {
                int count1 = multiset1.count(element);
                return count1 != 0 ? Math.max(0, count1 - multiset2.count(element)) : 0;
            }

            public void clear()
            {
                throw new UnsupportedOperationException();
            }

            Iterator elementIterator()
            {
                final Iterator iterator1 = multiset1.entrySet().iterator();
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(iterator1.hasNext()) 
                        {
                            Multiset.Entry entry1 = (Multiset.Entry)iterator1.next();
                            Object element = entry1.getElement();
                            if(entry1.getCount() > multiset2.count(element))
                                return element;
                        }
                        return endOfData();
                    }

                    final Iterator val$iterator1;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        iterator1 = iterator;
                        super();
                    }
                }
;
            }

            Iterator entryIterator()
            {
                final Iterator iterator1 = multiset1.entrySet().iterator();
                return new AbstractIterator() {

                    protected Multiset.Entry computeNext()
                    {
                        while(iterator1.hasNext()) 
                        {
                            Multiset.Entry entry1 = (Multiset.Entry)iterator1.next();
                            Object element = entry1.getElement();
                            int count = entry1.getCount() - multiset2.count(element);
                            if(count > 0)
                                return Multisets.immutableEntry(element, count);
                        }
                        return (Multiset.Entry)endOfData();
                    }

                    protected volatile Object computeNext()
                    {
                        return computeNext();
                    }

                    final Iterator val$iterator1;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        iterator1 = iterator;
                        super();
                    }
                }
;
            }

            int distinctElements()
            {
                return Iterators.size(entryIterator());
            }

            final Multiset val$multiset1;
            final Multiset val$multiset2;

            
            {
                multiset1 = multiset;
                multiset2 = multiset3;
                super();
            }
        }
;
    }

    public static boolean containsOccurrences(Multiset superMultiset, Multiset subMultiset)
    {
        Preconditions.checkNotNull(superMultiset);
        Preconditions.checkNotNull(subMultiset);
        for(Iterator iterator = subMultiset.entrySet().iterator(); iterator.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)iterator.next();
            int superCount = superMultiset.count(entry.getElement());
            if(superCount < entry.getCount())
                return false;
        }

        return true;
    }

    public static boolean retainOccurrences(Multiset multisetToModify, Multiset multisetToRetain)
    {
        return retainOccurrencesImpl(multisetToModify, multisetToRetain);
    }

    private static boolean retainOccurrencesImpl(Multiset multisetToModify, Multiset occurrencesToRetain)
    {
        Preconditions.checkNotNull(multisetToModify);
        Preconditions.checkNotNull(occurrencesToRetain);
        Iterator entryIterator = multisetToModify.entrySet().iterator();
        boolean changed = false;
        do
        {
            if(!entryIterator.hasNext())
                break;
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            int retainCount = occurrencesToRetain.count(entry.getElement());
            if(retainCount == 0)
            {
                entryIterator.remove();
                changed = true;
            } else
            if(retainCount < entry.getCount())
            {
                multisetToModify.setCount(entry.getElement(), retainCount);
                changed = true;
            }
        } while(true);
        return changed;
    }

    public static boolean removeOccurrences(Multiset multisetToModify, Iterable occurrencesToRemove)
    {
        if(occurrencesToRemove instanceof Multiset)
            return removeOccurrences(multisetToModify, (Multiset)occurrencesToRemove);
        Preconditions.checkNotNull(multisetToModify);
        Preconditions.checkNotNull(occurrencesToRemove);
        boolean changed = false;
        for(Iterator iterator = occurrencesToRemove.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            changed |= multisetToModify.remove(o);
        }

        return changed;
    }

    public static boolean removeOccurrences(Multiset multisetToModify, Multiset occurrencesToRemove)
    {
        Preconditions.checkNotNull(multisetToModify);
        Preconditions.checkNotNull(occurrencesToRemove);
        boolean changed = false;
        Iterator entryIterator = multisetToModify.entrySet().iterator();
        do
        {
            if(!entryIterator.hasNext())
                break;
            Multiset.Entry entry = (Multiset.Entry)entryIterator.next();
            int removeCount = occurrencesToRemove.count(entry.getElement());
            if(removeCount >= entry.getCount())
            {
                entryIterator.remove();
                changed = true;
            } else
            if(removeCount > 0)
            {
                multisetToModify.remove(entry.getElement(), removeCount);
                changed = true;
            }
        } while(true);
        return changed;
    }

    static boolean equalsImpl(Multiset multiset, Object object)
    {
        if(object == multiset)
            return true;
        if(object instanceof Multiset)
        {
            Multiset that = (Multiset)object;
            if(multiset.size() != that.size() || multiset.entrySet().size() != that.entrySet().size())
                return false;
            for(Iterator iterator = that.entrySet().iterator(); iterator.hasNext();)
            {
                Multiset.Entry entry = (Multiset.Entry)iterator.next();
                if(multiset.count(entry.getElement()) != entry.getCount())
                    return false;
            }

            return true;
        } else
        {
            return false;
        }
    }

    static boolean addAllImpl(Multiset self, Collection elements)
    {
        Preconditions.checkNotNull(self);
        Preconditions.checkNotNull(elements);
        if(elements instanceof Multiset)
            return addAllImpl(self, cast(elements));
        if(elements.isEmpty())
            return false;
        else
            return Iterators.addAll(self, elements.iterator());
    }

    private static boolean addAllImpl(Multiset self, Multiset elements)
    {
        if(elements instanceof AbstractMapBasedMultiset)
            return addAllImpl(self, (AbstractMapBasedMultiset)elements);
        if(elements.isEmpty())
            return false;
        Multiset.Entry entry;
        for(Iterator iterator = elements.entrySet().iterator(); iterator.hasNext(); self.add(entry.getElement(), entry.getCount()))
            entry = (Multiset.Entry)iterator.next();

        return true;
    }

    private static boolean addAllImpl(Multiset self, AbstractMapBasedMultiset elements)
    {
        if(elements.isEmpty())
        {
            return false;
        } else
        {
            elements.addTo(self);
            return true;
        }
    }

    static boolean removeAllImpl(Multiset self, Collection elementsToRemove)
    {
        Collection collection = ((Collection) ((elementsToRemove instanceof Multiset) ? ((Collection) (((Multiset)elementsToRemove).elementSet())) : elementsToRemove));
        return self.elementSet().removeAll(collection);
    }

    static boolean retainAllImpl(Multiset self, Collection elementsToRetain)
    {
        Preconditions.checkNotNull(elementsToRetain);
        Collection collection = ((Collection) ((elementsToRetain instanceof Multiset) ? ((Collection) (((Multiset)elementsToRetain).elementSet())) : elementsToRetain));
        return self.elementSet().retainAll(collection);
    }

    static int setCountImpl(Multiset self, Object element, int count)
    {
        CollectPreconditions.checkNonnegative(count, "count");
        int oldCount = self.count(element);
        int delta = count - oldCount;
        if(delta > 0)
            self.add(element, delta);
        else
        if(delta < 0)
            self.remove(element, -delta);
        return oldCount;
    }

    static boolean setCountImpl(Multiset self, Object element, int oldCount, int newCount)
    {
        CollectPreconditions.checkNonnegative(oldCount, "oldCount");
        CollectPreconditions.checkNonnegative(newCount, "newCount");
        if(self.count(element) == oldCount)
        {
            self.setCount(element, newCount);
            return true;
        } else
        {
            return false;
        }
    }

    static Iterator elementIterator(Iterator entryIterator)
    {
        return new TransformedIterator(entryIterator) {

            Object transform(Multiset.Entry entry)
            {
                return entry.getElement();
            }

            volatile Object transform(Object obj)
            {
                return transform((Multiset.Entry)obj);
            }

        }
;
    }

    static Iterator iteratorImpl(Multiset multiset)
    {
        return new MultisetIteratorImpl(multiset, multiset.entrySet().iterator());
    }

    static int linearTimeSizeImpl(Multiset multiset)
    {
        long size = 0L;
        for(Iterator iterator = multiset.entrySet().iterator(); iterator.hasNext();)
        {
            Multiset.Entry entry = (Multiset.Entry)iterator.next();
            size += entry.getCount();
        }

        return Ints.saturatedCast(size);
    }

    static Multiset cast(Iterable iterable)
    {
        return (Multiset)iterable;
    }

    public static ImmutableMultiset copyHighestCountFirst(Multiset multiset)
    {
        Multiset.Entry entries[] = (Multiset.Entry[])(Multiset.Entry[])multiset.entrySet().toArray(new Multiset.Entry[0]);
        Arrays.sort(entries, DecreasingCount.INSTANCE);
        return ImmutableMultiset.copyFromEntries(Arrays.asList(entries));
    }
}
