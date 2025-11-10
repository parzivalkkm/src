// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Objenesis.java

package org.objenesis;

import org.objenesis.instantiator.ObjectInstantiator;

public interface Objenesis
{

    public abstract Object newInstance(Class class1);

    public abstract ObjectInstantiator getInstantiatorOf(Class class1);
}
