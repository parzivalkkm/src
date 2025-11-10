// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableIntShortMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TIntShortIterator;
import gnu.trove.map.TIntShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableIntShortMap
    implements TIntShortMap, Serializable
{

    public TUnmodifiableIntShortMap(TIntShortMap m)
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

    public boolean containsValue(short val)
    {
        return m.containsValue(val);
    }

    public short get(int key)
    {
        return m.get(key);
    }

    public short put(int key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public short remove(int key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TIntShortMap m)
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

    public int getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public short getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TIntProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TIntShortProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TIntShortIterator iterator()
    {
        return new TIntShortIterator() {

            public int key()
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

            TIntShortIterator iter;
            final TUnmodifiableIntShortMap this$0;

            
            {
                this$0 = TUnmodifiableIntShortMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public short putIfAbsent(int key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TShortFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TIntShortProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(int key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(int key, short amount)
    {
        throw new UnsupportedOperationException();
    }

    public short adjustOrPutValue(int key, short adjust_amount, short put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TIntShortMap m;
    private transient TIntSet keySet;
    private transient TShortCollection values;

}
