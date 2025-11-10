// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Invokable.java

package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.Arrays;

// Referenced classes of package com.google.common.reflect:
//            Element, Parameter, TypeToken, Types

public abstract class Invokable extends Element
    implements GenericDeclaration
{
    static class ConstructorInvokable extends Invokable
    {

        final Object invokeInternal(Object receiver, Object args[])
            throws InvocationTargetException, IllegalAccessException
        {
            try
            {
                return constructor.newInstance(args);
            }
            catch(InstantiationException e)
            {
                throw new RuntimeException((new StringBuilder()).append(constructor).append(" failed.").toString(), e);
            }
        }

        Type getGenericReturnType()
        {
            Class declaringClass = getDeclaringClass();
            TypeVariable typeParams[] = declaringClass.getTypeParameters();
            if(typeParams.length > 0)
                return Types.newParameterizedType(declaringClass, typeParams);
            else
                return declaringClass;
        }

        Type[] getGenericParameterTypes()
        {
            Type types[] = constructor.getGenericParameterTypes();
            if(types.length > 0 && mayNeedHiddenThis())
            {
                Class rawParamTypes[] = constructor.getParameterTypes();
                if(types.length == rawParamTypes.length && rawParamTypes[0] == getDeclaringClass().getEnclosingClass())
                    return (Type[])Arrays.copyOfRange(types, 1, types.length);
            }
            return types;
        }

        Type[] getGenericExceptionTypes()
        {
            return constructor.getGenericExceptionTypes();
        }

        final Annotation[][] getParameterAnnotations()
        {
            return constructor.getParameterAnnotations();
        }

        public final TypeVariable[] getTypeParameters()
        {
            TypeVariable declaredByClass[] = getDeclaringClass().getTypeParameters();
            TypeVariable declaredByConstructor[] = constructor.getTypeParameters();
            TypeVariable result[] = new TypeVariable[declaredByClass.length + declaredByConstructor.length];
            System.arraycopy(declaredByClass, 0, result, 0, declaredByClass.length);
            System.arraycopy(declaredByConstructor, 0, result, declaredByClass.length, declaredByConstructor.length);
            return result;
        }

        public final boolean isOverridable()
        {
            return false;
        }

        public final boolean isVarArgs()
        {
            return constructor.isVarArgs();
        }

        private boolean mayNeedHiddenThis()
        {
            Class declaringClass = constructor.getDeclaringClass();
            if(declaringClass.getEnclosingConstructor() != null)
                return true;
            Method enclosingMethod = declaringClass.getEnclosingMethod();
            if(enclosingMethod != null)
                return !Modifier.isStatic(enclosingMethod.getModifiers());
            else
                return declaringClass.getEnclosingClass() != null && !Modifier.isStatic(declaringClass.getModifiers());
        }

        final Constructor constructor;

        ConstructorInvokable(Constructor constructor)
        {
            super(constructor);
            this.constructor = constructor;
        }
    }

    static class MethodInvokable extends Invokable
    {

        final Object invokeInternal(Object receiver, Object args[])
            throws InvocationTargetException, IllegalAccessException
        {
            return method.invoke(receiver, args);
        }

        Type getGenericReturnType()
        {
            return method.getGenericReturnType();
        }

        Type[] getGenericParameterTypes()
        {
            return method.getGenericParameterTypes();
        }

        Type[] getGenericExceptionTypes()
        {
            return method.getGenericExceptionTypes();
        }

        final Annotation[][] getParameterAnnotations()
        {
            return method.getParameterAnnotations();
        }

        public final TypeVariable[] getTypeParameters()
        {
            return method.getTypeParameters();
        }

        public final boolean isOverridable()
        {
            return !isFinal() && !isPrivate() && !isStatic() && !Modifier.isFinal(getDeclaringClass().getModifiers());
        }

        public final boolean isVarArgs()
        {
            return method.isVarArgs();
        }

        final Method method;

        MethodInvokable(Method method)
        {
            super(method);
            this.method = method;
        }
    }


    Invokable(AccessibleObject member)
    {
        super(member);
    }

    public static Invokable from(Method method)
    {
        return new MethodInvokable(method);
    }

    public static Invokable from(Constructor constructor)
    {
        return new ConstructorInvokable(constructor);
    }

    public abstract boolean isOverridable();

    public abstract boolean isVarArgs();

    public final transient Object invoke(Object receiver, Object args[])
        throws InvocationTargetException, IllegalAccessException
    {
        return invokeInternal(receiver, (Object[])Preconditions.checkNotNull(((Object) (args))));
    }

    public final TypeToken getReturnType()
    {
        return TypeToken.of(getGenericReturnType());
    }

    public final ImmutableList getParameters()
    {
        Type parameterTypes[] = getGenericParameterTypes();
        Annotation annotations[][] = getParameterAnnotations();
        com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
        for(int i = 0; i < parameterTypes.length; i++)
            builder.add(new Parameter(this, i, TypeToken.of(parameterTypes[i]), annotations[i]));

        return builder.build();
    }

    public final ImmutableList getExceptionTypes()
    {
        com.google.common.collect.ImmutableList.Builder builder = ImmutableList.builder();
        Type atype[] = getGenericExceptionTypes();
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type type = atype[j];
            TypeToken exceptionType = TypeToken.of(type);
            builder.add(exceptionType);
        }

        return builder.build();
    }

    public final Invokable returning(Class returnType)
    {
        return returning(TypeToken.of(returnType));
    }

    public final Invokable returning(TypeToken returnType)
    {
        if(!returnType.isSupertypeOf(getReturnType()))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invokable is known to return ").append(getReturnType()).append(", not ").append(returnType).toString());
        } else
        {
            Invokable specialized = this;
            return specialized;
        }
    }

    public final Class getDeclaringClass()
    {
        return super.getDeclaringClass();
    }

    public TypeToken getOwnerType()
    {
        return TypeToken.of(getDeclaringClass());
    }

    abstract Object invokeInternal(Object obj, Object aobj[])
        throws InvocationTargetException, IllegalAccessException;

    abstract Type[] getGenericParameterTypes();

    abstract Type[] getGenericExceptionTypes();

    abstract Annotation[][] getParameterAnnotations();

    abstract Type getGenericReturnType();

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }
}
