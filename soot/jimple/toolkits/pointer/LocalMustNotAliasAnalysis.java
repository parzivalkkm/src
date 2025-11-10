// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalMustNotAliasAnalysis.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.AbstractNewExpr;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;

public class LocalMustNotAliasAnalysis extends ForwardFlowAnalysis
{

    public LocalMustNotAliasAnalysis(UnitGraph g)
    {
        this(((DirectedGraph) (g)), g.getBody());
    }

    public LocalMustNotAliasAnalysis(DirectedGraph directedGraph, Body b)
    {
        super(directedGraph);
        locals = new HashSet(b.getLocals());
        doAnalysis();
    }

    protected void merge(HashMap in1, HashMap in2, HashMap o)
    {
        for(Iterator iterator = locals.iterator(); iterator.hasNext();)
        {
            Local l = (Local)iterator.next();
            Set l1 = (Set)in1.get(l);
            Set l2 = (Set)in2.get(l);
            Set out = (Set)o.get(l);
            out.clear();
            if(l1.contains(UNKNOWN) || l2.contains(UNKNOWN))
            {
                out.add(UNKNOWN);
            } else
            {
                out.addAll(l1);
                out.addAll(l2);
            }
        }

    }

    protected void flowThrough(HashMap in, Unit unit, HashMap out)
    {
        out.clear();
        out.putAll(in);
        if(unit instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)unit;
            Value lhs = ds.getLeftOp();
            if(lhs instanceof Local)
            {
                HashSet lv = new HashSet();
                out.put((Local)lhs, lv);
                Value rhs = ds.getRightOp();
                if(rhs instanceof NewExpr)
                    lv.add((NewExpr)rhs);
                else
                if(rhs instanceof Local)
                    lv.addAll((Collection)in.get((Local)rhs));
                else
                    lv.add(UNKNOWN);
            }
        }
    }

    protected void copy(HashMap source, HashMap dest)
    {
        dest.putAll(source);
    }

    protected HashMap entryInitialFlow()
    {
        HashMap m = new HashMap();
        Local l;
        HashSet s;
        for(Iterator iterator = locals.iterator(); iterator.hasNext(); m.put(l, s))
        {
            l = (Local)iterator.next();
            s = new HashSet();
            s.add(UNKNOWN);
        }

        return m;
    }

    protected HashMap newInitialFlow()
    {
        HashMap m = new HashMap();
        Local l;
        for(Iterator iterator = locals.iterator(); iterator.hasNext(); m.put(l, new HashSet()))
            l = (Local)iterator.next();

        return m;
    }

    public boolean hasInfoOn(Local l, Stmt s)
    {
        HashMap flowBefore = (HashMap)getFlowBefore(s);
        if(flowBefore == null)
        {
            return false;
        } else
        {
            Set info = (Set)flowBefore.get(l);
            return info != null && !info.contains(UNKNOWN);
        }
    }

    public boolean notMayAlias(Local l1, Stmt s1, Local l2, Stmt s2)
    {
        Set l1n = (Set)((HashMap)getFlowBefore(s1)).get(l1);
        Set l2n = (Set)((HashMap)getFlowBefore(s2)).get(l2);
        if(l1n.contains(UNKNOWN) || l2n.contains(UNKNOWN))
        {
            return false;
        } else
        {
            Set n = new HashSet(l1n);
            n.retainAll(l2n);
            return n.isEmpty();
        }
    }

    public RefType concreteType(Local l, Stmt s)
    {
        Set set = (Set)((HashMap)getFlowBefore(s)).get(l);
        if(set.size() != 1)
        {
            return null;
        } else
        {
            NewExpr singleNewExpr = (NewExpr)set.iterator().next();
            return singleNewExpr != UNKNOWN ? (RefType)singleNewExpr.getType() : null;
        }
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((HashMap)obj, (Unit)obj1, (HashMap)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((HashMap)obj, (HashMap)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((HashMap)obj, (HashMap)obj1, (HashMap)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected static final NewExpr UNKNOWN = new AbstractNewExpr() {

        public String toString()
        {
            return "UNKNOWN";
        }

        public Object clone()
        {
            return this;
        }

    }
;
    protected final Set locals;

}
