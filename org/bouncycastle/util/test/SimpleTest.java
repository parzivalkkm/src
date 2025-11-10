// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.test;

import java.io.PrintStream;
import org.bouncycastle.util.Arrays;

// Referenced classes of package org.bouncycastle.util.test:
//            TestFailedException, Test, SimpleTestResult, TestResult

public abstract class SimpleTest
    implements Test
{

    public SimpleTest()
    {
    }

    public abstract String getName();

    private TestResult success()
    {
        return SimpleTestResult.successful(this, "Okay");
    }

    protected void fail(String s)
    {
        throw new TestFailedException(SimpleTestResult.failed(this, s));
    }

    protected void fail(String s, Throwable throwable)
    {
        throw new TestFailedException(SimpleTestResult.failed(this, s, throwable));
    }

    protected void fail(String s, Object obj, Object obj1)
    {
        throw new TestFailedException(SimpleTestResult.failed(this, s, obj, obj1));
    }

    protected boolean areEqual(byte abyte0[], byte abyte1[])
    {
        return Arrays.areEqual(abyte0, abyte1);
    }

    public TestResult perform()
    {
        performTest();
        return success();
        Object obj;
        obj;
        return ((TestFailedException) (obj)).getResult();
        obj;
        return SimpleTestResult.failed(this, "Exception: " + obj, ((Throwable) (obj)));
    }

    protected static void runTest(Test test)
    {
        runTest(test, System.out);
    }

    protected static void runTest(Test test, PrintStream printstream)
    {
        TestResult testresult = test.perform();
        printstream.println(testresult.toString());
        if(testresult.getException() != null)
            testresult.getException().printStackTrace(printstream);
    }

    public abstract void performTest()
        throws Exception;
}
