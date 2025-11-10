// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExpectedException.java

package org.junit.rules;

import org.hamcrest.*;
import org.junit.Assert;
import org.junit.internal.matchers.ThrowableCauseMatcher;
import org.junit.internal.matchers.ThrowableMessageMatcher;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            ExpectedExceptionMatcherBuilder, TestRule

public class ExpectedException
    implements TestRule
{
    private class ExpectedExceptionStatement extends Statement
    {

        public void evaluate()
            throws Throwable
        {
            try
            {
                next.evaluate();
            }
            catch(Throwable e)
            {
                handleException(e);
                return;
            }
            if(isAnyExceptionExpected())
                failDueToMissingException();
        }

        private final Statement next;
        final ExpectedException this$0;

        public ExpectedExceptionStatement(Statement base)
        {
            this$0 = ExpectedException.this;
            super();
            next = base;
        }
    }


    public static ExpectedException none()
    {
        return new ExpectedException();
    }

    private ExpectedException()
    {
        missingExceptionMessage = "Expected test to throw %s";
    }

    /**
     * @deprecated Method handleAssertionErrors is deprecated
     */

    public ExpectedException handleAssertionErrors()
    {
        return this;
    }

    /**
     * @deprecated Method handleAssumptionViolatedExceptions is deprecated
     */

    public ExpectedException handleAssumptionViolatedExceptions()
    {
        return this;
    }

    public ExpectedException reportMissingExceptionWithMessage(String message)
    {
        missingExceptionMessage = message;
        return this;
    }

    public Statement apply(Statement base, Description description)
    {
        return new ExpectedExceptionStatement(base);
    }

    public void expect(Matcher matcher)
    {
        matcherBuilder.add(matcher);
    }

    public void expect(Class type)
    {
        expect(CoreMatchers.instanceOf(type));
    }

    public void expectMessage(String substring)
    {
        expectMessage(CoreMatchers.containsString(substring));
    }

    public void expectMessage(Matcher matcher)
    {
        expect(ThrowableMessageMatcher.hasMessage(matcher));
    }

    public void expectCause(Matcher expectedCause)
    {
        expect(ThrowableCauseMatcher.hasCause(expectedCause));
    }

    private void handleException(Throwable e)
        throws Throwable
    {
        if(isAnyExceptionExpected())
            Assert.assertThat(e, matcherBuilder.build());
        else
            throw e;
    }

    private boolean isAnyExceptionExpected()
    {
        return matcherBuilder.expectsThrowable();
    }

    private void failDueToMissingException()
        throws AssertionError
    {
        Assert.fail(missingExceptionMessage());
    }

    private String missingExceptionMessage()
    {
        String expectation = StringDescription.toString(matcherBuilder.build());
        return String.format(missingExceptionMessage, new Object[] {
            expectation
        });
    }

    private final ExpectedExceptionMatcherBuilder matcherBuilder = new ExpectedExceptionMatcherBuilder();
    private String missingExceptionMessage;



}
