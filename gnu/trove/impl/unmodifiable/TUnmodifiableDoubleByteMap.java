// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableDoubleByteMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TByteCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TDoubleByteIterator;
import gnu.trove.map.TDoubleByteMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableDoubleByteMap
    implements TDoubleByteMap, Serializable
{

    public TUnmodifiableDoubleByteMap(TDoubleByteMap m)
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

    public boolean containsKey(double key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(byte val)
    {
        return m.containsValue(val);
    }

    public byte get(double key)
    {
        return m.get(key);
    }

    public byte put(double key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public byte remove(double key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TDoubleByteMap m)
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

    public TDoubleSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public double[] keys()
    {
        return m.keys();
    }

    public double[] keys(double array[])
    {
        return m.keys(array);
    }

    public TByteCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public byte[] values()
    {
        return m.values();
    }

    public byte[] values(byte array[])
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

    public double getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TDoubleProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TDoubleByteProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TDoubleByteIterator iterator()
    {
        return new TDoubleByteIterator() {

            public double key()
            {
                return iter.key();
            }

            public byte value()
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

            public byte setValue(byte val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TDoubleByteIterator iter;
            final TUnmodifiableDoubleByteMap this$0;

            
            {
                this$0 = TUnmodifiableDoubleByteMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public byte putIfAbsent(double key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TByteFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TDoubleByteProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(double key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(double key, byte amount)
    {
        throw new UnsupportedOperationException();
    }

    public byte adjustOrPutValue(double key, byte adjust_amount, byte put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TDoubleByteMap m;
    private transient TDoubleSet keySet;
    private transient TByteCollection values;

}
