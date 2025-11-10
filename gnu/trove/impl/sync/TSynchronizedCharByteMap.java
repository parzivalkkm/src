// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedCharByteMap.java

package gnu.trove.impl.sync;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TCharByteIterator;
import gnu.trove.map.TCharByteMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.io.*;
import java.util.Map;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedCharSet, TSynchronizedByteCollection

public class TSynchronizedCharByteMap
    implements TCharByteMap, Serializable
{

    public TSynchronizedCharByteMap(TCharByteMap m)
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

    public TSynchronizedCharByteMap(TCharByteMap m, Object mutex)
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

    public boolean containsKey(char key)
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

    public byte get(char key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.get(key);
        Exception exception;
        exception;
        throw exception;
    }

    public byte put(char key, byte value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.put(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public byte remove(char key)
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

    public void putAll(TCharByteMap map)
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

    public TCharSet keySet()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        if(keySet == null)
            keySet = new TSynchronizedCharSet(m.keySet(), mutex);
        return keySet;
        Exception exception;
        exception;
        throw exception;
    }

    public char[] keys()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.keys();
        Exception exception;
        exception;
        throw exception;
    }

    public char[] keys(char array[])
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

    public TCharByteIterator iterator()
    {
        return m.iterator();
    }

    public char getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public byte putIfAbsent(char key, byte value)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.putIfAbsent(key, value);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean forEachKey(TCharProcedure procedure)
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

    public boolean forEachEntry(TCharByteProcedure procedure)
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

    public boolean retainEntries(TCharByteProcedure procedure)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.retainEntries(procedure);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean increment(char key)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.increment(key);
        Exception exception;
        exception;
        throw exception;
    }

    public boolean adjustValue(char key, byte amount)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return m.adjustValue(key, amount);
        Exception exception;
        exception;
        throw exception;
    }

    public byte adjustOrPutValue(char key, byte adjust_amount, byte put_amount)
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
    private final TCharByteMap m;
    final Object mutex;
    private transient TCharSet keySet;
    private transient TByteCollection values;
}
