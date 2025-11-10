// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FuturesGetChecked.java

package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.util.concurrent:
//            ExecutionError, UncheckedExecutionException

final class FuturesGetChecked
{
    static class GetCheckedTypeValidatorHolder
    {

        static GetCheckedTypeValidator getBestValidator()
        {
            try
            {
                Class theClass = Class.forName(CLASS_VALUE_VALIDATOR_NAME);
                return (GetCheckedTypeValidator)theClass.getEnumConstants()[0];
            }
            catch(Throwable t)
            {
                return FuturesGetChecked.weakSetValidator();
            }
        }

        static final String CLASS_VALUE_VALIDATOR_NAME = (new StringBuilder()).append(com/google/common/util/concurrent/FuturesGetChecked$GetCheckedTypeValidatorHolder.getName()).append("$ClassValueValidator").toString();
        static final GetCheckedTypeValidator BEST_VALIDATOR = getBestValidator();


        GetCheckedTypeValidatorHolder()
        {
        }
    }

    static interface GetCheckedTypeValidator
    {

        public abstract void validateClass(Class class1);
    }


    static Object getChecked(Future future, Class exceptionClass)
        throws Exception
    {
        return getChecked(bestGetCheckedTypeValidator(), future, exceptionClass);
    }

    static Object getChecked(GetCheckedTypeValidator validator, Future future, Class exceptionClass)
        throws Exception
    {
        validator.validateClass(exceptionClass);
        try
        {
            return future.get();
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        }
        catch(ExecutionException e)
        {
            wrapAndThrowExceptionOrError(e.getCause(), exceptionClass);
        }
        throw new AssertionError();
    }

    static Object getChecked(Future future, Class exceptionClass, long timeout, TimeUnit unit)
        throws Exception
    {
        bestGetCheckedTypeValidator().validateClass(exceptionClass);
        try
        {
            return future.get(timeout, unit);
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        }
        catch(TimeoutException e)
        {
            throw newWithCause(exceptionClass, e);
        }
        catch(ExecutionException e)
        {
            wrapAndThrowExceptionOrError(e.getCause(), exceptionClass);
        }
        throw new AssertionError();
    }

    private static GetCheckedTypeValidator bestGetCheckedTypeValidator()
    {
        return GetCheckedTypeValidatorHolder.BEST_VALIDATOR;
    }

    static GetCheckedTypeValidator weakSetValidator()
    {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }

    static GetCheckedTypeValidator classValueValidator()
    {
        return GetCheckedTypeValidatorHolder.ClassValueValidator.INSTANCE;
    }

    private static void wrapAndThrowExceptionOrError(Throwable cause, Class exceptionClass)
        throws Exception
    {
        if(cause instanceof Error)
            throw new ExecutionError((Error)cause);
        if(cause instanceof RuntimeException)
            throw new UncheckedExecutionException(cause);
        else
            throw newWithCause(exceptionClass, cause);
    }

    private static boolean hasConstructorUsableByGetChecked(Class exceptionClass)
    {
        try
        {
            Exception unused = newWithCause(exceptionClass, new Exception());
            return true;
        }
        catch(Exception e)
        {
            return false;
        }
    }

    private static Exception newWithCause(Class exceptionClass, Throwable cause)
    {
        List constructors = Arrays.asList(exceptionClass.getConstructors());
        for(Iterator iterator = preferringStrings(constructors).iterator(); iterator.hasNext();)
        {
            Constructor constructor = (Constructor)iterator.next();
            Exception instance = (Exception)newFromConstructor(constructor, cause);
            if(instance != null)
            {
                if(instance.getCause() == null)
                    instance.initCause(cause);
                return instance;
            }
        }

        throw new IllegalArgumentException((new StringBuilder()).append("No appropriate constructor for exception of type ").append(exceptionClass).append(" in response to chained exception").toString(), cause);
    }

    private static List preferringStrings(List constructors)
    {
        return WITH_STRING_PARAM_FIRST.sortedCopy(constructors);
    }

    private static Object newFromConstructor(Constructor constructor, Throwable cause)
    {
        Object params[];
        Class paramTypes[] = constructor.getParameterTypes();
        params = new Object[paramTypes.length];
        for(int i = 0; i < paramTypes.length; i++)
        {
            Class paramType = paramTypes[i];
            if(paramType.equals(java/lang/String))
            {
                params[i] = cause.toString();
                continue;
            }
            if(paramType.equals(java/lang/Throwable))
                params[i] = cause;
            else
                return null;
        }

        try
        {
            return constructor.newInstance(params);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    static boolean isCheckedException(Class type)
    {
        return !java/lang/RuntimeException.isAssignableFrom(type);
    }

    static void checkExceptionClassValidity(Class exceptionClass)
    {
        Preconditions.checkArgument(isCheckedException(exceptionClass), "Futures.getChecked exception type (%s) must not be a RuntimeException", exceptionClass);
        Preconditions.checkArgument(hasConstructorUsableByGetChecked(exceptionClass), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", exceptionClass);
    }

    private FuturesGetChecked()
    {
    }

    private static final Ordering WITH_STRING_PARAM_FIRST = Ordering.natural().onResultOf(new Function() {

        public Boolean apply(Constructor input)
        {
            return Boolean.valueOf(Arrays.asList(input.getParameterTypes()).contains(java/lang/String));
        }

        public volatile Object apply(Object obj)
        {
            return apply((Constructor)obj);
        }

    }
).reverse();

}
