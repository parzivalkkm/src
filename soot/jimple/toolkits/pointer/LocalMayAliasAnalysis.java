// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalMayAliasAnalysis.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.Constant;
import soot.jimple.DefinitionStmt;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;

public class LocalMayAliasAnalysis extends ForwardFlowAnalysis
{

    public LocalMayAliasAnalysis(UnitGraph graph)
    {
        super(graph);
        body = graph.getBody();
        doAnalysis();
    }

    protected void flowThrough(Set source, Unit unit, Set target)
    {
        target.addAll(source);
        if(unit instanceof DefinitionStmt)
        {
            DefinitionStmt def = (DefinitionStmt)unit;
            Value left = def.getLeftOp();
            Value right = def.getRightOp();
            if(right instanceof Constant)
            {
                Set leftSet = null;
                HashSet setWithoutLeft = source.iterator();
                do
                {
                    if(!setWithoutLeft.hasNext())
                        break;
                    Set s = (Set)setWithoutLeft.next();
                    if(!s.contains(left))
                        continue;
                    leftSet = s;
                    break;
                } while(true);
                if(leftSet == null)
                    throw new RuntimeException("internal error");
                target.remove(leftSet);
                setWithoutLeft = new HashSet(leftSet);
                setWithoutLeft.remove(left);
                target.add(setWithoutLeft);
                target.add(Collections.singleton(left));
            } else
            {
                Set leftSet = null;
                Set rightSet = null;
                HashSet union = source.iterator();
                do
                {
                    if(!union.hasNext())
                        break;
                    Set s = (Set)union.next();
                    if(!s.contains(left))
                        continue;
                    leftSet = s;
                    break;
                } while(true);
                union = source.iterator();
                do
                {
                    if(!union.hasNext())
                        break;
                    Set s = (Set)union.next();
                    if(!s.contains(right))
                        continue;
                    rightSet = s;
                    break;
                } while(true);
                if(leftSet == null || rightSet == null)
                    throw new RuntimeException("internal error");
                target.remove(leftSet);
                target.remove(rightSet);
                union = new HashSet(leftSet);
                union.addAll(rightSet);
                target.add(union);
            }
        }
    }

    protected void copy(Set source, Set target)
    {
        target.clear();
        target.addAll(source);
    }

    protected Set entryInitialFlow()
    {
        Set res = new HashSet();
        ValueBox vb;
        for(Iterator iterator = body.getUseAndDefBoxes().iterator(); iterator.hasNext(); res.add(Collections.singleton(vb.getValue())))
            vb = (ValueBox)iterator.next();

        return res;
    }

    protected void merge(Set source1, Set source2, Set target)
    {
        target.clear();
        target.addAll(source1);
        target.addAll(source2);
    }

    protected Set newInitialFlow()
    {
        return new HashSet();
    }

    public boolean mayAlias(Value v1, Value v2, Unit u)
    {
        for(Iterator iterator = ((Set)getFlowBefore(u)).iterator(); iterator.hasNext();)
        {
            Set set = (Set)iterator.next();
            if(set.contains(v1) && set.contains(v2))
                return true;
        }

        return false;
    }

    public Set mayAliases(Value v, Unit u)
    {
        Set res = new HashSet();
        Iterator iterator = ((Set)getFlowBefore(u)).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Set set = (Set)iterator.next();
            if(set.contains(v))
                res.addAll(set);
        } while(true);
        return res;
    }

    public Set mayAliasesAtExit(Value v)
    {
        Set res = new HashSet();
        for(Iterator iterator = graph.getTails().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Iterator iterator1 = ((Set)getFlowAfter(u)).iterator();
            while(iterator1.hasNext()) 
            {
                Set set = (Set)iterator1.next();
                if(set.contains(v))
                    res.addAll(set);
            }
        }

        return res;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((Set)obj, (Unit)obj1, (Set)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((Set)obj, (Set)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((Set)obj, (Set)obj1, (Set)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private final Body body;
}
