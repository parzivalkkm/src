// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableShortLongMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TLongCollection;
import gnu.trove.function.TLongFunction;
import gnu.trove.iterator.TShortLongIterator;
import gnu.trove.map.TShortLongMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableShortLongMap
    implements TShortLongMap, Serializable
{

    public TUnmodifiableShortLongMap(TShortLongMap m)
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

    public boolean containsKey(short key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(long val)
    {
        return m.containsValue(val);
    }

    public long get(short key)
    {
        return m.get(key);
    }

    public long put(short key, long value)
    {
        throw new UnsupportedOperationException();
    }

    public long remove(short key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TShortLongMap m)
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

    public TShortSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public short[] keys()
    {
        return m.keys();
    }

    public short[] keys(short array[])
    {
        return m.keys(array);
    }

    public TLongCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public long[] values()
    {
        return m.values();
    }

    public long[] values(long array[])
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

    public short getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public long getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TShortProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TLongProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TShortLongProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TShortLongIterator iterator()
    {
        return new TShortLongIterator() {

            public short key()
            {
                return iter.key();
            }

            public long value()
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

            public long setValue(long val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TShortLongIterator iter;
            final TUnmodifiableShortLongMap this$0;

            
            {
                this$0 = TUnmodifiableShortLongMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public long putIfAbsent(short key, long value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TLongFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TShortLongProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(short key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(short key, long amount)
    {
        throw new UnsupportedOperationException();
    }

    public long adjustOrPutValue(short key, long adjust_amount, long put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TShortLongMap m;
    private transient TShortSet keySet;
    private transient TLongCollection values;

}
