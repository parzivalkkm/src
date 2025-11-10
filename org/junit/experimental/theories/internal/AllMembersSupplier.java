// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllMembersSupplier.java

package org.junit.experimental.theories.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.*;
import org.junit.Assume;
import org.junit.experimental.theories.*;
import org.junit.runners.model.*;

public class AllMembersSupplier extends ParameterSupplier
{
    static class MethodParameterValue extends PotentialAssignment
    {

        public Object getValue()
            throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
        {
            try
            {
                return method.invokeExplosively(null, new Object[0]);
            }
            catch(IllegalArgumentException e)
            {
                throw new RuntimeException("unexpected: argument length is checked");
            }
            catch(IllegalAccessException e)
            {
                throw new RuntimeException("unexpected: getMethods returned an inaccessible method");
            }
            catch(Throwable throwable)
            {
                DataPoint annotation = (DataPoint)method.getAnnotation(org/junit/experimental/theories/DataPoint);
                Assume.assumeTrue(annotation == null || !AllMembersSupplier.isAssignableToAnyOf(annotation.ignoredExceptions(), throwable));
                throw new org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException(throwable);
            }
        }

        public String getDescription()
            throws org.junit.experimental.theories.PotentialAssignment.CouldNotGenerateValueException
        {
            return method.getName();
        }

        private final FrameworkMethod method;

        private MethodParameterValue(FrameworkMethod dataPointMethod)
        {
            method = dataPointMethod;
        }

    }


    public AllMembersSupplier(TestClass type)
    {
        clazz = type;
    }

    public List getValueSources(ParameterSignature sig)
        throws Throwable
    {
        List list = new ArrayList();
        addSinglePointFields(sig, list);
        addMultiPointFields(sig, list);
        addSinglePointMethods(sig, list);
        addMultiPointMethods(sig, list);
        return list;
    }

    private void addMultiPointMethods(ParameterSignature sig, List list)
        throws Throwable
    {
        Iterator i$ = getDataPointsMethods(sig).iterator();
        do
        {
            if(!i$.hasNext())
                break;
            FrameworkMethod dataPointsMethod = (FrameworkMethod)i$.next();
            Class returnType = dataPointsMethod.getReturnType();
            if(returnType.isArray() && sig.canPotentiallyAcceptType(returnType.getComponentType()) || java/lang/Iterable.isAssignableFrom(returnType))
                try
                {
                    addDataPointsValues(returnType, sig, dataPointsMethod.getName(), list, dataPointsMethod.invokeExplosively(null, new Object[0]));
                }
                catch(Throwable throwable)
                {
                    DataPoints annotation = (DataPoints)dataPointsMethod.getAnnotation(org/junit/experimental/theories/DataPoints);
                    if(annotation != null && isAssignableToAnyOf(annotation.ignoredExceptions(), throwable))
                        return;
                    else
                        throw throwable;
                }
        } while(true);
    }

    private void addSinglePointMethods(ParameterSignature sig, List list)
    {
        Iterator i$ = getSingleDataPointMethods(sig).iterator();
        do
        {
            if(!i$.hasNext())
                break;
            FrameworkMethod dataPointMethod = (FrameworkMethod)i$.next();
            if(sig.canAcceptType(dataPointMethod.getType()))
                list.add(new MethodParameterValue(dataPointMethod));
        } while(true);
    }

    private void addMultiPointFields(ParameterSignature sig, List list)
    {
        Field field;
        Class type;
        for(Iterator i$ = getDataPointsFields(sig).iterator(); i$.hasNext(); addDataPointsValues(type, sig, field.getName(), list, getStaticFieldValue(field)))
        {
            field = (Field)i$.next();
            type = field.getType();
        }

    }

    private void addSinglePointFields(ParameterSignature sig, List list)
    {
        Iterator i$ = getSingleDataPointFields(sig).iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Field field = (Field)i$.next();
            Object value = getStaticFieldValue(field);
            if(sig.canAcceptValue(value))
                list.add(PotentialAssignment.forValue(field.getName(), value));
        } while(true);
    }

    private void addDataPointsValues(Class type, ParameterSignature sig, String name, List list, Object value)
    {
        if(type.isArray())
            addArrayValues(sig, name, list, value);
        else
        if(java/lang/Iterable.isAssignableFrom(type))
            addIterableValues(sig, name, list, (Iterable)value);
    }

    private void addArrayValues(ParameterSignature sig, String name, List list, Object array)
    {
        for(int i = 0; i < Array.getLength(array); i++)
        {
            Object value = Array.get(array, i);
            if(sig.canAcceptValue(value))
                list.add(PotentialAssignment.forValue((new StringBuilder()).append(name).append("[").append(i).append("]").toString(), value));
        }

    }

    private void addIterableValues(ParameterSignature sig, String name, List list, Iterable iterable)
    {
        Iterator iterator = iterable.iterator();
        for(int i = 0; iterator.hasNext(); i++)
        {
            Object value = iterator.next();
            if(sig.canAcceptValue(value))
                list.add(PotentialAssignment.forValue((new StringBuilder()).append(name).append("[").append(i).append("]").toString(), value));
        }

    }

    private Object getStaticFieldValue(Field field)
    {
        try
        {
            return field.get(null);
        }
        catch(IllegalArgumentException e)
        {
            throw new RuntimeException("unexpected: field from getClass doesn't exist on object");
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException("unexpected: getFields returned an inaccessible field");
        }
    }

    private static boolean isAssignableToAnyOf(Class typeArray[], Object target)
    {
        Class arr$[] = typeArray;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Class type = arr$[i$];
            if(type.isAssignableFrom(target.getClass()))
                return true;
        }

        return false;
    }

    protected Collection getDataPointsMethods(ParameterSignature sig)
    {
        return clazz.getAnnotatedMethods(org/junit/experimental/theories/DataPoints);
    }

    protected Collection getSingleDataPointFields(ParameterSignature sig)
    {
        List fields = clazz.getAnnotatedFields(org/junit/experimental/theories/DataPoint);
        Collection validFields = new ArrayList();
        FrameworkField frameworkField;
        for(Iterator i$ = fields.iterator(); i$.hasNext(); validFields.add(frameworkField.getField()))
            frameworkField = (FrameworkField)i$.next();

        return validFields;
    }

    protected Collection getDataPointsFields(ParameterSignature sig)
    {
        List fields = clazz.getAnnotatedFields(org/junit/experimental/theories/DataPoints);
        Collection validFields = new ArrayList();
        FrameworkField frameworkField;
        for(Iterator i$ = fields.iterator(); i$.hasNext(); validFields.add(frameworkField.getField()))
            frameworkField = (FrameworkField)i$.next();

        return validFields;
    }

    protected Collection getSingleDataPointMethods(ParameterSignature sig)
    {
        return clazz.getAnnotatedMethods(org/junit/experimental/theories/DataPoint);
    }

    private final TestClass clazz;

}
