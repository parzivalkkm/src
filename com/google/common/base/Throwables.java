// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Throwables.java

package com.google.common.base;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

// Referenced classes of package com.google.common.base:
//            Preconditions

public final class Throwables
{

    private Throwables()
    {
    }

    public static void throwIfInstanceOf(Throwable throwable, Class declaredType)
        throws Throwable
    {
        Preconditions.checkNotNull(throwable);
        if(declaredType.isInstance(throwable))
            throw (Throwable)declaredType.cast(throwable);
        else
            return;
    }

    /**
     * @deprecated Method propagateIfInstanceOf is deprecated
     */

    public static void propagateIfInstanceOf(Throwable throwable, Class declaredType)
        throws Throwable
    {
        if(throwable != null)
            throwIfInstanceOf(throwable, declaredType);
    }

    public static void throwIfUnchecked(Throwable throwable)
    {
        Preconditions.checkNotNull(throwable);
        if(throwable instanceof RuntimeException)
            throw (RuntimeException)throwable;
        if(throwable instanceof Error)
            throw (Error)throwable;
        else
            return;
    }

    /**
     * @deprecated Method propagateIfPossible is deprecated
     */

    public static void propagateIfPossible(Throwable throwable)
    {
        if(throwable != null)
            throwIfUnchecked(throwable);
    }

    public static void propagateIfPossible(Throwable throwable, Class declaredType)
        throws Throwable
    {
        propagateIfInstanceOf(throwable, declaredType);
        propagateIfPossible(throwable);
    }

    public static void propagateIfPossible(Throwable throwable, Class declaredType1, Class declaredType2)
        throws Throwable, Throwable
    {
        Preconditions.checkNotNull(declaredType2);
        propagateIfInstanceOf(throwable, declaredType1);
        propagateIfPossible(throwable, declaredType2);
    }

    /**
     * @deprecated Method propagate is deprecated
     */

    public static RuntimeException propagate(Throwable throwable)
    {
        throwIfUnchecked(throwable);
        throw new RuntimeException(throwable);
    }

    public static Throwable getRootCause(Throwable throwable)
    {
        Throwable slowPointer = throwable;
        Throwable cause;
        for(boolean advanceSlowPointer = false; (cause = throwable.getCause()) != null; advanceSlowPointer = !advanceSlowPointer)
        {
            throwable = cause;
            if(throwable == slowPointer)
                throw new IllegalArgumentException("Loop in causal chain detected.", throwable);
            if(advanceSlowPointer)
                slowPointer = slowPointer.getCause();
        }

        return throwable;
    }

    public static List getCausalChain(Throwable throwable)
    {
        Preconditions.checkNotNull(throwable);
        List causes = new ArrayList(4);
        causes.add(throwable);
        Throwable slowPointer = throwable;
        Throwable cause;
        for(boolean advanceSlowPointer = false; (cause = throwable.getCause()) != null; advanceSlowPointer = !advanceSlowPointer)
        {
            throwable = cause;
            causes.add(throwable);
            if(throwable == slowPointer)
                throw new IllegalArgumentException("Loop in causal chain detected.", throwable);
            if(advanceSlowPointer)
                slowPointer = slowPointer.getCause();
        }

        return Collections.unmodifiableList(causes);
    }

    public static Throwable getCauseAs(Throwable throwable, Class expectedCauseType)
    {
        try
        {
            return (Throwable)expectedCauseType.cast(throwable.getCause());
        }
        catch(ClassCastException e)
        {
            e.initCause(throwable);
            throw e;
        }
    }

    public static String getStackTraceAsString(Throwable throwable)
    {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static List lazyStackTrace(Throwable throwable)
    {
        return lazyStackTraceIsLazy() ? jlaStackTrace(throwable) : Collections.unmodifiableList(Arrays.asList(throwable.getStackTrace()));
    }

    public static boolean lazyStackTraceIsLazy()
    {
        return getStackTraceElementMethod != null && getStackTraceDepthMethod != null;
    }

    private static List jlaStackTrace(Throwable t)
    {
        Preconditions.checkNotNull(t);
        return new AbstractList(t) {

            public StackTraceElement get(int n)
            {
                return (StackTraceElement)Throwables.invokeAccessibleNonThrowingMethod(Throwables.getStackTraceElementMethod, Throwables.jla, new Object[] {
                    t, Integer.valueOf(n)
                });
            }

            public int size()
            {
                return ((Integer)Throwables.invokeAccessibleNonThrowingMethod(Throwables.getStackTraceDepthMethod, Throwables.jla, new Object[] {
                    t
                })).intValue();
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            final Throwable val$t;

            
            {
                t = throwable;
                super();
            }
        }
;
    }

    private static transient Object invokeAccessibleNonThrowingMethod(Method method, Object receiver, Object params[])
    {
        try
        {
            return method.invoke(receiver, params);
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException(e);
        }
        catch(InvocationTargetException e)
        {
            throw propagate(e.getCause());
        }
    }

    private static Object getJLA()
    {
        try
        {
            Class sharedSecrets = Class.forName("sun.misc.SharedSecrets", false, null);
            Method langAccess = sharedSecrets.getMethod("getJavaLangAccess", new Class[0]);
            return langAccess.invoke(null, new Object[0]);
        }
        catch(ThreadDeath death)
        {
            throw death;
        }
        catch(Throwable t)
        {
            return null;
        }
    }

    private static Method getGetMethod()
    {
        return getJlaMethod("getStackTraceElement", new Class[] {
            java/lang/Throwable, Integer.TYPE
        });
    }

    private static Method getSizeMethod()
    {
        Method getStackTraceDepth;
        try
        {
            getStackTraceDepth = getJlaMethod("getStackTraceDepth", new Class[] {
                java/lang/Throwable
            });
            if(getStackTraceDepth == null)
                return null;
        }
        catch(Exception e)
        {
            return null;
        }
        getStackTraceDepth.invoke(getJLA(), new Object[] {
            new Throwable()
        });
        return getStackTraceDepth;
    }

    private static transient Method getJlaMethod(String name, Class parameterTypes[])
        throws ThreadDeath
    {
        try
        {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(name, parameterTypes);
        }
        catch(ThreadDeath death)
        {
            throw death;
        }
        catch(Throwable t)
        {
            return null;
        }
    }

    private static final String JAVA_LANG_ACCESS_CLASSNAME = "sun.misc.JavaLangAccess";
    static final String SHARED_SECRETS_CLASSNAME = "sun.misc.SharedSecrets";
    private static final Object jla;
    private static final Method getStackTraceElementMethod;
    private static final Method getStackTraceDepthMethod;

    static 
    {
        jla = getJLA();
        getStackTraceElementMethod = jla != null ? getGetMethod() : null;
        getStackTraceDepthMethod = jla != null ? getSizeMethod() : null;
    }




}
