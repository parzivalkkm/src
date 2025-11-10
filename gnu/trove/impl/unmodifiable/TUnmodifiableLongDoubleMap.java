// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableLongDoubleMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TLongDoubleIterator;
import gnu.trove.map.TLongDoubleMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TLongSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableLongDoubleMap
    implements TLongDoubleMap, Serializable
{

    public TUnmodifiableLongDoubleMap(TLongDoubleMap m)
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

    public boolean containsValue(double val)
    {
        return m.containsValue(val);
    }

    public double get(long key)
    {
        return m.get(key);
    }

    public double put(long key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public double remove(long key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TLongDoubleMap m)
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

    public TDoubleCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public double[] values()
    {
        return m.values();
    }

    public double[] values(double array[])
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

    public double getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TLongProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TDoubleProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TLongDoubleProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TLongDoubleIterator iterator()
    {
        return new TLongDoubleIterator() {

            public long key()
            {
                return iter.key();
            }

            public double value()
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

            public double setValue(double val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TLongDoubleIterator iter;
            final TUnmodifiableLongDoubleMap this$0;

            
            {
                this$0 = TUnmodifiableLongDoubleMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public double putIfAbsent(long key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TDoubleFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TLongDoubleProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(long key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(long key, double amount)
    {
        throw new UnsupportedOperationException();
    }

    public double adjustOrPutValue(long key, double adjust_amount, double put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TLongDoubleMap m;
    private transient TLongSet keySet;
    private transient TDoubleCollection values;

}
