// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Request.java

package org.junit.runner;

import java.util.Comparator;
import org.junit.internal.builders.AllDefaultPossibilitiesBuilder;
import org.junit.internal.requests.*;
import org.junit.internal.runners.ErrorReportingRunner;
import org.junit.runner.manipulation.Filter;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.runner:
//            Description, Computer, JUnitCore, Runner

public abstract class Request
{

    public Request()
    {
    }

    public static Request method(Class clazz, String methodName)
    {
        Description method = Description.createTestDescription(clazz, methodName);
        return aClass(clazz).filterWith(method);
    }

    public static Request aClass(Class clazz)
    {
        return new ClassRequest(clazz);
    }

    public static Request classWithoutSuiteMethod(Class clazz)
    {
        return new ClassRequest(clazz, false);
    }

    public static transient Request classes(Computer computer, Class classes[])
    {
        try
        {
            AllDefaultPossibilitiesBuilder builder = new AllDefaultPossibilitiesBuilder(true);
            Runner suite = computer.getSuite(builder, classes);
            return runner(suite);
        }
        catch(InitializationError e)
        {
            throw new RuntimeException("Bug in saff's brain: Suite constructor, called as above, should always complete");
        }
    }

    public static transient Request classes(Class classes[])
    {
        return classes(JUnitCore.defaultComputer(), classes);
    }

    public static Request errorReport(Class klass, Throwable cause)
    {
        return runner(new ErrorReportingRunner(klass, cause));
    }

    public static Request runner(Runner runner)
    {
        return new Request(runner) {

            public Runner getRunner()
            {
                return runner;
            }

            final Runner val$runner;

            
            {
                runner = runner1;
                super();
            }
        }
;
    }

    public abstract Runner getRunner();

    public Request filterWith(Filter filter)
    {
        return new FilterRequest(this, filter);
    }

    public Request filterWith(Description desiredDescription)
    {
        return filterWith(Filter.matchMethodDescription(desiredDescription));
    }

    public Request sortWith(Comparator comparator)
    {
        return new SortingRequest(this, comparator);
    }
}
