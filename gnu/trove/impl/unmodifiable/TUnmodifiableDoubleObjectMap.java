// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableDoubleObjectMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TDoubleObjectIterator;
import gnu.trove.map.TDoubleObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TDoubleSet;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableDoubleObjectMap
    implements TDoubleObjectMap, Serializable
{

    public TUnmodifiableDoubleObjectMap(TDoubleObjectMap m)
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

    public boolean containsValue(Object val)
    {
        return m.containsValue(val);
    }

    public Object get(double key)
    {
        return m.get(key);
    }

    public Object put(double key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public Object remove(double key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TDoubleObjectMap m)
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

    public Collection valueCollection()
    {
        if(values == null)
            values = Collections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public Object[] values()
    {
        return m.values();
    }

    public Object[] values(Object array[])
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

    public boolean forEachKey(TDoubleProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TDoubleObjectProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TDoubleObjectIterator iterator()
    {
        return new TDoubleObjectIterator() {

            public double key()
            {
                return iter.key();
            }

            public Object value()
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

            public Object setValue(Object val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TDoubleObjectIterator iter;
            final TUnmodifiableDoubleObjectMap this$0;

            
            {
                this$0 = TUnmodifiableDoubleObjectMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public Object putIfAbsent(double key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TObjectFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TDoubleObjectProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TDoubleObjectMap m;
    private transient TDoubleSet keySet;
    private transient Collection values;

}
