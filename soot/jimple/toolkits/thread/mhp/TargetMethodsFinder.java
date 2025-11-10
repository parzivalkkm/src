// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TargetMethodsFinder.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;

public class TargetMethodsFinder
{

    public TargetMethodsFinder()
    {
    }

    public List find(Unit unit, CallGraph cg, boolean canBeNullList, boolean canBeNative)
    {
        List target = new ArrayList();
        Iterator it = cg.edgesOutOf(unit);
        do
        {
            if(!it.hasNext())
                break;
            Edge edge = (Edge)it.next();
            SootMethod targetMethod = edge.tgt();
            if((!targetMethod.isNative() || canBeNative) && edge.kind() != Kind.CLINIT)
                target.add(targetMethod);
        } while(true);
        if(target.size() < 1 && !canBeNullList)
            throw new RuntimeException((new StringBuilder()).append("No target method for: ").append(unit).toString());
        else
            return target;
    }
}
