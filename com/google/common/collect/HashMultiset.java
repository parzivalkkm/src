// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMultiset.java

package com.google.common.collect;

import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            AbstractMapBasedMultiset, ObjectCountHashMap, Multisets, Iterables

public class HashMultiset extends AbstractMapBasedMultiset
{

    public static HashMultiset create()
    {
        return create(3);
    }

    public static HashMultiset create(int distinctElements)
    {
        return new HashMultiset(distinctElements);
    }

    public static HashMultiset create(Iterable elements)
    {
        HashMultiset multiset = create(Multisets.inferDistinctElements(elements));
        Iterables.addAll(multiset, elements);
        return multiset;
    }

    HashMultiset(int distinctElements)
    {
        super(distinctElements);
    }

    void init(int distinctElements)
    {
        backingMap = new ObjectCountHashMap(distinctElements);
    }

    public volatile Set entrySet()
    {
        return super.entrySet();
    }

    public volatile Set elementSet()
    {
        return super.elementSet();
    }

    public volatile boolean contains(Object obj)
    {
        return super.contains(obj);
    }

    public volatile boolean isEmpty()
    {
        return super.isEmpty();
    }

    private static final long serialVersionUID = 0L;
}
