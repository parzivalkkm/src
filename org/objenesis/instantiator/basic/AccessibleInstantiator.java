// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessibleInstantiator.java

package org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;

// Referenced classes of package org.objenesis.instantiator.basic:
//            ConstructorInstantiator

public class AccessibleInstantiator extends ConstructorInstantiator
{

    public AccessibleInstantiator(Class type)
    {
        super(type);
        if(constructor != null)
            constructor.setAccessible(true);
    }
}
