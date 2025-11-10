// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IgnoredBuilder.java

package org.junit.internal.builders;

import org.junit.Ignore;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

// Referenced classes of package org.junit.internal.builders:
//            IgnoredClassRunner

public class IgnoredBuilder extends RunnerBuilder
{

    public IgnoredBuilder()
    {
    }

    public Runner runnerForClass(Class testClass)
    {
        if(testClass.getAnnotation(org/junit/Ignore) != null)
            return new IgnoredClassRunner(testClass);
        else
            return null;
    }
}
