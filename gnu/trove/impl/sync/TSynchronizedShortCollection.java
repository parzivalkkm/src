// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedShortCollection.java

package gnu.trove.impl.sync;

import gnu.trove.TShortCollection;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.procedure.TShortProcedure;
import java.io.*;
import java.util.Collection;

public class TSynchronizedShortCollection
    implements TShortCollection, Serializable
{

    public TSynchronizedShortCollection(TShortCollection c)
    {
        if(c == null)
        {
            throw new NullPointerException();
        } else
        {
            this.c = c;
            mutex = this;
            return;
        }
    }

    public TSynchronizedShortCollection(TShortCollection c, Object mutex)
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

    public boolean contains(short o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.contains(o);
        Exception exception;
        exception;
        throw exception;
    }

    public short[] toArray()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray();
        Exception exception;
        exception;
        throw exception;
    }

    public short[] toArray(short a[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray(a);
        Exception exception;
        exception;
        throw exception;
    }

    public TShortIterator iterator()
    {
        return c.iterator();
    }

    public boolean add(short e)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.add(e);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean remove(short o)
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

    public boolean containsAll(TShortCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsAll(short array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(array);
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

    public boolean addAll(TShortCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean addAll(short array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(array);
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

    public boolean removeAll(TShortCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean removeAll(short array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(array);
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

    public boolean retainAll(TShortCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean retainAll(short array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(array);
        Exception exception;
        exception;
        throw exception;
    }

    public short getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TShortProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.forEach(procedure);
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
    final TShortCollection c;
    final Object mutex;
}
