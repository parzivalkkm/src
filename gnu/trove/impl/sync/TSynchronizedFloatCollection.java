// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedFloatCollection.java

package gnu.trove.impl.sync;

import gnu.trove.TFloatCollection;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.procedure.TFloatProcedure;
import java.io.*;
import java.util.Collection;

public class TSynchronizedFloatCollection
    implements TFloatCollection, Serializable
{

    public TSynchronizedFloatCollection(TFloatCollection c)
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

    public TSynchronizedFloatCollection(TFloatCollection c, Object mutex)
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

    public boolean contains(float o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.contains(o);
        Exception exception;
        exception;
        throw exception;
    }

    public float[] toArray()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray();
        Exception exception;
        exception;
        throw exception;
    }

    public float[] toArray(float a[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.toArray(a);
        Exception exception;
        exception;
        throw exception;
    }

    public TFloatIterator iterator()
    {
        return c.iterator();
    }

    public boolean add(float e)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.add(e);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean remove(float o)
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

    public boolean containsAll(TFloatCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.containsAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsAll(float array[])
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

    public boolean addAll(TFloatCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.addAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean addAll(float array[])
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

    public boolean removeAll(TFloatCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.removeAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean removeAll(float array[])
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

    public boolean retainAll(TFloatCollection coll)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(coll);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean retainAll(float array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.retainAll(array);
        Exception exception;
        exception;
        throw exception;
    }

    public float getNoEntryValue()
    {
        return c.getNoEntryValue();
    }

    public boolean forEach(TFloatProcedure procedure)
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
    final TFloatCollection c;
    final Object mutex;
}
