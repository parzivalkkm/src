// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestClass.java

package org.junit.internal.runners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;
import org.junit.*;
import org.junit.internal.MethodSorter;

/**
 * @deprecated Class TestClass is deprecated
 */

public class TestClass
{

    public TestClass(Class klass)
    {
        this.klass = klass;
    }

    public List getTestMethods()
    {
        return getAnnotatedMethods(org/junit/Test);
    }

    List getBefores()
    {
        return getAnnotatedMethods(org/junit/BeforeClass);
    }

    List getAfters()
    {
        return getAnnotatedMethods(org/junit/AfterClass);
    }

    public List getAnnotatedMethods(Class annotationClass)
    {
        List results = new ArrayList();
        for(Iterator i$ = getSuperClasses(klass).iterator(); i$.hasNext();)
        {
            Class eachClass = (Class)i$.next();
            Method methods[] = MethodSorter.getDeclaredMethods(eachClass);
            Method arr$[] = methods;
            int len$ = arr$.length;
            int i$ = 0;
            while(i$ < len$) 
            {
                Method eachMethod = arr$[i$];
                java.lang.annotation.Annotation annotation = eachMethod.getAnnotation(annotationClass);
                if(annotation != null && !isShadowed(eachMethod, results))
                    results.add(eachMethod);
                i$++;
            }
        }

        if(runsTopToBottom(annotationClass))
            Collections.reverse(results);
        return results;
    }

    private boolean runsTopToBottom(Class annotation)
    {
        return annotation.equals(org/junit/Before) || annotation.equals(org/junit/BeforeClass);
    }

    private boolean isShadowed(Method method, List results)
    {
        for(Iterator i$ = results.iterator(); i$.hasNext();)
        {
            Method each = (Method)i$.next();
            if(isShadowed(method, each))
                return true;
        }

        return false;
    }

    private boolean isShadowed(Method current, Method previous)
    {
        if(!previous.getName().equals(current.getName()))
            return false;
        if(previous.getParameterTypes().length != current.getParameterTypes().length)
            return false;
        for(int i = 0; i < previous.getParameterTypes().length; i++)
            if(!previous.getParameterTypes()[i].equals(current.getParameterTypes()[i]))
                return false;

        return true;
    }

    private List getSuperClasses(Class testClass)
    {
        ArrayList results = new ArrayList();
        for(Class current = testClass; current != null; current = current.getSuperclass())
            results.add(current);

        return results;
    }

    public Constructor getConstructor()
        throws SecurityException, NoSuchMethodException
    {
        return klass.getConstructor(new Class[0]);
    }

    public Class getJavaClass()
    {
        return klass;
    }

    public String getName()
    {
        return klass.getName();
    }

    private final Class klass;
}
