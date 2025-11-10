// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityObjectIntMap.java

package com.esotericsoftware.kryo.util;


// Referenced classes of package com.esotericsoftware.kryo.util:
//            ObjectIntMap

public class IdentityObjectIntMap extends ObjectIntMap
{

    public IdentityObjectIntMap()
    {
    }

    public IdentityObjectIntMap(int initialCapacity)
    {
        super(initialCapacity);
    }

    public IdentityObjectIntMap(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public IdentityObjectIntMap(IdentityObjectIntMap map)
    {
        super(map);
    }

    protected int place(Object item)
    {
        return System.identityHashCode(item) & mask;
    }

    public int get(Object key, int defaultValue)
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
        int valueTable[] = this.valueTable;
        int i = 0;
        for(int n = keyTable.length; i < n; i++)
        {
            Object key = keyTable[i];
            if(key != null)
                h += System.identityHashCode(key) + valueTable[i];
        }

        return h;
    }
}
