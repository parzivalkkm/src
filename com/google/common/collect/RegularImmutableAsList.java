// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableAsList.java

package com.google.common.collect;

import java.util.ListIterator;

// Referenced classes of package com.google.common.collect:
//            ImmutableAsList, ImmutableList, ImmutableCollection, UnmodifiableListIterator

class RegularImmutableAsList extends ImmutableAsList
{

    RegularImmutableAsList(ImmutableCollection delegate, ImmutableList delegateList)
    {
        _flddelegate = delegate;
        this.delegateList = delegateList;
    }

    RegularImmutableAsList(ImmutableCollection delegate, Object array[])
    {
        this(delegate, ImmutableList.asImmutableList(array));
    }

    RegularImmutableAsList(ImmutableCollection delegate, Object array[], int size)
    {
        this(delegate, ImmutableList.asImmutableList(array, size));
    }

    ImmutableCollection delegateCollection()
    {
        return _flddelegate;
    }

    ImmutableList delegateList()
    {
        return delegateList;
    }

    public UnmodifiableListIterator listIterator(int index)
    {
        return delegateList.listIterator(index);
    }

    int copyIntoArray(Object dst[], int offset)
    {
        return delegateList.copyIntoArray(dst, offset);
    }

    Object[] internalArray()
    {
        return delegateList.internalArray();
    }

    int internalArrayStart()
    {
        return delegateList.internalArrayStart();
    }

    int internalArrayEnd()
    {
        return delegateList.internalArrayEnd();
    }

    public Object get(int index)
    {
        return delegateList.get(index);
    }

    public volatile ListIterator listIterator(int i)
    {
        return listIterator(i);
    }

    private final ImmutableCollection _flddelegate;
    private final ImmutableList delegateList;
}
