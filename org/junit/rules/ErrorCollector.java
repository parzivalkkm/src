// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorCollector.java

package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.hamcrest.Matcher;
import org.junit.Assert;
import org.junit.runners.model.MultipleFailureException;

// Referenced classes of package org.junit.rules:
//            Verifier

public class ErrorCollector extends Verifier
{

    public ErrorCollector()
    {
        errors = new ArrayList();
    }

    protected void verify()
        throws Throwable
    {
        MultipleFailureException.assertEmpty(errors);
    }

    public void addError(Throwable error)
    {
        errors.add(error);
    }

    public void checkThat(Object value, Matcher matcher)
    {
        checkThat("", value, matcher);
    }

    public void checkThat(final String reason, final Object value, final Matcher matcher)
    {
        checkSucceeds(new Callable() {

            public Object call()
                throws Exception
            {
                Assert.assertThat(reason, value, matcher);
                return value;
            }

            final String val$reason;
            final Object val$value;
            final Matcher val$matcher;
            final ErrorCollector this$0;

            
            {
                this$0 = ErrorCollector.this;
                reason = s;
                value = obj;
                matcher = matcher1;
                super();
            }
        }
);
    }

    public Object checkSucceeds(Callable callable)
    {
        try
        {
            return callable.call();
        }
        catch(Throwable e)
        {
            addError(e);
        }
        return null;
    }

    private List errors;
}
