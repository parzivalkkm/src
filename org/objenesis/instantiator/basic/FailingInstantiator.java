// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FailingInstantiator.java

package org.objenesis.instantiator.basic;

import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class FailingInstantiator
    implements ObjectInstantiator
{

    public FailingInstantiator(Class type)
    {
    }

    public Object newInstance()
    {
        throw new ObjenesisException("Always failing");
    }
}
