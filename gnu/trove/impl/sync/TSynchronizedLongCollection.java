// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedLongCollection.java

package gnu.trove.impl.sync;

import gnu.trove.TLongCollection;
import gnu.trove.iterator.TLongIterator;
import gnu.trove.procedure.TLongProcedure;
import java.io.*;
import java.util.Collection;

public class TSynchronizedLongCollection
    implements TLongCollection, Serializable
{

    public TSynchronizedLongCollection(TLongCollection c)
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

    public TSynchronizedLongCollection(TLongCollection c, Object mutex)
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

    public boolean contains(long o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.contains(o);
        Exception exception;
        exception;
        throw exception;
    }

    public long[] toArray()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray();
        Exception exception;
        exception;
        throw exception;
    }

    public long[] toArray(long a[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray(a);
        Exception exception;
        exception;
        throw exception;
    }

    public TLongIterator iterator()
    {
        return c.iterator();
    }

    public boolean add(long e)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.add(e);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean remove(long o)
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

    public boolean containsAll(TLongCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsAll(long array[])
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

    public boolean addAll(TLongCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean addAll(long array[])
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

    public boolean removeAll(TLongCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean removeAll(long array[])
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

    public boolean retainAll(TLongCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean retainAll(long array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(array);
        Exception exception;
        exception;
        throw exception;
    }

    public long getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TLongProcedure procedure)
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
    final TLongCollection c;
    final Object mutex;
}
