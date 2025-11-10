// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableByteDoubleMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TByteDoubleIterator;
import gnu.trove.map.TByteDoubleMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableByteDoubleMap
    implements TByteDoubleMap, Serializable
{

    public TUnmodifiableByteDoubleMap(TByteDoubleMap m)
    {
        keySet = null;
        values = null;
        if(m == null)
        {
            throw new NullPointerException();
        } else
        {
            this.m = m;
            return;
        }
    }

    public int size()
    {
        return m.size();
    }

    public boolean isEmpty()
    {
        return m.isEmpty();
    }

    public boolean containsKey(byte key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(double val)
    {
        return m.containsValue(val);
    }

    public double get(byte key)
    {
        return m.get(key);
    }

    public double put(byte key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public double remove(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TByteDoubleMap m)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(Map map)
    {
        throw new UnsupportedOperationException();
    }

    public void clear()
    {
        throw new UnsupportedOperationException();
    }

    public TByteSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public byte[] keys()
    {
        return m.keys();
    }

    public byte[] keys(byte array[])
    {
        return m.keys(array);
    }

    public TDoubleCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public double[] values()
    {
        return m.values();
    }

    public double[] values(double array[])
    {
        return m.values(array);
    }

    public boolean equals(Object o)
    {
        return o == this || m.equals(o);
    }

    public int hashCode()
    {
        return m.hashCode();
    }

    public String toString()
    {
        return m.toString();
    }

    public byte getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public double getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TDoubleProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TByteDoubleProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TByteDoubleIterator iterator()
    {
        return new TByteDoubleIterator() {

            public byte key()
            {
                return iter.key();
            }

            public double value()
            {
                return iter.value();
            }

            public void advance()
            {
                iter.advance();
            }

            public boolean hasNext()
            {
                return iter.hasNext();
            }

            public double setValue(double val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TByteDoubleIterator iter;
            final TUnmodifiableByteDoubleMap this$0;

            
            {
                this$0 = TUnmodifiableByteDoubleMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public double putIfAbsent(byte key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TDoubleFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TByteDoubleProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(byte key, double amount)
    {
        throw new UnsupportedOperationException();
    }

    public double adjustOrPutValue(byte key, double adjust_amount, double put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TByteDoubleMap m;
    private transient TByteSet keySet;
    private transient TDoubleCollection values;

}
