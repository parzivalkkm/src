// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodRoadie.java

package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.*;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.TestTimedOutException;

// Referenced classes of package org.junit.internal.runners:
//            FailedBefore, TestMethod

/**
 * @deprecated Class MethodRoadie is deprecated
 */

public class MethodRoadie
{

    public MethodRoadie(Object test, TestMethod method, RunNotifier notifier, Description description)
    {
        this.test = test;
        this.notifier = notifier;
        this.description = description;
        testMethod = method;
    }

    public void run()
    {
        if(testMethod.isIgnored())
        {
            notifier.fireTestIgnored(description);
            return;
        }
        notifier.fireTestStarted(description);
        long timeout = testMethod.getTimeout();
        if(timeout > 0L)
            runWithTimeout(timeout);
        else
            runTest();
        notifier.fireTestFinished(description);
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        notifier.fireTestFinished(description);
        throw exception;
    }

    private void runWithTimeout(final long timeout)
    {
        runBeforesThenTestThenAfters(new Runnable() {

            public void run()
            {
                ExecutorService service = Executors.newSingleThreadExecutor();
                Callable callable = new Callable() {

                    public Object call()
                        throws Exception
                    {
                        runTestMethod();
                        return null;
                    }

                    final _cls1 this$1;

                    
                    {
                        this$1 = _cls1.this;
                        super();
                    }
                }
;
                Future result = service.submit(callable);
                service.shutdown();
                try
                {
                    boolean terminated = service.awaitTermination(timeout, TimeUnit.MILLISECONDS);
                    if(!terminated)
                        service.shutdownNow();
                    result.get(0L, TimeUnit.MILLISECONDS);
                }
                catch(TimeoutException e)
                {
                    addFailure(new TestTimedOutException(timeout, TimeUnit.MILLISECONDS));
                }
                catch(Exception e)
                {
                    addFailure(e);
                }
            }

            final long val$timeout;
            final MethodRoadie this$0;

            
            {
                this$0 = MethodRoadie.this;
                timeout = l;
                super();
            }
        }
);
    }

    public void runTest()
    {
        runBeforesThenTestThenAfters(new Runnable() {

            public void run()
            {
                runTestMethod();
            }

            final MethodRoadie this$0;

            
            {
                this$0 = MethodRoadie.this;
                super();
            }
        }
);
    }

    public void runBeforesThenTestThenAfters(Runnable test)
    {
        try
        {
            runBefores();
            test.run();
        }
        catch(FailedBefore e)
        {
            runAfters();
            break MISSING_BLOCK_LABEL_43;
        }
        catch(Exception e)
        {
            throw new RuntimeException("test should never throw an exception to this level");
        }
        runAfters();
        break MISSING_BLOCK_LABEL_43;
        Exception exception;
        exception;
        runAfters();
        throw exception;
    }

    protected void runTestMethod()
    {
        try
        {
            testMethod.invoke(test);
            if(testMethod.expectsException())
                addFailure(new AssertionError((new StringBuilder()).append("Expected exception: ").append(testMethod.getExpectedException().getName()).toString()));
        }
        catch(InvocationTargetException e)
        {
            Throwable actual = e.getTargetException();
            if(actual instanceof AssumptionViolatedException)
                return;
            if(!testMethod.expectsException())
                addFailure(actual);
            else
            if(testMethod.isUnexpected(actual))
            {
                String message = (new StringBuilder()).append("Unexpected exception, expected<").append(testMethod.getExpectedException().getName()).append("> but was<").append(actual.getClass().getName()).append(">").toString();
                addFailure(new Exception(message, actual));
            }
        }
        catch(Throwable e)
        {
            addFailure(e);
        }
    }

    private void runBefores()
        throws FailedBefore
    {
        try
        {
            try
            {
                List befores = testMethod.getBefores();
                Method before;
                for(Iterator i$ = befores.iterator(); i$.hasNext(); before.invoke(test, new Object[0]))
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
        List afters = testMethod.getAfters();
        for(Iterator i$ = afters.iterator(); i$.hasNext();)
        {
            Method after = (Method)i$.next();
            try
            {
                after.invoke(test, new Object[0]);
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

    protected void addFailure(Throwable e)
    {
        notifier.fireTestFailure(new Failure(description, e));
    }

    private final Object test;
    private final RunNotifier notifier;
    private final Description description;
    private TestMethod testMethod;
}
