// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableCharObjectMap.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.TCollections;
import gnu.trove.function.TObjectFunction;
import gnu.trove.iterator.TCharObjectIterator;
import gnu.trove.map.TCharObjectMap;
import gnu.trove.procedure.*;
import gnu.trove.set.TCharSet;
import java.io.Serializable;
import java.util.*;

public class TUnmodifiableCharObjectMap
    implements TCharObjectMap, Serializable
{

    public TUnmodifiableCharObjectMap(TCharObjectMap m)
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

    public boolean containsValue(Object val)
    {
        return m.containsValue(val);
    }

    public Object get(char key)
    {
        return m.get(key);
    }

    public Object put(char key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public Object remove(char key)
    {
        throw new UnsupportedOperationException();
    }

    public void putAll(TCharObjectMap m)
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

    public char getNoEntryKey()
    {
        return m.getNoEntryKey();
    }

    public boolean forEachKey(TCharProcedure procedure)
    {
        return m.forEachKey(procedure);
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        return m.forEachValue(procedure);
    }

    public boolean forEachEntry(TCharObjectProcedure procedure)
    {
        return m.forEachEntry(procedure);
    }

    public TCharObjectIterator iterator()
    {
        return new TCharObjectIterator() {

            public char key()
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

            TCharObjectIterator iter;
            final TUnmodifiableCharObjectMap this$0;

            
            {
                this$0 = TUnmodifiableCharObjectMap.this;
                super();
                iter = m.iterator();
            }
        }
;
    }

    public Object putIfAbsent(char key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    public void transformValues(TObjectFunction function)
    {
        throw new UnsupportedOperationException();
    }

    public boolean retainEntries(TCharObjectProcedure procedure)
    {
        throw new UnsupportedOperationException();
    }

    private static final long serialVersionUID = 0xf1a5a8fe74f50742L;
    private final TCharObjectMap m;
    private transient TCharSet keySet;
    private transient Collection values;

}
