// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedDoubleIntMap.java

package gnu.trove.impl.sync;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TDoubleIntIterator;
import gnu.trove.map.TDoubleIntMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.io.*;
import java.util.Map;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedDoubleSet, TSynchronizedIntCollection

public class TSynchronizedDoubleIntMap
    implements TDoubleIntMap, Serializable
{

    public TSynchronizedDoubleIntMap(TDoubleIntMap m)
    {
        keySet = null;
        values = null;
        if(m == null)
        {
            throw new NullPointerException();
        } else
        {
            this.m = m;
            mutex = this;
            return;
        }
    }

    public TSynchronizedDoubleIntMap(TDoubleIntMap m, Object mutex)
    {
        keySet = null;
        values = null;
        this.m = m;
        this.mutex = mutex;
    }

    public int size()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.size();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean isEmpty()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.isEmpty();
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsKey(double key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.containsKey(key);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsValue(int value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.containsValue(value);
        Exception exception;
        exception;
        throw exception;
    }

    public int get(double key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.get(key);
        Exception exception;
        exception;
        throw exception;
    }

    public int put(double key, int value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.put(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public int remove(double key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.remove(key);
        Exception exception;
        exception;
        throw exception;
    }

    public void putAll(Map map)
    {
        synchronized(mutex)
        {
            m.putAll(map);
        }
    }

    public void putAll(TDoubleIntMap map)
    {
        synchronized(mutex)
        {
            m.putAll(map);
        }
    }

    public void clear()
    {
        synchronized(mutex)
        {
            m.clear();
        }
    }

    public TDoubleSet keySet()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(keySet == null)
            keySet = new TSynchronizedDoubleSet(m.keySet(), mutex);
        return keySet;
        Exception exception;
        exception;
        throw exception;
    }

    public double[] keys()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.keys();
        Exception exception;
        exception;
        throw exception;
    }

    public double[] keys(double array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.keys(array);
        Exception exception;
        exception;
        throw exception;
    }

    public TIntCollection valueCollection()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(values == null)
            values = new TSynchronizedIntCollection(m.valueCollection(), mutex);
        return values;
        Exception exception;
        exception;
        throw exception;
    }

    public int[] values()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values();
        Exception exception;
        exception;
        throw exception;
    }

    public int[] values(int array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values(array);
        Exception exception;
        exception;
        throw exception;
    }

    public TDoubleIntIterator iterator()
    {
        return m.iterator();
    }

    public double getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public int getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public int putIfAbsent(double key, int value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.putIfAbsent(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachKey(TDoubleProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachKey(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachValue(TIntProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachValue(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachEntry(TDoubleIntProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachEntry(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public void transformValues(TIntFunction function)
    {
        synchronized(mutex)
        {
            m.transformValues(function);
        }
    }

    public boolean retainEntries(TDoubleIntProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.retainEntries(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean increment(double key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.increment(key);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean adjustValue(double key, int amount)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.adjustValue(key, amount);
        Exception exception;
        exception;
        throw exception;
    }

    public int adjustOrPutValue(double key, int adjust_amount, int put_amount)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.adjustOrPutValue(key, adjust_amount, put_amount);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean equals(Object o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.equals(o);
        Exception exception;
        exception;
        throw exception;
    }

    public int hashCode()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.hashCode();
        Exception exception;
        exception;
        throw exception;
    }

    public String toString()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.toString();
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

    private static final long serialVersionUID = 0x1b73f9094b4b397bL;
    private final TDoubleIntMap m;
    final Object mutex;
    private transient TDoubleSet keySet;
    private transient TIntCollection values;
}
