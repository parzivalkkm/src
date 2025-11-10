// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCache.scala

package scala.runtime;

import java.lang.reflect.Method;

// Referenced classes of package scala.runtime:
//            MethodCache, MegaMethodCache

public final class PolyMethodCache extends MethodCache
{

    private Method findInternal(Class forReceiver)
    {
_L5:
        if(forReceiver != receiver) goto _L2; else goto _L1
_L1:
        method;
          goto _L3
_L2:
        MethodCache methodcache = next;
        if(!(methodcache instanceof PolyMethodCache))
            break; /* Loop/switch isn't completed */
        PolyMethodCache polymethodcache = (PolyMethodCache)methodcache;
        this = polymethodcache;
        if(true) goto _L5; else goto _L4
_L4:
        next.find(forReceiver);
_L3:
        return;
    }

    public Method find(Class forReceiver)
    {
        return findInternal(forReceiver);
    }

    private final int MaxComplexity()
    {
        return 160;
    }

    public MethodCache add(Class forReceiver, Method forMethod)
    {
        return ((MethodCache) (complexity >= 160 ? new MegaMethodCache(forMethod.getName(), forMethod.getParameterTypes()) : new PolyMethodCache(this, forReceiver, forMethod, complexity + 1)));
    }

    public PolyMethodCache(MethodCache next, Class receiver, Method method, int complexity)
    {
        this.next = next;
        this.receiver = receiver;
        this.method = method;
        this.complexity = complexity;
        super();
    }

    private final MethodCache next;
    private final Class receiver;
    private final Method method;
    private final int complexity;
    private final int MaxComplexity;
}
