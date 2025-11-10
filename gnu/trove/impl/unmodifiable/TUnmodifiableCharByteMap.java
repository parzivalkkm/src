// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableCharByteMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TByteCollection;
import gnu.trove.TCollections;
import gnu.trove.function.TByteFunction;
import gnu.trove.iterator.TCharByteIterator;
import gnu.trove.map.TCharByteMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.io.Serializable;
import java.util.Map;

public class TUnmodifiableCharByteMap
    implements TCharByteMap, Serializable
{

    public TUnmodifiableCharByteMap(TCharByteMap m)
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

    public boolean containsValue(byte val)
    {
        return m.containsValue(val);
    }

    public byte get(char key)
    {
        return m.get(key);
    }

    public byte put(char key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public byte remove(char key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TCharByteMap m)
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

    public TByteCollection valueCollection()
    {
        if(values == null)
            values = TCollections.unmodifiableCollection(m.valueCollection());
        return values;
    }

    public byte[] values()
    {
        return m.values();
    }

    public byte[] values(byte array[])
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

    public byte getNoEntryValue()
    {
        return m.getNoEntryValue();
    }

    public boolean forEachKey(TCharProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TByteProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TCharByteProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TCharByteIterator iterator()
    {
        return new TCharByteIterator() {

            public char key()
            {
                return iter.key();
            }

            public byte value()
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

            public byte setValue(byte val)
            {
                throw new UnsupportedOperationException();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            TCharByteIterator iter;
            final TUnmodifiableCharByteMap this$0;

            
            {
                this$0 = TUnmodifiableCharByteMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public byte putIfAbsent(char key, byte value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TByteFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TCharByteProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    public boolean increment(char key)
    {
        throw new UnsupportedOperationException();
    }

    public boolean adjustValue(char key, byte amount)
    {
        throw new UnsupportedOperationException();
    }

    public byte adjustOrPutValue(char key, byte adjust_amount, byte put_amount)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TCharByteMap m;
    private transient TCharSet keySet;
    private transient TByteCollection values;

}
