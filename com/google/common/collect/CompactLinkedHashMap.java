// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactLinkedHashMap.java

package com.google.common.collect;

import java.util.Arrays;

// Referenced classes of package com.google.common.collect:
//            CompactHashMap

class CompactLinkedHashMap extends CompactHashMap
{

    public static CompactLinkedHashMap create()
    {
        return new CompactLinkedHashMap();
    }

    public static CompactLinkedHashMap createWithExpectedSize(int expectedSize)
    {
        return new CompactLinkedHashMap(expectedSize);
    }

    CompactLinkedHashMap()
    {
        this(3);
    }

    CompactLinkedHashMap(int expectedSize)
    {
        this(expectedSize, 1.0F, false);
    }

    CompactLinkedHashMap(int expectedSize, float loadFactor, boolean accessOrder)
    {
        super(expectedSize, loadFactor);
        this.accessOrder = accessOrder;
    }

    void init(int expectedSize, float loadFactor)
    {
        super.init(expectedSize, loadFactor);
        firstEntry = -2;
        lastEntry = -2;
        links = new long[expectedSize];
        Arrays.fill(links, -1L);
    }

    private int getPredecessor(int entry)
    {
        return (int)(links[entry] >>> 32);
    }

    int getSuccessor(int entry)
    {
        return (int)links[entry];
    }

    private void setSuccessor(int entry, int succ)
    {
        long succMask = 0xffffffffL;
        links[entry] = links[entry] & ~succMask | (long)succ & succMask;
    }

    private void setPredecessor(int entry, int pred)
    {
        long predMask = 0xffffffff00000000L;
        links[entry] = links[entry] & ~predMask | (long)pred << 32;
    }

    private void setSucceeds(int pred, int succ)
    {
        if(pred == -2)
            firstEntry = succ;
        else
            setSuccessor(pred, succ);
        if(succ == -2)
            lastEntry = pred;
        else
            setPredecessor(succ, pred);
    }

    void insertEntry(int entryIndex, Object key, Object value, int hash)
    {
        super.insertEntry(entryIndex, key, value, hash);
        setSucceeds(lastEntry, entryIndex);
        setSucceeds(entryIndex, -2);
    }

    void accessEntry(int index)
    {
        if(accessOrder)
        {
            setSucceeds(getPredecessor(index), getSuccessor(index));
            setSucceeds(lastEntry, index);
            setSucceeds(index, -2);
            modCount++;
        }
    }

    void moveLastEntry(int dstIndex)
    {
        int srcIndex = size() - 1;
        setSucceeds(getPredecessor(dstIndex), getSuccessor(dstIndex));
        if(dstIndex < srcIndex)
        {
            setSucceeds(getPredecessor(srcIndex), dstIndex);
            setSucceeds(dstIndex, getSuccessor(srcIndex));
        }
        super.moveLastEntry(dstIndex);
    }

    void resizeEntries(int newCapacity)
    {
        super.resizeEntries(newCapacity);
        links = Arrays.copyOf(links, newCapacity);
    }

    int firstEntryIndex()
    {
        return firstEntry;
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved)
    {
        return indexBeforeRemove < size() ? indexBeforeRemove : indexRemoved;
    }

    public void clear()
    {
        super.clear();
        firstEntry = -2;
        lastEntry = -2;
    }

    private static final int ENDPOINT = -2;
    transient long links[];
    private transient int firstEntry;
    private transient int lastEntry;
    private final boolean accessOrder;
}
