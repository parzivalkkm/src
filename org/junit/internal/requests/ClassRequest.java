// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassRequest.java

package org.junit.internal.requests;

import org.junit.internal.builders.AllDefaultPossibilitiesBuilder;
import org.junit.runner.Request;
import org.junit.runner.Runner;

public class ClassRequest extends Request
{

    public ClassRequest(Class testClass, boolean canUseSuiteMethod)
    {
        runnerLock = new Object();
        fTestClass = testClass;
        this.canUseSuiteMethod = canUseSuiteMethod;
    }

    public ClassRequest(Class testClass)
    {
        this(testClass, true);
    }

    public Runner getRunner()
    {
        if(runner == null)
            synchronized(runnerLock)
            {
                if(runner == null)
                    runner = (new AllDefaultPossibilitiesBuilder(canUseSuiteMethod)).safeRunnerForClass(fTestClass);
            }
        return runner;
    }

    private final Object runnerLock;
    private final Class fTestClass;
    private final boolean canUseSuiteMethod;
    private volatile Runner runner;
}
