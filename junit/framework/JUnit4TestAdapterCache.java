// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4TestAdapterCache.java

package junit.framework;

import java.util.*;
import org.junit.runner.Description;
import org.junit.runner.notification.*;

// Referenced classes of package junit.framework:
//            Test, JUnit4TestCaseFacade, TestSuite, TestResult, 
//            JUnit4TestAdapter

public class JUnit4TestAdapterCache extends HashMap
{

    public JUnit4TestAdapterCache()
    {
    }

    public static JUnit4TestAdapterCache getDefault()
    {
        return fInstance;
    }

    public Test asTest(Description description)
    {
        if(description.isSuite())
            return createTest(description);
        if(!containsKey(description))
            put(description, createTest(description));
        return (Test)get(description);
    }

    Test createTest(Description description)
    {
        if(description.isTest())
            return new JUnit4TestCaseFacade(description);
        TestSuite suite = new TestSuite(description.getDisplayName());
        Description child;
        for(Iterator i$ = description.getChildren().iterator(); i$.hasNext(); suite.addTest(asTest(child)))
            child = (Description)i$.next();

        return suite;
    }

    public RunNotifier getNotifier(final TestResult result, JUnit4TestAdapter adapter)
    {
        RunNotifier notifier = new RunNotifier();
        notifier.addListener(new RunListener() {

            public void testFailure(Failure failure)
                throws Exception
            {
                result.addError(asTest(failure.getDescription()), failure.getException());
            }

            public void testFinished(Description description)
                throws Exception
            {
                result.endTest(asTest(description));
            }

            public void testStarted(Description description)
                throws Exception
            {
                result.startTest(asTest(description));
            }

            final TestResult val$result;
            final JUnit4TestAdapterCache this$0;

            
            {
                this$0 = JUnit4TestAdapterCache.this;
                result = testresult;
                super();
            }
        }
);
        return notifier;
    }

    public List asTestList(Description description)
    {
        if(description.isTest())
            return Arrays.asList(new Test[] {
                asTest(description)
            });
        List returnThis = new ArrayList();
        Description child;
        for(Iterator i$ = description.getChildren().iterator(); i$.hasNext(); returnThis.add(asTest(child)))
            child = (Description)i$.next();

        return returnThis;
    }

    private static final long serialVersionUID = 1L;
    private static final JUnit4TestAdapterCache fInstance = new JUnit4TestAdapterCache();

}
