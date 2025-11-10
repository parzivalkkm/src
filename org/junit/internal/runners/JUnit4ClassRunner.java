// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4ClassRunner.java

package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.*;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.*;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

// Referenced classes of package org.junit.internal.runners:
//            TestClass, MethodValidator, ClassRoadie, MethodRoadie, 
//            TestMethod, InitializationError

/**
 * @deprecated Class JUnit4ClassRunner is deprecated
 */

public class JUnit4ClassRunner extends Runner
    implements Filterable, Sortable
{

    public JUnit4ClassRunner(Class klass)
        throws InitializationError
    {
        testClass = new TestClass(klass);
        validate();
    }

    protected List getTestMethods()
    {
        return testClass.getTestMethods();
    }

    protected void validate()
        throws InitializationError
    {
        MethodValidator methodValidator = new MethodValidator(testClass);
        methodValidator.validateMethodsForDefaultRunner();
        methodValidator.assertValid();
    }

    public void run(final RunNotifier notifier)
    {
        (new ClassRoadie(notifier, testClass, getDescription(), new Runnable() {

            public void run()
            {
                runMethods(notifier);
            }

            final RunNotifier val$notifier;
            final JUnit4ClassRunner this$0;

            
            {
                this$0 = JUnit4ClassRunner.this;
                notifier = runnotifier;
                super();
            }
        }
)).runProtected();
    }

    protected void runMethods(RunNotifier notifier)
    {
        Method method;
        for(Iterator i$ = testMethods.iterator(); i$.hasNext(); invokeTestMethod(method, notifier))
            method = (Method)i$.next();

    }

    public Description getDescription()
    {
        Description spec = Description.createSuiteDescription(getName(), classAnnotations());
        List testMethods = this.testMethods;
        Method method;
        for(Iterator i$ = testMethods.iterator(); i$.hasNext(); spec.addChild(methodDescription(method)))
            method = (Method)i$.next();

        return spec;
    }

    protected Annotation[] classAnnotations()
    {
        return testClass.getJavaClass().getAnnotations();
    }

    protected String getName()
    {
        return getTestClass().getName();
    }

    protected Object createTest()
        throws Exception
    {
        return getTestClass().getConstructor().newInstance(new Object[0]);
    }

    protected void invokeTestMethod(Method method, RunNotifier notifier)
    {
        Description description = methodDescription(method);
        Object test;
        try
        {
            test = createTest();
        }
        catch(InvocationTargetException e)
        {
            testAborted(notifier, description, e.getCause());
            return;
        }
        catch(Exception e)
        {
            testAborted(notifier, description, e);
            return;
        }
        TestMethod testMethod = wrapMethod(method);
        (new MethodRoadie(test, testMethod, notifier, description)).run();
    }

    private void testAborted(RunNotifier notifier, Description description, Throwable e)
    {
        notifier.fireTestStarted(description);
        notifier.fireTestFailure(new Failure(description, e));
        notifier.fireTestFinished(description);
    }

    protected TestMethod wrapMethod(Method method)
    {
        return new TestMethod(method, testClass);
    }

    protected String testName(Method method)
    {
        return method.getName();
    }

    protected Description methodDescription(Method method)
    {
        return Description.createTestDescription(getTestClass().getJavaClass(), testName(method), testAnnotations(method));
    }

    protected Annotation[] testAnnotations(Method method)
    {
        return method.getAnnotations();
    }

    public void filter(Filter filter)
        throws NoTestsRemainException
    {
        Iterator iter = testMethods.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Method method = (Method)iter.next();
            if(!filter.shouldRun(methodDescription(method)))
                iter.remove();
        } while(true);
        if(testMethods.isEmpty())
            throw new NoTestsRemainException();
        else
            return;
    }

    public void sort(final Sorter sorter)
    {
        Collections.sort(testMethods, new Comparator() {

            public int compare(Method o1, Method o2)
            {
                return sorter.compare(methodDescription(o1), methodDescription(o2));
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Method)x0, (Method)x1);
            }

            final Sorter val$sorter;
            final JUnit4ClassRunner this$0;

            
            {
                this$0 = JUnit4ClassRunner.this;
                sorter = sorter1;
                super();
            }
        }
);
    }

    protected TestClass getTestClass()
    {
        return testClass;
    }

    private final List testMethods = getTestMethods();
    private TestClass testClass;
}
