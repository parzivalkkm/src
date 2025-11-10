// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableIntObjectMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TIntObjectIterator;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableIntObjectMap
    implements TIntObjectMap, Serializable
{

    public TUnmodifiableIntObjectMap(TIntObjectMap m)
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

    public boolean containsValue(Object val)
    {
        return m.containsValue(val);
    }

    public Object get(int key)
    {
        return m.get(key);
    }

    public Object put(int key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public Object remove(int key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TIntObjectMap m)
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

    public int getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public boolean forEachKey(TIntProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TIntObjectProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TIntObjectIterator iterator()
    {
        return new TIntObjectIterator() {

            public int key()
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

            TIntObjectIterator iter;
            final TUnmodifiableIntObjectMap this$0;

            
            {
                this$0 = TUnmodifiableIntObjectMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public Object putIfAbsent(int key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TObjectFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TIntObjectProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TIntObjectMap m;
    private transient TIntSet keySet;
    private transient Collection values;

}
