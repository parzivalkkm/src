// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCache.scala

package scala.runtime;

import java.lang.reflect.Method;

// Referenced classes of package scala.runtime:
//            MethodCache

public final class MegaMethodCache extends MethodCache
{

    public Method find(Class forReceiver)
    {
        return forReceiver.getMethod(forName, forParameterTypes);
    }

    public MethodCache add(Class forReceiver, Method forMethod)
    {
        return this;
    }

    public MegaMethodCache(String forName, Class forParameterTypes[])
    {
        this.forName = forName;
        this.forParameterTypes = forParameterTypes;
        super();
    }

    private final String forName;
    private final Class forParameterTypes[];
}
