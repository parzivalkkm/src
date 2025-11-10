// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestResult.java

package junit.framework;

import java.util.*;

// Referenced classes of package junit.framework:
//            TestFailure, TestListener, AssertionFailedError, Protectable, 
//            Test, TestCase

public class TestResult
{

    public TestResult()
    {
        fFailures = new ArrayList();
        fErrors = new ArrayList();
        fListeners = new ArrayList();
        fRunTests = 0;
        fStop = false;
    }

    public synchronized void addError(Test test, Throwable e)
    {
        fErrors.add(new TestFailure(test, e));
        TestListener each;
        for(Iterator i$ = cloneListeners().iterator(); i$.hasNext(); each.addError(test, e))
            each = (TestListener)i$.next();

    }

    public synchronized void addFailure(Test test, AssertionFailedError e)
    {
        fFailures.add(new TestFailure(test, e));
        TestListener each;
        for(Iterator i$ = cloneListeners().iterator(); i$.hasNext(); each.addFailure(test, e))
            each = (TestListener)i$.next();

    }

    public synchronized void addListener(TestListener listener)
    {
        fListeners.add(listener);
    }

    public synchronized void removeListener(TestListener listener)
    {
        fListeners.remove(listener);
    }

    private synchronized List cloneListeners()
    {
        List result = new ArrayList();
        result.addAll(fListeners);
        return result;
    }

    public void endTest(Test test)
    {
        TestListener each;
        for(Iterator i$ = cloneListeners().iterator(); i$.hasNext(); each.endTest(test))
            each = (TestListener)i$.next();

    }

    public synchronized int errorCount()
    {
        return fErrors.size();
    }

    public synchronized Enumeration errors()
    {
        return Collections.enumeration(fErrors);
    }

    public synchronized int failureCount()
    {
        return fFailures.size();
    }

    public synchronized Enumeration failures()
    {
        return Collections.enumeration(fFailures);
    }

    protected void run(final TestCase test)
    {
        startTest(test);
        Protectable p = new Protectable() {

            public void protect()
                throws Throwable
            {
                test.runBare();
            }

            final TestCase val$test;
            final TestResult this$0;

            
                throws Throwable
            {
                this$0 = TestResult.this;
                test = testcase;
                super();
            }
        }
;
        runProtected(test, p);
        endTest(test);
    }

    public synchronized int runCount()
    {
        return fRunTests;
    }

    public void runProtected(Test test, Protectable p)
    {
        try
        {
            p.protect();
        }
        catch(AssertionFailedError e)
        {
            addFailure(test, e);
        }
        catch(ThreadDeath e)
        {
            throw e;
        }
        catch(Throwable e)
        {
            addError(test, e);
        }
    }

    public synchronized boolean shouldStop()
    {
        return fStop;
    }

    public void startTest(Test test)
    {
        int count = test.countTestCases();
        synchronized(this)
        {
            fRunTests += count;
        }
        TestListener each;
        for(Iterator i$ = cloneListeners().iterator(); i$.hasNext(); each.startTest(test))
            each = (TestListener)i$.next();

    }

    public synchronized void stop()
    {
        fStop = true;
    }

    public synchronized boolean wasSuccessful()
    {
        return failureCount() == 0 && errorCount() == 0;
    }

    protected List fFailures;
    protected List fErrors;
    protected List fListeners;
    protected int fRunTests;
    private boolean fStop;
}
