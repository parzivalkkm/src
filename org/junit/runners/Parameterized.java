// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parameterized.java

package org.junit.runners;

import java.lang.annotation.Annotation;
import java.text.MessageFormat;
import java.util.*;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.TestClass;
import org.junit.runners.parameterized.BlockJUnit4ClassRunnerWithParametersFactory;
import org.junit.runners.parameterized.ParametersRunnerFactory;
import org.junit.runners.parameterized.TestWithParameters;

// Referenced classes of package org.junit.runners:
//            Suite

public class Parameterized extends Suite
{
    public static interface UseParametersRunnerFactory
        extends Annotation
    {

        public abstract Class value();
    }

    public static interface Parameter
        extends Annotation
    {

        public abstract int value();
    }

    public static interface Parameters
        extends Annotation
    {

        public abstract String name();
    }


    public Parameterized(Class klass)
        throws Throwable
    {
        super(klass, NO_RUNNERS);
        ParametersRunnerFactory runnerFactory = getParametersRunnerFactory(klass);
        Parameters parameters = (Parameters)getParametersMethod().getAnnotation(org/junit/runners/Parameterized$Parameters);
        runners = Collections.unmodifiableList(createRunnersForParameters(allParameters(), parameters.name(), runnerFactory));
    }

    private ParametersRunnerFactory getParametersRunnerFactory(Class klass)
        throws InstantiationException, IllegalAccessException
    {
        UseParametersRunnerFactory annotation = (UseParametersRunnerFactory)klass.getAnnotation(org/junit/runners/Parameterized$UseParametersRunnerFactory);
        if(annotation == null)
        {
            return DEFAULT_FACTORY;
        } else
        {
            Class factoryClass = annotation.value();
            return (ParametersRunnerFactory)factoryClass.newInstance();
        }
    }

    protected List getChildren()
    {
        return runners;
    }

    private TestWithParameters createTestWithNotNormalizedParameters(String pattern, int index, Object parametersOrSingleParameter)
    {
        Object parameters[] = (parametersOrSingleParameter instanceof Object[]) ? (Object[])(Object[])parametersOrSingleParameter : (new Object[] {
            parametersOrSingleParameter
        });
        return createTestWithParameters(getTestClass(), pattern, index, parameters);
    }

    private Iterable allParameters()
        throws Throwable
    {
        Object parameters = getParametersMethod().invokeExplosively(null, new Object[0]);
        if(parameters instanceof Iterable)
            return (Iterable)parameters;
        if(parameters instanceof Object[])
            return Arrays.asList((Object[])(Object[])parameters);
        else
            throw parametersMethodReturnedWrongType();
    }

    private FrameworkMethod getParametersMethod()
        throws Exception
    {
        List methods = getTestClass().getAnnotatedMethods(org/junit/runners/Parameterized$Parameters);
        for(Iterator i$ = methods.iterator(); i$.hasNext();)
        {
            FrameworkMethod each = (FrameworkMethod)i$.next();
            if(each.isStatic() && each.isPublic())
                return each;
        }

        throw new Exception((new StringBuilder()).append("No public static parameters method on class ").append(getTestClass().getName()).toString());
    }

    private List createRunnersForParameters(Iterable allParameters, String namePattern, ParametersRunnerFactory runnerFactory)
        throws InitializationError, Exception
    {
        try
        {
            List tests = createTestsForParameters(allParameters, namePattern);
            List runners = new ArrayList();
            TestWithParameters test;
            for(Iterator i$ = tests.iterator(); i$.hasNext(); runners.add(runnerFactory.createRunnerForTestWithParameters(test)))
                test = (TestWithParameters)i$.next();

            return runners;
        }
        catch(ClassCastException e)
        {
            throw parametersMethodReturnedWrongType();
        }
    }

    private List createTestsForParameters(Iterable allParameters, String namePattern)
        throws Exception
    {
        int i = 0;
        List children = new ArrayList();
        Object parametersOfSingleTest;
        for(Iterator i$ = allParameters.iterator(); i$.hasNext(); children.add(createTestWithNotNormalizedParameters(namePattern, i++, parametersOfSingleTest)))
            parametersOfSingleTest = i$.next();

        return children;
    }

    private Exception parametersMethodReturnedWrongType()
        throws Exception
    {
        String className = getTestClass().getName();
        String methodName = getParametersMethod().getName();
        String message = MessageFormat.format("{0}.{1}() must return an Iterable of arrays.", new Object[] {
            className, methodName
        });
        return new Exception(message);
    }

    private static TestWithParameters createTestWithParameters(TestClass testClass, String pattern, int index, Object parameters[])
    {
        String finalPattern = pattern.replaceAll("\\{index\\}", Integer.toString(index));
        String name = MessageFormat.format(finalPattern, parameters);
        return new TestWithParameters((new StringBuilder()).append("[").append(name).append("]").toString(), testClass, Arrays.asList(parameters));
    }

    private static final ParametersRunnerFactory DEFAULT_FACTORY = new BlockJUnit4ClassRunnerWithParametersFactory();
    private static final List NO_RUNNERS = Collections.emptyList();
    private final List runners;

}
