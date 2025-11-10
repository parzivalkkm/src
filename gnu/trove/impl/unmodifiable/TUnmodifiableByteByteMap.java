// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableByteByteMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TByteCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TByteByteIterator;
import gnu.trove.map.TByteByteMap;
import gnu.trove.procedure.TByteByteProcedure;
import gnu.trove.procedure.TByteProcedure;
import gnu.trove.set.TByteSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableByteByteMap
    implements TByteByteMap, Serializable
{

    public TUnmodifiableByteByteMap(TByteByteMap m)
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

    public boolean containsValue(byte val)
    {
        return m.containsValue(val);
    }

    public byte get(byte key)
    {
        return m.get(key);
    }

    public byte put(byte key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public byte remove(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TByteByteMap m)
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

    public byte getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TByteByteProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TByteByteIterator iterator()
    {
        return new TByteByteIterator() {

            public byte key()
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

            TByteByteIterator iter;
            final TUnmodifiableByteByteMap this$0;

            
            {
                this$0 = TUnmodifiableByteByteMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public byte putIfAbsent(byte key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TByteFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TByteByteProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(byte key, byte amount)
    {
        throw new UnsupportedOperationException();
    }

    public byte adjustOrPutValue(byte key, byte adjust_amount, byte put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TByteByteMap m;
    private transient TByteSet keySet;
    private transient TByteCollection values;

}
