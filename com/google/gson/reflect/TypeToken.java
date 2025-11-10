// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeToken.java

package com.google.gson.reflect;

import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

public class TypeToken
{

    protected TypeToken()
    {
        type = getSuperclassTypeParameter(getClass());
        rawType = com.google.gson.internal..Gson.Types.getRawType(type);
        hashCode = type.hashCode();
    }

    TypeToken(Type type)
    {
        this.type = com.google.gson.internal..Gson.Types.canonicalize((Type)com.google.gson.internal..Gson.Preconditions.checkNotNull(type));
        rawType = com.google.gson.internal..Gson.Types.getRawType(this.type);
        hashCode = this.type.hashCode();
    }

    static Type getSuperclassTypeParameter(Class subclass)
    {
        Type superclass = subclass.getGenericSuperclass();
        if(superclass instanceof Class)
        {
            throw new RuntimeException("Missing type parameter.");
        } else
        {
            ParameterizedType parameterized = (ParameterizedType)superclass;
            return com.google.gson.internal..Gson.Types.canonicalize(parameterized.getActualTypeArguments()[0]);
        }
    }

    public final Class getRawType()
    {
        return rawType;
    }

    public final Type getType()
    {
        return type;
    }

    /**
     * @deprecated Method isAssignableFrom is deprecated
     */

    public boolean isAssignableFrom(Class cls)
    {
        return isAssignableFrom(((Type) (cls)));
    }

    /**
     * @deprecated Method isAssignableFrom is deprecated
     */

    public boolean isAssignableFrom(Type from)
    {
        if(from == null)
            return false;
        if(type.equals(from))
            return true;
        if(type instanceof Class)
            return rawType.isAssignableFrom(com.google.gson.internal..Gson.Types.getRawType(from));
        if(type instanceof ParameterizedType)
            return isAssignableFrom(from, (ParameterizedType)type, ((Map) (new HashMap())));
        if(type instanceof GenericArrayType)
            return rawType.isAssignableFrom(com.google.gson.internal..Gson.Types.getRawType(from)) && isAssignableFrom(from, (GenericArrayType)type);
        else
            throw buildUnexpectedTypeError(type, new Class[] {
                java/lang/Class, java/lang/reflect/ParameterizedType, java/lang/reflect/GenericArrayType
            });
    }

    /**
     * @deprecated Method isAssignableFrom is deprecated
     */

    public boolean isAssignableFrom(TypeToken token)
    {
        return isAssignableFrom(token.getType());
    }

    private static boolean isAssignableFrom(Type from, GenericArrayType to)
    {
        Type toGenericComponentType = to.getGenericComponentType();
        if(toGenericComponentType instanceof ParameterizedType)
        {
            Type t = from;
            if(from instanceof GenericArrayType)
                t = ((GenericArrayType)from).getGenericComponentType();
            else
            if(from instanceof Class)
            {
                Class classType;
                for(classType = (Class)from; classType.isArray(); classType = classType.getComponentType());
                t = classType;
            }
            return isAssignableFrom(t, (ParameterizedType)toGenericComponentType, ((Map) (new HashMap())));
        } else
        {
            return true;
        }
    }

    private static boolean isAssignableFrom(Type from, ParameterizedType to, Map typeVarMap)
    {
        if(from == null)
            return false;
        if(to.equals(from))
            return true;
        Class clazz = com.google.gson.internal..Gson.Types.getRawType(from);
        ParameterizedType ptype = null;
        if(from instanceof ParameterizedType)
            ptype = (ParameterizedType)from;
        if(ptype != null)
        {
            Type tArgs[] = ptype.getActualTypeArguments();
            TypeVariable tParams[] = clazz.getTypeParameters();
            for(int i = 0; i < tArgs.length; i++)
            {
                Type arg = tArgs[i];
                TypeVariable var = tParams[i];
                TypeVariable v;
                for(; arg instanceof TypeVariable; arg = (Type)typeVarMap.get(v.getName()))
                    v = (TypeVariable)arg;

                typeVarMap.put(var.getName(), arg);
            }

            if(typeEquals(ptype, to, typeVarMap))
                return true;
        }
        Type atype[] = clazz.getGenericInterfaces();
        int j = atype.length;
        for(int k = 0; k < j; k++)
        {
            Type itype = atype[k];
            if(isAssignableFrom(itype, to, ((Map) (new HashMap(typeVarMap)))))
                return true;
        }

        Type sType = clazz.getGenericSuperclass();
        return isAssignableFrom(sType, to, ((Map) (new HashMap(typeVarMap))));
    }

    private static boolean typeEquals(ParameterizedType from, ParameterizedType to, Map typeVarMap)
    {
        if(from.getRawType().equals(to.getRawType()))
        {
            Type fromArgs[] = from.getActualTypeArguments();
            Type toArgs[] = to.getActualTypeArguments();
            for(int i = 0; i < fromArgs.length; i++)
                if(!matches(fromArgs[i], toArgs[i], typeVarMap))
                    return false;

            return true;
        } else
        {
            return false;
        }
    }

    private static transient AssertionError buildUnexpectedTypeError(Type token, Class expected[])
    {
        StringBuilder exceptionMessage = new StringBuilder("Unexpected type. Expected one of: ");
        Class aclass[] = expected;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class clazz = aclass[j];
            exceptionMessage.append(clazz.getName()).append(", ");
        }

        exceptionMessage.append("but got: ").append(token.getClass().getName()).append(", for type token: ").append(token.toString()).append('.');
        return new AssertionError(exceptionMessage.toString());
    }

    private static boolean matches(Type from, Type to, Map typeMap)
    {
        return to.equals(from) || (from instanceof TypeVariable) && to.equals(typeMap.get(((TypeVariable)from).getName()));
    }

    public final int hashCode()
    {
        return hashCode;
    }

    public final boolean equals(Object o)
    {
        return (o instanceof TypeToken) && com.google.gson.internal..Gson.Types.equals(type, ((TypeToken)o).type);
    }

    public final String toString()
    {
        return com.google.gson.internal..Gson.Types.typeToString(type);
    }

    public static TypeToken get(Type type)
    {
        return new TypeToken(type);
    }

    public static TypeToken get(Class type)
    {
        return new TypeToken(type);
    }

    public static transient TypeToken getParameterized(Type rawType, Type typeArguments[])
    {
        return new TypeToken(com.google.gson.internal..Gson.Types.newParameterizedTypeWithOwner(null, rawType, typeArguments));
    }

    public static TypeToken getArray(Type componentType)
    {
        return new TypeToken(com.google.gson.internal..Gson.Types.arrayOf(componentType));
    }

    final Class rawType;
    final Type type;
    final int hashCode;
}
