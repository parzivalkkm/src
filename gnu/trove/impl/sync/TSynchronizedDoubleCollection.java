// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedDoubleCollection.java

package gnu.trove.impl.sync;

import gnu.trove.TDoubleCollection;
import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.procedure.TDoubleProcedure;
import java.io.*;
import java.util.Collection;

public class TSynchronizedDoubleCollection
    implements TDoubleCollection, Serializable
{

    public TSynchronizedDoubleCollection(TDoubleCollection c)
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

    public TSynchronizedDoubleCollection(TDoubleCollection c, Object mutex)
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

    public boolean contains(double o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.contains(o);
        Exception exception;
        exception;
        throw exception;
    }

    public double[] toArray()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray();
        Exception exception;
        exception;
        throw exception;
    }

    public double[] toArray(double a[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray(a);
        Exception exception;
        exception;
        throw exception;
    }

    public TDoubleIterator iterator()
    {
        return c.iterator();
    }

    public boolean add(double e)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.add(e);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean remove(double o)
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

    public boolean containsAll(TDoubleCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsAll(double array[])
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

    public boolean addAll(TDoubleCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean addAll(double array[])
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

    public boolean removeAll(TDoubleCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean removeAll(double array[])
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

    public boolean retainAll(TDoubleCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean retainAll(double array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(array);
        Exception exception;
        exception;
        throw exception;
    }

    public double getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TDoubleProcedure procedure)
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
    final TDoubleCollection c;
    final Object mutex;
}
