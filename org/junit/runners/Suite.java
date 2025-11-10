// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Suite.java

package org.junit.runners;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.List;
import org.junit.internal.builders.AllDefaultPossibilitiesBuilder;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerBuilder;

// Referenced classes of package org.junit.runners:
//            ParentRunner

public class Suite extends ParentRunner
{
    public static interface SuiteClasses
        extends Annotation
    {

        public abstract Class[] value();
    }


    public static Runner emptySuite()
    {
        try
        {
            return new Suite((Class)null, new Class[0]);
        }
        catch(InitializationError e)
        {
            throw new RuntimeException("This shouldn't be possible");
        }
    }

    private static Class[] getAnnotatedClasses(Class klass)
        throws InitializationError
    {
        SuiteClasses annotation = (SuiteClasses)klass.getAnnotation(org/junit/runners/Suite$SuiteClasses);
        if(annotation == null)
            throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", new Object[] {
                klass.getName()
            }));
        else
            return annotation.value();
    }

    public Suite(Class klass, RunnerBuilder builder)
        throws InitializationError
    {
        this(builder, klass, getAnnotatedClasses(klass));
    }

    public Suite(RunnerBuilder builder, Class classes[])
        throws InitializationError
    {
        this(((Class) (null)), builder.runners(null, classes));
    }

    protected Suite(Class klass, Class suiteClasses[])
        throws InitializationError
    {
        this(((RunnerBuilder) (new AllDefaultPossibilitiesBuilder(true))), klass, suiteClasses);
    }

    protected Suite(RunnerBuilder builder, Class klass, Class suiteClasses[])
        throws InitializationError
    {
        this(klass, builder.runners(klass, suiteClasses));
    }

    protected Suite(Class klass, List runners)
        throws InitializationError
    {
        super(klass);
        this.runners = Collections.unmodifiableList(runners);
    }

    protected List getChildren()
    {
        return runners;
    }

    protected Description describeChild(Runner child)
    {
        return child.getDescription();
    }

    protected void runChild(Runner runner, RunNotifier notifier)
    {
        runner.run(notifier);
    }

    protected volatile void runChild(Object x0, RunNotifier x1)
    {
        runChild((Runner)x0, x1);
    }

    protected volatile Description describeChild(Object x0)
    {
        return describeChild((Runner)x0);
    }

    private final List runners;
}
