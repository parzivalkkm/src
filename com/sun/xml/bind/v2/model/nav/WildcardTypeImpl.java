// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardTypeImpl.java

package com.sun.xml.bind.v2.model.nav;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

final class WildcardTypeImpl
    implements WildcardType
{

    public WildcardTypeImpl(Type ub[], Type lb[])
    {
        this.ub = ub;
        this.lb = lb;
    }

    public Type[] getUpperBounds()
    {
        return ub;
    }

    public Type[] getLowerBounds()
    {
        return lb;
    }

    public int hashCode()
    {
        return Arrays.hashCode(lb) ^ Arrays.hashCode(ub);
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof WildcardType)
        {
            WildcardType that = (WildcardType)obj;
            return Arrays.equals(that.getLowerBounds(), lb) && Arrays.equals(that.getUpperBounds(), ub);
        } else
        {
            return false;
        }
    }

    private final Type ub[];
    private final Type lb[];
}
