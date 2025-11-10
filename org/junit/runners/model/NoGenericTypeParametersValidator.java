// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoGenericTypeParametersValidator.java

package org.junit.runners.model;

import java.lang.reflect.*;
import java.util.List;

class NoGenericTypeParametersValidator
{

    NoGenericTypeParametersValidator(Method method)
    {
        this.method = method;
    }

    void validate(List errors)
    {
        Type arr$[] = method.getGenericParameterTypes();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Type each = arr$[i$];
            validateNoTypeParameterOnType(each, errors);
        }

    }

    private void validateNoTypeParameterOnType(Type type, List errors)
    {
        if(type instanceof TypeVariable)
            errors.add(new Exception((new StringBuilder()).append("Method ").append(method.getName()).append("() contains unresolved type variable ").append(type).toString()));
        else
        if(type instanceof ParameterizedType)
            validateNoTypeParameterOnParameterizedType((ParameterizedType)type, errors);
        else
        if(type instanceof WildcardType)
            validateNoTypeParameterOnWildcardType((WildcardType)type, errors);
        else
        if(type instanceof GenericArrayType)
            validateNoTypeParameterOnGenericArrayType((GenericArrayType)type, errors);
    }

    private void validateNoTypeParameterOnParameterizedType(ParameterizedType parameterized, List errors)
    {
        Type arr$[] = parameterized.getActualTypeArguments();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Type each = arr$[i$];
            validateNoTypeParameterOnType(each, errors);
        }

    }

    private void validateNoTypeParameterOnWildcardType(WildcardType wildcard, List errors)
    {
        Type arr$[] = wildcard.getUpperBounds();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Type each = arr$[i$];
            validateNoTypeParameterOnType(each, errors);
        }

        arr$ = wildcard.getLowerBounds();
        len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Type each = arr$[i$];
            validateNoTypeParameterOnType(each, errors);
        }

    }

    private void validateNoTypeParameterOnGenericArrayType(GenericArrayType arrayType, List errors)
    {
        validateNoTypeParameterOnType(arrayType.getGenericComponentType(), errors);
    }

    private final Method method;
}
