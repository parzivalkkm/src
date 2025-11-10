// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedSizeList.java

package org.jf.dexlib2.dexbacked.util;

import java.util.AbstractList;

public abstract class FixedSizeList extends AbstractList
{

    public FixedSizeList()
    {
    }

    public Object get(int index)
    {
        if(index < 0 || index >= size())
            throw new IndexOutOfBoundsException();
        else
            return readItem(index);
    }

    public abstract Object readItem(int i);
}
