// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.test;


// Referenced classes of package org.bouncycastle.util.test:
//            TestResult, Test

public class SimpleTestResult
    implements TestResult
{

    public SimpleTestResult(boolean flag, String s)
    {
        success = flag;
        message = s;
    }

    public SimpleTestResult(boolean flag, String s, Throwable throwable)
    {
        success = flag;
        message = s;
        exception = throwable;
    }

    public static TestResult successful(Test test, String s)
    {
        return new SimpleTestResult(true, test.getName() + ": " + s);
    }

    public static TestResult failed(Test test, String s)
    {
        return new SimpleTestResult(false, test.getName() + ": " + s);
    }

    public static TestResult failed(Test test, String s, Throwable throwable)
    {
        return new SimpleTestResult(false, test.getName() + ": " + s, throwable);
    }

    public static TestResult failed(Test test, String s, Object obj, Object obj1)
    {
        return failed(test, s + SEPARATOR + "Expected: " + obj + SEPARATOR + "Found   : " + obj1);
    }

    public static String failedMessage(String s, String s1, String s2, String s3)
    {
        StringBuffer stringbuffer = new StringBuffer(s);
        stringbuffer.append(" failing ").append(s1);
        stringbuffer.append(SEPARATOR).append("    expected: ").append(s2);
        stringbuffer.append(SEPARATOR).append("    got     : ").append(s3);
        return stringbuffer.toString();
    }

    public boolean isSuccessful()
    {
        return success;
    }

    public String toString()
    {
        return message;
    }

    public Throwable getException()
    {
        return exception;
    }

    private static final String SEPARATOR = System.getProperty("line.separator");
    private boolean success;
    private String message;
    private Throwable exception;

}
