// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultEntry.scala

package scala.collection.mutable;

import scala.Serializable;

// Referenced classes of package scala.collection.mutable:
//            HashEntry, StringBuilder

public final class DefaultEntry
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

    public String toString()
    {
        return chainString();
    }

    public String chainString()
    {
        return (new StringBuilder()).append("(kv: ").append(key()).append(", ").append(value()).append(")").append(next() != null ? ((Object) ((new StringBuilder()).append(" -> ").append(((DefaultEntry)next()).toString()).toString())) : "").toString();
    }

    public DefaultEntry(Object key, Object value)
    {
        this.key = key;
        this.value = value;
        super();
        HashEntry.class.$init$(this);
    }

    private final Object key;
    private Object value;
    private Object next;
}
