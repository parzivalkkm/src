// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingletonList.java

package soot.jimple.toolkits.typing.fast;

import java.util.AbstractList;

/**
 * @deprecated Class SingletonList is deprecated
 */

public class SingletonList extends AbstractList
{

    public SingletonList(Object e)
    {
        this.e = e;
    }

    public Object get(int index)
    {
        if(index != 0)
            throw new IndexOutOfBoundsException();
        else
            return e;
    }

    public int size()
    {
        return 1;
    }

    private final Object e;
}
