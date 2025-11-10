// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunListener.java

package org.junit.runner.notification;

import java.lang.annotation.Annotation;
import org.junit.runner.Description;
import org.junit.runner.Result;

// Referenced classes of package org.junit.runner.notification:
//            Failure

public class RunListener
{
    public static interface ThreadSafe
        extends Annotation
    {
    }


    public RunListener()
    {
    }

    public void testRunStarted(Description description1)
        throws Exception
    {
    }

    public void testRunFinished(Result result1)
        throws Exception
    {
    }

    public void testStarted(Description description1)
        throws Exception
    {
    }

    public void testFinished(Description description1)
        throws Exception
    {
    }

    public void testFailure(Failure failure1)
        throws Exception
    {
    }

    public void testAssumptionFailure(Failure failure1)
    {
    }

    public void testIgnored(Description description1)
        throws Exception
    {
    }
}
