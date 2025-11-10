// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingQueue.java

package com.google.common.collect;

import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingCollection

public abstract class ForwardingQueue extends ForwardingCollection
    implements Queue
{

    protected ForwardingQueue()
    {
    }

    protected abstract Queue _mthdelegate();

    public boolean offer(Object o)
    {
        return _mthdelegate().offer(o);
    }

    public Object poll()
    {
        return _mthdelegate().poll();
    }

    public Object remove()
    {
        return _mthdelegate().remove();
    }

    public Object peek()
    {
        return _mthdelegate().peek();
    }

    public Object element()
    {
        return _mthdelegate().element();
    }

    protected boolean standardOffer(Object e)
    {
        try
        {
            return add(e);
        }
        catch(IllegalStateException caught)
        {
            return false;
        }
    }

    protected Object standardPeek()
    {
        try
        {
            return element();
        }
        catch(NoSuchElementException caught)
        {
            return null;
        }
    }

    protected Object standardPoll()
    {
        try
        {
            return remove();
        }
        catch(NoSuchElementException caught)
        {
            return null;
        }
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
