// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Union.java

package heros.flowfunc;

import com.google.common.collect.Sets;
import heros.FlowFunction;
import java.util.*;

// Referenced classes of package heros.flowfunc:
//            Identity

public class Union
    implements FlowFunction
{

    private transient Union(FlowFunction funcs[])
    {
        this.funcs = funcs;
    }

    public Set computeTargets(Object source)
    {
        Set res = Sets.newHashSet();
        FlowFunction aflowfunction[] = funcs;
        int i = aflowfunction.length;
        for(int j = 0; j < i; j++)
        {
            FlowFunction func = aflowfunction[j];
            res.addAll(func.computeTargets(source));
        }

        return res;
    }

    public static transient FlowFunction union(FlowFunction funcs[])
    {
        List list = new ArrayList();
        FlowFunction aflowfunction[] = funcs;
        int i = aflowfunction.length;
        for(int j = 0; j < i; j++)
        {
            FlowFunction f = aflowfunction[j];
            if(f != Identity.v())
                list.add(f);
        }

        if(list.size() == 1)
            return (FlowFunction)list.get(0);
        if(list.isEmpty())
            return Identity.v();
        else
            return new Union((FlowFunction[])list.toArray(new FlowFunction[list.size()]));
    }

    private final FlowFunction funcs[];
}
