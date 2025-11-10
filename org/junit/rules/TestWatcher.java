// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestWatcher.java

package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import org.junit.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public abstract class TestWatcher
    implements TestRule
{

    public TestWatcher()
    {
    }

    public Statement apply(final Statement base, final Description description)
    {
        return new Statement() {

            public void evaluate()
                throws Throwable
            {
                List errors;
                errors = new ArrayList();
                startingQuietly(description, errors);
                base.evaluate();
                succeededQuietly(description, errors);
                finishedQuietly(description, errors);
                break MISSING_BLOCK_LABEL_143;
                org.junit.internal.AssumptionViolatedException e;
                e;
                errors.add(e);
                skippedQuietly(e, description, errors);
                finishedQuietly(description, errors);
                break MISSING_BLOCK_LABEL_143;
                e;
                errors.add(e);
                failedQuietly(e, description, errors);
                finishedQuietly(description, errors);
                break MISSING_BLOCK_LABEL_143;
                Exception exception;
                exception;
                finishedQuietly(description, errors);
                throw exception;
                MultipleFailureException.assertEmpty(errors);
                return;
            }

            final Description val$description;
            final Statement val$base;
            final TestWatcher this$0;

            
                throws Exception
            {
                this$0 = TestWatcher.this;
                description = description1;
                base = statement;
                super();
            }
        }
;
    }

    private void succeededQuietly(Description description, List errors)
    {
        try
        {
            succeeded(description);
        }
        catch(Throwable e)
        {
            errors.add(e);
        }
    }

    private void failedQuietly(Throwable e, Description description, List errors)
    {
        try
        {
            failed(e, description);
        }
        catch(Throwable e1)
        {
            errors.add(e1);
        }
    }

    private void skippedQuietly(org.junit.internal.AssumptionViolatedException e, Description description, List errors)
    {
        try
        {
            if(e instanceof AssumptionViolatedException)
                skipped((AssumptionViolatedException)e, description);
            else
                skipped(e, description);
        }
        catch(Throwable e1)
        {
            errors.add(e1);
        }
    }

    private void startingQuietly(Description description, List errors)
    {
        try
        {
            starting(description);
        }
        catch(Throwable e)
        {
            errors.add(e);
        }
    }

    private void finishedQuietly(Description description, List errors)
    {
        try
        {
            finished(description);
        }
        catch(Throwable e)
        {
            errors.add(e);
        }
    }

    protected void succeeded(Description description1)
    {
    }

    protected void failed(Throwable throwable, Description description1)
    {
    }

    protected void skipped(AssumptionViolatedException e, Description description)
    {
        org.junit.internal.AssumptionViolatedException asInternalException = e;
        skipped(asInternalException, description);
    }

    /**
     * @deprecated Method skipped is deprecated
     */

    protected void skipped(org.junit.internal.AssumptionViolatedException assumptionviolatedexception, Description description1)
    {
    }

    protected void starting(Description description1)
    {
    }

    protected void finished(Description description1)
    {
    }





}
