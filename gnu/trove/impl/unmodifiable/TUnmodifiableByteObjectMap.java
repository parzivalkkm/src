// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableByteObjectMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TByteObjectIterator;
import gnu.trove.map.TByteObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TByteSet;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableByteObjectMap
    implements TByteObjectMap, Serializable
{

    public TUnmodifiableByteObjectMap(TByteObjectMap m)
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

    public boolean containsValue(Object val)
    {
        return m.containsValue(val);
    }

    public Object get(byte key)
    {
        return m.get(key);
    }

    public Object put(byte key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public Object remove(byte key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TByteObjectMap m)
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

    public byte getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public boolean forEachKey(TByteProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TByteObjectProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TByteObjectIterator iterator()
    {
        return new TByteObjectIterator() {

            public byte key()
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

            TByteObjectIterator iter;
            final TUnmodifiableByteObjectMap this$0;

            
            {
                this$0 = TUnmodifiableByteObjectMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public Object putIfAbsent(byte key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TObjectFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TByteObjectProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TByteObjectMap m;
    private transient TByteSet keySet;
    private transient Collection values;

}
