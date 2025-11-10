// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableMap.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            HashChain

public class IterableMap
    implements Map
{
    public static class Mapping_Iterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return it.hasNext();
        }

        public Object next()
            throws NoSuchElementException
        {
            return m.get(it.next());
        }

        public void remove()
            throws UnsupportedOperationException
        {
            throw new UnsupportedOperationException("You cannot remove from an Iterator on the values() for an IterableMap.");
        }

        private final Iterator it;
        private final HashMap m;

        public Mapping_Iterator(HashChain c, HashMap m)
        {
            it = c.iterator();
            this.m = m;
        }
    }


    public IterableMap()
    {
        this(7, 0.7F);
    }

    public IterableMap(int initialCapacity)
    {
        this(initialCapacity, 0.7F);
    }

    public IterableMap(int initialCapacity, float loadFactor)
    {
        keySet = null;
        valueSet = null;
        values = null;
        content_map = new HashMap(initialCapacity, loadFactor);
        back_map = new HashMap(initialCapacity, loadFactor);
        key_chain = new HashChain();
        value_chain = new HashChain();
    }

    public void clear()
    {
        Object next;
        for(Iterator iterator1 = key_chain.iterator(); iterator1.hasNext(); content_map.remove(next))
            next = iterator1.next();

        Object next;
        for(Iterator iterator2 = value_chain.iterator(); iterator2.hasNext(); back_map.remove(next))
            next = iterator2.next();

        key_chain.clear();
        value_chain.clear();
    }

    public Iterator iterator()
    {
        return key_chain.iterator();
    }

    public boolean containsKey(Object key)
    {
        return key_chain.contains(key);
    }

    public boolean containsValue(Object value)
    {
        return value_chain.contains(value);
    }

    public Set entrySet()
    {
        return content_map.entrySet();
    }

    public boolean equals(Object o)
    {
        if(o == this)
            return true;
        if(!(o instanceof IterableMap))
            return false;
        IterableMap other = (IterableMap)o;
        if(!key_chain.equals(other.key_chain))
            return false;
        for(Iterator iterator1 = key_chain.iterator(); iterator1.hasNext();)
        {
            Object ko = iterator1.next();
            if(other.content_map.get(ko) != content_map.get(ko))
                return false;
        }

        return true;
    }

    public Object get(Object key)
    {
        return content_map.get(key);
    }

    public int hashCode()
    {
        return content_map.hashCode();
    }

    public boolean isEmpty()
    {
        return key_chain.isEmpty();
    }

    public Set keySet()
    {
        if(keySet == null)
            keySet = new AbstractSet() {

                public Iterator iterator()
                {
                    return key_chain.iterator();
                }

                public int size()
                {
                    return key_chain.size();
                }

                public boolean contains(Object o)
                {
                    return key_chain.contains(o);
                }

                public boolean remove(Object o)
                {
                    if(!key_chain.contains(o))
                        return false;
                    if(content_map.get(o) == null)
                    {
                        IterableMap.this.remove(o);
                        return true;
                    } else
                    {
                        return IterableMap.this.remove(o) != null;
                    }
                }

                public void clear()
                {
                    IterableMap.this.clear();
                }

                final IterableMap this$0;

            
            {
                this.this$0 = IterableMap.this;
                super();
            }
            }
;
        return keySet;
    }

    public Set valueSet()
    {
        if(valueSet == null)
            valueSet = new AbstractSet() {

                public Iterator iterator()
                {
                    return value_chain.iterator();
                }

                public int size()
                {
                    return value_chain.size();
                }

                public boolean contains(Object o)
                {
                    return value_chain.contains(o);
                }

                public boolean remove(Object o)
                {
label0:
                    {
                        if(!value_chain.contains(o))
                            return false;
                        HashChain c = (HashChain)back_map.get(o);
                        Object ko;
label1:
                        do
                        {
                            for(Iterator it = c.snapshotIterator(); it.hasNext(); IterableMap.this.remove(ko))
                            {
                                ko = it.next();
                                if(content_map.get(o) != null)
                                    continue label1;
                            }

                            break label0;
                        } while(IterableMap.this.remove(ko) != null);
                        return false;
                    }
                    return true;
                }

                public void clear()
                {
                    IterableMap.this.clear();
                }

                final IterableMap this$0;

            
            {
                this.this$0 = IterableMap.this;
                super();
            }
            }
;
        return valueSet;
    }

    public Object put(Object key, Object value)
    {
        if(key_chain.contains(key))
        {
            Object old_value = content_map.get(key);
            if(old_value == value)
                return value;
            HashChain kc = (HashChain)back_map.get(old_value);
            kc.remove(key);
            if(kc.isEmpty())
            {
                value_chain.remove(old_value);
                back_map.remove(old_value);
            }
            kc = (HashChain)back_map.get(value);
            if(kc == null)
            {
                kc = new HashChain();
                back_map.put(value, kc);
                value_chain.add(value);
            }
            kc.add(key);
            return old_value;
        }
        key_chain.add(key);
        content_map.put(key, value);
        HashChain kc = (HashChain)back_map.get(value);
        if(kc == null)
        {
            kc = new HashChain();
            back_map.put(value, kc);
            value_chain.add(value);
        }
        kc.add(key);
        return null;
    }

    public void putAll(Map t)
    {
        Iterator it;
        if(t instanceof IterableMap)
            it = ((IterableMap)t).key_chain.iterator();
        else
            it = t.keySet().iterator();
        Object key;
        for(; it.hasNext(); put(key, t.get(key)))
            key = it.next();

    }

    public Object remove(Object key)
    {
        if(!key_chain.contains(key))
            return null;
        key_chain.remove(key);
        Object value = content_map.remove(key);
        HashChain c = (HashChain)back_map.get(value);
        c.remove(key);
        if(c.isEmpty())
            back_map.remove(value);
        return value;
    }

    public int size()
    {
        return key_chain.size();
    }

    public Collection values()
    {
        if(values == null)
            values = new AbstractCollection() {

                public Iterator iterator()
                {
                    return new Mapping_Iterator(key_chain, content_map);
                }

                public int size()
                {
                    return key_chain.size();
                }

                public boolean contains(Object o)
                {
                    return value_chain.contains(o);
                }

                public void clear()
                {
                    IterableMap.this.clear();
                }

                final IterableMap this$0;

            
            {
                this.this$0 = IterableMap.this;
                super();
            }
            }
;
        return values;
    }

    private final HashMap content_map;
    private final HashMap back_map;
    private final HashChain key_chain;
    private final HashChain value_chain;
    private transient Set keySet;
    private transient Set valueSet;
    private transient Collection values;




}
