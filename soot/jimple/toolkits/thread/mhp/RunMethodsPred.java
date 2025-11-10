// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunMethodsPred.java

package soot.jimple.toolkits.thread.mhp;

import soot.SootMethod;
import soot.jimple.toolkits.callgraph.Edge;
import soot.jimple.toolkits.callgraph.EdgePredicate;

public class RunMethodsPred
    implements EdgePredicate
{

    public RunMethodsPred()
    {
    }

    public boolean want(Edge e)
    {
        String tgtSubSignature = e.tgt().getSubSignature();
        return tgtSubSignature.equals("void run()");
    }
}
