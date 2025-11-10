// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayStack.java

package org.yaml.snakeyaml.util;

import java.util.ArrayList;

public class ArrayStack
{

    public ArrayStack(int initSize)
    {
        stack = new ArrayList(initSize);
    }

    public void push(Object obj)
    {
        stack.add(obj);
    }

    public Object pop()
    {
        return stack.remove(stack.size() - 1);
    }

    public boolean isEmpty()
    {
        return stack.isEmpty();
    }

    public void clear()
    {
        stack.clear();
    }

    private final ArrayList stack;
}
