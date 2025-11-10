// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingDeque.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingQueue

public abstract class ForwardingDeque extends ForwardingQueue
    implements Deque
{

    protected ForwardingDeque()
    {
    }

    protected abstract Deque _mthdelegate();

    public void addFirst(Object e)
    {
        _mthdelegate().addFirst(e);
    }

    public void addLast(Object e)
    {
        _mthdelegate().addLast(e);
    }

    public Iterator descendingIterator()
    {
        return _mthdelegate().descendingIterator();
    }

    public Object getFirst()
    {
        return _mthdelegate().getFirst();
    }

    public Object getLast()
    {
        return _mthdelegate().getLast();
    }

    public boolean offerFirst(Object e)
    {
        return _mthdelegate().offerFirst(e);
    }

    public boolean offerLast(Object e)
    {
        return _mthdelegate().offerLast(e);
    }

    public Object peekFirst()
    {
        return _mthdelegate().peekFirst();
    }

    public Object peekLast()
    {
        return _mthdelegate().peekLast();
    }

    public Object pollFirst()
    {
        return _mthdelegate().pollFirst();
    }

    public Object pollLast()
    {
        return _mthdelegate().pollLast();
    }

    public Object pop()
    {
        return _mthdelegate().pop();
    }

    public void push(Object e)
    {
        _mthdelegate().push(e);
    }

    public Object removeFirst()
    {
        return _mthdelegate().removeFirst();
    }

    public Object removeLast()
    {
        return _mthdelegate().removeLast();
    }

    public boolean removeFirstOccurrence(Object o)
    {
        return _mthdelegate().removeFirstOccurrence(o);
    }

    public boolean removeLastOccurrence(Object o)
    {
        return _mthdelegate().removeLastOccurrence(o);
    }

    protected volatile Queue _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Collection _mthdelegate()
    {
        return _mthdelegate();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}
