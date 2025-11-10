// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpecificDataPointsSupplier.java

package org.junit.experimental.theories.internal;

import java.lang.reflect.Field;
import java.util.*;
import org.junit.experimental.theories.*;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.TestClass;

// Referenced classes of package org.junit.experimental.theories.internal:
//            AllMembersSupplier

public class SpecificDataPointsSupplier extends AllMembersSupplier
{

    public SpecificDataPointsSupplier(TestClass testClass)
    {
        super(testClass);
    }

    protected Collection getSingleDataPointFields(ParameterSignature sig)
    {
        Collection fields = super.getSingleDataPointFields(sig);
        String requestedName = ((FromDataPoints)sig.getAnnotation(org/junit/experimental/theories/FromDataPoints)).value();
        List fieldsWithMatchingNames = new ArrayList();
        Iterator i$ = fields.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Field field = (Field)i$.next();
            String fieldNames[] = ((DataPoint)field.getAnnotation(org/junit/experimental/theories/DataPoint)).value();
            if(Arrays.asList(fieldNames).contains(requestedName))
                fieldsWithMatchingNames.add(field);
        } while(true);
        return fieldsWithMatchingNames;
    }

    protected Collection getDataPointsFields(ParameterSignature sig)
    {
        Collection fields = super.getDataPointsFields(sig);
        String requestedName = ((FromDataPoints)sig.getAnnotation(org/junit/experimental/theories/FromDataPoints)).value();
        List fieldsWithMatchingNames = new ArrayList();
        Iterator i$ = fields.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Field field = (Field)i$.next();
            String fieldNames[] = ((DataPoints)field.getAnnotation(org/junit/experimental/theories/DataPoints)).value();
            if(Arrays.asList(fieldNames).contains(requestedName))
                fieldsWithMatchingNames.add(field);
        } while(true);
        return fieldsWithMatchingNames;
    }

    protected Collection getSingleDataPointMethods(ParameterSignature sig)
    {
        Collection methods = super.getSingleDataPointMethods(sig);
        String requestedName = ((FromDataPoints)sig.getAnnotation(org/junit/experimental/theories/FromDataPoints)).value();
        List methodsWithMatchingNames = new ArrayList();
        Iterator i$ = methods.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            FrameworkMethod method = (FrameworkMethod)i$.next();
            String methodNames[] = ((DataPoint)method.getAnnotation(org/junit/experimental/theories/DataPoint)).value();
            if(Arrays.asList(methodNames).contains(requestedName))
                methodsWithMatchingNames.add(method);
        } while(true);
        return methodsWithMatchingNames;
    }

    protected Collection getDataPointsMethods(ParameterSignature sig)
    {
        Collection methods = super.getDataPointsMethods(sig);
        String requestedName = ((FromDataPoints)sig.getAnnotation(org/junit/experimental/theories/FromDataPoints)).value();
        List methodsWithMatchingNames = new ArrayList();
        Iterator i$ = methods.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            FrameworkMethod method = (FrameworkMethod)i$.next();
            String methodNames[] = ((DataPoints)method.getAnnotation(org/junit/experimental/theories/DataPoints)).value();
            if(Arrays.asList(methodNames).contains(requestedName))
                methodsWithMatchingNames.add(method);
        } while(true);
        return methodsWithMatchingNames;
    }
}
