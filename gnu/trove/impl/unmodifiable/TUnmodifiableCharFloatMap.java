// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableCharFloatMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.iterator.TCharFloatIterator;
import gnu.trove.map.TCharFloatMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableCharFloatMap
    implements TCharFloatMap, Serializable
{

    public TUnmodifiableCharFloatMap(TCharFloatMap m)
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

    public boolean containsKey(char key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(float val)
    {
        return m.containsValue(val);
    }

    public float get(char key)
    {
        return m.get(key);
    }

    public float put(char key, float value)
    {
        throw new UnsupportedOperationException();
    }

    public float remove(char key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TCharFloatMap m)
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

    public TCharSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public char[] keys()
    {
        return m.keys();
    }

    public char[] keys(char array[])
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

    public char getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public float getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TCharProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TFloatProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TCharFloatProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TCharFloatIterator iterator()
    {
        return new TCharFloatIterator() {

            public char key()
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

            TCharFloatIterator iter;
            final TUnmodifiableCharFloatMap this$0;

            
            {
                this$0 = TUnmodifiableCharFloatMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public float putIfAbsent(char key, float value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TFloatFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TCharFloatProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(char key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(char key, float amount)
    {
        throw new UnsupportedOperationException();
    }

    public float adjustOrPutValue(char key, float adjust_amount, float put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TCharFloatMap m;
    private transient TCharSet keySet;
    private transient TFloatCollection values;

}
