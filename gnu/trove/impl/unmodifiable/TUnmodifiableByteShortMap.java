// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableByteShortMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TByteShortIterator;
import gnu.trove.map.TByteShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableByteShortMap
    implements TByteShortMap, Serializable
{

    public TUnmodifiableByteShortMap(TByteShortMap m)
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

    public boolean containsValue(short val)
    {
        return m.containsValue(val);
    }

    public short get(byte key)
    {
        return m.get(key);
    }

    public short put(byte key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public short remove(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TByteShortMap m)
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

    public TShortCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public short[] values()
    {
        return m.values();
    }

    public short[] values(short array[])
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

    public short getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TByteShortProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TByteShortIterator iterator()
    {
        return new TByteShortIterator() {

            public byte key()
            {
                return iter.key();
            }

            public short value()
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

            public short setValue(short val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TByteShortIterator iter;
            final TUnmodifiableByteShortMap this$0;

            
            {
                this$0 = TUnmodifiableByteShortMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public short putIfAbsent(byte key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TShortFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TByteShortProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(byte key, short amount)
    {
        throw new UnsupportedOperationException();
    }

    public short adjustOrPutValue(byte key, short adjust_amount, short put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TByteShortMap m;
    private transient TByteSet keySet;
    private transient TShortCollection values;

}
