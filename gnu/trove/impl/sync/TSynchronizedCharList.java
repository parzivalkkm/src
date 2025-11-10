// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedCharList.java

package gnu.trove.impl.sync;

import gnu.trove.function.TCharFunction;
import gnu.trove.list.TCharList;
import gnu.trove.procedure.TCharProcedure;
import java.util.Random;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedCharCollection, TSynchronizedRandomAccessCharList

public class TSynchronizedCharList extends TSynchronizedCharCollection
    implements TCharList
{

    public TSynchronizedCharList(TCharList list)
    {
        super(list);
        this.list = list;
    }

    public TSynchronizedCharList(TCharList list, Object mutex)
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

    public char get(int index)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.get(index);
        Exception exception;
        exception;
        throw exception;
    }

    public char set(int index, char element)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.set(index, element);
        Exception exception;
        exception;
        throw exception;
    }

    public void set(int offset, char values[])
    {
        synchronized(mutex)
        {
            list.set(offset, values);
        }
    }

    public void set(int offset, char values[], int valOffset, int length)
    {
        synchronized(mutex)
        {
            list.set(offset, values, valOffset, length);
        }
    }

    public char replace(int offset, char val)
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

    public char removeAt(int offset)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.removeAt(offset);
        Exception exception;
        exception;
        throw exception;
    }

    public void add(char vals[])
    {
        synchronized(mutex)
        {
            list.add(vals);
        }
    }

    public void add(char vals[], int offset, int length)
    {
        synchronized(mutex)
        {
            list.add(vals, offset, length);
        }
    }

    public void insert(int offset, char value)
    {
        synchronized(mutex)
        {
            list.insert(offset, value);
        }
    }

    public void insert(int offset, char values[])
    {
        synchronized(mutex)
        {
            list.insert(offset, values);
        }
    }

    public void insert(int offset, char values[], int valOffset, int len)
    {
        synchronized(mutex)
        {
            list.insert(offset, values, valOffset, len);
        }
    }

    public int indexOf(char o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.indexOf(o);
        Exception exception;
        exception;
        throw exception;
    }

    public int lastIndexOf(char o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.lastIndexOf(o);
        Exception exception;
        exception;
        throw exception;
    }

    public TCharList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedCharList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    public char[] toArray(int offset, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(offset, len);
        Exception exception;
        exception;
        throw exception;
    }

    public char[] toArray(char dest[], int offset, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(dest, offset, len);
        Exception exception;
        exception;
        throw exception;
    }

    public char[] toArray(char dest[], int source_pos, int dest_pos, int len)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.toArray(dest, source_pos, dest_pos, len);
        Exception exception;
        exception;
        throw exception;
    }

    public int indexOf(int offset, char value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.indexOf(offset, value);
        Exception exception;
        exception;
        throw exception;
    }

    public int lastIndexOf(int offset, char value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.lastIndexOf(offset, value);
        Exception exception;
        exception;
        throw exception;
    }

    public void fill(char val)
    {
        synchronized(mutex)
        {
            list.fill(val);
        }
    }

    public void fill(int fromIndex, int toIndex, char val)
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

    public int binarySearch(char value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.binarySearch(value);
        Exception exception;
        exception;
        throw exception;
    }

    public int binarySearch(char value, int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.binarySearch(value, fromIndex, toIndex);
        Exception exception;
        exception;
        throw exception;
    }

    public TCharList grep(TCharProcedure condition)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.grep(condition);
        Exception exception;
        exception;
        throw exception;
    }

    public TCharList inverseGrep(TCharProcedure condition)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.inverseGrep(condition);
        Exception exception;
        exception;
        throw exception;
    }

    public char max()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.max();
        Exception exception;
        exception;
        throw exception;
    }

    public char min()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.min();
        Exception exception;
        exception;
        throw exception;
    }

    public char sum()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.sum();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachDescending(TCharProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return list.forEachDescending(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public void transformValues(TCharFunction function)
    {
        synchronized(mutex)
        {
            list.transformValues(function);
        }
    }

    private Object readResolve()
    {
        return (list instanceof RandomAccess) ? new TSynchronizedRandomAccessCharList(list) : this;
    }

    static final long serialVersionUID = 0x9463efe38344107cL;
    final TCharList list;
}
