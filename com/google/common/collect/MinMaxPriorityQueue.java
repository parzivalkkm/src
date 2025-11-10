// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MinMaxPriorityQueue.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            Ordering, CollectPreconditions

public final class MinMaxPriorityQueue extends AbstractQueue
{
    private class QueueIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            checkModCount();
            nextNotInSkipMe(cursor + 1);
            return nextCursor < size() || forgetMeNot != null && !forgetMeNot.isEmpty();
        }

        public Object next()
        {
            checkModCount();
            nextNotInSkipMe(cursor + 1);
            if(nextCursor < size())
            {
                cursor = nextCursor;
                canRemove = true;
                return elementData(cursor);
            }
            if(forgetMeNot != null)
            {
                cursor = size();
                lastFromForgetMeNot = forgetMeNot.poll();
                if(lastFromForgetMeNot != null)
                {
                    canRemove = true;
                    return lastFromForgetMeNot;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(canRemove);
            checkModCount();
            canRemove = false;
            expectedModCount++;
            if(cursor < size())
            {
                MoveDesc moved = removeAt(cursor);
                if(moved != null)
                {
                    if(forgetMeNot == null)
                    {
                        forgetMeNot = new ArrayDeque();
                        skipMe = new ArrayList(3);
                    }
                    if(!foundAndRemovedExactReference(skipMe, moved.toTrickle))
                        forgetMeNot.add(moved.toTrickle);
                    if(!foundAndRemovedExactReference(forgetMeNot, moved.replaced))
                        skipMe.add(moved.replaced);
                }
                cursor--;
                nextCursor--;
            } else
            {
                Preconditions.checkState(removeExact(lastFromForgetMeNot));
                lastFromForgetMeNot = null;
            }
        }

        private boolean foundAndRemovedExactReference(Iterable elements, Object target)
        {
            for(Iterator it = elements.iterator(); it.hasNext();)
            {
                Object element = it.next();
                if(element == target)
                {
                    it.remove();
                    return true;
                }
            }

            return false;
        }

        private boolean removeExact(Object target)
        {
            for(int i = 0; i < size; i++)
                if(queue[i] == target)
                {
                    removeAt(i);
                    return true;
                }

            return false;
        }

        private void checkModCount()
        {
            if(modCount != expectedModCount)
                throw new ConcurrentModificationException();
            else
                return;
        }

        private void nextNotInSkipMe(int c)
        {
            if(nextCursor < c)
            {
                if(skipMe != null)
                    for(; c < size() && foundAndRemovedExactReference(skipMe, elementData(c)); c++);
                nextCursor = c;
            }
        }

        private int cursor;
        private int nextCursor;
        private int expectedModCount;
        private Queue forgetMeNot;
        private List skipMe;
        private Object lastFromForgetMeNot;
        private boolean canRemove;
        final MinMaxPriorityQueue this$0;

        private QueueIterator()
        {
            this$0 = MinMaxPriorityQueue.this;
            super();
            cursor = -1;
            nextCursor = -1;
            expectedModCount = modCount;
        }

    }

    private class Heap
    {

        int compareElements(int a, int b)
        {
            return ordering.compare(elementData(a), elementData(b));
        }

        MoveDesc tryCrossOverAndBubbleUp(int removeIndex, int vacated, Object toTrickle)
        {
            int crossOver = crossOver(vacated, toTrickle);
            if(crossOver == vacated)
                return null;
            Object parent;
            if(crossOver < removeIndex)
                parent = elementData(removeIndex);
            else
                parent = elementData(getParentIndex(removeIndex));
            if(otherHeap.bubbleUpAlternatingLevels(crossOver, toTrickle) < removeIndex)
                return new MoveDesc(toTrickle, parent);
            else
                return null;
        }

        void bubbleUp(int index, Object x)
        {
            int crossOver = crossOverUp(index, x);
            Heap heap;
            if(crossOver == index)
            {
                heap = this;
            } else
            {
                index = crossOver;
                heap = otherHeap;
            }
            heap.bubbleUpAlternatingLevels(index, x);
        }

        int bubbleUpAlternatingLevels(int index, Object x)
        {
            do
            {
                if(index <= 2)
                    break;
                int grandParentIndex = getGrandparentIndex(index);
                Object e = elementData(grandParentIndex);
                if(ordering.compare(e, x) <= 0)
                    break;
                queue[index] = e;
                index = grandParentIndex;
            } while(true);
            queue[index] = x;
            return index;
        }

        int findMin(int index, int len)
        {
            if(index >= size)
                return -1;
            Preconditions.checkState(index > 0);
            int limit = Math.min(index, size - len) + len;
            int minIndex = index;
            for(int i = index + 1; i < limit; i++)
                if(compareElements(i, minIndex) < 0)
                    minIndex = i;

            return minIndex;
        }

        int findMinChild(int index)
        {
            return findMin(getLeftChildIndex(index), 2);
        }

        int findMinGrandChild(int index)
        {
            int leftChildIndex = getLeftChildIndex(index);
            if(leftChildIndex < 0)
                return -1;
            else
                return findMin(getLeftChildIndex(leftChildIndex), 4);
        }

        int crossOverUp(int index, Object x)
        {
            if(index == 0)
            {
                queue[0] = x;
                return 0;
            }
            int parentIndex = getParentIndex(index);
            Object parentElement = elementData(parentIndex);
            if(parentIndex != 0)
            {
                int grandparentIndex = getParentIndex(parentIndex);
                int uncleIndex = getRightChildIndex(grandparentIndex);
                if(uncleIndex != parentIndex && getLeftChildIndex(uncleIndex) >= size)
                {
                    Object uncleElement = elementData(uncleIndex);
                    if(ordering.compare(uncleElement, parentElement) < 0)
                    {
                        parentIndex = uncleIndex;
                        parentElement = uncleElement;
                    }
                }
            }
            if(ordering.compare(parentElement, x) < 0)
            {
                queue[index] = parentElement;
                queue[parentIndex] = x;
                return parentIndex;
            } else
            {
                queue[index] = x;
                return index;
            }
        }

        int swapWithConceptuallyLastElement(Object actualLastElement)
        {
            int parentIndex = getParentIndex(size);
            if(parentIndex != 0)
            {
                int grandparentIndex = getParentIndex(parentIndex);
                int uncleIndex = getRightChildIndex(grandparentIndex);
                if(uncleIndex != parentIndex && getLeftChildIndex(uncleIndex) >= size)
                {
                    Object uncleElement = elementData(uncleIndex);
                    if(ordering.compare(uncleElement, actualLastElement) < 0)
                    {
                        queue[uncleIndex] = actualLastElement;
                        queue[size] = uncleElement;
                        return uncleIndex;
                    }
                }
            }
            return size;
        }

        int crossOver(int index, Object x)
        {
            int minChildIndex = findMinChild(index);
            if(minChildIndex > 0 && ordering.compare(elementData(minChildIndex), x) < 0)
            {
                queue[index] = elementData(minChildIndex);
                queue[minChildIndex] = x;
                return minChildIndex;
            } else
            {
                return crossOverUp(index, x);
            }
        }

        int fillHoleAt(int index)
        {
            int minGrandchildIndex;
            while((minGrandchildIndex = findMinGrandChild(index)) > 0) 
            {
                queue[index] = elementData(minGrandchildIndex);
                index = minGrandchildIndex;
            }
            return index;
        }

        private boolean verifyIndex(int i)
        {
            if(getLeftChildIndex(i) < size && compareElements(i, getLeftChildIndex(i)) > 0)
                return false;
            if(getRightChildIndex(i) < size && compareElements(i, getRightChildIndex(i)) > 0)
                return false;
            if(i > 0 && compareElements(i, getParentIndex(i)) > 0)
                return false;
            return i <= 2 || compareElements(getGrandparentIndex(i), i) <= 0;
        }

        private int getLeftChildIndex(int i)
        {
            return i * 2 + 1;
        }

        private int getRightChildIndex(int i)
        {
            return i * 2 + 2;
        }

        private int getParentIndex(int i)
        {
            return (i - 1) / 2;
        }

        private int getGrandparentIndex(int i)
        {
            return getParentIndex(getParentIndex(i));
        }

        final Ordering ordering;
        Heap otherHeap;
        final MinMaxPriorityQueue this$0;


        Heap(Ordering ordering)
        {
            this$0 = MinMaxPriorityQueue.this;
            super();
            this.ordering = ordering;
        }
    }

    static class MoveDesc
    {

        final Object toTrickle;
        final Object replaced;

        MoveDesc(Object toTrickle, Object replaced)
        {
            this.toTrickle = toTrickle;
            this.replaced = replaced;
        }
    }

    public static final class Builder
    {

        public Builder expectedSize(int expectedSize)
        {
            Preconditions.checkArgument(expectedSize >= 0);
            this.expectedSize = expectedSize;
            return this;
        }

        public Builder maximumSize(int maximumSize)
        {
            Preconditions.checkArgument(maximumSize > 0);
            this.maximumSize = maximumSize;
            return this;
        }

        public MinMaxPriorityQueue create()
        {
            return create(((Iterable) (Collections.emptySet())));
        }

        public MinMaxPriorityQueue create(Iterable initialContents)
        {
            MinMaxPriorityQueue queue = new MinMaxPriorityQueue(this, MinMaxPriorityQueue.initialQueueSize(expectedSize, maximumSize, initialContents));
            Object element;
            for(Iterator iterator1 = initialContents.iterator(); iterator1.hasNext(); queue.offer(element))
                element = iterator1.next();

            return queue;
        }

        private Ordering ordering()
        {
            return Ordering.from(comparator);
        }

        private static final int UNSET_EXPECTED_SIZE = -1;
        private final Comparator comparator;
        private int expectedSize;
        private int maximumSize;



        private Builder(Comparator comparator)
        {
            expectedSize = -1;
            maximumSize = 0x7fffffff;
            this.comparator = (Comparator)Preconditions.checkNotNull(comparator);
        }

    }


    public static MinMaxPriorityQueue create()
    {
        return (new Builder(Ordering.natural())).create();
    }

    public static MinMaxPriorityQueue create(Iterable initialContents)
    {
        return (new Builder(Ordering.natural())).create(initialContents);
    }

    public static Builder orderedBy(Comparator comparator)
    {
        return new Builder(comparator);
    }

    public static Builder expectedSize(int expectedSize)
    {
        return (new Builder(Ordering.natural())).expectedSize(expectedSize);
    }

    public static Builder maximumSize(int maximumSize)
    {
        return (new Builder(Ordering.natural())).maximumSize(maximumSize);
    }

    private MinMaxPriorityQueue(Builder builder, int queueSize)
    {
        Ordering ordering = builder.ordering();
        minHeap = new Heap(ordering);
        maxHeap = new Heap(ordering.reverse());
        minHeap.otherHeap = maxHeap;
        maxHeap.otherHeap = minHeap;
        maximumSize = builder.maximumSize;
        queue = new Object[queueSize];
    }

    public int size()
    {
        return size;
    }

    public boolean add(Object element)
    {
        offer(element);
        return true;
    }

    public boolean addAll(Collection newElements)
    {
        boolean modified = false;
        for(Iterator iterator1 = newElements.iterator(); iterator1.hasNext();)
        {
            Object element = iterator1.next();
            offer(element);
            modified = true;
        }

        return modified;
    }

    public boolean offer(Object element)
    {
        Preconditions.checkNotNull(element);
        modCount++;
        int insertIndex = size++;
        growIfNeeded();
        heapForIndex(insertIndex).bubbleUp(insertIndex, element);
        return size <= maximumSize || pollLast() != element;
    }

    public Object poll()
    {
        return isEmpty() ? null : removeAndGet(0);
    }

    Object elementData(int index)
    {
        return queue[index];
    }

    public Object peek()
    {
        return isEmpty() ? null : elementData(0);
    }

    private int getMaxElementIndex()
    {
        switch(size)
        {
        case 1: // '\001'
            return 0;

        case 2: // '\002'
            return 1;
        }
        return maxHeap.compareElements(1, 2) > 0 ? 2 : 1;
    }

    public Object pollFirst()
    {
        return poll();
    }

    public Object removeFirst()
    {
        return remove();
    }

    public Object peekFirst()
    {
        return peek();
    }

    public Object pollLast()
    {
        return isEmpty() ? null : removeAndGet(getMaxElementIndex());
    }

    public Object removeLast()
    {
        if(isEmpty())
            throw new NoSuchElementException();
        else
            return removeAndGet(getMaxElementIndex());
    }

    public Object peekLast()
    {
        return isEmpty() ? null : elementData(getMaxElementIndex());
    }

    MoveDesc removeAt(int index)
    {
        Preconditions.checkPositionIndex(index, size);
        modCount++;
        size--;
        if(size == index)
        {
            queue[size] = null;
            return null;
        }
        Object actualLastElement = elementData(size);
        int lastElementAt = heapForIndex(size).swapWithConceptuallyLastElement(actualLastElement);
        if(lastElementAt == index)
        {
            queue[size] = null;
            return null;
        }
        Object toTrickle = elementData(size);
        queue[size] = null;
        MoveDesc changes = fillHole(index, toTrickle);
        if(lastElementAt < index)
        {
            if(changes == null)
                return new MoveDesc(actualLastElement, toTrickle);
            else
                return new MoveDesc(actualLastElement, changes.replaced);
        } else
        {
            return changes;
        }
    }

    private MoveDesc fillHole(int index, Object toTrickle)
    {
        Heap heap = heapForIndex(index);
        int vacated = heap.fillHoleAt(index);
        int bubbledTo = heap.bubbleUpAlternatingLevels(vacated, toTrickle);
        if(bubbledTo == vacated)
            return heap.tryCrossOverAndBubbleUp(index, vacated, toTrickle);
        else
            return bubbledTo >= index ? null : new MoveDesc(toTrickle, elementData(index));
    }

    private Object removeAndGet(int index)
    {
        Object value = elementData(index);
        removeAt(index);
        return value;
    }

    private Heap heapForIndex(int i)
    {
        return isEvenLevel(i) ? minHeap : maxHeap;
    }

    static boolean isEvenLevel(int index)
    {
        int oneBased = ~~(index + 1);
        Preconditions.checkState(oneBased > 0, "negative index");
        return (oneBased & 0x55555555) > (oneBased & 0xaaaaaaaa);
    }

    boolean isIntact()
    {
        for(int i = 1; i < size; i++)
            if(!heapForIndex(i).verifyIndex(i))
                return false;

        return true;
    }

    public Iterator iterator()
    {
        return new QueueIterator();
    }

    public void clear()
    {
        for(int i = 0; i < size; i++)
            queue[i] = null;

        size = 0;
    }

    public Object[] toArray()
    {
        Object copyTo[] = new Object[size];
        System.arraycopy(((Object) (queue)), 0, ((Object) (copyTo)), 0, size);
        return copyTo;
    }

    public Comparator comparator()
    {
        return minHeap.ordering;
    }

    int capacity()
    {
        return queue.length;
    }

    static int initialQueueSize(int configuredExpectedSize, int maximumSize, Iterable initialContents)
    {
        int result = configuredExpectedSize != -1 ? configuredExpectedSize : 11;
        if(initialContents instanceof Collection)
        {
            int initialSize = ((Collection)initialContents).size();
            result = Math.max(result, initialSize);
        }
        return capAtMaximumSize(result, maximumSize);
    }

    private void growIfNeeded()
    {
        if(size > queue.length)
        {
            int newCapacity = calculateNewCapacity();
            Object newQueue[] = new Object[newCapacity];
            System.arraycopy(((Object) (queue)), 0, ((Object) (newQueue)), 0, queue.length);
            queue = newQueue;
        }
    }

    private int calculateNewCapacity()
    {
        int oldCapacity = queue.length;
        int newCapacity = oldCapacity >= 64 ? IntMath.checkedMultiply(oldCapacity / 2, 3) : (oldCapacity + 1) * 2;
        return capAtMaximumSize(newCapacity, maximumSize);
    }

    private static int capAtMaximumSize(int queueSize, int maximumSize)
    {
        return Math.min(queueSize - 1, maximumSize) + 1;
    }


    private final Heap minHeap;
    private final Heap maxHeap;
    final int maximumSize;
    private Object queue[];
    private int size;
    private int modCount;
    private static final int EVEN_POWERS_OF_TWO = 0x55555555;
    private static final int ODD_POWERS_OF_TWO = 0xaaaaaaaa;
    private static final int DEFAULT_CAPACITY = 11;



}
