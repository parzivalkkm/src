// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockJUnit4ClassRunnerWithParameters.java

package org.junit.runners.parameterized;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.BlockJUnit4ClassRunner;
import org.junit.runners.Parameterized;
import org.junit.runners.model.*;

// Referenced classes of package org.junit.runners.parameterized:
//            TestWithParameters

public class BlockJUnit4ClassRunnerWithParameters extends BlockJUnit4ClassRunner
{

    public BlockJUnit4ClassRunnerWithParameters(TestWithParameters test)
        throws InitializationError
    {
        super(test.getTestClass().getJavaClass());
        parameters = test.getParameters().toArray(new Object[test.getParameters().size()]);
        name = test.getName();
    }

    public Object createTest()
        throws Exception
    {
        if(fieldsAreAnnotated())
            return createTestUsingFieldInjection();
        else
            return createTestUsingConstructorInjection();
    }

    private Object createTestUsingConstructorInjection()
        throws Exception
    {
        return getTestClass().getOnlyConstructor().newInstance(parameters);
    }

    private Object createTestUsingFieldInjection()
        throws Exception
    {
        List annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
        if(annotatedFieldsByParameter.size() != parameters.length)
            throw new Exception((new StringBuilder()).append("Wrong number of parameters and @Parameter fields. @Parameter fields counted: ").append(annotatedFieldsByParameter.size()).append(", available parameters: ").append(parameters.length).append(".").toString());
        Object testClassInstance = getTestClass().getJavaClass().newInstance();
        for(Iterator i$ = annotatedFieldsByParameter.iterator(); i$.hasNext();)
        {
            FrameworkField each = (FrameworkField)i$.next();
            Field field = each.getField();
            org.junit.runners.Parameterized.Parameter annotation = (org.junit.runners.Parameterized.Parameter)field.getAnnotation(org/junit/runners/Parameterized$Parameter);
            int index = annotation.value();
            try
            {
                field.set(testClassInstance, parameters[index]);
            }
            catch(IllegalArgumentException iare)
            {
                throw new Exception((new StringBuilder()).append(getTestClass().getName()).append(": Trying to set ").append(field.getName()).append(" with the value ").append(parameters[index]).append(" that is not the right type (").append(parameters[index].getClass().getSimpleName()).append(" instead of ").append(field.getType().getSimpleName()).append(").").toString(), iare);
            }
        }

        return testClassInstance;
    }

    protected String getName()
    {
        return name;
    }

    protected String testName(FrameworkMethod method)
    {
        return (new StringBuilder()).append(method.getName()).append(getName()).toString();
    }

    protected void validateConstructor(List errors)
    {
        validateOnlyOneConstructor(errors);
        if(fieldsAreAnnotated())
            validateZeroArgConstructor(errors);
    }

    protected void validateFields(List errors)
    {
        super.validateFields(errors);
        if(fieldsAreAnnotated())
        {
            List annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
            int usedIndices[] = new int[annotatedFieldsByParameter.size()];
            for(Iterator i$ = annotatedFieldsByParameter.iterator(); i$.hasNext();)
            {
                FrameworkField each = (FrameworkField)i$.next();
                int index = ((org.junit.runners.Parameterized.Parameter)each.getField().getAnnotation(org/junit/runners/Parameterized$Parameter)).value();
                if(index < 0 || index > annotatedFieldsByParameter.size() - 1)
                    errors.add(new Exception((new StringBuilder()).append("Invalid @Parameter value: ").append(index).append(". @Parameter fields counted: ").append(annotatedFieldsByParameter.size()).append(". Please use an index between 0 and ").append(annotatedFieldsByParameter.size() - 1).append(".").toString()));
                else
                    usedIndices[index]++;
            }

            for(int index = 0; index < usedIndices.length; index++)
            {
                int numberOfUse = usedIndices[index];
                if(numberOfUse == 0)
                {
                    errors.add(new Exception((new StringBuilder()).append("@Parameter(").append(index).append(") is never used.").toString()));
                    continue;
                }
                if(numberOfUse > 1)
                    errors.add(new Exception((new StringBuilder()).append("@Parameter(").append(index).append(") is used more than once (").append(numberOfUse).append(").").toString()));
            }

        }
    }

    protected Statement classBlock(RunNotifier notifier)
    {
        return childrenInvoker(notifier);
    }

    protected Annotation[] getRunnerAnnotations()
    {
        return new Annotation[0];
    }

    private List getAnnotatedFieldsByParameter()
    {
        return getTestClass().getAnnotatedFields(org/junit/runners/Parameterized$Parameter);
    }

    private boolean fieldsAreAnnotated()
    {
        return !getAnnotatedFieldsByParameter().isEmpty();
    }

    private final Object parameters[];
    private final String name;
}
