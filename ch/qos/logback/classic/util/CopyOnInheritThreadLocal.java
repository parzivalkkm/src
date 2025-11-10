// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CopyOnInheritThreadLocal.java

package ch.qos.logback.classic.util;

import java.util.HashMap;

public class CopyOnInheritThreadLocal extends InheritableThreadLocal
{

    public CopyOnInheritThreadLocal()
    {
    }

    protected HashMap childValue(HashMap parentValue)
    {
        if(parentValue == null)
            return null;
        else
            return new HashMap(parentValue);
    }

    protected volatile Object childValue(Object obj)
    {
        return childValue((HashMap)obj);
    }
}
