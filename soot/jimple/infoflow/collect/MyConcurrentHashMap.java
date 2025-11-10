// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MyConcurrentHashMap.java

package soot.jimple.infoflow.collect;

import java.util.concurrent.ConcurrentHashMap;

public class MyConcurrentHashMap extends ConcurrentHashMap
{
    public static interface IValueFactory
    {

        public abstract Object createValue();
    }


    public MyConcurrentHashMap()
    {
    }

    public Object putIfAbsentElseGet(Object key, Object value)
    {
        Object oldVal = putIfAbsent(key, value);
        return oldVal != null ? oldVal : value;
    }

    public Object putIfAbsentElseGet(Object key, IValueFactory valueFactory)
    {
        Object oldVal = get(key);
        if(oldVal != null)
        {
            return oldVal;
        } else
        {
            Object value = valueFactory.createValue();
            oldVal = putIfAbsent(key, value);
            return oldVal != null ? oldVal : value;
        }
    }

    private static final long serialVersionUID = 0x5b7856ec2f4d08feL;
}
