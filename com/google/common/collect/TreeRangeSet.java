// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeRangeSet.java

package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractRangeSet, Range, Cut, RangeSet, 
//            ImmutableRangeSet, AbstractNavigableMap, ImmutableSortedMap, BoundType, 
//            Ordering, Maps, Iterators, PeekingIterator, 
//            AbstractIterator, ForwardingCollection, Sets

public class TreeRangeSet extends AbstractRangeSet
    implements Serializable
{
    private final class SubRangeSet extends TreeRangeSet
    {

        public boolean encloses(Range range)
        {
            if(!restriction.isEmpty() && restriction.encloses(range))
            {
                Range enclosing = rangeEnclosing(range);
                return enclosing != null && !enclosing.intersection(restriction).isEmpty();
            } else
            {
                return false;
            }
        }

        public Range rangeContaining(Comparable value)
        {
            if(!restriction.contains(value))
            {
                return null;
            } else
            {
                Range result = TreeRangeSet.this.rangeContaining(value);
                return result != null ? result.intersection(restriction) : null;
            }
        }

        public void add(Range rangeToAdd)
        {
            Preconditions.checkArgument(restriction.encloses(rangeToAdd), "Cannot add range %s to subRangeSet(%s)", rangeToAdd, restriction);
            add(rangeToAdd);
        }

        public void remove(Range rangeToRemove)
        {
            if(rangeToRemove.isConnected(restriction))
                TreeRangeSet.this.remove(rangeToRemove.intersection(restriction));
        }

        public boolean contains(Comparable value)
        {
            return restriction.contains(value) && TreeRangeSet.this.contains(value);
        }

        public void clear()
        {
            TreeRangeSet.this.remove(restriction);
        }

        public RangeSet subRangeSet(Range view)
        {
            if(view.encloses(restriction))
                return this;
            if(view.isConnected(restriction))
                return new SubRangeSet(restriction.intersection(view));
            else
                return ImmutableRangeSet.of();
        }

        private final Range restriction;
        final TreeRangeSet this$0;

        SubRangeSet(Range restriction)
        {
            this$0 = TreeRangeSet.this;
            super(new SubRangeSetRangesByLowerBound(Range.all(), restriction, rangesByLowerBound), null);
            this.restriction = restriction;
        }
    }

    private static final class SubRangeSetRangesByLowerBound extends AbstractNavigableMap
    {

        private NavigableMap subMap(Range window)
        {
            if(!window.isConnected(lowerBoundWindow))
                return ImmutableSortedMap.of();
            else
                return new SubRangeSetRangesByLowerBound(lowerBoundWindow.intersection(window), restriction, rangesByLowerBound);
        }

        public NavigableMap subMap(Cut fromKey, boolean fromInclusive, Cut toKey, boolean toInclusive)
        {
            return subMap(Range.range(fromKey, BoundType.forBoolean(fromInclusive), toKey, BoundType.forBoolean(toInclusive)));
        }

        public NavigableMap headMap(Cut toKey, boolean inclusive)
        {
            return subMap(Range.upTo(toKey, BoundType.forBoolean(inclusive)));
        }

        public NavigableMap tailMap(Cut fromKey, boolean inclusive)
        {
            return subMap(Range.downTo(fromKey, BoundType.forBoolean(inclusive)));
        }

        public Comparator comparator()
        {
            return Ordering.natural();
        }

        public boolean containsKey(Object key)
        {
            return get(key) != null;
        }

        public Range get(Object key)
        {
            if(!(key instanceof Cut))
                break MISSING_BLOCK_LABEL_150;
            Cut cut;
            Range candidate;
            Range result;
            try
            {
                cut = (Cut)key;
                if(!lowerBoundWindow.contains(cut) || cut.compareTo(restriction.lowerBound) < 0 || cut.compareTo(restriction.upperBound) >= 0)
                    return null;
            }
            catch(ClassCastException e)
            {
                return null;
            }
            if(cut.equals(restriction.lowerBound))
            {
                candidate = (Range)Maps.valueOrNull(rangesByLowerBound.floorEntry(cut));
                if(candidate != null && candidate.upperBound.compareTo(restriction.lowerBound) > 0)
                    return candidate.intersection(restriction);
                break MISSING_BLOCK_LABEL_150;
            }
            result = (Range)rangesByLowerBound.get(cut);
            if(result != null)
                return result.intersection(restriction);
            return null;
        }

        Iterator entryIterator()
        {
            if(restriction.isEmpty())
                return Iterators.emptyIterator();
            if(lowerBoundWindow.upperBound.isLessThan(restriction.lowerBound))
                return Iterators.emptyIterator();
            final Iterator completeRangeItr;
            if(lowerBoundWindow.lowerBound.isLessThan(restriction.lowerBound))
                completeRangeItr = rangesByUpperBound.tailMap(restriction.lowerBound, false).values().iterator();
            else
                completeRangeItr = rangesByLowerBound.tailMap(lowerBoundWindow.lowerBound.endpoint(), lowerBoundWindow.lowerBoundType() == BoundType.CLOSED).values().iterator();
            final Cut upperBoundOnLowerBounds = (Cut)Ordering.natural().min(lowerBoundWindow.upperBound, Cut.belowValue(restriction.upperBound));
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    if(!completeRangeItr.hasNext())
                        return (java.util.Map.Entry)endOfData();
                    Range nextRange = (Range)completeRangeItr.next();
                    if(upperBoundOnLowerBounds.isLessThan(nextRange.lowerBound))
                    {
                        return (java.util.Map.Entry)endOfData();
                    } else
                    {
                        nextRange = nextRange.intersection(restriction);
                        return Maps.immutableEntry(nextRange.lowerBound, nextRange);
                    }
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                final Iterator val$completeRangeItr;
                final Cut val$upperBoundOnLowerBounds;
                final SubRangeSetRangesByLowerBound this$0;

                
                {
                    this.this$0 = SubRangeSetRangesByLowerBound.this;
                    completeRangeItr = iterator;
                    upperBoundOnLowerBounds = cut;
                    super();
                }
            }
;
        }

        Iterator descendingEntryIterator()
        {
            if(restriction.isEmpty())
            {
                return Iterators.emptyIterator();
            } else
            {
                Cut upperBoundOnLowerBounds = (Cut)Ordering.natural().min(lowerBoundWindow.upperBound, Cut.belowValue(restriction.upperBound));
                final Iterator completeRangeItr = rangesByLowerBound.headMap(upperBoundOnLowerBounds.endpoint(), upperBoundOnLowerBounds.typeAsUpperBound() == BoundType.CLOSED).descendingMap().values().iterator();
                return new AbstractIterator() {

                    protected java.util.Map.Entry computeNext()
                    {
                        if(!completeRangeItr.hasNext())
                            return (java.util.Map.Entry)endOfData();
                        Range nextRange = (Range)completeRangeItr.next();
                        if(restriction.lowerBound.compareTo(nextRange.upperBound) >= 0)
                            return (java.util.Map.Entry)endOfData();
                        nextRange = nextRange.intersection(restriction);
                        if(lowerBoundWindow.contains(nextRange.lowerBound))
                            return Maps.immutableEntry(nextRange.lowerBound, nextRange);
                        else
                            return (java.util.Map.Entry)endOfData();
                    }

                    protected volatile Object computeNext()
                    {
                        return computeNext();
                    }

                    final Iterator val$completeRangeItr;
                    final SubRangeSetRangesByLowerBound this$0;

                
                {
                    this.this$0 = SubRangeSetRangesByLowerBound.this;
                    completeRangeItr = iterator;
                    super();
                }
                }
;
            }
        }

        public int size()
        {
            return Iterators.size(entryIterator());
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        public volatile NavigableMap tailMap(Object obj, boolean flag)
        {
            return tailMap((Cut)obj, flag);
        }

        public volatile NavigableMap headMap(Object obj, boolean flag)
        {
            return headMap((Cut)obj, flag);
        }

        public volatile NavigableMap subMap(Object obj, boolean flag, Object obj1, boolean flag1)
        {
            return subMap((Cut)obj, flag, (Cut)obj1, flag1);
        }

        private final Range lowerBoundWindow;
        private final Range restriction;
        private final NavigableMap rangesByLowerBound;
        private final NavigableMap rangesByUpperBound;



        private SubRangeSetRangesByLowerBound(Range lowerBoundWindow, Range restriction, NavigableMap rangesByLowerBound)
        {
            this.lowerBoundWindow = (Range)Preconditions.checkNotNull(lowerBoundWindow);
            this.restriction = (Range)Preconditions.checkNotNull(restriction);
            this.rangesByLowerBound = (NavigableMap)Preconditions.checkNotNull(rangesByLowerBound);
            rangesByUpperBound = new RangesByUpperBound(rangesByLowerBound);
        }

    }

    private final class Complement extends TreeRangeSet
    {

        public void add(Range rangeToAdd)
        {
            TreeRangeSet.this.remove(rangeToAdd);
        }

        public void remove(Range rangeToRemove)
        {
            TreeRangeSet.this.add(rangeToRemove);
        }

        public boolean contains(Comparable value)
        {
            return !TreeRangeSet.this.contains(value);
        }

        public RangeSet complement()
        {
            return TreeRangeSet.this;
        }

        final TreeRangeSet this$0;

        Complement()
        {
            this$0 = TreeRangeSet.this;
            super(new ComplementRangesByLowerBound(rangesByLowerBound), null);
        }
    }

    private static final class ComplementRangesByLowerBound extends AbstractNavigableMap
    {

        private NavigableMap subMap(Range subWindow)
        {
            if(!complementLowerBoundWindow.isConnected(subWindow))
            {
                return ImmutableSortedMap.of();
            } else
            {
                subWindow = subWindow.intersection(complementLowerBoundWindow);
                return new ComplementRangesByLowerBound(positiveRangesByLowerBound, subWindow);
            }
        }

        public NavigableMap subMap(Cut fromKey, boolean fromInclusive, Cut toKey, boolean toInclusive)
        {
            return subMap(Range.range(fromKey, BoundType.forBoolean(fromInclusive), toKey, BoundType.forBoolean(toInclusive)));
        }

        public NavigableMap headMap(Cut toKey, boolean inclusive)
        {
            return subMap(Range.upTo(toKey, BoundType.forBoolean(inclusive)));
        }

        public NavigableMap tailMap(Cut fromKey, boolean inclusive)
        {
            return subMap(Range.downTo(fromKey, BoundType.forBoolean(inclusive)));
        }

        public Comparator comparator()
        {
            return Ordering.natural();
        }

        Iterator entryIterator()
        {
            Collection positiveRanges;
            if(complementLowerBoundWindow.hasLowerBound())
                positiveRanges = positiveRangesByUpperBound.tailMap(complementLowerBoundWindow.lowerEndpoint(), complementLowerBoundWindow.lowerBoundType() == BoundType.CLOSED).values();
            else
                positiveRanges = positiveRangesByUpperBound.values();
            final PeekingIterator positiveItr = Iterators.peekingIterator(positiveRanges.iterator());
            final Cut firstComplementRangeLowerBound;
            if(complementLowerBoundWindow.contains(Cut.belowAll()) && (!positiveItr.hasNext() || ((Range)positiveItr.peek()).lowerBound != Cut.belowAll()))
                firstComplementRangeLowerBound = Cut.belowAll();
            else
            if(positiveItr.hasNext())
                firstComplementRangeLowerBound = ((Range)positiveItr.next()).upperBound;
            else
                return Iterators.emptyIterator();
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    if(complementLowerBoundWindow.upperBound.isLessThan(nextComplementRangeLowerBound) || nextComplementRangeLowerBound == Cut.aboveAll())
                        return (java.util.Map.Entry)endOfData();
                    Range negativeRange;
                    if(positiveItr.hasNext())
                    {
                        Range positiveRange = (Range)positiveItr.next();
                        negativeRange = Range.create(nextComplementRangeLowerBound, positiveRange.lowerBound);
                        nextComplementRangeLowerBound = positiveRange.upperBound;
                    } else
                    {
                        negativeRange = Range.create(nextComplementRangeLowerBound, Cut.aboveAll());
                        nextComplementRangeLowerBound = Cut.aboveAll();
                    }
                    return Maps.immutableEntry(negativeRange.lowerBound, negativeRange);
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                Cut nextComplementRangeLowerBound;
                final Cut val$firstComplementRangeLowerBound;
                final PeekingIterator val$positiveItr;
                final ComplementRangesByLowerBound this$0;

                
                {
                    this.this$0 = ComplementRangesByLowerBound.this;
                    firstComplementRangeLowerBound = cut;
                    positiveItr = peekingiterator;
                    super();
                    nextComplementRangeLowerBound = firstComplementRangeLowerBound;
                }
            }
;
        }

        Iterator descendingEntryIterator()
        {
            Cut startingPoint = complementLowerBoundWindow.hasUpperBound() ? (Cut)complementLowerBoundWindow.upperEndpoint() : Cut.aboveAll();
            boolean inclusive = complementLowerBoundWindow.hasUpperBound() && complementLowerBoundWindow.upperBoundType() == BoundType.CLOSED;
            final PeekingIterator positiveItr = Iterators.peekingIterator(positiveRangesByUpperBound.headMap(startingPoint, inclusive).descendingMap().values().iterator());
            Cut cut;
            if(positiveItr.hasNext())
            {
                cut = ((Range)positiveItr.peek()).upperBound != Cut.aboveAll() ? (Cut)positiveRangesByLowerBound.higherKey(((Range)positiveItr.peek()).upperBound) : ((Range)positiveItr.next()).lowerBound;
            } else
            {
                if(!complementLowerBoundWindow.contains(Cut.belowAll()) || positiveRangesByLowerBound.containsKey(Cut.belowAll()))
                    return Iterators.emptyIterator();
                cut = (Cut)positiveRangesByLowerBound.higherKey(Cut.belowAll());
            }
            final Cut firstComplementRangeUpperBound = (Cut)MoreObjects.firstNonNull(cut, Cut.aboveAll());
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    if(nextComplementRangeUpperBound == Cut.belowAll())
                        return (java.util.Map.Entry)endOfData();
                    if(positiveItr.hasNext())
                    {
                        Range positiveRange = (Range)positiveItr.next();
                        Range negativeRange = Range.create(positiveRange.upperBound, nextComplementRangeUpperBound);
                        nextComplementRangeUpperBound = positiveRange.lowerBound;
                        if(complementLowerBoundWindow.lowerBound.isLessThan(negativeRange.lowerBound))
                            return Maps.immutableEntry(negativeRange.lowerBound, negativeRange);
                    } else
                    if(complementLowerBoundWindow.lowerBound.isLessThan(Cut.belowAll()))
                    {
                        Range negativeRange = Range.create(Cut.belowAll(), nextComplementRangeUpperBound);
                        nextComplementRangeUpperBound = Cut.belowAll();
                        return Maps.immutableEntry(Cut.belowAll(), negativeRange);
                    }
                    return (java.util.Map.Entry)endOfData();
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                Cut nextComplementRangeUpperBound;
                final Cut val$firstComplementRangeUpperBound;
                final PeekingIterator val$positiveItr;
                final ComplementRangesByLowerBound this$0;

                
                {
                    this.this$0 = ComplementRangesByLowerBound.this;
                    firstComplementRangeUpperBound = cut;
                    positiveItr = peekingiterator;
                    super();
                    nextComplementRangeUpperBound = firstComplementRangeUpperBound;
                }
            }
;
        }

        public int size()
        {
            return Iterators.size(entryIterator());
        }

        public Range get(Object key)
        {
            if(key instanceof Cut)
                try
                {
                    Cut cut = (Cut)key;
                    java.util.Map.Entry firstEntry = tailMap(cut, true).firstEntry();
                    if(firstEntry != null && ((Cut)firstEntry.getKey()).equals(cut))
                        return (Range)firstEntry.getValue();
                }
                catch(ClassCastException e)
                {
                    return null;
                }
            return null;
        }

        public boolean containsKey(Object key)
        {
            return get(key) != null;
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        public volatile NavigableMap tailMap(Object obj, boolean flag)
        {
            return tailMap((Cut)obj, flag);
        }

        public volatile NavigableMap headMap(Object obj, boolean flag)
        {
            return headMap((Cut)obj, flag);
        }

        public volatile NavigableMap subMap(Object obj, boolean flag, Object obj1, boolean flag1)
        {
            return subMap((Cut)obj, flag, (Cut)obj1, flag1);
        }

        private final NavigableMap positiveRangesByLowerBound;
        private final NavigableMap positiveRangesByUpperBound;
        private final Range complementLowerBoundWindow;


        ComplementRangesByLowerBound(NavigableMap positiveRangesByLowerBound)
        {
            this(positiveRangesByLowerBound, Range.all());
        }

        private ComplementRangesByLowerBound(NavigableMap positiveRangesByLowerBound, Range window)
        {
            this.positiveRangesByLowerBound = positiveRangesByLowerBound;
            positiveRangesByUpperBound = new RangesByUpperBound(positiveRangesByLowerBound);
            complementLowerBoundWindow = window;
        }
    }

    static final class RangesByUpperBound extends AbstractNavigableMap
    {

        private NavigableMap subMap(Range window)
        {
            if(window.isConnected(upperBoundWindow))
                return new RangesByUpperBound(rangesByLowerBound, window.intersection(upperBoundWindow));
            else
                return ImmutableSortedMap.of();
        }

        public NavigableMap subMap(Cut fromKey, boolean fromInclusive, Cut toKey, boolean toInclusive)
        {
            return subMap(Range.range(fromKey, BoundType.forBoolean(fromInclusive), toKey, BoundType.forBoolean(toInclusive)));
        }

        public NavigableMap headMap(Cut toKey, boolean inclusive)
        {
            return subMap(Range.upTo(toKey, BoundType.forBoolean(inclusive)));
        }

        public NavigableMap tailMap(Cut fromKey, boolean inclusive)
        {
            return subMap(Range.downTo(fromKey, BoundType.forBoolean(inclusive)));
        }

        public Comparator comparator()
        {
            return Ordering.natural();
        }

        public boolean containsKey(Object key)
        {
            return get(key) != null;
        }

        public Range get(Object key)
        {
            if(!(key instanceof Cut))
                break MISSING_BLOCK_LABEL_75;
            Cut cut;
            java.util.Map.Entry candidate;
            try
            {
                cut = (Cut)key;
                if(!upperBoundWindow.contains(cut))
                    return null;
            }
            catch(ClassCastException e)
            {
                return null;
            }
            candidate = rangesByLowerBound.lowerEntry(cut);
            if(candidate != null && ((Range)candidate.getValue()).upperBound.equals(cut))
                return (Range)candidate.getValue();
            return null;
        }

        Iterator entryIterator()
        {
            final Iterator backingItr;
            if(!upperBoundWindow.hasLowerBound())
            {
                backingItr = rangesByLowerBound.values().iterator();
            } else
            {
                java.util.Map.Entry lowerEntry = rangesByLowerBound.lowerEntry(upperBoundWindow.lowerEndpoint());
                if(lowerEntry == null)
                    backingItr = rangesByLowerBound.values().iterator();
                else
                if(upperBoundWindow.lowerBound.isLessThan(((Range)lowerEntry.getValue()).upperBound))
                    backingItr = rangesByLowerBound.tailMap(lowerEntry.getKey(), true).values().iterator();
                else
                    backingItr = rangesByLowerBound.tailMap(upperBoundWindow.lowerEndpoint(), true).values().iterator();
            }
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    if(!backingItr.hasNext())
                        return (java.util.Map.Entry)endOfData();
                    Range range = (Range)backingItr.next();
                    if(upperBoundWindow.upperBound.isLessThan(range.upperBound))
                        return (java.util.Map.Entry)endOfData();
                    else
                        return Maps.immutableEntry(range.upperBound, range);
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                final Iterator val$backingItr;
                final RangesByUpperBound this$0;

                
                {
                    this.this$0 = RangesByUpperBound.this;
                    backingItr = iterator;
                    super();
                }
            }
;
        }

        Iterator descendingEntryIterator()
        {
            Collection candidates;
            if(upperBoundWindow.hasUpperBound())
                candidates = rangesByLowerBound.headMap(upperBoundWindow.upperEndpoint(), false).descendingMap().values();
            else
                candidates = rangesByLowerBound.descendingMap().values();
            final PeekingIterator backingItr = Iterators.peekingIterator(candidates.iterator());
            if(backingItr.hasNext() && upperBoundWindow.upperBound.isLessThan(((Range)backingItr.peek()).upperBound))
                backingItr.next();
            return new AbstractIterator() {

                protected java.util.Map.Entry computeNext()
                {
                    if(!backingItr.hasNext())
                    {
                        return (java.util.Map.Entry)endOfData();
                    } else
                    {
                        Range range = (Range)backingItr.next();
                        return upperBoundWindow.lowerBound.isLessThan(range.upperBound) ? Maps.immutableEntry(range.upperBound, range) : (java.util.Map.Entry)endOfData();
                    }
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                final PeekingIterator val$backingItr;
                final RangesByUpperBound this$0;

                
                {
                    this.this$0 = RangesByUpperBound.this;
                    backingItr = peekingiterator;
                    super();
                }
            }
;
        }

        public int size()
        {
            if(upperBoundWindow.equals(Range.all()))
                return rangesByLowerBound.size();
            else
                return Iterators.size(entryIterator());
        }

        public boolean isEmpty()
        {
            return upperBoundWindow.equals(Range.all()) ? rangesByLowerBound.isEmpty() : !entryIterator().hasNext();
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        public volatile NavigableMap tailMap(Object obj, boolean flag)
        {
            return tailMap((Cut)obj, flag);
        }

        public volatile NavigableMap headMap(Object obj, boolean flag)
        {
            return headMap((Cut)obj, flag);
        }

        public volatile NavigableMap subMap(Object obj, boolean flag, Object obj1, boolean flag1)
        {
            return subMap((Cut)obj, flag, (Cut)obj1, flag1);
        }

        private final NavigableMap rangesByLowerBound;
        private final Range upperBoundWindow;


        RangesByUpperBound(NavigableMap rangesByLowerBound)
        {
            this.rangesByLowerBound = rangesByLowerBound;
            upperBoundWindow = Range.all();
        }

        private RangesByUpperBound(NavigableMap rangesByLowerBound, Range upperBoundWindow)
        {
            this.rangesByLowerBound = rangesByLowerBound;
            this.upperBoundWindow = upperBoundWindow;
        }
    }

    final class AsRanges extends ForwardingCollection
        implements Set
    {

        protected Collection _mthdelegate()
        {
            return _flddelegate;
        }

        public int hashCode()
        {
            return Sets.hashCodeImpl(this);
        }

        public boolean equals(Object o)
        {
            return Sets.equalsImpl(this, o);
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        final Collection _flddelegate;
        final TreeRangeSet this$0;

        AsRanges(Collection delegate)
        {
            this.this$0 = TreeRangeSet.this;
            super();
            _flddelegate = delegate;
        }
    }


    public static TreeRangeSet create()
    {
        return new TreeRangeSet(new TreeMap());
    }

    public static TreeRangeSet create(RangeSet rangeSet)
    {
        TreeRangeSet result = create();
        result.addAll(rangeSet);
        return result;
    }

    public static TreeRangeSet create(Iterable ranges)
    {
        TreeRangeSet result = create();
        result.addAll(ranges);
        return result;
    }

    private TreeRangeSet(NavigableMap rangesByLowerCut)
    {
        rangesByLowerBound = rangesByLowerCut;
    }

    public Set asRanges()
    {
        Set result = asRanges;
        return result != null ? result : (asRanges = new AsRanges(rangesByLowerBound.values()));
    }

    public Set asDescendingSetOfRanges()
    {
        Set result = asDescendingSetOfRanges;
        return result != null ? result : (asDescendingSetOfRanges = new AsRanges(rangesByLowerBound.descendingMap().values()));
    }

    public Range rangeContaining(Comparable value)
    {
        Preconditions.checkNotNull(value);
        java.util.Map.Entry floorEntry = rangesByLowerBound.floorEntry(Cut.belowValue(value));
        if(floorEntry != null && ((Range)floorEntry.getValue()).contains(value))
            return (Range)floorEntry.getValue();
        else
            return null;
    }

    public boolean intersects(Range range)
    {
        Preconditions.checkNotNull(range);
        java.util.Map.Entry ceilingEntry = rangesByLowerBound.ceilingEntry(range.lowerBound);
        if(ceilingEntry != null && ((Range)ceilingEntry.getValue()).isConnected(range) && !((Range)ceilingEntry.getValue()).intersection(range).isEmpty())
        {
            return true;
        } else
        {
            java.util.Map.Entry priorEntry = rangesByLowerBound.lowerEntry(range.lowerBound);
            return priorEntry != null && ((Range)priorEntry.getValue()).isConnected(range) && !((Range)priorEntry.getValue()).intersection(range).isEmpty();
        }
    }

    public boolean encloses(Range range)
    {
        Preconditions.checkNotNull(range);
        java.util.Map.Entry floorEntry = rangesByLowerBound.floorEntry(range.lowerBound);
        return floorEntry != null && ((Range)floorEntry.getValue()).encloses(range);
    }

    private Range rangeEnclosing(Range range)
    {
        Preconditions.checkNotNull(range);
        java.util.Map.Entry floorEntry = rangesByLowerBound.floorEntry(range.lowerBound);
        return floorEntry == null || !((Range)floorEntry.getValue()).encloses(range) ? null : (Range)floorEntry.getValue();
    }

    public Range span()
    {
        java.util.Map.Entry firstEntry = rangesByLowerBound.firstEntry();
        java.util.Map.Entry lastEntry = rangesByLowerBound.lastEntry();
        if(firstEntry == null)
            throw new NoSuchElementException();
        else
            return Range.create(((Range)firstEntry.getValue()).lowerBound, ((Range)lastEntry.getValue()).upperBound);
    }

    public void add(Range rangeToAdd)
    {
        Preconditions.checkNotNull(rangeToAdd);
        if(rangeToAdd.isEmpty())
            return;
        Cut lbToAdd = rangeToAdd.lowerBound;
        Cut ubToAdd = rangeToAdd.upperBound;
        java.util.Map.Entry entryBelowLB = rangesByLowerBound.lowerEntry(lbToAdd);
        if(entryBelowLB != null)
        {
            Range rangeBelowLB = (Range)entryBelowLB.getValue();
            if(rangeBelowLB.upperBound.compareTo(lbToAdd) >= 0)
            {
                if(rangeBelowLB.upperBound.compareTo(ubToAdd) >= 0)
                    ubToAdd = rangeBelowLB.upperBound;
                lbToAdd = rangeBelowLB.lowerBound;
            }
        }
        java.util.Map.Entry entryBelowUB = rangesByLowerBound.floorEntry(ubToAdd);
        if(entryBelowUB != null)
        {
            Range rangeBelowUB = (Range)entryBelowUB.getValue();
            if(rangeBelowUB.upperBound.compareTo(ubToAdd) >= 0)
                ubToAdd = rangeBelowUB.upperBound;
        }
        rangesByLowerBound.subMap(lbToAdd, ubToAdd).clear();
        replaceRangeWithSameLowerBound(Range.create(lbToAdd, ubToAdd));
    }

    public void remove(Range rangeToRemove)
    {
        Preconditions.checkNotNull(rangeToRemove);
        if(rangeToRemove.isEmpty())
            return;
        java.util.Map.Entry entryBelowLB = rangesByLowerBound.lowerEntry(rangeToRemove.lowerBound);
        if(entryBelowLB != null)
        {
            Range rangeBelowLB = (Range)entryBelowLB.getValue();
            if(rangeBelowLB.upperBound.compareTo(rangeToRemove.lowerBound) >= 0)
            {
                if(rangeToRemove.hasUpperBound() && rangeBelowLB.upperBound.compareTo(rangeToRemove.upperBound) >= 0)
                    replaceRangeWithSameLowerBound(Range.create(rangeToRemove.upperBound, rangeBelowLB.upperBound));
                replaceRangeWithSameLowerBound(Range.create(rangeBelowLB.lowerBound, rangeToRemove.lowerBound));
            }
        }
        java.util.Map.Entry entryBelowUB = rangesByLowerBound.floorEntry(rangeToRemove.upperBound);
        if(entryBelowUB != null)
        {
            Range rangeBelowUB = (Range)entryBelowUB.getValue();
            if(rangeToRemove.hasUpperBound() && rangeBelowUB.upperBound.compareTo(rangeToRemove.upperBound) >= 0)
                replaceRangeWithSameLowerBound(Range.create(rangeToRemove.upperBound, rangeBelowUB.upperBound));
        }
        rangesByLowerBound.subMap(rangeToRemove.lowerBound, rangeToRemove.upperBound).clear();
    }

    private void replaceRangeWithSameLowerBound(Range range)
    {
        if(range.isEmpty())
            rangesByLowerBound.remove(range.lowerBound);
        else
            rangesByLowerBound.put(range.lowerBound, range);
    }

    public RangeSet complement()
    {
        RangeSet result = complement;
        return result != null ? result : (complement = new Complement());
    }

    public RangeSet subRangeSet(Range view)
    {
        return ((RangeSet) (view.equals(Range.all()) ? this : new SubRangeSet(view)));
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile void removeAll(Iterable iterable)
    {
        super.removeAll(iterable);
    }

    public volatile void removeAll(RangeSet rangeset)
    {
        super.removeAll(rangeset);
    }

    public volatile void addAll(Iterable iterable)
    {
        super.addAll(iterable);
    }

    public volatile void addAll(RangeSet rangeset)
    {
        super.addAll(rangeset);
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

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    public volatile boolean contains(Comparable comparable)
    {
        return super.contains(comparable);
    }


    final NavigableMap rangesByLowerBound;
    private transient Set asRanges;
    private transient Set asDescendingSetOfRanges;
    private transient RangeSet complement;

}
