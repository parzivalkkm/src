// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassRoadie.java

package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

// Referenced classes of package org.junit.internal.runners:
//            FailedBefore, TestClass

/**
 * @deprecated Class ClassRoadie is deprecated
 */

public class ClassRoadie
{

    public ClassRoadie(RunNotifier notifier, TestClass testClass, Description description, Runnable runnable)
    {
        this.notifier = notifier;
        this.testClass = testClass;
        this.description = description;
        this.runnable = runnable;
    }

    protected void runUnprotected()
    {
        runnable.run();
    }

    protected void addFailure(Throwable targetException)
    {
        notifier.fireTestFailure(new Failure(description, targetException));
    }

    public void runProtected()
    {
        try
        {
            runBefores();
            runUnprotected();
        }
        catch(FailedBefore e)
        {
            runAfters();
            break MISSING_BLOCK_LABEL_30;
        }
        runAfters();
        break MISSING_BLOCK_LABEL_30;
        Exception exception;
        exception;
        runAfters();
        throw exception;
    }

    private void runBefores()
        throws FailedBefore
    {
        try
        {
            try
            {
                List befores = testClass.getBefores();
                Method before;
                for(Iterator i$ = befores.iterator(); i$.hasNext(); before.invoke(null, new Object[0]))
                    before = (Method)i$.next();

            }
            catch(InvocationTargetException e)
            {
                throw e.getTargetException();
            }
        }
        catch(AssumptionViolatedException e)
        {
            throw new FailedBefore();
        }
        catch(Throwable e)
        {
            addFailure(e);
            throw new FailedBefore();
        }
    }

    private void runAfters()
    {
        List afters = testClass.getAfters();
        for(Iterator i$ = afters.iterator(); i$.hasNext();)
        {
            Method after = (Method)i$.next();
            try
            {
                after.invoke(null, new Object[0]);
            }
            catch(InvocationTargetException e)
            {
                addFailure(e.getTargetException());
            }
            catch(Throwable e)
            {
                addFailure(e);
            }
        }

    }

    private RunNotifier notifier;
    private TestClass testClass;
    private Description description;
    private final Runnable runnable;
}
