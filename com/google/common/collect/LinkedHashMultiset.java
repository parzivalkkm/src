// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashMultiset.java

package com.google.common.collect;

import java.util.Set;

// Referenced classes of package com.google.common.collect:
//            AbstractMapBasedMultiset, ObjectCountHashMap, ObjectCountLinkedHashMap, Multisets, 
//            Iterables

public final class LinkedHashMultiset extends AbstractMapBasedMultiset
{

    public static LinkedHashMultiset create()
    {
        return create(3);
    }

    public static LinkedHashMultiset create(int distinctElements)
    {
        return new LinkedHashMultiset(distinctElements);
    }

    public static LinkedHashMultiset create(Iterable elements)
    {
        LinkedHashMultiset multiset = create(Multisets.inferDistinctElements(elements));
        Iterables.addAll(multiset, elements);
        return multiset;
    }

    LinkedHashMultiset(int distinctElements)
    {
        super(distinctElements);
    }

    void init(int distinctElements)
    {
        backingMap = new ObjectCountLinkedHashMap(distinctElements);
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
}
