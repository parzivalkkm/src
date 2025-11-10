// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IgnoredClassRunner.java

package org.junit.internal.builders;

import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;

public class IgnoredClassRunner extends Runner
{

    public IgnoredClassRunner(Class testClass)
    {
        clazz = testClass;
    }

    public void run(RunNotifier notifier)
    {
        notifier.fireTestIgnored(getDescription());
    }

    public Description getDescription()
    {
        return Description.createSuiteDescription(clazz);
    }

    private final Class clazz;
}
