// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableLongShortMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TLongShortIterator;
import gnu.trove.map.TLongShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableLongShortMap
    implements TLongShortMap, Serializable
{

    public TUnmodifiableLongShortMap(TLongShortMap m)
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

    public boolean containsKey(long key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(short val)
    {
        return m.containsValue(val);
    }

    public short get(long key)
    {
        return m.get(key);
    }

    public short put(long key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public short remove(long key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TLongShortMap m)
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

    public TLongSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public long[] keys()
    {
        return m.keys();
    }

    public long[] keys(long array[])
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

    public long getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public short getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TLongProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TLongShortProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TLongShortIterator iterator()
    {
        return new TLongShortIterator() {

            public long key()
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

            TLongShortIterator iter;
            final TUnmodifiableLongShortMap this$0;

            
            {
                this$0 = TUnmodifiableLongShortMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public short putIfAbsent(long key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TShortFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TLongShortProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(long key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(long key, short amount)
    {
        throw new UnsupportedOperationException();
    }

    public short adjustOrPutValue(long key, short adjust_amount, short put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TLongShortMap m;
    private transient TLongSet keySet;
    private transient TShortCollection values;

}
