// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FailureList.java

package org.junit.experimental.results;

import java.util.Iterator;
import java.util.List;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

class FailureList
{

    public FailureList(List failures)
    {
        this.failures = failures;
    }

    public Result result()
    {
        Result result = new Result();
        RunListener listener = result.createListener();
        for(Iterator i$ = failures.iterator(); i$.hasNext();)
        {
            Failure failure = (Failure)i$.next();
            try
            {
                listener.testFailure(failure);
            }
            catch(Exception e)
            {
                throw new RuntimeException("I can't believe this happened");
            }
        }

        return result;
    }

    private final List failures;
}
