// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestWatchman.java

package org.junit.rules;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            MethodRule

/**
 * @deprecated Class TestWatchman is deprecated
 */

public class TestWatchman
    implements MethodRule
{

    public TestWatchman()
    {
    }

    public Statement apply(final Statement base, final FrameworkMethod method, Object target)
    {
        return new Statement() {

            public void evaluate()
                throws Throwable
            {
                starting(method);
                try
                {
                    base.evaluate();
                    succeeded(method);
                }
                catch(AssumptionViolatedException e)
                {
                    throw e;
                }
                catch(Throwable e)
                {
                    failed(e, method);
                    throw e;
                }
                finished(method);
                break MISSING_BLOCK_LABEL_75;
                Exception exception;
                exception;
                finished(method);
                throw exception;
            }

            final FrameworkMethod val$method;
            final Statement val$base;
            final TestWatchman this$0;

            
                throws Throwable
            {
                this$0 = TestWatchman.this;
                method = frameworkmethod;
                base = statement;
                super();
            }
        }
;
    }

    public void succeeded(FrameworkMethod frameworkmethod)
    {
    }

    public void failed(Throwable throwable, FrameworkMethod frameworkmethod)
    {
    }

    public void starting(FrameworkMethod frameworkmethod)
    {
    }

    public void finished(FrameworkMethod frameworkmethod)
    {
    }
}
