// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVisitor.java

package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.*;
import java.util.Set;

abstract class TypeVisitor
{

    TypeVisitor()
    {
    }

    public final transient void visit(Type types[])
    {
        Type atype[];
        int i;
        int j;
        atype = types;
        i = atype.length;
        j = 0;
_L3:
        if(j >= i) goto _L2; else goto _L1
_L1:
        Type type;
        boolean succeeded;
        type = atype[j];
        if(type == null || !visited.add(type))
            continue; /* Loop/switch isn't completed */
        succeeded = false;
        if(type instanceof TypeVariable)
            visitTypeVariable((TypeVariable)type);
        else
        if(type instanceof WildcardType)
            visitWildcardType((WildcardType)type);
        else
        if(type instanceof ParameterizedType)
            visitParameterizedType((ParameterizedType)type);
        else
        if(type instanceof Class)
            visitClass((Class)type);
        else
        if(type instanceof GenericArrayType)
            visitGenericArrayType((GenericArrayType)type);
        else
            throw new AssertionError((new StringBuilder()).append("Unknown type: ").append(type).toString());
        succeeded = true;
        if(!succeeded)
            visited.remove(type);
        continue; /* Loop/switch isn't completed */
        Exception exception;
        exception;
        if(!succeeded)
            visited.remove(type);
        throw exception;
        j++;
          goto _L3
_L2:
    }

    void visitClass(Class class1)
    {
    }

    void visitGenericArrayType(GenericArrayType genericarraytype)
    {
    }

    void visitParameterizedType(ParameterizedType parameterizedtype)
    {
    }

    void visitTypeVariable(TypeVariable typevariable)
    {
    }

    void visitWildcardType(WildcardType wildcardtype)
    {
    }

    private final Set visited = Sets.newHashSet();
}
