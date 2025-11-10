// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableShortIntMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.iterator.TShortIntIterator;
import gnu.trove.map.TShortIntMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TShortSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableShortIntMap
    implements TShortIntMap, Serializable
{

    public TUnmodifiableShortIntMap(TShortIntMap m)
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

    public boolean containsKey(short key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(int val)
    {
        return m.containsValue(val);
    }

    public int get(short key)
    {
        return m.get(key);
    }

    public int put(short key, int value)
    {
        throw new UnsupportedOperationException();
    }

    public int remove(short key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TShortIntMap m)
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

    public TShortSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public short[] keys()
    {
        return m.keys();
    }

    public short[] keys(short array[])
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

    public short getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public int getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TShortProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TIntProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TShortIntProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TShortIntIterator iterator()
    {
        return new TShortIntIterator() {

            public short key()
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

            TShortIntIterator iter;
            final TUnmodifiableShortIntMap this$0;

            
            {
                this$0 = TUnmodifiableShortIntMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public int putIfAbsent(short key, int value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TIntFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TShortIntProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(short key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(short key, int amount)
    {
        throw new UnsupportedOperationException();
    }

    public int adjustOrPutValue(short key, int adjust_amount, int put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TShortIntMap m;
    private transient TShortSet keySet;
    private transient TIntCollection values;

}
