// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCache.scala

package scala.runtime;

import java.lang.reflect.Method;

public abstract class MethodCache
{

    public abstract Method find(Class class1);

    public abstract MethodCache add(Class class1, Method method);

    public MethodCache()
    {
    }
}
