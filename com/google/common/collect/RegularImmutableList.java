// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegularImmutableList.java

package com.google.common.collect;

import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.collect:
//            ImmutableList

class RegularImmutableList extends ImmutableList
{

    RegularImmutableList(Object array[], int size)
    {
        this.array = array;
        this.size = size;
    }

    public int size()
    {
        return size;
    }

    boolean isPartialView()
    {
        return false;
    }

    Object[] internalArray()
    {
        return array;
    }

    int internalArrayStart()
    {
        return 0;
    }

    int internalArrayEnd()
    {
        return size;
    }

    int copyIntoArray(Object dst[], int dstOff)
    {
        System.arraycopy(((Object) (array)), 0, ((Object) (dst)), dstOff, size);
        return dstOff + size;
    }

    public Object get(int index)
    {
        Preconditions.checkElementIndex(index, size);
        return array[index];
    }

    static final ImmutableList EMPTY = new RegularImmutableList(new Object[0], 0);
    final transient Object array[];
    private final transient int size;

}
