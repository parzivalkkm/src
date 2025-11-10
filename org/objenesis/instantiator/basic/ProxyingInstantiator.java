// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProxyingInstantiator.java

package org.objenesis.instantiator.basic;


// Referenced classes of package org.objenesis.instantiator.basic:
//            DelegatingToExoticInstantiator

public class ProxyingInstantiator extends DelegatingToExoticInstantiator
{

    public ProxyingInstantiator(Class type)
    {
        super("org.objenesis.instantiator.exotic.ProxyingInstantiator", type);
    }
}
