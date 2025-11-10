// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodToContexts.java

package soot;

import java.util.*;

// Referenced classes of package soot:
//            MethodOrMethodContext, SootMethod

public final class MethodToContexts
{

    public void add(MethodOrMethodContext momc)
    {
        SootMethod m = momc.method();
        List l = (List)map.get(m);
        if(l == null)
            map.put(m, l = new ArrayList());
        l.add(momc);
    }

    public MethodToContexts()
    {
        map = new HashMap();
    }

    public MethodToContexts(Iterator it)
    {
        map = new HashMap();
        add(it);
    }

    public void add(Iterator it)
    {
        MethodOrMethodContext momc;
        for(; it.hasNext(); add(momc))
            momc = (MethodOrMethodContext)it.next();

    }

    public List get(SootMethod m)
    {
        List ret = (List)map.get(m);
        if(ret == null)
            ret = new ArrayList();
        return ret;
    }

    private final Map map;
}
