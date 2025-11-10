// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableObjectFloatMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TObjectFloatIterator;
import gnu.trove.map.TObjectFloatMap;
import gnu.trove.procedure.*;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableObjectFloatMap
    implements TObjectFloatMap, Serializable
{

    public TUnmodifiableObjectFloatMap(TObjectFloatMap m)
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

    public boolean containsValue(float val)
    {
        return m.containsValue(val);
    }

    public float get(Object key)
    {
        return m.get(key);
    }

    public float put(Object key, float value)
    {
        throw new UnsupportedOperationException();
    }

    public float remove(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TObjectFloatMap m)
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

    public TFloatCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public float[] values()
    {
        return m.values();
    }

    public float[] values(float array[])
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

    public float getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TFloatProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TObjectFloatProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TObjectFloatIterator iterator()
    {
        return new TObjectFloatIterator() {

            public Object key()
            {
                return iter.key();
            }

            public float value()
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

            public float setValue(float val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TObjectFloatIterator iter;
            final TUnmodifiableObjectFloatMap this$0;

            
            {
                this$0 = TUnmodifiableObjectFloatMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public float putIfAbsent(Object key, float value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TFloatFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TObjectFloatProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(Object key, float amount)
    {
        throw new UnsupportedOperationException();
    }

    public float adjustOrPutValue(Object key, float adjust_amount, float put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TObjectFloatMap m;
    private transient Set keySet;
    private transient TFloatCollection values;

}
