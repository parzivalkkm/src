// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableDoubleShortMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.iterator.TDoubleShortIterator;
import gnu.trove.map.TDoubleShortMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableDoubleShortMap
    implements TDoubleShortMap, Serializable
{

    public TUnmodifiableDoubleShortMap(TDoubleShortMap m)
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

    public boolean containsValue(short val)
    {
        return m.containsValue(val);
    }

    public short get(double key)
    {
        return m.get(key);
    }

    public short put(double key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public short remove(double key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TDoubleShortMap m)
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

    public double getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public short getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TDoubleProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TShortProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TDoubleShortProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TDoubleShortIterator iterator()
    {
        return new TDoubleShortIterator() {

            public double key()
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

            TDoubleShortIterator iter;
            final TUnmodifiableDoubleShortMap this$0;

            
            {
                this$0 = TUnmodifiableDoubleShortMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public short putIfAbsent(double key, short value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TShortFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TDoubleShortProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(double key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(double key, short amount)
    {
        throw new UnsupportedOperationException();
    }

    public short adjustOrPutValue(double key, short adjust_amount, short put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TDoubleShortMap m;
    private transient TDoubleSet keySet;
    private transient TShortCollection values;

}
