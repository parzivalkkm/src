// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullInstantiator.java

package org.objenesis.instantiator.basic;

import org.objenesis.instantiator.ObjectInstantiator;

public class NullInstantiator
    implements ObjectInstantiator
{

    public NullInstantiator(Class type)
    {
    }

    public Object newInstance()
    {
        return null;
    }
}
