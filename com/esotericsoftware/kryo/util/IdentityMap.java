// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityMap.java

package com.esotericsoftware.kryo.util;


// Referenced classes of package com.esotericsoftware.kryo.util:
//            ObjectMap

public class IdentityMap extends ObjectMap
{

    public IdentityMap()
    {
    }

    public IdentityMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public IdentityMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public IdentityMap(IdentityMap map)
    {
        super(map);
    }

    protected int place(Object item)
    {
        return System.identityHashCode(item) & mask;
    }

    public Object get(Object key)
    {
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return null;
            if(other == key)
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    public Object get(Object key, Object defaultValue)
    {
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return defaultValue;
            if(other == key)
                return valueTable[i];
            i = i + 1 & mask;
        } while(true);
    }

    int locateKey(Object key)
    {
        if(key == null)
            throw new IllegalArgumentException("key cannot be null.");
        Object keyTable[] = this.keyTable;
        int i = place(key);
        do
        {
            Object other = keyTable[i];
            if(other == null)
                return -(i + 1);
            if(other == key)
                return i;
            i = i + 1 & mask;
        } while(true);
    }

    public int hashCode()
    {
        int h = size;
        Object keyTable[] = this.keyTable;
        Object valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key == null)
                continue;
            h += System.identityHashCode(key);
            Object value = valueTable[i];
            if(value != null)
                h += value.hashCode();
        }

        return h;
    }
}
