// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableObjectCharMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCharCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TObjectCharIterator;
import gnu.trove.map.TObjectCharMap;
import gnu.trove.procedure.*;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableObjectCharMap
    implements TObjectCharMap, Serializable
{

    public TUnmodifiableObjectCharMap(TObjectCharMap m)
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

    public boolean containsValue(char val)
    {
        return m.containsValue(val);
    }

    public char get(Object key)
    {
        return m.get(key);
    }

    public char put(Object key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public char remove(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TObjectCharMap m)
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

    public TCharCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public char[] values()
    {
        return m.values();
    }

    public char[] values(char array[])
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

    public char getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TObjectProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TCharProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TObjectCharProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TObjectCharIterator iterator()
    {
        return new TObjectCharIterator() {

            public Object key()
            {
                return iter.key();
            }

            public char value()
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

            public char setValue(char val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TObjectCharIterator iter;
            final TUnmodifiableObjectCharMap this$0;

            
            {
                this$0 = TUnmodifiableObjectCharMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public char putIfAbsent(Object key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TCharFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TObjectCharProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(Object key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(Object key, char amount)
    {
        throw new UnsupportedOperationException();
    }

    public char adjustOrPutValue(Object key, char adjust_amount, char put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TObjectCharMap m;
    private transient Set keySet;
    private transient TCharCollection values;

}
