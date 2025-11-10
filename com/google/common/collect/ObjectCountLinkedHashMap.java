// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectCountLinkedHashMap.java

package com.google.common.collect;

import java.util.Arrays;

// Referenced classes of package com.google.common.collect:
//            ObjectCountHashMap

class ObjectCountLinkedHashMap extends ObjectCountHashMap
{

    public static ObjectCountLinkedHashMap create()
    {
        return new ObjectCountLinkedHashMap();
    }

    public static ObjectCountLinkedHashMap createWithExpectedSize(int expectedSize)
    {
        return new ObjectCountLinkedHashMap(expectedSize);
    }

    ObjectCountLinkedHashMap()
    {
        this(3);
    }

    ObjectCountLinkedHashMap(int expectedSize)
    {
        this(expectedSize, 1.0F);
    }

    ObjectCountLinkedHashMap(int expectedSize, float loadFactor)
    {
        super(expectedSize, loadFactor);
    }

    ObjectCountLinkedHashMap(ObjectCountHashMap map)
    {
        init(map.size(), 1.0F);
        for(int i = map.firstIndex(); i != -1; i = map.nextIndex(i))
            put(map.getKey(i), map.getValue(i));

    }

    void init(int expectedSize, float loadFactor)
    {
        super.init(expectedSize, loadFactor);
        firstEntry = -2;
        lastEntry = -2;
        links = new long[expectedSize];
        Arrays.fill(links, -1L);
    }

    int firstIndex()
    {
        return firstEntry != -2 ? firstEntry : -1;
    }

    int nextIndex(int index)
    {
        int result = getSuccessor(index);
        return result != -2 ? result : -1;
    }

    int nextIndexAfterRemove(int oldNextIndex, int removedIndex)
    {
        return oldNextIndex != size() ? oldNextIndex : removedIndex;
    }

    private int getPredecessor(int entry)
    {
        return (int)(links[entry] >>> 32);
    }

    private int getSuccessor(int entry)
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

    void insertEntry(int entryIndex, Object key, int value, int hash)
    {
        super.insertEntry(entryIndex, key, value, hash);
        setSucceeds(lastEntry, entryIndex);
        setSucceeds(entryIndex, -2);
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
        int oldCapacity = links.length;
        links = Arrays.copyOf(links, newCapacity);
        Arrays.fill(links, oldCapacity, newCapacity, -1L);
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
}
