// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableDoubleDoubleMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.iterator.TDoubleDoubleIterator;
import gnu.trove.map.TDoubleDoubleMap;
import gnu.trove.procedure.TDoubleDoubleProcedure;
import gnu.trove.procedure.TDoubleProcedure;
import gnu.trove.set.TDoubleSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableDoubleDoubleMap
    implements TDoubleDoubleMap, Serializable
{

    public TUnmodifiableDoubleDoubleMap(TDoubleDoubleMap m)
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

    public boolean containsValue(double val)
    {
        return m.containsValue(val);
    }

    public double get(double key)
    {
        return m.get(key);
    }

    public double put(double key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public double remove(double key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TDoubleDoubleMap m)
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

    public double getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public double getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TDoubleProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TDoubleProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TDoubleDoubleProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TDoubleDoubleIterator iterator()
    {
        return new TDoubleDoubleIterator() {

            public double key()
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

            TDoubleDoubleIterator iter;
            final TUnmodifiableDoubleDoubleMap this$0;

            
            {
                this$0 = TUnmodifiableDoubleDoubleMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public double putIfAbsent(double key, double value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TDoubleFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TDoubleDoubleProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(double key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(double key, double amount)
    {
        throw new UnsupportedOperationException();
    }

    public double adjustOrPutValue(double key, double adjust_amount, double put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TDoubleDoubleMap m;
    private transient TDoubleSet keySet;
    private transient TDoubleCollection values;

}
