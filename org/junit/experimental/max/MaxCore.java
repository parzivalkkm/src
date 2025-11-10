// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxCore.java

package org.junit.experimental.max;

import java.io.File;
import java.lang.annotation.Annotation;
import java.util.*;
import junit.framework.TestSuite;
import org.junit.internal.requests.SortingRequest;
import org.junit.internal.runners.ErrorReportingRunner;
import org.junit.internal.runners.JUnit38ClassRunner;
import org.junit.runner.*;
import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.experimental.max:
//            MaxHistory

public class MaxCore
{

    /**
     * @deprecated Method forFolder is deprecated
     */

    public static MaxCore forFolder(String folderName)
    {
        return storedLocally(new File(folderName));
    }

    public static MaxCore storedLocally(File storedResults)
    {
        return new MaxCore(storedResults);
    }

    private MaxCore(File storedResults)
    {
        history = MaxHistory.forFolder(storedResults);
    }

    public Result run(Class testClass)
    {
        return run(Request.aClass(testClass));
    }

    public Result run(Request request)
    {
        return run(request, new JUnitCore());
    }

    public Result run(Request request, JUnitCore core)
    {
        core.addListener(history.listener());
        return core.run(sortRequest(request).getRunner());
    }

    public Request sortRequest(Request request)
    {
        if(request instanceof SortingRequest)
        {
            return request;
        } else
        {
            List leaves = findLeaves(request);
            Collections.sort(leaves, history.testComparator());
            return constructLeafRequest(leaves);
        }
    }

    private Request constructLeafRequest(List leaves)
    {
        final List runners = new ArrayList();
        Description each;
        for(Iterator i$ = leaves.iterator(); i$.hasNext(); runners.add(buildRunner(each)))
            each = (Description)i$.next();

        return new Request() {

            public Runner getRunner()
            {
                try
                {
                    return new Suite((Class)null, runners) {

                        final _cls1 this$1;

                    
                        throws InitializationError
                    {
                        this$1 = _cls1.this;
                        super(x0, x1);
                    }
                    }
;
                }
                catch(InitializationError e)
                {
                    return new ErrorReportingRunner(null, e);
                }
            }

            final List val$runners;
            final MaxCore this$0;

            
            {
                this$0 = MaxCore.this;
                runners = list;
                super();
            }
        }
;
    }

    private Runner buildRunner(Description each)
    {
        if(each.toString().equals("TestSuite with 0 tests"))
            return Suite.emptySuite();
        if(each.toString().startsWith("malformed JUnit 3 test class: "))
            return new JUnit38ClassRunner(new TestSuite(getMalformedTestClass(each)));
        Class type = each.getTestClass();
        if(type == null)
            throw new RuntimeException((new StringBuilder()).append("Can't build a runner from description [").append(each).append("]").toString());
        String methodName = each.getMethodName();
        if(methodName == null)
            return Request.aClass(type).getRunner();
        else
            return Request.method(type, methodName).getRunner();
    }

    private Class getMalformedTestClass(Description each)
    {
        try
        {
            return Class.forName(each.toString().replace("malformed JUnit 3 test class: ", ""));
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    public List sortedLeavesForTest(Request request)
    {
        return findLeaves(sortRequest(request));
    }

    private List findLeaves(Request request)
    {
        List results = new ArrayList();
        findLeaves(null, request.getRunner().getDescription(), results);
        return results;
    }

    private void findLeaves(Description parent, Description description, List results)
    {
        if(description.getChildren().isEmpty())
        {
            if(description.toString().equals("warning(junit.framework.TestSuite$1)"))
                results.add(Description.createSuiteDescription((new StringBuilder()).append("malformed JUnit 3 test class: ").append(parent).toString(), new Annotation[0]));
            else
                results.add(description);
        } else
        {
            Description each;
            for(Iterator i$ = description.getChildren().iterator(); i$.hasNext(); findLeaves(description, each, results))
                each = (Description)i$.next();

        }
    }

    private static final String MALFORMED_JUNIT_3_TEST_CLASS_PREFIX = "malformed JUnit 3 test class: ";
    private final MaxHistory history;
}
