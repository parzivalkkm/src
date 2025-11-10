// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedDoubleLongMap.java

package gnu.trove.impl.sync;

import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TDoubleLongIterator;
import gnu.trove.map.TDoubleLongMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.io.*;
import java.util.Map;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedDoubleSet, TSynchronizedLongCollection

public class TSynchronizedDoubleLongMap
    implements TDoubleLongMap, Serializable
{

    public TSynchronizedDoubleLongMap(TDoubleLongMap m)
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

    public TSynchronizedDoubleLongMap(TDoubleLongMap m, Object mutex)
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

    public boolean containsValue(long value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.containsValue(value);
        Exception exception;
        exception;
        throw exception;
    }

    public long get(double key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.get(key);
        Exception exception;
        exception;
        throw exception;
    }

    public long put(double key, long value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.put(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public long remove(double key)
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

    public void putAll(TDoubleLongMap map)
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

    public TLongCollection valueCollection()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(values == null)
            values = new TSynchronizedLongCollection(m.valueCollection(), mutex);
        return values;
        Exception exception;
        exception;
        throw exception;
    }

    public long[] values()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values();
        Exception exception;
        exception;
        throw exception;
    }

    public long[] values(long array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values(array);
        Exception exception;
        exception;
        throw exception;
    }

    public TDoubleLongIterator iterator()
    {
        return m.iterator();
    }

    public double getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public long getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public long putIfAbsent(double key, long value)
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

    public boolean forEachValue(TLongProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachValue(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachEntry(TDoubleLongProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachEntry(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public void transformValues(TLongFunction function)
    {
        synchronized(mutex)
        {
            m.transformValues(function);
        }
    }

    public boolean retainEntries(TDoubleLongProcedure procedure)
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

    public boolean adjustValue(double key, long amount)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.adjustValue(key, amount);
        Exception exception;
        exception;
        throw exception;
    }

    public long adjustOrPutValue(double key, long adjust_amount, long put_amount)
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
    private final TDoubleLongMap m;
    final Object mutex;
    private transient TDoubleSet keySet;
    private transient TLongCollection values;
}
