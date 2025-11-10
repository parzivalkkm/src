// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInvocationHandler.java

package com.google.common.reflect;

import java.lang.reflect.*;
import java.util.Arrays;

public abstract class AbstractInvocationHandler
    implements InvocationHandler
{

    public AbstractInvocationHandler()
    {
    }

    public final Object invoke(Object proxy, Method method, Object args[])
        throws Throwable
    {
        if(args == null)
            args = NO_ARGS;
        if(args.length == 0 && method.getName().equals("hashCode"))
            return Integer.valueOf(hashCode());
        if(args.length == 1 && method.getName().equals("equals") && method.getParameterTypes()[0] == java/lang/Object)
        {
            Object arg = args[0];
            if(arg == null)
                return Boolean.valueOf(false);
            if(proxy == arg)
                return Boolean.valueOf(true);
            else
                return Boolean.valueOf(isProxyOfSameInterfaces(arg, proxy.getClass()) && equals(Proxy.getInvocationHandler(arg)));
        }
        if(args.length == 0 && method.getName().equals("toString"))
            return toString();
        else
            return handleInvocation(proxy, method, args);
    }

    protected abstract Object handleInvocation(Object obj, Method method, Object aobj[])
        throws Throwable;

    public boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    public String toString()
    {
        return super.toString();
    }

    private static boolean isProxyOfSameInterfaces(Object arg, Class proxyClass)
    {
        return proxyClass.isInstance(arg) || Proxy.isProxyClass(arg.getClass()) && Arrays.equals(arg.getClass().getInterfaces(), proxyClass.getInterfaces());
    }

    private static final Object NO_ARGS[] = new Object[0];

}
