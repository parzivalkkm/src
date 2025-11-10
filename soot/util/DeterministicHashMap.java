// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeterministicHashMap.java

package soot.util;

import java.util.HashMap;
import java.util.Set;

// Referenced classes of package soot.util:
//            TrustingMonotonicArraySet

public class DeterministicHashMap extends HashMap
{

    public DeterministicHashMap(int initialCapacity)
    {
        super(initialCapacity);
        keys = new TrustingMonotonicArraySet();
    }

    public DeterministicHashMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        keys = new TrustingMonotonicArraySet();
    }

    public Object put(Object key, Object value)
    {
        if(!containsKey(key))
            keys.add(key);
        return super.put(key, value);
    }

    public Object remove(Object obj)
    {
        throw new UnsupportedOperationException();
    }

    public Set keySet()
    {
        return keys;
    }

    Set keys;
}
