// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableIntByteMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TByteCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TIntByteIterator;
import gnu.trove.map.TIntByteMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableIntByteMap
    implements TIntByteMap, Serializable
{

    public TUnmodifiableIntByteMap(TIntByteMap m)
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

    public boolean containsKey(int key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(byte val)
    {
        return m.containsValue(val);
    }

    public byte get(int key)
    {
        return m.get(key);
    }

    public byte put(int key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public byte remove(int key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TIntByteMap m)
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

    public TIntSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public int[] keys()
    {
        return m.keys();
    }

    public int[] keys(int array[])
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

    public int getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TIntProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TIntByteProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TIntByteIterator iterator()
    {
        return new TIntByteIterator() {

            public int key()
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

            TIntByteIterator iter;
            final TUnmodifiableIntByteMap this$0;

            
            {
                this$0 = TUnmodifiableIntByteMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public byte putIfAbsent(int key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TByteFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TIntByteProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(int key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(int key, byte amount)
    {
        throw new UnsupportedOperationException();
    }

    public byte adjustOrPutValue(int key, byte adjust_amount, byte put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TIntByteMap m;
    private transient TIntSet keySet;
    private transient TByteCollection values;

}
