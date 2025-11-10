// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyIterator.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class EmptyIterator
    implements Iterator
{

    private EmptyIterator()
    {
    }

    public static EmptyIterator getInstance()
    {
        return instance;
    }

    public boolean hasNext()
    {
        return false;
    }

    public Object next()
        throws NoSuchElementException
    {
        throw new NoSuchElementException();
    }

    public void remove()
    {
        throw new UnsupportedOperationException(CommonResourceBundle.getInstance().getString("message.emptyIterator"));
    }

    public static final EmptyIterator instance = new EmptyIterator();

}
