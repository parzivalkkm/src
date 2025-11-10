// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MagicInstantiator.java

package org.objenesis.instantiator.sun;

import org.objenesis.instantiator.basic.DelegatingToExoticInstantiator;

public class MagicInstantiator extends DelegatingToExoticInstantiator
{

    public MagicInstantiator(Class type)
    {
        super("org.objenesis.instantiator.exotic.MagicInstantiator", type);
    }
}
