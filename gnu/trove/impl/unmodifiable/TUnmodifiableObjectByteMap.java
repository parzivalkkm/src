// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableObjectByteMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TByteCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TObjectByteIterator;
import gnu.trove.map.TObjectByteMap;
import gnu.trove.procedure.*;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableObjectByteMap
    implements TObjectByteMap, Serializable
{

    public TUnmodifiableObjectByteMap(TObjectByteMap m)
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

    public boolean containsKey(Object key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(byte val)
    {
        return m.containsValue(val);
    }

    public byte get(Object key)
    {
        return m.get(key);
    }

    public byte put(Object key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public byte remove(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TObjectByteMap m)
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

    public Set keySet()
    {
        if(keySet == null)
            keySet = Collections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public Object[] keys()
    {
        return m.keys();
    }

    public Object[] keys(Object array[])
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

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TObjectByteProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TObjectByteIterator iterator()
    {
        return new TObjectByteIterator() {

            public Object key()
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

            TObjectByteIterator iter;
            final TUnmodifiableObjectByteMap this$0;

            
            {
                this$0 = TUnmodifiableObjectByteMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public byte putIfAbsent(Object key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TByteFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TObjectByteProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(Object key, byte amount)
    {
        throw new UnsupportedOperationException();
    }

    public byte adjustOrPutValue(Object key, byte adjust_amount, byte put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TObjectByteMap m;
    private transient Set keySet;
    private transient TByteCollection values;

}
