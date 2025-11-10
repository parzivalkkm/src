// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableSet.java

package com.google.common.collect;

import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            ImmutableSet, Hashing, ImmutableList, UnmodifiableIterator

final class RegularImmutableSet extends ImmutableSet
{

    RegularImmutableSet(Object elements[], int hashCode, Object table[], int mask, int size)
    {
        this.elements = elements;
        this.table = table;
        this.mask = mask;
        this.hashCode = hashCode;
        this.size = size;
    }

    public boolean contains(Object target)
    {
        Object table[] = this.table;
        if(target == null || table == null)
            return false;
        int i = Hashing.smearedHash(target);
        do
        {
            i &= mask;
            Object candidate = table[i];
            if(candidate == null)
                return false;
            if(candidate.equals(target))
                return true;
            i++;
        } while(true);
    }

    public int size()
    {
        return size;
    }

    public UnmodifiableIterator iterator()
    {
        return asList().iterator();
    }

    Object[] internalArray()
    {
        return elements;
    }

    int internalArrayStart()
    {
        return 0;
    }

    int internalArrayEnd()
    {
        return size;
    }

    int copyIntoArray(Object dst[], int offset)
    {
        System.arraycopy(((Object) (elements)), 0, ((Object) (dst)), offset, size);
        return offset + size;
    }

    ImmutableList createAsList()
    {
        return ImmutableList.asImmutableList(elements, size);
    }

    boolean isPartialView()
    {
        return false;
    }

    public int hashCode()
    {
        return hashCode;
    }

    boolean isHashCodeFast()
    {
        return true;
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final RegularImmutableSet EMPTY = new RegularImmutableSet(new Object[0], 0, null, 0, 0);
    final transient Object elements[];
    final transient Object table[];
    private final transient int mask;
    private final transient int hashCode;
    private final transient int size;

}
