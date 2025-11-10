// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectiveTypeFinder.java

package org.hamcrest.internal;

import java.lang.reflect.Method;

public class ReflectiveTypeFinder
{

    public ReflectiveTypeFinder(String methodName, int expectedNumberOfParameters, int typedParameter)
    {
        this.methodName = methodName;
        this.expectedNumberOfParameters = expectedNumberOfParameters;
        this.typedParameter = typedParameter;
    }

    public Class findExpectedType(Class fromClass)
    {
        for(Class c = fromClass; c != java/lang/Object; c = c.getSuperclass())
        {
            Method arr$[] = c.getDeclaredMethods();
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Method method = arr$[i$];
                if(canObtainExpectedTypeFrom(method))
                    return expectedTypeFrom(method);
            }

        }

        throw new Error((new StringBuilder()).append("Cannot determine correct type for ").append(methodName).append("() method.").toString());
    }

    protected boolean canObtainExpectedTypeFrom(Method method)
    {
        return method.getName().equals(methodName) && method.getParameterTypes().length == expectedNumberOfParameters && !method.isSynthetic();
    }

    protected Class expectedTypeFrom(Method method)
    {
        return method.getParameterTypes()[typedParameter];
    }

    private final String methodName;
    private final int expectedNumberOfParameters;
    private final int typedParameter;
}
