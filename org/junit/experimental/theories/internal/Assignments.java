// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assignments.java

package org.junit.experimental.theories.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;
import org.junit.experimental.theories.*;
import org.junit.runners.model.TestClass;

// Referenced classes of package org.junit.experimental.theories.internal:
//            EnumSupplier, BooleanSupplier, AllMembersSupplier

public class Assignments
{

    private Assignments(List assigned, List unassigned, TestClass clazz)
    {
        this.unassigned = unassigned;
        this.assigned = assigned;
        this.clazz = clazz;
    }

    public static Assignments allUnassigned(Method testMethod, TestClass testClass)
    {
        List signatures = ParameterSignature.signatures(testClass.getOnlyConstructor());
        signatures.addAll(ParameterSignature.signatures(testMethod));
        return new Assignments(new ArrayList(), signatures, testClass);
    }

    public boolean isComplete()
    {
        return unassigned.size() == 0;
    }

    public ParameterSignature nextUnassigned()
    {
        return (ParameterSignature)unassigned.get(0);
    }

    public Assignments assignNext(PotentialAssignment source)
    {
        List assigned = new ArrayList(this.assigned);
        assigned.add(source);
        return new Assignments(assigned, unassigned.subList(1, unassigned.size()), clazz);
    }

    public Object[] getActualValues(int start, int stop)
        throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
    {
        Object values[] = new Object[stop - start];
        for(int i = start; i < stop; i++)
            values[i - start] = ((PotentialAssignment)assigned.get(i)).getValue();

        return values;
    }

    public List potentialsForNextUnassigned()
        throws Throwable
    {
        ParameterSignature unassigned = nextUnassigned();
        List assignments = getSupplier(unassigned).getValueSources(unassigned);
        if(assignments.size() == 0)
            assignments = generateAssignmentsFromTypeAlone(unassigned);
        return assignments;
    }

    private List generateAssignmentsFromTypeAlone(ParameterSignature unassigned)
    {
        Class paramType = unassigned.getType();
        if(paramType.isEnum())
            return (new EnumSupplier(paramType)).getValueSources(unassigned);
        if(paramType.equals(java/lang/Boolean) || paramType.equals(Boolean.TYPE))
            return (new BooleanSupplier()).getValueSources(unassigned);
        else
            return Collections.emptyList();
    }

    private ParameterSupplier getSupplier(ParameterSignature unassigned)
        throws Exception
    {
        ParametersSuppliedBy annotation = (ParametersSuppliedBy)unassigned.findDeepAnnotation(org/junit/experimental/theories/ParametersSuppliedBy);
        if(annotation != null)
            return buildParameterSupplierFromClass(annotation.value());
        else
            return new AllMembersSupplier(clazz);
    }

    private ParameterSupplier buildParameterSupplierFromClass(Class cls)
        throws Exception
    {
        Constructor supplierConstructors[] = cls.getConstructors();
        Constructor arr$[] = supplierConstructors;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Constructor constructor = arr$[i$];
            Class parameterTypes[] = constructor.getParameterTypes();
            if(parameterTypes.length == 1 && parameterTypes[0].equals(org/junit/runners/model/TestClass))
                return (ParameterSupplier)constructor.newInstance(new Object[] {
                    clazz
                });
        }

        return (ParameterSupplier)cls.newInstance();
    }

    public Object[] getConstructorArguments()
        throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
    {
        return getActualValues(0, getConstructorParameterCount());
    }

    public Object[] getMethodArguments()
        throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
    {
        return getActualValues(getConstructorParameterCount(), assigned.size());
    }

    public Object[] getAllArguments()
        throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
    {
        return getActualValues(0, assigned.size());
    }

    private int getConstructorParameterCount()
    {
        List signatures = ParameterSignature.signatures(clazz.getOnlyConstructor());
        int constructorParameterCount = signatures.size();
        return constructorParameterCount;
    }

    public Object[] getArgumentStrings(boolean nullsOk)
        throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
    {
        Object values[] = new Object[assigned.size()];
        for(int i = 0; i < values.length; i++)
            values[i] = ((PotentialAssignment)assigned.get(i)).getDescription();

        return values;
    }

    private final List assigned;
    private final List unassigned;
    private final TestClass clazz;
}
