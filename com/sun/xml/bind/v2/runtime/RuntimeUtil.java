// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeUtil.java

package com.sun.xml.bind.v2.runtime;

import java.util.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;

public class RuntimeUtil
{
    public static final class ToStringAdapter extends XmlAdapter
    {

        public Object unmarshal(String s)
        {
            throw new UnsupportedOperationException();
        }

        public String marshal(Object o)
        {
            if(o == null)
                return null;
            else
                return o.toString();
        }

        public volatile Object marshal(Object obj)
            throws Exception
        {
            return marshal(obj);
        }

        public volatile Object unmarshal(Object obj)
            throws Exception
        {
            return unmarshal((String)obj);
        }

        public ToStringAdapter()
        {
        }
    }


    public RuntimeUtil()
    {
    }

    private static String getTypeName(Object o)
    {
        return o.getClass().getName();
    }

    public static final Map boxToPrimitive;
    public static final Map primitiveToBox;

    static 
    {
        Map b = new HashMap();
        b.put(Byte.TYPE, java/lang/Byte);
        b.put(Short.TYPE, java/lang/Short);
        b.put(Integer.TYPE, java/lang/Integer);
        b.put(Long.TYPE, java/lang/Long);
        b.put(Character.TYPE, java/lang/Character);
        b.put(Boolean.TYPE, java/lang/Boolean);
        b.put(Float.TYPE, java/lang/Float);
        b.put(Double.TYPE, java/lang/Double);
        b.put(Void.TYPE, java/lang/Void);
        primitiveToBox = Collections.unmodifiableMap(b);
        Map p = new HashMap();
        java.util.Map.Entry e;
        for(Iterator iterator = b.entrySet().iterator(); iterator.hasNext(); p.put(e.getValue(), e.getKey()))
            e = (java.util.Map.Entry)iterator.next();

        boxToPrimitive = Collections.unmodifiableMap(p);
    }
}
