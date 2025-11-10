// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSafeMatcher.java

package org.junit.internal.matchers;

import java.lang.reflect.Method;
import org.hamcrest.BaseMatcher;
import org.junit.internal.MethodSorter;

/**
 * @deprecated Class TypeSafeMatcher is deprecated
 */

public abstract class TypeSafeMatcher extends BaseMatcher
{

    public abstract boolean matchesSafely(Object obj);

    protected TypeSafeMatcher()
    {
        expectedType = findExpectedType(getClass());
    }

    private static Class findExpectedType(Class fromClass)
    {
        for(Class c = fromClass; c != java/lang/Object; c = c.getSuperclass())
        {
            Method arr$[] = MethodSorter.getDeclaredMethods(c);
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Method method = arr$[i$];
                if(isMatchesSafelyMethod(method))
                    return method.getParameterTypes()[0];
            }

        }

        throw new Error("Cannot determine correct type for matchesSafely() method.");
    }

    private static boolean isMatchesSafelyMethod(Method method)
    {
        return method.getName().equals("matchesSafely") && method.getParameterTypes().length == 1 && !method.isSynthetic();
    }

    protected TypeSafeMatcher(Class expectedType)
    {
        this.expectedType = expectedType;
    }

    public final boolean matches(Object item)
    {
        return item != null && expectedType.isInstance(item) && matchesSafely(item);
    }

    private Class expectedType;
}
