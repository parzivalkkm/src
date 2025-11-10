// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Theories.java

package org.junit.experimental.theories;

import java.lang.reflect.*;
import java.util.*;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.experimental.theories.internal.Assignments;
import org.junit.experimental.theories.internal.ParameterizedAssertionError;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.BlockJUnit4ClassRunner;
import org.junit.runners.model.*;

// Referenced classes of package org.junit.experimental.theories:
//            DataPoint, DataPoints, Theory, ParameterSignature, 
//            ParametersSuppliedBy, PotentialAssignment

public class Theories extends BlockJUnit4ClassRunner
{
    public static class TheoryAnchor extends Statement
    {

        private TestClass getTestClass()
        {
            return testClass;
        }

        public void evaluate()
            throws Throwable
        {
            runWithAssignment(Assignments.allUnassigned(testMethod.getMethod(), getTestClass()));
            boolean hasTheoryAnnotation = testMethod.getAnnotation(org/junit/experimental/theories/Theory) != null;
            if(successes == 0 && hasTheoryAnnotation)
                Assert.fail((new StringBuilder()).append("Never found parameters that satisfied method assumptions.  Violated assumptions: ").append(fInvalidParameters).toString());
        }

        protected void runWithAssignment(Assignments parameterAssignment)
            throws Throwable
        {
            if(!parameterAssignment.isComplete())
                runWithIncompleteAssignment(parameterAssignment);
            else
                runWithCompleteAssignment(parameterAssignment);
        }

        protected void runWithIncompleteAssignment(Assignments incomplete)
            throws Throwable
        {
            PotentialAssignment source;
            for(Iterator i$ = incomplete.potentialsForNextUnassigned().iterator(); i$.hasNext(); runWithAssignment(incomplete.assignNext(source)))
                source = (PotentialAssignment)i$.next();

        }

        protected void runWithCompleteAssignment(Assignments complete)
            throws Throwable
        {
            (new BlockJUnit4ClassRunner(complete) {

                protected void collectInitializationErrors(List list)
                {
                }

                public Statement methodBlock(FrameworkMethod method)
                {
                    final Statement statement = super.methodBlock(method);
                    return new Statement() {

                        public void evaluate()
                            throws Throwable
                        {
                            try
                            {
                                statement.evaluate();
                                handleDataPointSuccess();
                            }
                            catch(AssumptionViolatedException e)
                            {
                                handleAssumptionViolation(e);
                            }
                            catch(Throwable e)
                            {
                                reportParameterizedError(e, complete.getArgumentStrings(nullsOk()));
                            }
                        }

                        final Statement val$statement;
                        final _cls1 this$1;

                        
                            throws Throwable
                        {
                            this$1 = _cls1.this;
                            statement = statement1;
                            super();
                        }
                    }
;
                }

                protected Statement methodInvoker(FrameworkMethod method, Object test)
                {
                    return methodCompletesWithParameters(method, complete, test);
                }

                public Object createTest()
                    throws Exception
                {
                    Object params[] = complete.getConstructorArguments();
                    if(!nullsOk())
                        Assume.assumeNotNull(params);
                    return getTestClass().getOnlyConstructor().newInstance(params);
                }

                final Assignments val$complete;
                final TheoryAnchor this$0;

                
                    throws Throwable
                {
                    this$0 = TheoryAnchor.this;
                    complete = assignments;
                    super(x0);
                }
            }
).methodBlock(testMethod).evaluate();
        }

        private Statement methodCompletesWithParameters(final FrameworkMethod method, final Assignments complete, final Object freshInstance)
        {
            return new Statement() {

                public void evaluate()
                    throws Throwable
                {
                    Object values[] = complete.getMethodArguments();
                    if(!nullsOk())
                        Assume.assumeNotNull(values);
                    method.invokeExplosively(freshInstance, values);
                }

                final Assignments val$complete;
                final FrameworkMethod val$method;
                final Object val$freshInstance;
                final TheoryAnchor this$0;

                
                    throws Throwable
                {
                    this$0 = TheoryAnchor.this;
                    complete = assignments;
                    method = frameworkmethod;
                    freshInstance = obj;
                    super();
                }
            }
;
        }

        protected void handleAssumptionViolation(AssumptionViolatedException e)
        {
            fInvalidParameters.add(e);
        }

        protected transient void reportParameterizedError(Throwable e, Object params[])
            throws Throwable
        {
            if(params.length == 0)
                throw e;
            else
                throw new ParameterizedAssertionError(e, testMethod.getName(), params);
        }

        private boolean nullsOk()
        {
            Theory annotation = (Theory)testMethod.getMethod().getAnnotation(org/junit/experimental/theories/Theory);
            if(annotation == null)
                return false;
            else
                return annotation.nullsAccepted();
        }

        protected void handleDataPointSuccess()
        {
            successes++;
        }

        private int successes;
        private final FrameworkMethod testMethod;
        private final TestClass testClass;
        private List fInvalidParameters;



        public TheoryAnchor(FrameworkMethod testMethod, TestClass testClass)
        {
            successes = 0;
            fInvalidParameters = new ArrayList();
            this.testMethod = testMethod;
            this.testClass = testClass;
        }
    }


    public Theories(Class klass)
        throws InitializationError
    {
        super(klass);
    }

    protected void collectInitializationErrors(List errors)
    {
        super.collectInitializationErrors(errors);
        validateDataPointFields(errors);
        validateDataPointMethods(errors);
    }

    private void validateDataPointFields(List errors)
    {
        Field fields[] = getTestClass().getJavaClass().getDeclaredFields();
        Field arr$[] = fields;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Field field = arr$[i$];
            if(field.getAnnotation(org/junit/experimental/theories/DataPoint) == null && field.getAnnotation(org/junit/experimental/theories/DataPoints) == null)
                continue;
            if(!Modifier.isStatic(field.getModifiers()))
                errors.add(new Error((new StringBuilder()).append("DataPoint field ").append(field.getName()).append(" must be static").toString()));
            if(!Modifier.isPublic(field.getModifiers()))
                errors.add(new Error((new StringBuilder()).append("DataPoint field ").append(field.getName()).append(" must be public").toString()));
        }

    }

    private void validateDataPointMethods(List errors)
    {
        Method methods[] = getTestClass().getJavaClass().getDeclaredMethods();
        Method arr$[] = methods;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Method method = arr$[i$];
            if(method.getAnnotation(org/junit/experimental/theories/DataPoint) == null && method.getAnnotation(org/junit/experimental/theories/DataPoints) == null)
                continue;
            if(!Modifier.isStatic(method.getModifiers()))
                errors.add(new Error((new StringBuilder()).append("DataPoint method ").append(method.getName()).append(" must be static").toString()));
            if(!Modifier.isPublic(method.getModifiers()))
                errors.add(new Error((new StringBuilder()).append("DataPoint method ").append(method.getName()).append(" must be public").toString()));
        }

    }

    protected void validateConstructor(List errors)
    {
        validateOnlyOneConstructor(errors);
    }

    protected void validateTestMethods(List errors)
    {
        for(Iterator i$ = computeTestMethods().iterator(); i$.hasNext();)
        {
            FrameworkMethod each = (FrameworkMethod)i$.next();
            if(each.getAnnotation(org/junit/experimental/theories/Theory) != null)
            {
                each.validatePublicVoid(false, errors);
                each.validateNoTypeParametersOnArgs(errors);
            } else
            {
                each.validatePublicVoidNoArg(false, errors);
            }
            Iterator i$ = ParameterSignature.signatures(each.getMethod()).iterator();
            while(i$.hasNext()) 
            {
                ParameterSignature signature = (ParameterSignature)i$.next();
                ParametersSuppliedBy annotation = (ParametersSuppliedBy)signature.findDeepAnnotation(org/junit/experimental/theories/ParametersSuppliedBy);
                if(annotation != null)
                    validateParameterSupplier(annotation.value(), errors);
            }
        }

    }

    private void validateParameterSupplier(Class supplierClass, List errors)
    {
        Constructor constructors[] = supplierClass.getConstructors();
        if(constructors.length != 1)
        {
            errors.add(new Error((new StringBuilder()).append("ParameterSupplier ").append(supplierClass.getName()).append(" must have only one constructor (either empty or taking only a TestClass)").toString()));
        } else
        {
            Class paramTypes[] = constructors[0].getParameterTypes();
            if(paramTypes.length != 0 && !paramTypes[0].equals(org/junit/runners/model/TestClass))
                errors.add(new Error((new StringBuilder()).append("ParameterSupplier ").append(supplierClass.getName()).append(" constructor must take either nothing or a single TestClass instance").toString()));
        }
    }

    protected List computeTestMethods()
    {
        List testMethods = new ArrayList(super.computeTestMethods());
        List theoryMethods = getTestClass().getAnnotatedMethods(org/junit/experimental/theories/Theory);
        testMethods.removeAll(theoryMethods);
        testMethods.addAll(theoryMethods);
        return testMethods;
    }

    public Statement methodBlock(FrameworkMethod method)
    {
        return new TheoryAnchor(method, getTestClass());
    }
}
