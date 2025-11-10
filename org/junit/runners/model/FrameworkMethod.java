// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FrameworkMethod.java

package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.List;
import org.junit.internal.runners.model.ReflectiveCallable;

// Referenced classes of package org.junit.runners.model:
//            FrameworkMember, NoGenericTypeParametersValidator

public class FrameworkMethod extends FrameworkMember
{

    public FrameworkMethod(Method method)
    {
        if(method == null)
        {
            throw new NullPointerException("FrameworkMethod cannot be created without an underlying method.");
        } else
        {
            this.method = method;
            return;
        }
    }

    public Method getMethod()
    {
        return method;
    }

    public transient Object invokeExplosively(final Object target, final Object params[])
        throws Throwable
    {
        return (new ReflectiveCallable() {

            protected Object runReflectiveCall()
                throws Throwable
            {
                return method.invoke(target, params);
            }

            final Object val$target;
            final Object val$params[];
            final FrameworkMethod this$0;

            
                throws InvocationTargetException, IllegalAccessException
            {
                this$0 = FrameworkMethod.this;
                target = obj;
                params = aobj;
                super();
            }
        }
).run();
    }

    public String getName()
    {
        return method.getName();
    }

    public void validatePublicVoidNoArg(boolean isStatic, List errors)
    {
        validatePublicVoid(isStatic, errors);
        if(method.getParameterTypes().length != 0)
            errors.add(new Exception((new StringBuilder()).append("Method ").append(method.getName()).append(" should have no parameters").toString()));
    }

    public void validatePublicVoid(boolean isStatic, List errors)
    {
        if(isStatic() != isStatic)
        {
            String state = isStatic ? "should" : "should not";
            errors.add(new Exception((new StringBuilder()).append("Method ").append(method.getName()).append("() ").append(state).append(" be static").toString()));
        }
        if(!isPublic())
            errors.add(new Exception((new StringBuilder()).append("Method ").append(method.getName()).append("() should be public").toString()));
        if(method.getReturnType() != Void.TYPE)
            errors.add(new Exception((new StringBuilder()).append("Method ").append(method.getName()).append("() should be void").toString()));
    }

    protected int getModifiers()
    {
        return method.getModifiers();
    }

    public Class getReturnType()
    {
        return method.getReturnType();
    }

    public Class getType()
    {
        return getReturnType();
    }

    public Class getDeclaringClass()
    {
        return method.getDeclaringClass();
    }

    public void validateNoTypeParametersOnArgs(List errors)
    {
        (new NoGenericTypeParametersValidator(method)).validate(errors);
    }

    public boolean isShadowedBy(FrameworkMethod other)
    {
        if(!other.getName().equals(getName()))
            return false;
        if(other.getParameterTypes().length != getParameterTypes().length)
            return false;
        for(int i = 0; i < other.getParameterTypes().length; i++)
            if(!other.getParameterTypes()[i].equals(getParameterTypes()[i]))
                return false;

        return true;
    }

    public boolean equals(Object obj)
    {
        if(!org/junit/runners/model/FrameworkMethod.isInstance(obj))
            return false;
        else
            return ((FrameworkMethod)obj).method.equals(method);
    }

    public int hashCode()
    {
        return method.hashCode();
    }

    /**
     * @deprecated Method producesType is deprecated
     */

    public boolean producesType(Type type)
    {
        return getParameterTypes().length == 0 && (type instanceof Class) && ((Class)type).isAssignableFrom(method.getReturnType());
    }

    private Class[] getParameterTypes()
    {
        return method.getParameterTypes();
    }

    public Annotation[] getAnnotations()
    {
        return method.getAnnotations();
    }

    public Annotation getAnnotation(Class annotationType)
    {
        return method.getAnnotation(annotationType);
    }

    public String toString()
    {
        return method.toString();
    }

    public volatile boolean isShadowedBy(FrameworkMember x0)
    {
        return isShadowedBy((FrameworkMethod)x0);
    }

    private final Method method;

}
