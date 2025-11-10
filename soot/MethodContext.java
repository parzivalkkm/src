// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodContext.java

package soot;

import java.util.Map;

// Referenced classes of package soot:
//            MethodOrMethodContext, G, SootMethod, Context

public final class MethodContext
    implements MethodOrMethodContext
{

    public SootMethod method()
    {
        return method;
    }

    public Context context()
    {
        return context;
    }

    private MethodContext(SootMethod method, Context context)
    {
        this.method = method;
        this.context = context;
    }

    public int hashCode()
    {
        return method.hashCode() + context.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof MethodContext)
        {
            MethodContext other = (MethodContext)o;
            return method.equals(other.method) && context.equals(other.context);
        } else
        {
            return false;
        }
    }

    public static MethodOrMethodContext v(SootMethod method, Context context)
    {
        if(context == null)
            return method;
        MethodContext probe = new MethodContext(method, context);
        Map map = G.v().MethodContext_map;
        MethodContext ret = (MethodContext)map.get(probe);
        if(ret == null)
        {
            map.put(probe, probe);
            return probe;
        } else
        {
            return ret;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("Method ").append(method).append(" in context ").append(context).toString();
    }

    private SootMethod method;
    private Context context;
}
