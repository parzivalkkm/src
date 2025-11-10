// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IUnexpectedReflectiveCallHandler.java

package soot.rtlib.tamiflex;

import java.lang.reflect.*;

public interface IUnexpectedReflectiveCallHandler
{

    public abstract void classNewInstance(Class class1);

    public abstract void classForName(String s);

    public abstract void constructorNewInstance(Constructor constructor);

    public abstract void methodInvoke(Object obj, Method method);

    public abstract void fieldSet(Object obj, Field field);

    public abstract void fieldGet(Object obj, Field field);
}
