// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedCollection.java

package gnu.trove.impl.sync;

import java.io.*;
import java.util.Collection;
import java.util.Iterator;

class SynchronizedCollection
    implements Collection, Serializable
{

    SynchronizedCollection(Collection c, Object mutex)
    {
        this.c = c;
        this.mutex = mutex;
    }

    public int size()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.size();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean isEmpty()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.isEmpty();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean contains(Object o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.contains(o);
        Exception exception;
        exception;
        throw exception;
    }

    public Object[] toArray()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray();
        Exception exception;
        exception;
        throw exception;
    }

    public Object[] toArray(Object a[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray(a);
        Exception exception;
        exception;
        throw exception;
    }

    public Iterator iterator()
    {
        return c.iterator();
    }

    public boolean add(Object e)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.add(e);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean remove(Object o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.remove(o);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsAll(Collection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean addAll(Collection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean removeAll(Collection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean retainAll(Collection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public void clear()
    {
        synchronized(mutex)
        {
            c.clear();
        }
    }

    public String toString()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toString();
        Exception exception;
        exception;
        throw exception;
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        synchronized(mutex)
        {
            s.defaultWriteObject();
        }
    }

    private static final long serialVersionUID = 0x2a61f84d099c99b5L;
    final Collection c;
    final Object mutex;
}
