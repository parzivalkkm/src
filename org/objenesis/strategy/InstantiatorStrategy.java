// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstantiatorStrategy.java

package org.objenesis.strategy;

import org.objenesis.instantiator.ObjectInstantiator;

public interface InstantiatorStrategy
{

    public abstract ObjectInstantiator newInstantiatorOf(Class class1);
}
