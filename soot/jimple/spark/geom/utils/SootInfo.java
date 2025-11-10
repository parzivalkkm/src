// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootInfo.java

package soot.jimple.spark.geom.utils;

import java.util.Iterator;
import soot.Scene;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.CallGraph;

public class SootInfo
{

    public SootInfo()
    {
    }

    public static int countCallEdgesForCallsite(Stmt callsite, boolean stopForMutiple)
    {
        CallGraph cg = Scene.v().getCallGraph();
        int count = 0;
        Iterator it = cg.edgesOutOf(callsite);
        do
        {
            if(!it.hasNext())
                break;
            it.next();
            count++;
        } while(!stopForMutiple || count <= 1);
        return count;
    }
}
