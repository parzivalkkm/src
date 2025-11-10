// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingletonList.java

package soot.util;

import java.util.AbstractList;

/**
 * @deprecated Class SingletonList is deprecated
 */

public class SingletonList extends AbstractList
{

    public SingletonList(Object o)
    {
        this.o = o;
    }

    public int size()
    {
        return 1;
    }

    public boolean contains(Object other)
    {
        return other.equals(o);
    }

    public Object get(int index)
    {
        if(index != 0)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Singleton list; index = ").append(index).toString());
        else
            return o;
    }

    private Object o;
}
