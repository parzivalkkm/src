// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceInstantiator.java

package org.objenesis.instantiator.basic;

import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.util.ClassUtils;

public class NewInstanceInstantiator
    implements ObjectInstantiator
{

    public NewInstanceInstantiator(Class type)
    {
        this.type = type;
    }

    public Object newInstance()
    {
        return ClassUtils.newInstance(type);
    }

    private final Class type;
}
