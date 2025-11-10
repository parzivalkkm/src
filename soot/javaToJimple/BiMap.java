// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiMap.java

package soot.javaToJimple;

import java.util.HashMap;

public class BiMap
{

    public BiMap()
    {
    }

    public void put(Object key, Object val)
    {
        if(keyVal == null)
            keyVal = new HashMap();
        if(valKey == null)
            valKey = new HashMap();
        keyVal.put(key, val);
        valKey.put(val, key);
    }

    public Object getKey(Object val)
    {
        if(valKey == null)
            return null;
        else
            return valKey.get(val);
    }

    public Object getVal(Object key)
    {
        if(keyVal == null)
            return null;
        else
            return keyVal.get(key);
    }

    public boolean containsKey(Object key)
    {
        if(keyVal == null)
            return false;
        else
            return keyVal.containsKey(key);
    }

    public boolean containsVal(Object val)
    {
        if(valKey == null)
            return false;
        else
            return valKey.containsKey(val);
    }

    HashMap keyVal;
    HashMap valKey;
}
