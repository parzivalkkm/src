// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit3Builder.java

package org.junit.internal.builders;

import junit.framework.TestCase;
import org.junit.internal.runners.JUnit38ClassRunner;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

public class JUnit3Builder extends RunnerBuilder
{

    public JUnit3Builder()
    {
    }

    public Runner runnerForClass(Class testClass)
        throws Throwable
    {
        if(isPre4Test(testClass))
            return new JUnit38ClassRunner(testClass);
        else
            return null;
    }

    boolean isPre4Test(Class testClass)
    {
        return junit/framework/TestCase.isAssignableFrom(testClass);
    }
}
