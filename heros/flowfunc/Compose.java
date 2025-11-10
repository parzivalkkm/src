// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Compose.java

package heros.flowfunc;

import com.google.common.collect.Sets;
import heros.FlowFunction;
import java.util.*;

// Referenced classes of package heros.flowfunc:
//            Identity

public class Compose
    implements FlowFunction
{

    private transient Compose(FlowFunction funcs[])
    {
        this.funcs = funcs;
    }

    public Set computeTargets(Object source)
    {
        Set curr = Sets.newHashSet();
        curr.add(source);
        FlowFunction aflowfunction[] = funcs;
        int i = aflowfunction.length;
        for(int j = 0; j < i; j++)
        {
            FlowFunction func = aflowfunction[j];
            Set next = Sets.newHashSet();
            Object d;
            for(Iterator iterator = curr.iterator(); iterator.hasNext(); next.addAll(func.computeTargets(d)))
                d = iterator.next();

            curr = next;
        }

        return curr;
    }

    public static transient FlowFunction compose(FlowFunction funcs[])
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
            return new Compose((FlowFunction[])list.toArray(new FlowFunction[list.size()]));
    }

    private final FlowFunction funcs[];
}
