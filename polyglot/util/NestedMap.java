// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NestedMap.java

package polyglot.util;

import java.util.*;

// Referenced classes of package polyglot.util:
//            NilMap, Predicate, ConcatenatedIterator, FilteringIterator

public class NestedMap extends AbstractMap
    implements Map
{
    private final class EntrySet extends AbstractSet
    {

        public Iterator iterator()
        {
            return new ConcatenatedIterator(myMap.entrySet().iterator(), new FilteringIterator(superMap.entrySet(), entryKeyNotInMyMap));
        }

        public int size()
        {
            return NestedMap.this.size();
        }

        public boolean contains(Object o)
        {
            if(!(o instanceof java.util.Map.Entry))
                return false;
            java.util.Map.Entry ent = (java.util.Map.Entry)o;
            Object entKey = ent.getKey();
            Object entVal = ent.getValue();
            if(entVal != null)
            {
                Object val = get(entKey);
                return val != null && val.equals(entVal);
            } else
            {
                return containsKey(entKey) && get(entKey) == null;
            }
        }

        public boolean remove(Object o)
        {
            throw new UnsupportedOperationException("Remove from NestedMap.entrySet");
        }

        private EntrySet()
        {
        }

    }

    public final class KeySet extends AbstractSet
    {

        public Iterator iterator()
        {
            return new ConcatenatedIterator(myMap.keySet().iterator(), new FilteringIterator(superMap.keySet(), keyNotInMyMap));
        }

        public int size()
        {
            return NestedMap.this.size();
        }

        public boolean contains(Object o)
        {
            return containsKey(o);
        }

        public boolean remove(Object o)
        {
            throw new UnsupportedOperationException("Remove from NestedMap.keySet");
        }

        public KeySet()
        {
        }
    }


    public NestedMap(Map containing)
    {
        entryKeyNotInMyMap = new Predicate() {

            public boolean isTrue(Object o)
            {
                java.util.Map.Entry ent = (java.util.Map.Entry)o;
                return !myMap.containsKey(ent.getKey());
            }

        }
;
        keyNotInMyMap = new Predicate() {

            public boolean isTrue(Object o)
            {
                return !myMap.containsKey(o);
            }

        }
;
        superMap = ((Map) (containing != null ? containing : ((Map) (NilMap.EMPTY_MAP))));
        myMap = new HashMap();
        setView = new EntrySet();
        nShadowed = 0;
    }

    public Map getContainingMap()
    {
        return (superMap instanceof NilMap) ? null : superMap;
    }

    public void release(Object key)
    {
        myMap.remove(key);
    }

    public Map getInnerMap()
    {
        return myMap;
    }

    public Set entrySet()
    {
        return setView;
    }

    public int size()
    {
        return (superMap.size() + myMap.size()) - nShadowed;
    }

    public boolean containsKey(Object key)
    {
        return myMap.containsKey(key) || superMap.containsKey(key);
    }

    public Object get(Object key)
    {
        if(myMap.containsKey(key))
            return myMap.get(key);
        else
            return superMap.get(key);
    }

    public Object put(Object key, Object value)
    {
        if(myMap.containsKey(key))
        {
            return myMap.put(key, value);
        } else
        {
            Object oldV = superMap.get(key);
            myMap.put(key, value);
            nShadowed++;
            return oldV;
        }
    }

    public Object remove(Object key)
    {
        throw new UnsupportedOperationException("Remove from NestedMap");
    }

    public void clear()
    {
        throw new UnsupportedOperationException("Clear in NestedMap");
    }

    private HashMap myMap;
    private int nShadowed;
    private Set setView;
    private Map superMap;
    private Predicate entryKeyNotInMyMap;
    private Predicate keyNotInMyMap;




}
