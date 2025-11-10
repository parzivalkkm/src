// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastStack.java

package soot.util;

import java.util.ArrayList;

public class FastStack extends ArrayList
{

    public FastStack()
    {
    }

    public FastStack(int initialSize)
    {
        super(initialSize);
    }

    public Object peek()
    {
        return get(size() - 1);
    }

    public void push(Object t)
    {
        add(t);
    }

    public Object pop()
    {
        return remove(size() - 1);
    }

    public boolean empty()
    {
        return size() == 0;
    }

    private static final long serialVersionUID = 1L;
}
