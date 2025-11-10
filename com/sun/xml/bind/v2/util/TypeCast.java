// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeCast.java

package com.sun.xml.bind.v2.util;

import java.util.*;

public class TypeCast
{

    public TypeCast()
    {
    }

    public static Map checkedCast(Map m, Class keyType, Class valueType)
    {
        if(m == null)
            return null;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            if(!keyType.isInstance(e.getKey()))
                throw new ClassCastException(e.getKey().getClass().toString());
            if(!valueType.isInstance(e.getValue()))
                throw new ClassCastException(e.getValue().getClass().toString());
        }

        return m;
    }
}
