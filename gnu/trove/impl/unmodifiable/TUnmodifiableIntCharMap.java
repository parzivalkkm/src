// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableIntCharMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCharCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TIntCharIterator;
import gnu.trove.map.TIntCharMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TIntSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableIntCharMap
    implements TIntCharMap, Serializable
{

    public TUnmodifiableIntCharMap(TIntCharMap m)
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

    public boolean containsValue(char val)
    {
        return m.containsValue(val);
    }

    public char get(int key)
    {
        return m.get(key);
    }

    public char put(int key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public char remove(int key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TIntCharMap m)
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

    public int getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public char getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TIntProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TCharProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TIntCharProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TIntCharIterator iterator()
    {
        return new TIntCharIterator() {

            public int key()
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

            TIntCharIterator iter;
            final TUnmodifiableIntCharMap this$0;

            
            {
                this$0 = TUnmodifiableIntCharMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public char putIfAbsent(int key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TCharFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TIntCharProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(int key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(int key, char amount)
    {
        throw new UnsupportedOperationException();
    }

    public char adjustOrPutValue(int key, char adjust_amount, char put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TIntCharMap m;
    private transient TIntSet keySet;
    private transient TCharCollection values;

}
