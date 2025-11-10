// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableFloatShortMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TFloatShortIterator;
import gnu.trove.map.TFloatShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableFloatShortMap
    implements TFloatShortMap, Serializable
{

    public TUnmodifiableFloatShortMap(TFloatShortMap m)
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

    public boolean containsKey(float key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(short val)
    {
        return m.containsValue(val);
    }

    public short get(float key)
    {
        return m.get(key);
    }

    public short put(float key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public short remove(float key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TFloatShortMap m)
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

    public TFloatSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public float[] keys()
    {
        return m.keys();
    }

    public float[] keys(float array[])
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

    public float getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public short getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TFloatProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TFloatShortProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TFloatShortIterator iterator()
    {
        return new TFloatShortIterator() {

            public float key()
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

            TFloatShortIterator iter;
            final TUnmodifiableFloatShortMap this$0;

            
            {
                this$0 = TUnmodifiableFloatShortMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public short putIfAbsent(float key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TShortFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TFloatShortProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(float key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(float key, short amount)
    {
        throw new UnsupportedOperationException();
    }

    public short adjustOrPutValue(float key, short adjust_amount, short put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TFloatShortMap m;
    private transient TFloatSet keySet;
    private transient TShortCollection values;

}
