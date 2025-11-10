// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestSetup.java

package junit.extensions;

import junit.framework.*;

// Referenced classes of package junit.extensions:
//            TestDecorator

public class TestSetup extends TestDecorator
{

    public TestSetup(Test test)
    {
        super(test);
    }

    public void run(final TestResult result)
    {
        Protectable p = new Protectable() {

            public void protect()
                throws Exception
            {
                setUp();
                basicRun(result);
                tearDown();
            }

            final TestResult val$result;
            final TestSetup this$0;

            
                throws Exception
            {
                this$0 = TestSetup.this;
                result = testresult;
                super();
            }
        }
;
        result.runProtected(this, p);
    }

    protected void setUp()
        throws Exception
    {
    }

    protected void tearDown()
        throws Exception
    {
    }
}
