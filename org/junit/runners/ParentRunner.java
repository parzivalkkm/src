// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParentRunner.java

package org.junit.runners;

import java.lang.annotation.Annotation;
import java.util.*;
import org.junit.*;
import org.junit.internal.AssumptionViolatedException;
import org.junit.internal.runners.model.EachTestNotifier;
import org.junit.internal.runners.rules.RuleMemberValidator;
import org.junit.internal.runners.statements.RunAfters;
import org.junit.internal.runners.statements.RunBefores;
import org.junit.rules.RunRules;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.*;
import org.junit.runner.notification.RunNotifier;
import org.junit.runner.notification.StoppedByUserException;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerScheduler;
import org.junit.runners.model.Statement;
import org.junit.runners.model.TestClass;
import org.junit.validator.*;

public abstract class ParentRunner extends Runner
    implements Filterable, Sortable
{

    protected ParentRunner(Class testClass)
        throws InitializationError
    {
        filteredChildren = null;
        scheduler = new RunnerScheduler() {

            public void schedule(Runnable childStatement)
            {
                childStatement.run();
            }

            public void finished()
            {
            }

            final ParentRunner this$0;

            
            {
                this$0 = ParentRunner.this;
                super();
            }
        }
;
        this.testClass = createTestClass(testClass);
        validate();
    }

    protected TestClass createTestClass(Class testClass)
    {
        return new TestClass(testClass);
    }

    protected abstract List getChildren();

    protected abstract Description describeChild(Object obj);

    protected abstract void runChild(Object obj, RunNotifier runnotifier);

    protected void collectInitializationErrors(List errors)
    {
        validatePublicVoidNoArgMethods(org/junit/BeforeClass, true, errors);
        validatePublicVoidNoArgMethods(org/junit/AfterClass, true, errors);
        validateClassRules(errors);
        applyValidators(errors);
    }

    private void applyValidators(List errors)
    {
        if(getTestClass().getJavaClass() != null)
        {
            TestClassValidator each;
            for(Iterator i$ = VALIDATORS.iterator(); i$.hasNext(); errors.addAll(each.validateTestClass(getTestClass())))
                each = (TestClassValidator)i$.next();

        }
    }

    protected void validatePublicVoidNoArgMethods(Class annotation, boolean isStatic, List errors)
    {
        List methods = getTestClass().getAnnotatedMethods(annotation);
        FrameworkMethod eachTestMethod;
        for(Iterator i$ = methods.iterator(); i$.hasNext(); eachTestMethod.validatePublicVoidNoArg(isStatic, errors))
            eachTestMethod = (FrameworkMethod)i$.next();

    }

    private void validateClassRules(List errors)
    {
        RuleMemberValidator.CLASS_RULE_VALIDATOR.validate(getTestClass(), errors);
        RuleMemberValidator.CLASS_RULE_METHOD_VALIDATOR.validate(getTestClass(), errors);
    }

    protected Statement classBlock(RunNotifier notifier)
    {
        Statement statement = childrenInvoker(notifier);
        if(!areAllChildrenIgnored())
        {
            statement = withBeforeClasses(statement);
            statement = withAfterClasses(statement);
            statement = withClassRules(statement);
        }
        return statement;
    }

    private boolean areAllChildrenIgnored()
    {
        for(Iterator i$ = getFilteredChildren().iterator(); i$.hasNext();)
        {
            Object child = i$.next();
            if(!isIgnored(child))
                return false;
        }

        return true;
    }

    protected Statement withBeforeClasses(Statement statement)
    {
        List befores = testClass.getAnnotatedMethods(org/junit/BeforeClass);
        return ((Statement) (befores.isEmpty() ? statement : new RunBefores(statement, befores, null)));
    }

    protected Statement withAfterClasses(Statement statement)
    {
        List afters = testClass.getAnnotatedMethods(org/junit/AfterClass);
        return ((Statement) (afters.isEmpty() ? statement : new RunAfters(statement, afters, null)));
    }

    private Statement withClassRules(Statement statement)
    {
        List classRules = classRules();
        return ((Statement) (classRules.isEmpty() ? statement : new RunRules(statement, classRules, getDescription())));
    }

    protected List classRules()
    {
        List result = testClass.getAnnotatedMethodValues(null, org/junit/ClassRule, org/junit/rules/TestRule);
        result.addAll(testClass.getAnnotatedFieldValues(null, org/junit/ClassRule, org/junit/rules/TestRule));
        return result;
    }

    protected Statement childrenInvoker(final RunNotifier notifier)
    {
        return new Statement() {

            public void evaluate()
            {
                runChildren(notifier);
            }

            final RunNotifier val$notifier;
            final ParentRunner this$0;

            
            {
                this$0 = ParentRunner.this;
                notifier = runnotifier;
                super();
            }
        }
;
    }

    protected boolean isIgnored(Object child)
    {
        return false;
    }

    private void runChildren(final RunNotifier notifier)
    {
        RunnerScheduler currentScheduler = scheduler;
        final Object each;
        for(Iterator i$ = getFilteredChildren().iterator(); i$.hasNext(); currentScheduler.schedule(new Runnable() {

        public void run()
        {
            runChild(each, notifier);
        }

        final Object val$each;
        final RunNotifier val$notifier;
        final ParentRunner this$0;

            
            {
                this$0 = ParentRunner.this;
                each = obj;
                notifier = runnotifier;
                super();
            }
    }
))
            each = i$.next();

        currentScheduler.finished();
        break MISSING_BLOCK_LABEL_72;
        Exception exception;
        exception;
        currentScheduler.finished();
        throw exception;
    }

    protected String getName()
    {
        return testClass.getName();
    }

    public final TestClass getTestClass()
    {
        return testClass;
    }

    protected final void runLeaf(Statement statement, Description description, RunNotifier notifier)
    {
        EachTestNotifier eachNotifier;
        eachNotifier = new EachTestNotifier(notifier, description);
        eachNotifier.fireTestStarted();
        statement.evaluate();
        eachNotifier.fireTestFinished();
        break MISSING_BLOCK_LABEL_72;
        AssumptionViolatedException e;
        e;
        eachNotifier.addFailedAssumption(e);
        eachNotifier.fireTestFinished();
        break MISSING_BLOCK_LABEL_72;
        e;
        eachNotifier.addFailure(e);
        eachNotifier.fireTestFinished();
        break MISSING_BLOCK_LABEL_72;
        Exception exception;
        exception;
        eachNotifier.fireTestFinished();
        throw exception;
    }

    protected Annotation[] getRunnerAnnotations()
    {
        return testClass.getAnnotations();
    }

    public Description getDescription()
    {
        Description description = Description.createSuiteDescription(getName(), getRunnerAnnotations());
        Object child;
        for(Iterator i$ = getFilteredChildren().iterator(); i$.hasNext(); description.addChild(describeChild(child)))
            child = i$.next();

        return description;
    }

    public void run(RunNotifier notifier)
    {
        EachTestNotifier testNotifier = new EachTestNotifier(notifier, getDescription());
        try
        {
            Statement statement = classBlock(notifier);
            statement.evaluate();
        }
        catch(AssumptionViolatedException e)
        {
            testNotifier.addFailedAssumption(e);
        }
        catch(StoppedByUserException e)
        {
            throw e;
        }
        catch(Throwable e)
        {
            testNotifier.addFailure(e);
        }
    }

    public void filter(Filter filter)
        throws NoTestsRemainException
    {
        synchronized(childrenLock)
        {
            List children = new ArrayList(getFilteredChildren());
            for(Iterator iter = children.iterator(); iter.hasNext();)
            {
                Object each = iter.next();
                if(shouldRun(filter, each))
                    try
                    {
                        filter.apply(each);
                    }
                    catch(NoTestsRemainException e)
                    {
                        iter.remove();
                    }
                else
                    iter.remove();
            }

            filteredChildren = Collections.unmodifiableCollection(children);
            if(filteredChildren.isEmpty())
                throw new NoTestsRemainException();
        }
    }

    public void sort(Sorter sorter)
    {
        synchronized(childrenLock)
        {
            Object each;
            for(Iterator i$ = getFilteredChildren().iterator(); i$.hasNext(); sorter.apply(each))
                each = i$.next();

            List sortedChildren = new ArrayList(getFilteredChildren());
            Collections.sort(sortedChildren, comparator(sorter));
            filteredChildren = Collections.unmodifiableCollection(sortedChildren);
        }
    }

    private void validate()
        throws InitializationError
    {
        List errors = new ArrayList();
        collectInitializationErrors(errors);
        if(!errors.isEmpty())
            throw new InitializationError(errors);
        else
            return;
    }

    private Collection getFilteredChildren()
    {
        if(filteredChildren == null)
            synchronized(childrenLock)
            {
                if(filteredChildren == null)
                    filteredChildren = Collections.unmodifiableCollection(getChildren());
            }
        return filteredChildren;
    }

    private boolean shouldRun(Filter filter, Object each)
    {
        return filter.shouldRun(describeChild(each));
    }

    private Comparator comparator(final Sorter sorter)
    {
        return new Comparator() {

            public int compare(Object o1, Object o2)
            {
                return sorter.compare(describeChild(o1), describeChild(o2));
            }

            final Sorter val$sorter;
            final ParentRunner this$0;

            
            {
                this$0 = ParentRunner.this;
                sorter = sorter1;
                super();
            }
        }
;
    }

    public void setScheduler(RunnerScheduler scheduler)
    {
        this.scheduler = scheduler;
    }

    private static final List VALIDATORS = Arrays.asList(new TestClassValidator[] {
        new AnnotationsValidator(), new PublicClassValidator()
    });
    private final Object childrenLock = new Object();
    private final TestClass testClass;
    private volatile Collection filteredChildren;
    private volatile RunnerScheduler scheduler;


}
