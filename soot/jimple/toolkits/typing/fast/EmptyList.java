// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyList.java

package soot.jimple.toolkits.typing.fast;

import java.util.AbstractList;

/**
 * @deprecated Class EmptyList is deprecated
 */

public class EmptyList extends AbstractList
{

    public EmptyList()
    {
    }

    public Object get(int index)
    {
        throw new IndexOutOfBoundsException();
    }

    public int size()
    {
        return 0;
    }
}
