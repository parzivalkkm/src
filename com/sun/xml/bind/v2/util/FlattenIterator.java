// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlattenIterator.java

package com.sun.xml.bind.v2.util;

import java.util.*;

public final class FlattenIterator
    implements Iterator
{

    public FlattenIterator(Iterable core)
    {
        child = null;
        parent = core.iterator();
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public boolean hasNext()
    {
        getNext();
        return next != null;
    }

    public Object next()
    {
        Object r = next;
        next = null;
        if(r == null)
            throw new NoSuchElementException();
        else
            return r;
    }

    private void getNext()
    {
        if(next != null)
            return;
        if(child != null && child.hasNext())
        {
            next = child.next();
            return;
        }
        if(parent.hasNext())
        {
            child = ((Map)parent.next()).values().iterator();
            getNext();
        }
    }

    private final Iterator parent;
    private Iterator child;
    private Object next;
}
