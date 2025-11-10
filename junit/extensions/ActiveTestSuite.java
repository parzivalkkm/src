// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActiveTestSuite.java

package junit.extensions;

import junit.framework.*;

public class ActiveTestSuite extends TestSuite
{

    public ActiveTestSuite()
    {
    }

    public ActiveTestSuite(Class theClass)
    {
        super(theClass);
    }

    public ActiveTestSuite(String name)
    {
        super(name);
    }

    public ActiveTestSuite(Class theClass, String name)
    {
        super(theClass, name);
    }

    public void run(TestResult result)
    {
        fActiveTestDeathCount = 0;
        super.run(result);
        waitUntilFinished();
    }

    public void runTest(final Test test, final TestResult result)
    {
        Thread t = new Thread() {

            public void run()
            {
                test.run(result);
                runFinished();
                break MISSING_BLOCK_LABEL_33;
                Exception exception;
                exception;
                runFinished();
                throw exception;
            }

            final Test val$test;
            final TestResult val$result;
            final ActiveTestSuite this$0;

            
            {
                this$0 = ActiveTestSuite.this;
                test = test1;
                result = testresult;
                super();
            }
        }
;
        t.start();
    }

    synchronized void waitUntilFinished()
    {
        while(fActiveTestDeathCount < testCount()) 
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                return;
            }
    }

    public synchronized void runFinished()
    {
        fActiveTestDeathCount++;
        notifyAll();
    }

    private volatile int fActiveTestDeathCount;
}
