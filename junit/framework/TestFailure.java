// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestFailure.java

package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;

// Referenced classes of package junit.framework:
//            AssertionFailedError, Test

public class TestFailure
{

    public TestFailure(Test failedTest, Throwable thrownException)
    {
        fFailedTest = failedTest;
        fThrownException = thrownException;
    }

    public Test failedTest()
    {
        return fFailedTest;
    }

    public Throwable thrownException()
    {
        return fThrownException;
    }

    public String toString()
    {
        return (new StringBuilder()).append(fFailedTest).append(": ").append(fThrownException.getMessage()).toString();
    }

    public String trace()
    {
        StringWriter stringWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(stringWriter);
        thrownException().printStackTrace(writer);
        return stringWriter.toString();
    }

    public String exceptionMessage()
    {
        return thrownException().getMessage();
    }

    public boolean isFailure()
    {
        return thrownException() instanceof AssertionFailedError;
    }

    protected Test fFailedTest;
    protected Throwable fThrownException;
}
