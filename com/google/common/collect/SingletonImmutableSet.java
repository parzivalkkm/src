// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingletonImmutableSet.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Iterator;

// Referenced classes of package com.google.common.collect:
//            ImmutableSet, Iterators, ImmutableList, UnmodifiableIterator

final class SingletonImmutableSet extends ImmutableSet
{

    SingletonImmutableSet(Object element)
    {
        this.element = Preconditions.checkNotNull(element);
    }

    SingletonImmutableSet(Object element, int hashCode)
    {
        this.element = element;
        cachedHashCode = hashCode;
    }

    public int size()
    {
        return 1;
    }

    public boolean contains(Object target)
    {
        return element.equals(target);
    }

    public UnmodifiableIterator iterator()
    {
        return Iterators.singletonIterator(element);
    }

    ImmutableList createAsList()
    {
        return ImmutableList.of(element);
    }

    boolean isPartialView()
    {
        return false;
    }

    int copyIntoArray(Object dst[], int offset)
    {
        dst[offset] = element;
        return offset + 1;
    }

    public final int hashCode()
    {
        int code = cachedHashCode;
        if(code == 0)
            cachedHashCode = code = element.hashCode();
        return code;
    }

    boolean isHashCodeFast()
    {
        return cachedHashCode != 0;
    }

    public String toString()
    {
        return (new StringBuilder()).append('[').append(element.toString()).append(']').toString();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    final transient Object element;
    private transient int cachedHashCode;
}
