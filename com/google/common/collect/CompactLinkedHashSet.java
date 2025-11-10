// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactLinkedHashSet.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            CompactHashSet, ObjectArrays

class CompactLinkedHashSet extends CompactHashSet
{

    public static CompactLinkedHashSet create()
    {
        return new CompactLinkedHashSet();
    }

    public static CompactLinkedHashSet create(Collection collection)
    {
        CompactLinkedHashSet set = createWithExpectedSize(collection.size());
        set.addAll(collection);
        return set;
    }

    public static transient CompactLinkedHashSet create(Object elements[])
    {
        CompactLinkedHashSet set = createWithExpectedSize(elements.length);
        Collections.addAll(set, elements);
        return set;
    }

    public static CompactLinkedHashSet createWithExpectedSize(int expectedSize)
    {
        return new CompactLinkedHashSet(expectedSize);
    }

    CompactLinkedHashSet()
    {
    }

    CompactLinkedHashSet(int expectedSize)
    {
        super(expectedSize);
    }

    void init(int expectedSize, float loadFactor)
    {
        super.init(expectedSize, loadFactor);
        predecessor = new int[expectedSize];
        successor = new int[expectedSize];
        Arrays.fill(predecessor, -1);
        Arrays.fill(successor, -1);
        firstEntry = -2;
        lastEntry = -2;
    }

    private void succeeds(int pred, int succ)
    {
        if(pred == -2)
            firstEntry = succ;
        else
            successor[pred] = succ;
        if(succ == -2)
            lastEntry = pred;
        else
            predecessor[succ] = pred;
    }

    void insertEntry(int entryIndex, Object object, int hash)
    {
        super.insertEntry(entryIndex, object, hash);
        succeeds(lastEntry, entryIndex);
        succeeds(entryIndex, -2);
    }

    void moveEntry(int dstIndex)
    {
        int srcIndex = size() - 1;
        super.moveEntry(dstIndex);
        succeeds(predecessor[dstIndex], successor[dstIndex]);
        if(srcIndex != dstIndex)
        {
            succeeds(predecessor[srcIndex], dstIndex);
            succeeds(dstIndex, successor[srcIndex]);
        }
        predecessor[srcIndex] = -1;
        successor[srcIndex] = -1;
    }

    public void clear()
    {
        super.clear();
        firstEntry = -2;
        lastEntry = -2;
        Arrays.fill(predecessor, -1);
        Arrays.fill(successor, -1);
    }

    void resizeEntries(int newCapacity)
    {
        super.resizeEntries(newCapacity);
        int oldCapacity = predecessor.length;
        predecessor = Arrays.copyOf(predecessor, newCapacity);
        successor = Arrays.copyOf(successor, newCapacity);
        if(oldCapacity < newCapacity)
        {
            Arrays.fill(predecessor, oldCapacity, newCapacity, -1);
            Arrays.fill(successor, oldCapacity, newCapacity, -1);
        }
    }

    public Object[] toArray()
    {
        return ObjectArrays.toArrayImpl(this);
    }

    public Object[] toArray(Object a[])
    {
        return ObjectArrays.toArrayImpl(this, a);
    }

    int firstEntryIndex()
    {
        return firstEntry;
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved)
    {
        return indexBeforeRemove != size() ? indexBeforeRemove : indexRemoved;
    }

    int getSuccessor(int entryIndex)
    {
        return successor[entryIndex];
    }

    private static final int ENDPOINT = -2;
    private transient int predecessor[];
    private transient int successor[];
    private transient int firstEntry;
    private transient int lastEntry;
}
