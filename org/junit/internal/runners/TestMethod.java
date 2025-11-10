// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestMethod.java

package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.junit.*;

// Referenced classes of package org.junit.internal.runners:
//            TestClass

/**
 * @deprecated Class TestMethod is deprecated
 */

public class TestMethod
{

    public TestMethod(Method method, TestClass testClass)
    {
        this.method = method;
        this.testClass = testClass;
    }

    public boolean isIgnored()
    {
        return method.getAnnotation(org/junit/Ignore) != null;
    }

    public long getTimeout()
    {
        Test annotation = (Test)method.getAnnotation(org/junit/Test);
        if(annotation == null)
        {
            return 0L;
        } else
        {
            long timeout = annotation.timeout();
            return timeout;
        }
    }

    protected Class getExpectedException()
    {
        Test annotation = (Test)method.getAnnotation(org/junit/Test);
        if(annotation == null || annotation.expected() == org/junit/Test$None)
            return null;
        else
            return annotation.expected();
    }

    boolean isUnexpected(Throwable exception)
    {
        return !getExpectedException().isAssignableFrom(exception.getClass());
    }

    boolean expectsException()
    {
        return getExpectedException() != null;
    }

    List getBefores()
    {
        return testClass.getAnnotatedMethods(org/junit/Before);
    }

    List getAfters()
    {
        return testClass.getAnnotatedMethods(org/junit/After);
    }

    public void invoke(Object test)
        throws IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        method.invoke(test, new Object[0]);
    }

    private final Method method;
    private TestClass testClass;
}
