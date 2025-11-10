// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterizedTypeImpl.java

package com.sun.xml.bind.v2.model.nav;

import java.lang.reflect.*;
import java.util.Arrays;

class ParameterizedTypeImpl
    implements ParameterizedType
{

    ParameterizedTypeImpl(Class rawType, Type actualTypeArguments[], Type ownerType)
    {
        this.actualTypeArguments = actualTypeArguments;
        this.rawType = rawType;
        if(ownerType != null)
            this.ownerType = ownerType;
        else
            this.ownerType = rawType.getDeclaringClass();
        validateConstructorArguments();
    }

    private void validateConstructorArguments()
    {
        java.lang.reflect.TypeVariable formals[] = rawType.getTypeParameters();
        if(formals.length != actualTypeArguments.length)
            throw new MalformedParameterizedTypeException();
        else
            return;
    }

    public Type[] getActualTypeArguments()
    {
        return (Type[])actualTypeArguments.clone();
    }

    public Class getRawType()
    {
        return rawType;
    }

    public Type getOwnerType()
    {
        return ownerType;
    }

    public boolean equals(Object o)
    {
        if(o instanceof ParameterizedType)
        {
            ParameterizedType that = (ParameterizedType)o;
            if(this == that)
            {
                return true;
            } else
            {
                Type thatOwner = that.getOwnerType();
                Type thatRawType = that.getRawType();
                return (ownerType != null ? ownerType.equals(thatOwner) : thatOwner == null) && (rawType != null ? rawType.equals(thatRawType) : thatRawType == null) && Arrays.equals(actualTypeArguments, that.getActualTypeArguments());
            }
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Arrays.hashCode(actualTypeArguments) ^ (ownerType != null ? ownerType.hashCode() : 0) ^ (rawType != null ? rawType.hashCode() : 0);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        if(ownerType != null)
        {
            if(ownerType instanceof Class)
                sb.append(((Class)ownerType).getName());
            else
                sb.append(ownerType.toString());
            sb.append(".");
            if(ownerType instanceof ParameterizedTypeImpl)
                sb.append(rawType.getName().replace((new StringBuilder()).append(((ParameterizedTypeImpl)ownerType).rawType.getName()).append("$").toString(), ""));
            else
                sb.append(rawType.getName());
        } else
        {
            sb.append(rawType.getName());
        }
        if(actualTypeArguments != null && actualTypeArguments.length > 0)
        {
            sb.append("<");
            boolean first = true;
            Type atype[] = actualTypeArguments;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type t = atype[j];
                if(!first)
                    sb.append(", ");
                if(t instanceof Class)
                    sb.append(((Class)t).getName());
                else
                    sb.append(t.toString());
                first = false;
            }

            sb.append(">");
        }
        return sb.toString();
    }

    public volatile Type getRawType()
    {
        return getRawType();
    }

    private Type actualTypeArguments[];
    private Class rawType;
    private Type ownerType;
}
