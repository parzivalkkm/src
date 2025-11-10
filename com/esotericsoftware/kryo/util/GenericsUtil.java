// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericsUtil.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.KryoException;
import java.lang.reflect.*;

public class GenericsUtil
{

    public GenericsUtil()
    {
    }

    public static Type resolveType(Class fromClass, Class toClass, Type type)
    {
        if(type instanceof Class)
            return type;
        if(type instanceof TypeVariable)
            return resolveTypeVariable(fromClass, toClass, type, true);
        if(type instanceof ParameterizedType)
            return ((ParameterizedType)type).getRawType();
        if(type instanceof GenericArrayType)
        {
            int dimensions = 1;
            do
            {
                type = ((GenericArrayType)type).getGenericComponentType();
                if(!(type instanceof GenericArrayType))
                    break;
                dimensions++;
            } while(true);
            Type componentType = resolveType(fromClass, toClass, type);
            if(!(componentType instanceof Class))
                return type;
            if(dimensions == 1)
                return Array.newInstance((Class)componentType, 0).getClass();
            else
                return Array.newInstance((Class)componentType, new int[dimensions]).getClass();
        }
        if(type instanceof WildcardType)
        {
            Type upperBound = ((WildcardType)type).getUpperBounds()[0];
            if(upperBound != java/lang/Object)
                return resolveType(fromClass, toClass, upperBound);
            Type lowerBounds[] = ((WildcardType)type).getLowerBounds();
            if(lowerBounds.length != 0)
                return resolveType(fromClass, toClass, lowerBounds[0]);
            else
                return java/lang/Object;
        } else
        {
            throw new KryoException((new StringBuilder()).append("Unable to resolve type: ").append(type).toString());
        }
    }

    private static Type resolveTypeVariable(Class fromClass, Class current, Type type, boolean first)
    {
        Type genericSuper = current.getGenericSuperclass();
        if(!(genericSuper instanceof ParameterizedType))
            return type;
        Class superClass = current.getSuperclass();
        if(superClass != fromClass)
        {
            Type resolved = resolveTypeVariable(fromClass, superClass, type, false);
            if(resolved instanceof Class)
                return resolved;
            type = resolved;
        }
        String name = type.toString();
        TypeVariable params[] = superClass.getTypeParameters();
        int i = 0;
        for(int n = params.length; i < n; i++)
        {
            TypeVariable param = params[i];
            if(!param.getName().equals(name))
                continue;
            Type arg = ((ParameterizedType)genericSuper).getActualTypeArguments()[i];
            if(arg instanceof Class)
                return arg;
            if(arg instanceof ParameterizedType)
                return resolveType(fromClass, current, arg);
            if(arg instanceof GenericArrayType)
                return resolveType(fromClass, current, arg);
            if(!(arg instanceof TypeVariable))
                continue;
            if(first)
                return type;
            else
                return arg;
        }

        return type;
    }

    public static Type[] resolveTypeParameters(Class fromClass, Class toClass, Type type)
    {
        if(type instanceof ParameterizedType)
        {
            Type actualArgs[] = ((ParameterizedType)type).getActualTypeArguments();
            int n = actualArgs.length;
            Type generics[] = new Type[n];
            for(int i = 0; i < n; i++)
                generics[i] = resolveType(fromClass, toClass, actualArgs[i]);

            return generics;
        }
        if(type instanceof GenericArrayType)
        {
            do
                type = ((GenericArrayType)type).getGenericComponentType();
            while(type instanceof GenericArrayType);
            return resolveTypeParameters(fromClass, toClass, type);
        } else
        {
            return null;
        }
    }
}
