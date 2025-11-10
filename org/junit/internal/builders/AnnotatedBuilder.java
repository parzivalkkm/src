// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotatedBuilder.java

package org.junit.internal.builders;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.junit.runner.RunWith;
import org.junit.runner.Runner;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerBuilder;

public class AnnotatedBuilder extends RunnerBuilder
{

    public AnnotatedBuilder(RunnerBuilder suiteBuilder)
    {
        this.suiteBuilder = suiteBuilder;
    }

    public Runner runnerForClass(Class testClass)
        throws Exception
    {
        for(Class currentTestClass = testClass; currentTestClass != null; currentTestClass = getEnclosingClassForNonStaticMemberClass(currentTestClass))
        {
            RunWith annotation = (RunWith)currentTestClass.getAnnotation(org/junit/runner/RunWith);
            if(annotation != null)
                return buildRunner(annotation.value(), testClass);
        }

        return null;
    }

    private Class getEnclosingClassForNonStaticMemberClass(Class currentTestClass)
    {
        if(currentTestClass.isMemberClass() && !Modifier.isStatic(currentTestClass.getModifiers()))
            return currentTestClass.getEnclosingClass();
        else
            return null;
    }

    public Runner buildRunner(Class runnerClass, Class testClass)
        throws Exception
    {
        try
        {
            return (Runner)runnerClass.getConstructor(new Class[] {
                java/lang/Class
            }).newInstance(new Object[] {
                testClass
            });
        }
        catch(NoSuchMethodException e) { }
        try
        {
            return (Runner)runnerClass.getConstructor(new Class[] {
                java/lang/Class, org/junit/runners/model/RunnerBuilder
            }).newInstance(new Object[] {
                testClass, suiteBuilder
            });
        }
        catch(NoSuchMethodException e2)
        {
            String simpleName = runnerClass.getSimpleName();
            throw new InitializationError(String.format("Custom runner class %s should have a public constructor with signature %s(Class testClass)", new Object[] {
                simpleName, simpleName
            }));
        }
    }

    private static final String CONSTRUCTOR_ERROR_FORMAT = "Custom runner class %s should have a public constructor with signature %s(Class testClass)";
    private final RunnerBuilder suiteBuilder;
}
