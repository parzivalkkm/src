// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Verifier.java

package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public abstract class Verifier
    implements TestRule
{

    public Verifier()
    {
    }

    public Statement apply(final Statement base, Description description)
    {
        return new Statement() {

            public void evaluate()
                throws Throwable
            {
                base.evaluate();
                verify();
            }

            final Statement val$base;
            final Verifier this$0;

            
                throws Throwable
            {
                this$0 = Verifier.this;
                base = statement;
                super();
            }
        }
;
    }

    protected void verify()
        throws Throwable
    {
    }
}
