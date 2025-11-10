// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessorFactory.java

package com.sun.xml.bind;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.xml.bind.JAXBException;

public interface AccessorFactory
{

    public abstract Accessor createFieldAccessor(Class class1, Field field, boolean flag)
        throws JAXBException;

    public abstract Accessor createPropertyAccessor(Class class1, Method method, Method method1)
        throws JAXBException;
}
