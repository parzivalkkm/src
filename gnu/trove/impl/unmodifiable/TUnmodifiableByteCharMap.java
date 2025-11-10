// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableByteCharMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCharCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TCharFunction;
import gnu.trove.iterator.TByteCharIterator;
import gnu.trove.map.TByteCharMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableByteCharMap
    implements TByteCharMap, Serializable
{

    public TUnmodifiableByteCharMap(TByteCharMap m)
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

    public boolean containsKey(byte key)
    {
        return m.containsKey(key);
    }

    public boolean containsValue(char val)
    {
        return m.containsValue(val);
    }

    public char get(byte key)
    {
        return m.get(key);
    }

    public char put(byte key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public char remove(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TByteCharMap m)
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

    public TByteSet keySet()
    {
        if(keySet == null)
            keySet = TCollections.unmodifiableSet(m.keySet());
        return keySet;
    }

    public byte[] keys()
    {
        return m.keys();
    }

    public byte[] keys(byte array[])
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

    public byte getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public char getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TCharProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TByteCharProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TByteCharIterator iterator()
    {
        return new TByteCharIterator() {

            public byte key()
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

            TByteCharIterator iter;
            final TUnmodifiableByteCharMap this$0;

            
            {
                this$0 = TUnmodifiableByteCharMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public char putIfAbsent(byte key, char value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TCharFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TByteCharProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(byte key, char amount)
    {
        throw new UnsupportedOperationException();
    }

    public char adjustOrPutValue(byte key, char adjust_amount, char put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TByteCharMap m;
    private transient TByteSet keySet;
    private transient TCharCollection values;

}
