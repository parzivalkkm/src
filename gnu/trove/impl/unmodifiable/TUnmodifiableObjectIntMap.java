// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableObjectIntMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TObjectIntIterator;
import gnu.trove.map.TObjectIntMap;
import gnu.trove.procedure.*;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableObjectIntMap
    implements TObjectIntMap, Serializable
{

    public TUnmodifiableObjectIntMap(TObjectIntMap m)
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

    public boolean containsValue(int val)
    {
        return m.containsValue(val);
    }

    public int get(Object key)
    {
        return m.get(key);
    }

    public int put(Object key, int value)
    {
        throw new UnsupportedOperationException();
    }

    public int remove(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TObjectIntMap m)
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

    public TIntCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public int[] values()
    {
        return m.values();
    }

    public int[] values(int array[])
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

    public int getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TIntProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TObjectIntProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TObjectIntIterator iterator()
    {
        return new TObjectIntIterator() {

            public Object key()
            {
                return iter.key();
            }

            public int value()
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

            public int setValue(int val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TObjectIntIterator iter;
            final TUnmodifiableObjectIntMap this$0;

            
            {
                this$0 = TUnmodifiableObjectIntMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public int putIfAbsent(Object key, int value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TIntFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TObjectIntProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(Object key, int amount)
    {
        throw new UnsupportedOperationException();
    }

    public int adjustOrPutValue(Object key, int adjust_amount, int put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TObjectIntMap m;
    private transient Set keySet;
    private transient TIntCollection values;

}
