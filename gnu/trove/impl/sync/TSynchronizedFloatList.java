// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedFloatList.java

package gnu.trove.impl.sync;

import gnu.trove.function.TFloatFunction;
import gnu.trove.list.TFloatList;
import gnu.trove.procedure.TFloatProcedure;
import java.util.Random;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedFloatCollection, TSynchronizedRandomAccessFloatList

public class TSynchronizedFloatList extends TSynchronizedFloatCollection
    implements TFloatList
{

    public TSynchronizedFloatList(TFloatList list)
    {
        super(list);
        this.list = list;
    }

    public TSynchronizedFloatList(TFloatList list, Object mutex)
    {
        super(list, mutex);
        this.list = list;
    }

    public boolean equals(Object o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.equals(o);
        Exception exception;
        exception;
        throw exception;
    }

    public int hashCode()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.hashCode();
        Exception exception;
        exception;
        throw exception;
    }

    public float get(int index)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.get(index);
        Exception exception;
        exception;
        throw exception;
    }

    public float set(int index, float element)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.set(index, element);
        Exception exception;
        exception;
        throw exception;
    }

    public void set(int offset, float values[])
    {
        synchronized(mutex)
        {
            list.set(offset, values);
        }
    }

    public void set(int offset, float values[], int valOffset, int length)
    {
        synchronized(mutex)
        {
            list.set(offset, values, valOffset, length);
        }
    }

    public float replace(int offset, float val)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.replace(offset, val);
        Exception exception;
        exception;
        throw exception;
    }

    public void remove(int offset, int length)
    {
        synchronized(mutex)
        {
            list.remove(offset, length);
        }
    }

    public float removeAt(int offset)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.removeAt(offset);
        Exception exception;
        exception;
        throw exception;
    }

    public void add(float vals[])
    {
        synchronized(mutex)
        {
            list.add(vals);
        }
    }

    public void add(float vals[], int offset, int length)
    {
        synchronized(mutex)
        {
            list.add(vals, offset, length);
        }
    }

    public void insert(int offset, float value)
    {
        synchronized(mutex)
        {
            list.insert(offset, value);
        }
    }

    public void insert(int offset, float values[])
    {
        synchronized(mutex)
        {
            list.insert(offset, values);
        }
    }

    public void insert(int offset, float values[], int valOffset, int len)
    {
        synchronized(mutex)
        {
            list.insert(offset, values, valOffset, len);
        }
    }

    public int indexOf(float o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.indexOf(o);
        Exception exception;
        exception;
        throw exception;
    }

    public int lastIndexOf(float o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.lastIndexOf(o);
        Exception exception;
        exception;
        throw exception;
    }

    public TFloatList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedFloatList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    public float[] toArray(int offset, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(offset, len);
        Exception exception;
        exception;
        throw exception;
    }

    public float[] toArray(float dest[], int offset, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(dest, offset, len);
        Exception exception;
        exception;
        throw exception;
    }

    public float[] toArray(float dest[], int source_pos, int dest_pos, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(dest, source_pos, dest_pos, len);
        Exception exception;
        exception;
        throw exception;
    }

    public int indexOf(int offset, float value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.indexOf(offset, value);
        Exception exception;
        exception;
        throw exception;
    }

    public int lastIndexOf(int offset, float value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.lastIndexOf(offset, value);
        Exception exception;
        exception;
        throw exception;
    }

    public void fill(float val)
    {
        synchronized(mutex)
        {
            list.fill(val);
        }
    }

    public void fill(int fromIndex, int toIndex, float val)
    {
        synchronized(mutex)
        {
            list.fill(fromIndex, toIndex, val);
        }
    }

    public void reverse()
    {
        synchronized(mutex)
        {
            list.reverse();
        }
    }

    public void reverse(int from, int to)
    {
        synchronized(mutex)
        {
            list.reverse(from, to);
        }
    }

    public void shuffle(Random rand)
    {
        synchronized(mutex)
        {
            list.shuffle(rand);
        }
    }

    public void sort()
    {
        synchronized(mutex)
        {
            list.sort();
        }
    }

    public void sort(int fromIndex, int toIndex)
    {
        synchronized(mutex)
        {
            list.sort(fromIndex, toIndex);
        }
    }

    public int binarySearch(float value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.binarySearch(value);
        Exception exception;
        exception;
        throw exception;
    }

    public int binarySearch(float value, int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.binarySearch(value, fromIndex, toIndex);
        Exception exception;
        exception;
        throw exception;
    }

    public TFloatList grep(TFloatProcedure condition)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.grep(condition);
        Exception exception;
        exception;
        throw exception;
    }

    public TFloatList inverseGrep(TFloatProcedure condition)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.inverseGrep(condition);
        Exception exception;
        exception;
        throw exception;
    }

    public float max()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.max();
        Exception exception;
        exception;
        throw exception;
    }

    public float min()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.min();
        Exception exception;
        exception;
        throw exception;
    }

    public float sum()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.sum();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachDescending(TFloatProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.forEachDescending(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public void transformValues(TFloatFunction function)
    {
        synchronized(mutex)
        {
            list.transformValues(function);
        }
    }

    private Object readResolve()
    {
        return (list instanceof RandomAccess) ? new TSynchronizedRandomAccessFloatList(list) : this;
    }

    static final long serialVersionUID = 0x9463efe38344107cL;
    final TFloatList list;
}
