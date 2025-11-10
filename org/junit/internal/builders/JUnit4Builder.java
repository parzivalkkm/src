// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4Builder.java

package org.junit.internal.builders;

import org.junit.runner.Runner;
import org.junit.runners.BlockJUnit4ClassRunner;
import org.junit.runners.model.RunnerBuilder;

public class JUnit4Builder extends RunnerBuilder
{

    public JUnit4Builder()
    {
    }

    public Runner runnerForClass(Class testClass)
        throws Throwable
    {
        return new BlockJUnit4ClassRunner(testClass);
    }
}
