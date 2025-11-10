// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SlowAvailableExpressionsAnalysis.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;
import soot.util.Chain;
import soot.util.HashChain;

public class SlowAvailableExpressionsAnalysis extends ForwardFlowAnalysis
{

    public SlowAvailableExpressionsAnalysis(DirectedGraph dg)
    {
        super(dg);
        HashSet exprs = new HashSet();
        Map containingExprs = new HashMap();
        Map equivValToSiblingList = new HashMap();
        UnitGraph g = (UnitGraph)dg;
        for(Iterator iterator = g.getBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt s = (Stmt)u;
            if(s instanceof AssignStmt)
            {
                Value v = ((AssignStmt)s).getRightOp();
                rhsToContainingStmt.put(v, s);
                EquivalentValue ev = (EquivalentValue)valueToEquivValue.get(v);
                if(ev == null)
                    valueToEquivValue.put(v, ev = new EquivalentValue(v));
                Chain sibList = (Chain)equivValToSiblingList.get(ev);
                if(sibList == null)
                    equivValToSiblingList.put(ev, sibList = new HashChain());
                if(!sibList.contains(v))
                    sibList.add(v);
                if((v instanceof Expr) && !exprs.contains(v))
                {
                    exprs.add(v);
                    Iterator iterator4 = v.getUseBoxes().iterator();
                    while(iterator4.hasNext()) 
                    {
                        ValueBox vb = (ValueBox)iterator4.next();
                        Value o = vb.getValue();
                        EquivalentValue eo = (EquivalentValue)valueToEquivValue.get(o);
                        if(eo == null)
                            valueToEquivValue.put(o, eo = new EquivalentValue(o));
                        sibList = (Chain)equivValToSiblingList.get(eo);
                        if(sibList == null)
                            equivValToSiblingList.put(eo, sibList = new HashChain());
                        if(!sibList.contains(o))
                            sibList.add(o);
                        Chain l = (Chain)containingExprs.get(eo);
                        if(l == null)
                            containingExprs.put(eo, l = new HashChain());
                        if(!l.contains(ev))
                            l.add(ev);
                    }
                }
            }
        }

        FlowUniverse exprUniv = new ArrayFlowUniverse(exprs.toArray(new Value[exprs.size()]));
        emptySet = new ArrayPackedSet(exprUniv);
        unitToPreserveSet = new HashMap(g.size() * 2 + 1, 0.7F);
        Unit s;
        BoundedFlowSet killSet;
        for(Iterator iterator1 = g.iterator(); iterator1.hasNext(); unitToPreserveSet.put(s, killSet))
        {
            s = (Unit)iterator1.next();
            killSet = new ArrayPackedSet(exprUniv);
            Iterator iterator3 = s.getDefBoxes().iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator3.next();
                Chain c = (Chain)containingExprs.get(valueToEquivValue.get(box.getValue()));
                if(c != null)
                {
                    Iterator iterator5 = c.iterator();
                    while(iterator5.hasNext()) 
                    {
                        EquivalentValue container = (EquivalentValue)iterator5.next();
                        Iterator iterator6 = ((Chain)equivValToSiblingList.get(container)).iterator();
                        while(iterator6.hasNext()) 
                        {
                            Value sibVal = (Value)iterator6.next();
                            killSet.add(sibVal);
                        }
                    }
                }
            } while(true);
            killSet.complement(killSet);
        }

        unitToGenerateSet = new HashMap(g.size() * 2 + 1, 0.7F);
        Unit s;
        BoundedFlowSet genSet;
        for(Iterator iterator2 = g.iterator(); iterator2.hasNext(); unitToGenerateSet.put(s, genSet))
        {
            s = (Unit)iterator2.next();
            genSet = new ArrayPackedSet(exprUniv);
            if(s instanceof AssignStmt)
            {
                AssignStmt as = (AssignStmt)s;
                Value gen = as.getRightOp();
                if((gen instanceof Expr) && !(gen instanceof NewExpr) && !(gen instanceof NewArrayExpr) && !(gen instanceof NewMultiArrayExpr) && !(gen instanceof InvokeExpr))
                    genSet.add(gen);
            }
            genSet.intersection((FlowSet)unitToPreserveSet.get(s), genSet);
        }

        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        BoundedFlowSet out = (BoundedFlowSet)emptySet.clone();
        out.complement(out);
        return out;
    }

    protected FlowSet entryInitialFlow()
    {
        return emptySet.clone();
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.intersection((FlowSet)unitToPreserveSet.get(unit), out);
        out.union((FlowSet)unitToGenerateSet.get(unit));
    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.intersection(inSet2, outSet);
    }

    protected void copy(FlowSet sourceSet, FlowSet destSet)
    {
        sourceSet.copy(destSet);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected final Map unitToGenerateSet;
    protected final Map unitToPreserveSet;
    protected final Map rhsToContainingStmt = new HashMap();
    protected final FlowSet emptySet;
    private final HashMap valueToEquivValue = new HashMap();
}
