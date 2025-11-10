// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiRunStatementsFinder.java

package soot.jimple.toolkits.thread.mhp.findobject;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.thread.mhp.TargetMethodsFinder;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

public class MultiRunStatementsFinder extends ForwardFlowAnalysis
{

    public MultiRunStatementsFinder(UnitGraph g, SootMethod sm, Set multiCalledMethods, CallGraph cg)
    {
        super(g);
        multiRunStatements = new HashSet();
        lastIndex = 0;
        nodeToIndex = new HashMap();
        doAnalysis();
        findMultiCalledMethodsIntra(multiCalledMethods, cg);
    }

    private void findMultiCalledMethodsIntra(Set multiCalledMethods, CallGraph callGraph)
    {
        for(Iterator it = multiRunStatements.iterator(); it.hasNext();)
        {
            Stmt stmt = (Stmt)it.next();
            if(stmt.containsInvokeExpr())
            {
                InvokeExpr invokeExpr = stmt.getInvokeExpr();
                List targetList = new ArrayList();
                SootMethod method = invokeExpr.getMethod();
                if(invokeExpr instanceof StaticInvokeExpr)
                    targetList.add(method);
                else
                if((invokeExpr instanceof InstanceInvokeExpr) && method.isConcrete() && !method.getDeclaringClass().isLibraryClass())
                {
                    TargetMethodsFinder tmd = new TargetMethodsFinder();
                    targetList = tmd.find(stmt, callGraph, true, true);
                }
                if(targetList != null)
                {
                    Iterator iterator = targetList.iterator();
                    while(iterator.hasNext()) 
                    {
                        SootMethod obj = (SootMethod)iterator.next();
                        if(!obj.isNative())
                            multiCalledMethods.add(obj);
                    }
                }
            }
        }

    }

    protected void merge(BitSet in1, BitSet in2, BitSet out)
    {
        out.clear();
        out.or(in1);
        out.or(in2);
    }

    protected void flowThrough(BitSet in, Unit unit, BitSet out)
    {
        out.clear();
        out.or(in);
        if(!out.get(indexOf(unit)))
            out.set(indexOf(unit));
        else
            multiRunStatements.add(unit);
    }

    protected void copy(BitSet source, BitSet dest)
    {
        dest.clear();
        dest.or(source);
    }

    protected BitSet entryInitialFlow()
    {
        return new BitSet();
    }

    protected BitSet newInitialFlow()
    {
        return new BitSet();
    }

    public FlowSet getMultiRunStatements()
    {
        FlowSet res = new ArraySparseSet();
        Unit u;
        for(Iterator iterator = multiRunStatements.iterator(); iterator.hasNext(); res.add(u))
            u = (Unit)iterator.next();

        return res;
    }

    protected int indexOf(Object o)
    {
        Integer index = (Integer)nodeToIndex.get(o);
        if(index == null)
        {
            index = Integer.valueOf(lastIndex);
            nodeToIndex.put(o, index);
            lastIndex++;
        }
        return index.intValue();
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((BitSet)obj, (Unit)obj1, (BitSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((BitSet)obj, (BitSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((BitSet)obj, (BitSet)obj1, (BitSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    Set multiRunStatements;
    protected Map nodeToIndex;
    protected int lastIndex;
}
