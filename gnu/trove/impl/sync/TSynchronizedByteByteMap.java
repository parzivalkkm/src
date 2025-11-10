// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedByteByteMap.java

package gnu.trove.impl.sync;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TByteByteIterator;
import gnu.trove.map.TByteByteMap;
import gnu.trove.procedure.TByteByteProcedure;
import gnu.trove.procedure.TByteProcedure;
import gnu.trove.set.TByteSet;
import java.io.*;
import java.util.Map;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedByteSet, TSynchronizedByteCollection

public class TSynchronizedByteByteMap
    implements TByteByteMap, Serializable
{

    public TSynchronizedByteByteMap(TByteByteMap m)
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

    public TSynchronizedByteByteMap(TByteByteMap m, Object mutex)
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

    public boolean containsKey(byte key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.containsKey(key);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean containsValue(byte value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.containsValue(value);
        Exception exception;
        exception;
        throw exception;
    }

    public byte get(byte key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.get(key);
        Exception exception;
        exception;
        throw exception;
    }

    public byte put(byte key, byte value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.put(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public byte remove(byte key)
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

    public void putAll(TByteByteMap map)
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

    public TByteSet keySet()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(keySet == null)
            keySet = new TSynchronizedByteSet(m.keySet(), mutex);
        return keySet;
        Exception exception;
        exception;
        throw exception;
    }

    public byte[] keys()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.keys();
        Exception exception;
        exception;
        throw exception;
    }

    public byte[] keys(byte array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.keys(array);
        Exception exception;
        exception;
        throw exception;
    }

    public TByteCollection valueCollection()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(values == null)
            values = new TSynchronizedByteCollection(m.valueCollection(), mutex);
        return values;
        Exception exception;
        exception;
        throw exception;
    }

    public byte[] values()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values();
        Exception exception;
        exception;
        throw exception;
    }

    public byte[] values(byte array[])
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.values(array);
        Exception exception;
        exception;
        throw exception;
    }

    public TByteByteIterator iterator()
    {
        return m.iterator();
    }

    public byte getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public byte putIfAbsent(byte key, byte value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.putIfAbsent(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachKey(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachValue(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachEntry(TByteByteProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.forEachEntry(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public void transformValues(TByteFunction function)
    {
        synchronized(mutex)
        {
            m.transformValues(function);
        }
    }

    public boolean retainEntries(TByteByteProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.retainEntries(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean increment(byte key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.increment(key);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean adjustValue(byte key, byte amount)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.adjustValue(key, amount);
        Exception exception;
        exception;
        throw exception;
    }

    public byte adjustOrPutValue(byte key, byte adjust_amount, byte put_amount)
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
    private final TByteByteMap m;
    final Object mutex;
    private transient TByteSet keySet;
    private transient TByteCollection values;
}
