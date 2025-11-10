// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorReportingRunner.java

package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.internal.runners:
//            InitializationError

public class ErrorReportingRunner extends Runner
{

    public ErrorReportingRunner(Class testClass, Throwable cause)
    {
        if(testClass == null)
        {
            throw new NullPointerException("Test class cannot be null");
        } else
        {
            this.testClass = testClass;
            causes = getCauses(cause);
            return;
        }
    }

    public Description getDescription()
    {
        Description description = Description.createSuiteDescription(testClass);
        Throwable each;
        for(Iterator i$ = causes.iterator(); i$.hasNext(); description.addChild(describeCause(each)))
            each = (Throwable)i$.next();

        return description;
    }

    public void run(RunNotifier notifier)
    {
        Throwable each;
        for(Iterator i$ = causes.iterator(); i$.hasNext(); runCause(each, notifier))
            each = (Throwable)i$.next();

    }

    private List getCauses(Throwable cause)
    {
        if(cause instanceof InvocationTargetException)
            return getCauses(cause.getCause());
        if(cause instanceof InitializationError)
            return ((InitializationError)cause).getCauses();
        if(cause instanceof org.junit.internal.runners.InitializationError)
            return ((org.junit.internal.runners.InitializationError)cause).getCauses();
        else
            return Arrays.asList(new Throwable[] {
                cause
            });
    }

    private Description describeCause(Throwable child)
    {
        return Description.createTestDescription(testClass, "initializationError");
    }

    private void runCause(Throwable child, RunNotifier notifier)
    {
        Description description = describeCause(child);
        notifier.fireTestStarted(description);
        notifier.fireTestFailure(new Failure(description, child));
        notifier.fireTestFinished(description);
    }

    private final List causes;
    private final Class testClass;
}
