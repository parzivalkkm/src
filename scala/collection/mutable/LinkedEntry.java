// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedEntry.scala

package scala.collection.mutable;

import scala.Serializable;

// Referenced classes of package scala.collection.mutable:
//            HashEntry

public final class LinkedEntry
    implements HashEntry, Serializable
{

    public Object next()
    {
        return next;
    }

    public void next_$eq(Object x$1)
    {
        next = x$1;
    }

    public Object key()
    {
        return key;
    }

    public Object value()
    {
        return value;
    }

    public void value_$eq(Object x$1)
    {
        value = x$1;
    }

    public LinkedEntry earlier()
    {
        return earlier;
    }

    public void earlier_$eq(LinkedEntry x$1)
    {
        earlier = x$1;
    }

    public LinkedEntry later()
    {
        return later;
    }

    public void later_$eq(LinkedEntry x$1)
    {
        later = x$1;
    }

    public LinkedEntry(Object key, Object value)
    {
        this.key = key;
        this.value = value;
        super();
        HashEntry.class.$init$(this);
        earlier = null;
        later = null;
    }

    private final Object key;
    private Object value;
    private LinkedEntry earlier;
    private LinkedEntry later;
    private Object next;
}
