// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OTFMethodSCCManager.java

package soot.jimple.spark.ondemand.pautil;

import java.util.Iterator;
import java.util.Set;
import soot.Scene;
import soot.SootMethod;
import soot.jimple.spark.ondemand.genericutil.DisjointSets;
import soot.util.IterableNumberer;

public final class OTFMethodSCCManager
{

    public OTFMethodSCCManager()
    {
        int size = Scene.v().getMethodNumberer().size();
        disj = new DisjointSets(size + 1);
    }

    public boolean inSameSCC(SootMethod m1, SootMethod m2)
    {
        return disj.find(m1.getNumber()) == disj.find(m2.getNumber());
    }

    public void makeSameSCC(Set methods)
    {
        SootMethod prevMethod = null;
        SootMethod method;
        for(Iterator iterator = methods.iterator(); iterator.hasNext(); prevMethod = method)
        {
            method = (SootMethod)iterator.next();
            if(prevMethod == null)
                continue;
            int prevMethodRep = disj.find(prevMethod.getNumber());
            int methodRep = disj.find(method.getNumber());
            if(prevMethodRep != methodRep)
                disj.union(prevMethodRep, methodRep);
        }

    }

    private DisjointSets disj;
}
