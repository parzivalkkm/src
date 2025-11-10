// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCache.scala

package scala.runtime;

import java.lang.reflect.Method;

// Referenced classes of package scala.runtime:
//            MethodCache, PolyMethodCache

public final class EmptyMethodCache extends MethodCache
{

    public Method find(Class forReceiver)
    {
        return null;
    }

    public MethodCache add(Class forReceiver, Method forMethod)
    {
        return new PolyMethodCache(this, forReceiver, forMethod, 1);
    }

    public EmptyMethodCache()
    {
    }
}
