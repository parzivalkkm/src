// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultiMap.java

package soot.util;

import heros.solver.Pair;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package soot.util:
//            MultiMap

public abstract class AbstractMultiMap
    implements MultiMap, Serializable
{
    private class EntryIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(valueIterator != null && valueIterator.hasNext())
            {
                return true;
            } else
            {
                valueIterator = null;
                currentKey = null;
                return keyIterator.hasNext();
            }
        }

        public Pair next()
        {
            if(valueIterator == null)
            {
                currentKey = keyIterator.next();
                valueIterator = get(currentKey).iterator();
            }
            return new Pair(currentKey, valueIterator.next());
        }

        public void remove()
        {
            if(valueIterator == null)
                return;
            valueIterator.remove();
            if(get(currentKey).isEmpty())
            {
                keyIterator.remove();
                valueIterator = null;
                currentKey = null;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        Iterator keyIterator;
        Iterator valueIterator;
        Object currentKey;
        final AbstractMultiMap this$0;

        private EntryIterator()
        {
            this$0 = AbstractMultiMap.this;
            super();
            keyIterator = keySet().iterator();
            valueIterator = null;
            currentKey = null;
        }

    }


    public AbstractMultiMap()
    {
    }

    public boolean putAll(MultiMap m)
    {
        boolean hasNew = false;
        Iterator iterator1 = m.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object key = iterator1.next();
            if(putAll(key, ((Collection) (m.get(key)))))
                hasNew = true;
        } while(true);
        return hasNew;
    }

    public boolean putAll(Map m)
    {
        boolean hasNew = false;
        Iterator iterator1 = m.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object key = iterator1.next();
            if(putAll(key, (Collection)m.get(key)))
                hasNew = true;
        } while(true);
        return hasNew;
    }

    public boolean isEmpty()
    {
        return numKeys() == 0;
    }

    public boolean contains(Object key, Object value)
    {
        Set set = get(key);
        if(set == null)
            return false;
        else
            return set.contains(value);
    }

    public Iterator iterator()
    {
        return new EntryIterator();
    }

    public boolean putMap(Map m)
    {
        boolean hasNew = false;
        Iterator iterator1 = m.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            if(put(entry.getKey(), entry.getValue()))
                hasNew = true;
        } while(true);
        return hasNew;
    }

    private static final long serialVersionUID = 0x3f434941be9211d7L;
}
