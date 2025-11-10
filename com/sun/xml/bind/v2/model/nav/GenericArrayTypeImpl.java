// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericArrayTypeImpl.java

package com.sun.xml.bind.v2.model.nav;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

final class GenericArrayTypeImpl
    implements GenericArrayType
{

    GenericArrayTypeImpl(Type ct)
    {
        if(!$assertionsDisabled && ct == null)
        {
            throw new AssertionError();
        } else
        {
            genericComponentType = ct;
            return;
        }
    }

    public Type getGenericComponentType()
    {
        return genericComponentType;
    }

    public String toString()
    {
        Type componentType = getGenericComponentType();
        StringBuilder sb = new StringBuilder();
        if(componentType instanceof Class)
            sb.append(((Class)componentType).getName());
        else
            sb.append(componentType.toString());
        sb.append("[]");
        return sb.toString();
    }

    public boolean equals(Object o)
    {
        if(o instanceof GenericArrayType)
        {
            GenericArrayType that = (GenericArrayType)o;
            Type thatComponentType = that.getGenericComponentType();
            return genericComponentType.equals(thatComponentType);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return genericComponentType.hashCode();
    }

    private Type genericComponentType;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/nav/GenericArrayTypeImpl.desiredAssertionStatus();

}
