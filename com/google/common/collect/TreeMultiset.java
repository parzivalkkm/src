// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeMultiset.java

package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractSortedMultiset, Ordering, Iterables, GeneralRange, 
//            BoundType, CollectPreconditions, Iterators, Multisets, 
//            Serialization, Multiset, SortedMultiset

public final class TreeMultiset extends AbstractSortedMultiset
    implements Serializable
{
    private static final class AvlNode
    {

        public int count(Comparator comparator, Object e)
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
                return left != null ? left.count(comparator, e) : 0;
            if(cmp > 0)
                return right != null ? right.count(comparator, e) : 0;
            else
                return elemCount;
        }

        private AvlNode addRightChild(Object e, int count)
        {
            right = new AvlNode(e, count);
            TreeMultiset.successor(this, right, succ);
            height = Math.max(2, height);
            distinctElements++;
            totalCount += count;
            return this;
        }

        private AvlNode addLeftChild(Object e, int count)
        {
            left = new AvlNode(e, count);
            TreeMultiset.successor(pred, left, this);
            height = Math.max(2, height);
            distinctElements++;
            totalCount += count;
            return this;
        }

        AvlNode add(Comparator comparator, Object e, int count, int result[])
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
            {
                AvlNode initLeft = left;
                if(initLeft == null)
                {
                    result[0] = 0;
                    return addLeftChild(e, count);
                }
                int initHeight = initLeft.height;
                left = initLeft.add(comparator, e, count, result);
                if(result[0] == 0)
                    distinctElements++;
                totalCount += count;
                return left.height != initHeight ? rebalance() : this;
            }
            if(cmp > 0)
            {
                AvlNode initRight = right;
                if(initRight == null)
                {
                    result[0] = 0;
                    return addRightChild(e, count);
                }
                int initHeight = initRight.height;
                right = initRight.add(comparator, e, count, result);
                if(result[0] == 0)
                    distinctElements++;
                totalCount += count;
                return right.height != initHeight ? rebalance() : this;
            } else
            {
                result[0] = elemCount;
                long resultCount = (long)elemCount + (long)count;
                Preconditions.checkArgument(resultCount <= 0x7fffffffL);
                elemCount += count;
                totalCount += count;
                return this;
            }
        }

        AvlNode remove(Comparator comparator, Object e, int count, int result[])
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
            {
                AvlNode initLeft = left;
                if(initLeft == null)
                {
                    result[0] = 0;
                    return this;
                }
                left = initLeft.remove(comparator, e, count, result);
                if(result[0] > 0)
                    if(count >= result[0])
                    {
                        distinctElements--;
                        totalCount -= result[0];
                    } else
                    {
                        totalCount -= count;
                    }
                return result[0] != 0 ? rebalance() : this;
            }
            if(cmp > 0)
            {
                AvlNode initRight = right;
                if(initRight == null)
                {
                    result[0] = 0;
                    return this;
                }
                right = initRight.remove(comparator, e, count, result);
                if(result[0] > 0)
                    if(count >= result[0])
                    {
                        distinctElements--;
                        totalCount -= result[0];
                    } else
                    {
                        totalCount -= count;
                    }
                return rebalance();
            }
            result[0] = elemCount;
            if(count >= elemCount)
            {
                return deleteMe();
            } else
            {
                elemCount -= count;
                totalCount -= count;
                return this;
            }
        }

        AvlNode setCount(Comparator comparator, Object e, int count, int result[])
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
            {
                AvlNode initLeft = left;
                if(initLeft == null)
                {
                    result[0] = 0;
                    return count <= 0 ? this : addLeftChild(e, count);
                }
                left = initLeft.setCount(comparator, e, count, result);
                if(count == 0 && result[0] != 0)
                    distinctElements--;
                else
                if(count > 0 && result[0] == 0)
                    distinctElements++;
                totalCount += count - result[0];
                return rebalance();
            }
            if(cmp > 0)
            {
                AvlNode initRight = right;
                if(initRight == null)
                {
                    result[0] = 0;
                    return count <= 0 ? this : addRightChild(e, count);
                }
                right = initRight.setCount(comparator, e, count, result);
                if(count == 0 && result[0] != 0)
                    distinctElements--;
                else
                if(count > 0 && result[0] == 0)
                    distinctElements++;
                totalCount += count - result[0];
                return rebalance();
            }
            result[0] = elemCount;
            if(count == 0)
            {
                return deleteMe();
            } else
            {
                totalCount += count - elemCount;
                elemCount = count;
                return this;
            }
        }

        AvlNode setCount(Comparator comparator, Object e, int expectedCount, int newCount, int result[])
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
            {
                AvlNode initLeft = left;
                if(initLeft == null)
                {
                    result[0] = 0;
                    if(expectedCount == 0 && newCount > 0)
                        return addLeftChild(e, newCount);
                    else
                        return this;
                }
                left = initLeft.setCount(comparator, e, expectedCount, newCount, result);
                if(result[0] == expectedCount)
                {
                    if(newCount == 0 && result[0] != 0)
                        distinctElements--;
                    else
                    if(newCount > 0 && result[0] == 0)
                        distinctElements++;
                    totalCount += newCount - result[0];
                }
                return rebalance();
            }
            if(cmp > 0)
            {
                AvlNode initRight = right;
                if(initRight == null)
                {
                    result[0] = 0;
                    if(expectedCount == 0 && newCount > 0)
                        return addRightChild(e, newCount);
                    else
                        return this;
                }
                right = initRight.setCount(comparator, e, expectedCount, newCount, result);
                if(result[0] == expectedCount)
                {
                    if(newCount == 0 && result[0] != 0)
                        distinctElements--;
                    else
                    if(newCount > 0 && result[0] == 0)
                        distinctElements++;
                    totalCount += newCount - result[0];
                }
                return rebalance();
            }
            result[0] = elemCount;
            if(expectedCount == elemCount)
            {
                if(newCount == 0)
                    return deleteMe();
                totalCount += newCount - elemCount;
                elemCount = newCount;
            }
            return this;
        }

        private AvlNode deleteMe()
        {
            int oldElemCount = elemCount;
            elemCount = 0;
            TreeMultiset.successor(pred, succ);
            if(left == null)
                return right;
            if(right == null)
                return left;
            if(left.height >= right.height)
            {
                AvlNode newTop = pred;
                newTop.left = left.removeMax(newTop);
                newTop.right = right;
                newTop.distinctElements = distinctElements - 1;
                newTop.totalCount = totalCount - (long)oldElemCount;
                return newTop.rebalance();
            } else
            {
                AvlNode newTop = succ;
                newTop.right = right.removeMin(newTop);
                newTop.left = left;
                newTop.distinctElements = distinctElements - 1;
                newTop.totalCount = totalCount - (long)oldElemCount;
                return newTop.rebalance();
            }
        }

        private AvlNode removeMin(AvlNode node)
        {
            if(left == null)
            {
                return right;
            } else
            {
                left = left.removeMin(node);
                distinctElements--;
                totalCount -= node.elemCount;
                return rebalance();
            }
        }

        private AvlNode removeMax(AvlNode node)
        {
            if(right == null)
            {
                return left;
            } else
            {
                right = right.removeMax(node);
                distinctElements--;
                totalCount -= node.elemCount;
                return rebalance();
            }
        }

        private void recomputeMultiset()
        {
            distinctElements = 1 + TreeMultiset.distinctElements(left) + TreeMultiset.distinctElements(right);
            totalCount = (long)elemCount + totalCount(left) + totalCount(right);
        }

        private void recomputeHeight()
        {
            height = 1 + Math.max(height(left), height(right));
        }

        private void recompute()
        {
            recomputeMultiset();
            recomputeHeight();
        }

        private AvlNode rebalance()
        {
            switch(balanceFactor())
            {
            case -2: 
                if(right.balanceFactor() > 0)
                    right = right.rotateRight();
                return rotateLeft();

            case 2: // '\002'
                if(left.balanceFactor() < 0)
                    left = left.rotateLeft();
                return rotateRight();
            }
            recomputeHeight();
            return this;
        }

        private int balanceFactor()
        {
            return height(left) - height(right);
        }

        private AvlNode rotateLeft()
        {
            Preconditions.checkState(right != null);
            AvlNode newTop = right;
            right = newTop.left;
            newTop.left = this;
            newTop.totalCount = totalCount;
            newTop.distinctElements = distinctElements;
            recompute();
            newTop.recomputeHeight();
            return newTop;
        }

        private AvlNode rotateRight()
        {
            Preconditions.checkState(left != null);
            AvlNode newTop = left;
            left = newTop.right;
            newTop.right = this;
            newTop.totalCount = totalCount;
            newTop.distinctElements = distinctElements;
            recompute();
            newTop.recomputeHeight();
            return newTop;
        }

        private static long totalCount(AvlNode node)
        {
            return node != null ? node.totalCount : 0L;
        }

        private static int height(AvlNode node)
        {
            return node != null ? node.height : 0;
        }

        private AvlNode ceiling(Comparator comparator, Object e)
        {
            int cmp = comparator.compare(e, elem);
            if(cmp < 0)
                return left != null ? (AvlNode)MoreObjects.firstNonNull(left.ceiling(comparator, e), this) : this;
            if(cmp == 0)
                return this;
            else
                return right != null ? right.ceiling(comparator, e) : null;
        }

        private AvlNode floor(Comparator comparator, Object e)
        {
            int cmp = comparator.compare(e, elem);
            if(cmp > 0)
                return right != null ? (AvlNode)MoreObjects.firstNonNull(right.floor(comparator, e), this) : this;
            if(cmp == 0)
                return this;
            else
                return left != null ? left.floor(comparator, e) : null;
        }

        Object getElement()
        {
            return elem;
        }

        int getCount()
        {
            return elemCount;
        }

        public String toString()
        {
            return Multisets.immutableEntry(getElement(), getCount()).toString();
        }

        private final Object elem;
        private int elemCount;
        private int distinctElements;
        private long totalCount;
        private int height;
        private AvlNode left;
        private AvlNode right;
        private AvlNode pred;
        private AvlNode succ;
















        AvlNode(Object elem, int elemCount)
        {
            Preconditions.checkArgument(elemCount > 0);
            this.elem = elem;
            this.elemCount = elemCount;
            totalCount = elemCount;
            distinctElements = 1;
            height = 1;
            left = null;
            right = null;
        }
    }

    private static final class Reference
    {

        public Object get()
        {
            return value;
        }

        public void checkAndSet(Object expected, Object newValue)
        {
            if(value != expected)
            {
                throw new ConcurrentModificationException();
            } else
            {
                value = newValue;
                return;
            }
        }

        void clear()
        {
            value = null;
        }

        private Object value;

        private Reference()
        {
        }

    }

    private static abstract class Aggregate extends Enum
    {

        public static Aggregate[] values()
        {
            return (Aggregate[])$VALUES.clone();
        }

        public static Aggregate valueOf(String name)
        {
            return (Aggregate)Enum.valueOf(com/google/common/collect/TreeMultiset$Aggregate, name);
        }

        abstract int nodeAggregate(AvlNode avlnode);

        abstract long treeAggregate(AvlNode avlnode);

        public static final Aggregate SIZE;
        public static final Aggregate DISTINCT;
        private static final Aggregate $VALUES[];

        static 
        {
            SIZE = new Aggregate("SIZE", 0) {

                int nodeAggregate(AvlNode node)
                {
                    return node.elemCount;
                }

                long treeAggregate(AvlNode root)
                {
                    return root != null ? root.totalCount : 0L;
                }

            }
;
            DISTINCT = new Aggregate("DISTINCT", 1) {

                int nodeAggregate(AvlNode node)
                {
                    return 1;
                }

                long treeAggregate(AvlNode root)
                {
                    return root != null ? root.distinctElements : 0L;
                }

            }
;
            $VALUES = (new Aggregate[] {
                SIZE, DISTINCT
            });
        }

        private Aggregate(String s, int i)
        {
            super(s, i);
        }

    }


    public static TreeMultiset create()
    {
        return new TreeMultiset(Ordering.natural());
    }

    public static TreeMultiset create(Comparator comparator)
    {
        return comparator != null ? new TreeMultiset(comparator) : new TreeMultiset(Ordering.natural());
    }

    public static TreeMultiset create(Iterable elements)
    {
        TreeMultiset multiset = create();
        Iterables.addAll(multiset, elements);
        return multiset;
    }

    TreeMultiset(Reference rootReference, GeneralRange range, AvlNode endLink)
    {
        super(range.comparator());
        this.rootReference = rootReference;
        this.range = range;
        header = endLink;
    }

    TreeMultiset(Comparator comparator)
    {
        super(comparator);
        range = GeneralRange.all(comparator);
        header = new AvlNode(null, 1);
        successor(header, header);
        rootReference = new Reference();
    }

    private long aggregateForEntries(Aggregate aggr)
    {
        AvlNode root = (AvlNode)rootReference.get();
        long total = aggr.treeAggregate(root);
        if(range.hasLowerBound())
            total -= aggregateBelowRange(aggr, root);
        if(range.hasUpperBound())
            total -= aggregateAboveRange(aggr, root);
        return total;
    }

    private long aggregateBelowRange(Aggregate aggr, AvlNode node)
    {
        if(node == null)
            return 0L;
        int cmp = comparator().compare(range.getLowerEndpoint(), node.elem);
        if(cmp < 0)
            return aggregateBelowRange(aggr, node.left);
        if(cmp == 0)
        {
            static class _cls4
            {

                static final int $SwitchMap$com$google$common$collect$BoundType[];

                static 
                {
                    $SwitchMap$com$google$common$collect$BoundType = new int[BoundType.values().length];
                    try
                    {
                        $SwitchMap$com$google$common$collect$BoundType[BoundType.OPEN.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$common$collect$BoundType[BoundType.CLOSED.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                }
            }

            switch(_cls4..SwitchMap.com.google.common.collect.BoundType[range.getLowerBoundType().ordinal()])
            {
            case 1: // '\001'
                return (long)aggr.nodeAggregate(node) + aggr.treeAggregate(node.left);

            case 2: // '\002'
                return aggr.treeAggregate(node.left);
            }
            throw new AssertionError();
        } else
        {
            return aggr.treeAggregate(node.left) + (long)aggr.nodeAggregate(node) + aggregateBelowRange(aggr, node.right);
        }
    }

    private long aggregateAboveRange(Aggregate aggr, AvlNode node)
    {
        if(node == null)
            return 0L;
        int cmp = comparator().compare(range.getUpperEndpoint(), node.elem);
        if(cmp > 0)
            return aggregateAboveRange(aggr, node.right);
        if(cmp == 0)
        {
            switch(_cls4..SwitchMap.com.google.common.collect.BoundType[range.getUpperBoundType().ordinal()])
            {
            case 1: // '\001'
                return (long)aggr.nodeAggregate(node) + aggr.treeAggregate(node.right);

            case 2: // '\002'
                return aggr.treeAggregate(node.right);
            }
            throw new AssertionError();
        } else
        {
            return aggr.treeAggregate(node.right) + (long)aggr.nodeAggregate(node) + aggregateAboveRange(aggr, node.left);
        }
    }

    public int size()
    {
        return Ints.saturatedCast(aggregateForEntries(Aggregate.SIZE));
    }

    int distinctElements()
    {
        return Ints.saturatedCast(aggregateForEntries(Aggregate.DISTINCT));
    }

    static int distinctElements(AvlNode node)
    {
        return node != null ? node.distinctElements : 0;
    }

    public int count(Object element)
    {
        Object e;
        AvlNode root;
        try
        {
            e = element;
            root = (AvlNode)rootReference.get();
            if(!range.contains(e) || root == null)
                return 0;
        }
        catch(RuntimeException e)
        {
            return 0;
        }
        return root.count(comparator(), e);
    }

    public int add(Object element, int occurrences)
    {
        CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if(occurrences == 0)
            return count(element);
        Preconditions.checkArgument(range.contains(element));
        AvlNode root = (AvlNode)rootReference.get();
        if(root == null)
        {
            comparator().compare(element, element);
            AvlNode newRoot = new AvlNode(element, occurrences);
            successor(header, newRoot, header);
            rootReference.checkAndSet(root, newRoot);
            return 0;
        } else
        {
            int result[] = new int[1];
            AvlNode newRoot = root.add(comparator(), element, occurrences, result);
            rootReference.checkAndSet(root, newRoot);
            return result[0];
        }
    }

    public int remove(Object element, int occurrences)
    {
        AvlNode root;
        int result[];
        CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if(occurrences == 0)
            return count(element);
        root = (AvlNode)rootReference.get();
        result = new int[1];
        AvlNode newRoot;
        Object e;
        try
        {
            e = element;
            if(!range.contains(e) || root == null)
                return 0;
        }
        catch(RuntimeException e)
        {
            return 0;
        }
        newRoot = root.remove(comparator(), e, occurrences, result);
        rootReference.checkAndSet(root, newRoot);
        return result[0];
    }

    public int setCount(Object element, int count)
    {
        CollectPreconditions.checkNonnegative(count, "count");
        if(!range.contains(element))
        {
            Preconditions.checkArgument(count == 0);
            return 0;
        }
        AvlNode root = (AvlNode)rootReference.get();
        if(root == null)
        {
            if(count > 0)
                add(element, count);
            return 0;
        } else
        {
            int result[] = new int[1];
            AvlNode newRoot = root.setCount(comparator(), element, count, result);
            rootReference.checkAndSet(root, newRoot);
            return result[0];
        }
    }

    public boolean setCount(Object element, int oldCount, int newCount)
    {
        CollectPreconditions.checkNonnegative(newCount, "newCount");
        CollectPreconditions.checkNonnegative(oldCount, "oldCount");
        Preconditions.checkArgument(range.contains(element));
        AvlNode root = (AvlNode)rootReference.get();
        if(root == null)
        {
            if(oldCount == 0)
            {
                if(newCount > 0)
                    add(element, newCount);
                return true;
            } else
            {
                return false;
            }
        } else
        {
            int result[] = new int[1];
            AvlNode newRoot = root.setCount(comparator(), element, oldCount, newCount, result);
            rootReference.checkAndSet(root, newRoot);
            return result[0] == oldCount;
        }
    }

    public void clear()
    {
        if(!range.hasLowerBound() && !range.hasUpperBound())
        {
            AvlNode next;
            for(AvlNode current = header.succ; current != header; current = next)
            {
                next = current.succ;
                current.elemCount = 0;
                current.left = null;
                current.right = null;
                current.pred = null;
                current.succ = null;
            }

            successor(header, header);
            rootReference.clear();
        } else
        {
            Iterators.clear(entryIterator());
        }
    }

    private Multiset.Entry wrapEntry(final AvlNode baseEntry)
    {
        return new Multisets.AbstractEntry() {

            public Object getElement()
            {
                return baseEntry.getElement();
            }

            public int getCount()
            {
                int result = baseEntry.getCount();
                if(result == 0)
                    return count(getElement());
                else
                    return result;
            }

            final AvlNode val$baseEntry;
            final TreeMultiset this$0;

            
            {
                this.this$0 = TreeMultiset.this;
                baseEntry = avlnode;
                super();
            }
        }
;
    }

    private AvlNode firstNode()
    {
        AvlNode root = (AvlNode)rootReference.get();
        if(root == null)
            return null;
        AvlNode node;
        if(range.hasLowerBound())
        {
            Object endpoint = range.getLowerEndpoint();
            node = ((AvlNode)rootReference.get()).ceiling(comparator(), endpoint);
            if(node == null)
                return null;
            if(range.getLowerBoundType() == BoundType.OPEN && comparator().compare(endpoint, node.getElement()) == 0)
                node = node.succ;
        } else
        {
            node = header.succ;
        }
        return node != header && range.contains(node.getElement()) ? node : null;
    }

    private AvlNode lastNode()
    {
        AvlNode root = (AvlNode)rootReference.get();
        if(root == null)
            return null;
        AvlNode node;
        if(range.hasUpperBound())
        {
            Object endpoint = range.getUpperEndpoint();
            node = ((AvlNode)rootReference.get()).floor(comparator(), endpoint);
            if(node == null)
                return null;
            if(range.getUpperBoundType() == BoundType.OPEN && comparator().compare(endpoint, node.getElement()) == 0)
                node = node.pred;
        } else
        {
            node = header.pred;
        }
        return node != header && range.contains(node.getElement()) ? node : null;
    }

    Iterator elementIterator()
    {
        return Multisets.elementIterator(entryIterator());
    }

    Iterator entryIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if(current == null)
                    return false;
                if(range.tooHigh(current.getElement()))
                {
                    current = null;
                    return false;
                } else
                {
                    return true;
                }
            }

            public Multiset.Entry next()
            {
                if(!hasNext())
                    throw new NoSuchElementException();
                Multiset.Entry result = wrapEntry(current);
                prevEntry = result;
                if(current.succ == header)
                    current = null;
                else
                    current = current.succ;
                return result;
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(prevEntry != null);
                setCount(prevEntry.getElement(), 0);
                prevEntry = null;
            }

            public volatile Object next()
            {
                return next();
            }

            AvlNode current;
            Multiset.Entry prevEntry;
            final TreeMultiset this$0;

            
            {
                this.this$0 = TreeMultiset.this;
                super();
                current = firstNode();
            }
        }
;
    }

    Iterator descendingEntryIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if(current == null)
                    return false;
                if(range.tooLow(current.getElement()))
                {
                    current = null;
                    return false;
                } else
                {
                    return true;
                }
            }

            public Multiset.Entry next()
            {
                if(!hasNext())
                    throw new NoSuchElementException();
                Multiset.Entry result = wrapEntry(current);
                prevEntry = result;
                if(current.pred == header)
                    current = null;
                else
                    current = current.pred;
                return result;
            }

            public void remove()
            {
                CollectPreconditions.checkRemove(prevEntry != null);
                setCount(prevEntry.getElement(), 0);
                prevEntry = null;
            }

            public volatile Object next()
            {
                return next();
            }

            AvlNode current;
            Multiset.Entry prevEntry;
            final TreeMultiset this$0;

            
            {
                this.this$0 = TreeMultiset.this;
                super();
                current = lastNode();
                prevEntry = null;
            }
        }
;
    }

    public Iterator iterator()
    {
        return Multisets.iteratorImpl(this);
    }

    public SortedMultiset headMultiset(Object upperBound, BoundType boundType)
    {
        return new TreeMultiset(rootReference, range.intersect(GeneralRange.upTo(comparator(), upperBound, boundType)), header);
    }

    public SortedMultiset tailMultiset(Object lowerBound, BoundType boundType)
    {
        return new TreeMultiset(rootReference, range.intersect(GeneralRange.downTo(comparator(), lowerBound, boundType)), header);
    }

    private static void successor(AvlNode a, AvlNode b)
    {
        a.succ = b;
        b.pred = a;
    }

    private static void successor(AvlNode a, AvlNode b, AvlNode c)
    {
        successor(a, b);
        successor(b, c);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeObject(elementSet().comparator());
        Serialization.writeMultiset(this, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        Comparator comparator = (Comparator)stream.readObject();
        Serialization.getFieldSetter(com/google/common/collect/AbstractSortedMultiset, "comparator").set(this, comparator);
        Serialization.getFieldSetter(com/google/common/collect/TreeMultiset, "range").set(this, GeneralRange.all(comparator));
        Serialization.getFieldSetter(com/google/common/collect/TreeMultiset, "rootReference").set(this, new Reference());
        AvlNode header = new AvlNode(null, 1);
        Serialization.getFieldSetter(com/google/common/collect/TreeMultiset, "header").set(this, header);
        successor(header, header);
        Serialization.populateMultiset(this, stream);
    }

    public volatile SortedMultiset descendingMultiset()
    {
        return super.descendingMultiset();
    }

    public volatile SortedMultiset subMultiset(Object obj, BoundType boundtype, Object obj1, BoundType boundtype1)
    {
        return super.subMultiset(obj, boundtype, obj1, boundtype1);
    }

    public volatile Multiset.Entry pollLastEntry()
    {
        return super.pollLastEntry();
    }

    public volatile Multiset.Entry pollFirstEntry()
    {
        return super.pollFirstEntry();
    }

    public volatile Multiset.Entry lastEntry()
    {
        return super.lastEntry();
    }

    public volatile Multiset.Entry firstEntry()
    {
        return super.firstEntry();
    }

    public volatile Comparator comparator()
    {
        return super.comparator();
    }

    public volatile NavigableSet elementSet()
    {
        return super.elementSet();
    }

    public volatile Set entrySet()
    {
        return super.entrySet();
    }

    public volatile boolean contains(Object obj)
    {
        return super.contains(obj);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    private final transient Reference rootReference;
    private final transient GeneralRange range;
    private final transient AvlNode header;
    private static final long serialVersionUID = 1L;







}
