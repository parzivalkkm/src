// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllDefaultPossibilitiesBuilder.java

package org.junit.internal.builders;

import java.util.*;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

// Referenced classes of package org.junit.internal.builders:
//            JUnit4Builder, JUnit3Builder, AnnotatedBuilder, IgnoredBuilder, 
//            SuiteMethodBuilder, NullBuilder

public class AllDefaultPossibilitiesBuilder extends RunnerBuilder
{

    public AllDefaultPossibilitiesBuilder(boolean canUseSuiteMethod)
    {
        this.canUseSuiteMethod = canUseSuiteMethod;
    }

    public Runner runnerForClass(Class testClass)
        throws Throwable
    {
        List builders = Arrays.asList(new RunnerBuilder[] {
            ignoredBuilder(), annotatedBuilder(), suiteMethodBuilder(), junit3Builder(), junit4Builder()
        });
        for(Iterator i$ = builders.iterator(); i$.hasNext();)
        {
            RunnerBuilder each = (RunnerBuilder)i$.next();
            Runner runner = each.safeRunnerForClass(testClass);
            if(runner != null)
                return runner;
        }

        return null;
    }

    protected JUnit4Builder junit4Builder()
    {
        return new JUnit4Builder();
    }

    protected JUnit3Builder junit3Builder()
    {
        return new JUnit3Builder();
    }

    protected AnnotatedBuilder annotatedBuilder()
    {
        return new AnnotatedBuilder(this);
    }

    protected IgnoredBuilder ignoredBuilder()
    {
        return new IgnoredBuilder();
    }

    protected RunnerBuilder suiteMethodBuilder()
    {
        if(canUseSuiteMethod)
            return new SuiteMethodBuilder();
        else
            return new NullBuilder();
    }

    private final boolean canUseSuiteMethod;
}
