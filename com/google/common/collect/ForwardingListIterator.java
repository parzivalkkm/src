// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingListIterator.java

package com.google.common.collect;

import java.util.Iterator;
import java.util.ListIterator;

// Referenced classes of package com.google.common.collect:
//            ForwardingIterator

public abstract class ForwardingListIterator extends ForwardingIterator
    implements ListIterator
{

    protected ForwardingListIterator()
    {
    }

    protected abstract ListIterator _mthdelegate();

    public void add(Object element)
    {
        _mthdelegate().add(element);
    }

    public boolean hasPrevious()
    {
        return _mthdelegate().hasPrevious();
    }

    public int nextIndex()
    {
        return _mthdelegate().nextIndex();
    }

    public Object previous()
    {
        return _mthdelegate().previous();
    }

    public int previousIndex()
    {
        return _mthdelegate().previousIndex();
    }

    public void set(Object element)
    {
        _mthdelegate().set(element);
    }

    protected volatile Iterator _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
