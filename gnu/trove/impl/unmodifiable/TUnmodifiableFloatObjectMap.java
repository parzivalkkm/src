// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableFloatObjectMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TFloatObjectIterator;
import gnu.trove.map.TFloatObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TFloatSet;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableFloatObjectMap
    implements TFloatObjectMap, Serializable
{

    public TUnmodifiableFloatObjectMap(TFloatObjectMap m)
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

    public boolean containsValue(Object val)
    {
        return m.containsValue(val);
    }

    public Object get(float key)
    {
        return m.get(key);
    }

    public Object put(float key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public Object remove(float key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TFloatObjectMap m)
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

    public float getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public boolean forEachKey(TFloatProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TFloatObjectProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TFloatObjectIterator iterator()
    {
        return new TFloatObjectIterator() {

            public float key()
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

            TFloatObjectIterator iter;
            final TUnmodifiableFloatObjectMap this$0;

            
            {
                this$0 = TUnmodifiableFloatObjectMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public Object putIfAbsent(float key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TObjectFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TFloatObjectProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TFloatObjectMap m;
    private transient TFloatSet keySet;
    private transient Collection values;

}
