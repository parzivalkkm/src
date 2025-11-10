// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockJUnit4ClassRunner.java

package org.junit.runners;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.junit.*;
import org.junit.internal.runners.model.ReflectiveCallable;
import org.junit.internal.runners.rules.RuleMemberValidator;
import org.junit.internal.runners.statements.*;
import org.junit.rules.*;
import org.junit.runner.Description;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.Statement;
import org.junit.runners.model.TestClass;

// Referenced classes of package org.junit.runners:
//            ParentRunner

public class BlockJUnit4ClassRunner extends ParentRunner
{

    public BlockJUnit4ClassRunner(Class klass)
        throws InitializationError
    {
        super(klass);
    }

    protected void runChild(FrameworkMethod method, RunNotifier notifier)
    {
        Description description = describeChild(method);
        if(isIgnored(method))
            notifier.fireTestIgnored(description);
        else
            runLeaf(methodBlock(method), description, notifier);
    }

    protected boolean isIgnored(FrameworkMethod child)
    {
        return child.getAnnotation(org/junit/Ignore) != null;
    }

    protected Description describeChild(FrameworkMethod method)
    {
        Description description = (Description)methodDescriptions.get(method);
        if(description == null)
        {
            description = Description.createTestDescription(getTestClass().getJavaClass(), testName(method), method.getAnnotations());
            methodDescriptions.putIfAbsent(method, description);
        }
        return description;
    }

    protected List getChildren()
    {
        return computeTestMethods();
    }

    protected List computeTestMethods()
    {
        return getTestClass().getAnnotatedMethods(org/junit/Test);
    }

    protected void collectInitializationErrors(List errors)
    {
        super.collectInitializationErrors(errors);
        validateNoNonStaticInnerClass(errors);
        validateConstructor(errors);
        validateInstanceMethods(errors);
        validateFields(errors);
        validateMethods(errors);
    }

    protected void validateNoNonStaticInnerClass(List errors)
    {
        if(getTestClass().isANonStaticInnerClass())
        {
            String gripe = (new StringBuilder()).append("The inner class ").append(getTestClass().getName()).append(" is not static.").toString();
            errors.add(new Exception(gripe));
        }
    }

    protected void validateConstructor(List errors)
    {
        validateOnlyOneConstructor(errors);
        validateZeroArgConstructor(errors);
    }

    protected void validateOnlyOneConstructor(List errors)
    {
        if(!hasOneConstructor())
        {
            String gripe = "Test class should have exactly one public constructor";
            errors.add(new Exception(gripe));
        }
    }

    protected void validateZeroArgConstructor(List errors)
    {
        if(!getTestClass().isANonStaticInnerClass() && hasOneConstructor() && getTestClass().getOnlyConstructor().getParameterTypes().length != 0)
        {
            String gripe = "Test class should have exactly one public zero-argument constructor";
            errors.add(new Exception(gripe));
        }
    }

    private boolean hasOneConstructor()
    {
        return getTestClass().getJavaClass().getConstructors().length == 1;
    }

    /**
     * @deprecated Method validateInstanceMethods is deprecated
     */

    protected void validateInstanceMethods(List errors)
    {
        validatePublicVoidNoArgMethods(org/junit/After, false, errors);
        validatePublicVoidNoArgMethods(org/junit/Before, false, errors);
        validateTestMethods(errors);
        if(computeTestMethods().size() == 0)
            errors.add(new Exception("No runnable methods"));
    }

    protected void validateFields(List errors)
    {
        RuleMemberValidator.RULE_VALIDATOR.validate(getTestClass(), errors);
    }

    private void validateMethods(List errors)
    {
        RuleMemberValidator.RULE_METHOD_VALIDATOR.validate(getTestClass(), errors);
    }

    protected void validateTestMethods(List errors)
    {
        validatePublicVoidNoArgMethods(org/junit/Test, false, errors);
    }

    protected Object createTest()
        throws Exception
    {
        return getTestClass().getOnlyConstructor().newInstance(new Object[0]);
    }

    protected String testName(FrameworkMethod method)
    {
        return method.getName();
    }

    protected Statement methodBlock(FrameworkMethod method)
    {
        Object test;
        try
        {
            test = (new ReflectiveCallable() {

                protected Object runReflectiveCall()
                    throws Throwable
                {
                    return createTest();
                }

                final BlockJUnit4ClassRunner this$0;

            
                throws Exception
            {
                this$0 = BlockJUnit4ClassRunner.this;
                super();
            }
            }
).run();
        }
        catch(Throwable e)
        {
            return new Fail(e);
        }
        Statement statement = methodInvoker(method, test);
        statement = possiblyExpectingExceptions(method, test, statement);
        statement = withPotentialTimeout(method, test, statement);
        statement = withBefores(method, test, statement);
        statement = withAfters(method, test, statement);
        statement = withRules(method, test, statement);
        return statement;
    }

    protected Statement methodInvoker(FrameworkMethod method, Object test)
    {
        return new InvokeMethod(method, test);
    }

    protected Statement possiblyExpectingExceptions(FrameworkMethod method, Object test, Statement next)
    {
        Test annotation = (Test)method.getAnnotation(org/junit/Test);
        return ((Statement) (expectsException(annotation) ? new ExpectException(next, getExpectedException(annotation)) : next));
    }

    /**
     * @deprecated Method withPotentialTimeout is deprecated
     */

    protected Statement withPotentialTimeout(FrameworkMethod method, Object test, Statement next)
    {
        long timeout = getTimeout((Test)method.getAnnotation(org/junit/Test));
        if(timeout <= 0L)
            return next;
        else
            return FailOnTimeout.builder().withTimeout(timeout, TimeUnit.MILLISECONDS).build(next);
    }

    protected Statement withBefores(FrameworkMethod method, Object target, Statement statement)
    {
        List befores = getTestClass().getAnnotatedMethods(org/junit/Before);
        return ((Statement) (befores.isEmpty() ? statement : new RunBefores(statement, befores, target)));
    }

    protected Statement withAfters(FrameworkMethod method, Object target, Statement statement)
    {
        List afters = getTestClass().getAnnotatedMethods(org/junit/After);
        return ((Statement) (afters.isEmpty() ? statement : new RunAfters(statement, afters, target)));
    }

    private Statement withRules(FrameworkMethod method, Object target, Statement statement)
    {
        List testRules = getTestRules(target);
        Statement result = statement;
        result = withMethodRules(method, testRules, target, result);
        result = withTestRules(method, testRules, result);
        return result;
    }

    private Statement withMethodRules(FrameworkMethod method, List testRules, Object target, Statement result)
    {
        Iterator i$ = getMethodRules(target).iterator();
        do
        {
            if(!i$.hasNext())
                break;
            MethodRule each = (MethodRule)i$.next();
            if(!testRules.contains(each))
                result = each.apply(result, method, target);
        } while(true);
        return result;
    }

    private List getMethodRules(Object target)
    {
        return rules(target);
    }

    protected List rules(Object target)
    {
        List rules = getTestClass().getAnnotatedMethodValues(target, org/junit/Rule, org/junit/rules/MethodRule);
        rules.addAll(getTestClass().getAnnotatedFieldValues(target, org/junit/Rule, org/junit/rules/MethodRule));
        return rules;
    }

    private Statement withTestRules(FrameworkMethod method, List testRules, Statement statement)
    {
        return ((Statement) (testRules.isEmpty() ? statement : new RunRules(statement, testRules, describeChild(method))));
    }

    protected List getTestRules(Object target)
    {
        List result = getTestClass().getAnnotatedMethodValues(target, org/junit/Rule, org/junit/rules/TestRule);
        result.addAll(getTestClass().getAnnotatedFieldValues(target, org/junit/Rule, org/junit/rules/TestRule));
        return result;
    }

    private Class getExpectedException(Test annotation)
    {
        if(annotation == null || annotation.expected() == org/junit/Test$None)
            return null;
        else
            return annotation.expected();
    }

    private boolean expectsException(Test annotation)
    {
        return getExpectedException(annotation) != null;
    }

    private long getTimeout(Test annotation)
    {
        if(annotation == null)
            return 0L;
        else
            return annotation.timeout();
    }

    protected volatile boolean isIgnored(Object x0)
    {
        return isIgnored((FrameworkMethod)x0);
    }

    protected volatile void runChild(Object x0, RunNotifier x1)
    {
        runChild((FrameworkMethod)x0, x1);
    }

    protected volatile Description describeChild(Object x0)
    {
        return describeChild((FrameworkMethod)x0);
    }

    private final ConcurrentHashMap methodDescriptions = new ConcurrentHashMap();
}
