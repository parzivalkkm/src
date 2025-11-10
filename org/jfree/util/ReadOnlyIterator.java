// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReadOnlyIterator.java

package org.jfree.util;

import java.util.Iterator;

public class ReadOnlyIterator
    implements Iterator
{

    public ReadOnlyIterator(Iterator it)
    {
        if(it == null)
        {
            throw new NullPointerException("Base iterator is null.");
        } else
        {
            base = it;
            return;
        }
    }

    public boolean hasNext()
    {
        return base.hasNext();
    }

    public Object next()
    {
        return base.next();
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    private Iterator base;
}
