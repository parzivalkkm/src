// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodValidator.java

package org.junit.internal.runners;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import org.junit.*;

// Referenced classes of package org.junit.internal.runners:
//            InitializationError, TestClass

/**
 * @deprecated Class MethodValidator is deprecated
 */

public class MethodValidator
{

    public MethodValidator(TestClass testClass)
    {
        this.testClass = testClass;
    }

    public void validateInstanceMethods()
    {
        validateTestMethods(org/junit/After, false);
        validateTestMethods(org/junit/Before, false);
        validateTestMethods(org/junit/Test, false);
        List methods = testClass.getAnnotatedMethods(org/junit/Test);
        if(methods.size() == 0)
            errors.add(new Exception("No runnable methods"));
    }

    public void validateStaticMethods()
    {
        validateTestMethods(org/junit/BeforeClass, true);
        validateTestMethods(org/junit/AfterClass, true);
    }

    public List validateMethodsForDefaultRunner()
    {
        validateNoArgConstructor();
        validateStaticMethods();
        validateInstanceMethods();
        return errors;
    }

    public void assertValid()
        throws InitializationError
    {
        if(!errors.isEmpty())
            throw new InitializationError(errors);
        else
            return;
    }

    public void validateNoArgConstructor()
    {
        try
        {
            testClass.getConstructor();
        }
        catch(Exception e)
        {
            errors.add(new Exception("Test class should have public zero-argument constructor", e));
        }
    }

    private void validateTestMethods(Class annotation, boolean isStatic)
    {
        List methods = testClass.getAnnotatedMethods(annotation);
        Iterator i$ = methods.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Method each = (Method)i$.next();
            if(Modifier.isStatic(each.getModifiers()) != isStatic)
            {
                String state = isStatic ? "should" : "should not";
                errors.add(new Exception((new StringBuilder()).append("Method ").append(each.getName()).append("() ").append(state).append(" be static").toString()));
            }
            if(!Modifier.isPublic(each.getDeclaringClass().getModifiers()))
                errors.add(new Exception((new StringBuilder()).append("Class ").append(each.getDeclaringClass().getName()).append(" should be public").toString()));
            if(!Modifier.isPublic(each.getModifiers()))
                errors.add(new Exception((new StringBuilder()).append("Method ").append(each.getName()).append(" should be public").toString()));
            if(each.getReturnType() != Void.TYPE)
                errors.add(new Exception((new StringBuilder()).append("Method ").append(each.getName()).append(" should be void").toString()));
            if(each.getParameterTypes().length != 0)
                errors.add(new Exception((new StringBuilder()).append("Method ").append(each.getName()).append(" should have no parameters").toString()));
        } while(true);
    }

    private final List errors = new ArrayList();
    private TestClass testClass;
}
