// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalResource.java

package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public abstract class ExternalResource
    implements TestRule
{

    public ExternalResource()
    {
    }

    public Statement apply(Statement base, Description description)
    {
        return statement(base);
    }

    private Statement statement(final Statement base)
    {
        return new Statement() {

            public void evaluate()
                throws Throwable
            {
                before();
                base.evaluate();
                after();
                break MISSING_BLOCK_LABEL_34;
                Exception exception;
                exception;
                after();
                throw exception;
            }

            final Statement val$base;
            final ExternalResource this$0;

            
                throws Throwable
            {
                this$0 = ExternalResource.this;
                base = statement1;
                super();
            }
        }
;
    }

    protected void before()
        throws Throwable
    {
    }

    protected void after()
    {
    }
}
