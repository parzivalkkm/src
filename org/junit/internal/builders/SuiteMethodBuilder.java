// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SuiteMethodBuilder.java

package org.junit.internal.builders;

import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

public class SuiteMethodBuilder extends RunnerBuilder
{

    public SuiteMethodBuilder()
    {
    }

    public Runner runnerForClass(Class each)
        throws Throwable
    {
        if(hasSuiteMethod(each))
            return new SuiteMethod(each);
        else
            return null;
    }

    public boolean hasSuiteMethod(Class testClass)
    {
        try
        {
            testClass.getMethod("suite", new Class[0]);
        }
        catch(NoSuchMethodException e)
        {
            return false;
        }
        return true;
    }
}
