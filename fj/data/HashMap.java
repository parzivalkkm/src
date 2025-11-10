// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMap.java

package fj.data;

import fj.Equal;
import fj.F;
import fj.Function;
import fj.Hash;
import fj.P;
import fj.P2;
import fj.function.Effect1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

// Referenced classes of package fj.data:
//            List, Option, Stream, Array

public final class HashMap
    implements Iterable
{
    private final class Key
    {

        Object k()
        {
            return k;
        }

        public boolean equals(Object o)
        {
            return (o instanceof Key) && e.eq(k, ((Key)o).k());
        }

        public int hashCode()
        {
            return h.hash(k);
        }

        private final Object k;
        private final Equal e;
        private final Hash h;
        final HashMap this$0;

        Key(Object k, Equal e, Hash h)
        {
            this$0 = HashMap.this;
            super();
            this.k = k;
            this.e = e;
            this.h = h;
        }
    }


    public Iterator iterator()
    {
        return keys().iterator();
    }

    public HashMap(Equal e, Hash h)
    {
        m = new java.util.HashMap();
        this.e = e;
        this.h = h;
    }

    public HashMap(Map map, Equal e, Hash h)
    {
        this(e, h);
        Object key;
        for(Iterator iterator1 = map.keySet().iterator(); iterator1.hasNext(); set(key, map.get(key)))
            key = iterator1.next();

    }

    public HashMap(Equal e, Hash h, int initialCapacity)
    {
        m = new java.util.HashMap(initialCapacity);
        this.e = e;
        this.h = h;
    }

    public HashMap(Map map)
    {
        this(map, Equal.anyEqual(), Hash.anyHash());
    }

    public HashMap(Equal e, Hash h, int initialCapacity, float loadFactor)
    {
        m = new java.util.HashMap(initialCapacity, loadFactor);
        this.e = e;
        this.h = h;
    }

    public static HashMap hashMap()
    {
        Equal e = Equal.anyEqual();
        Hash h = Hash.anyHash();
        return new HashMap(e, h);
    }

    public boolean eq(Object k1, Object k2)
    {
        return e.eq(k1, k2);
    }

    public int hash(Object k)
    {
        return h.hash(k);
    }

    public Option get(Object k)
    {
        return Option.fromNull(m.get(new Key(k, e, h)));
    }

    public F get()
    {
        return new F() {

            public Option f(Object k)
            {
                return get(k);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final HashMap this$0;

            
            {
                this.this$0 = HashMap.this;
                super();
            }
        }
;
    }

    public void clear()
    {
        m.clear();
    }

    public boolean contains(Object k)
    {
        return m.containsKey(new Key(k, e, h));
    }

    public List keys()
    {
        List.Buffer b = new List.Buffer();
        Key k;
        for(Iterator iterator1 = m.keySet().iterator(); iterator1.hasNext(); b.snoc(k.k()))
            k = (Key)iterator1.next();

        return b.toList();
    }

    public List values()
    {
        return keys().map(new F() {

            public Object f(Object k)
            {
                return m.get(new Key(k, e, h));
            }

            final HashMap this$0;

            
            {
                this.this$0 = HashMap.this;
                super();
            }
        }
);
    }

    public boolean isEmpty()
    {
        return m.isEmpty();
    }

    public int size()
    {
        return m.size();
    }

    public void set(Object k, Object v)
    {
        if(v != null)
            m.put(new Key(k, e, h), v);
    }

    public void delete(Object k)
    {
        m.remove(new Key(k, e, h));
    }

    public Option getDelete(Object k)
    {
        return Option.fromNull(m.remove(new Key(k, e, h)));
    }

    public HashMap map(F keyFunction, F valueFunction, Equal equal, Hash hash)
    {
        HashMap hashMap = new HashMap(equal, hash);
        Object newKey;
        Object newValue;
        for(Iterator iterator1 = keys().iterator(); iterator1.hasNext(); hashMap.set(newKey, newValue))
        {
            Object key = iterator1.next();
            newKey = keyFunction.f(key);
            newValue = valueFunction.f(get(key).some());
        }

        return hashMap;
    }

    public HashMap map(F keyFunction, F valueFunction)
    {
        return map(keyFunction, valueFunction, Equal.anyEqual(), Hash.anyHash());
    }

    public HashMap map(F function, Equal equal, Hash hash)
    {
        return from(toStream().map(function), equal, hash);
    }

    public HashMap map(F function)
    {
        return from(toStream().map(function));
    }

    public HashMap mapKeys(F keyFunction, Equal equal, Hash hash)
    {
        return map(keyFunction, Function.identity(), equal, hash);
    }

    public HashMap mapKeys(F function)
    {
        return mapKeys(function, Equal.anyEqual(), Hash.anyHash());
    }

    public HashMap mapValues(F function)
    {
        return map(Function.identity(), function, e, h);
    }

    public void foreachDoEffect(Effect1 effect)
    {
        toStream().foreachDoEffect(effect);
    }

    public void foreach(F function)
    {
        toStream().foreach(function);
    }

    public List toList()
    {
        return keys().map(new F() {

            public P2 f(Object k)
            {
                return P.p(k, get(k).some());
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final HashMap this$0;

            
            {
                this.this$0 = HashMap.this;
                super();
            }
        }
);
    }

    public Collection toCollection()
    {
        return toList().toCollection();
    }

    public Stream toStream()
    {
        return toList().toStream();
    }

    public Option toOption()
    {
        return toList().toOption();
    }

    public Array toArray()
    {
        return toList().toArray();
    }

    public Map toMap()
    {
        java.util.HashMap result = new java.util.HashMap();
        Object key;
        for(Iterator iterator1 = keys().iterator(); iterator1.hasNext(); result.put(key, get(key).some()))
            key = iterator1.next();

        return result;
    }

    public static HashMap from(Iterable entries)
    {
        return from(entries, Equal.anyEqual(), Hash.anyHash());
    }

    public static HashMap from(Iterable entries, Equal equal, Hash hash)
    {
        HashMap map = new HashMap(equal, hash);
        P2 entry;
        for(Iterator iterator1 = entries.iterator(); iterator1.hasNext(); map.set(entry._1(), entry._2()))
            entry = (P2)iterator1.next();

        return map;
    }

    private final java.util.HashMap m;
    private final Equal e;
    private final Hash h;



}
