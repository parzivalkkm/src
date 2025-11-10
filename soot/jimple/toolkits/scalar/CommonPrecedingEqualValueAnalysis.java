// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommonPrecedingEqualValueAnalysis.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

public class CommonPrecedingEqualValueAnalysis extends BackwardFlowAnalysis
{

    public CommonPrecedingEqualValueAnalysis(UnitGraph g)
    {
        super(g);
        unitToAliasSet = null;
        s = null;
    }

    public List getCommonAncestorValuesOf(Map unitToAliasSet, Stmt s)
    {
        this.unitToAliasSet = unitToAliasSet;
        this.s = s;
        doAnalysis();
        FlowSet fs = (FlowSet)getFlowAfter(s);
        List ancestorList = new ArrayList(fs.size());
        Object o;
        for(Iterator iterator = fs.iterator(); iterator.hasNext(); ancestorList.add(o))
            o = iterator.next();

        return ancestorList;
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.copy(out);
        List newDefs = new ArrayList();
        ValueBox vb;
        for(Iterator iterator = unit.getDefBoxes().iterator(); iterator.hasNext(); newDefs.add(new EquivalentValue(vb.getValue())))
            vb = (ValueBox)iterator.next();

        List aliases = (List)unitToAliasSet.get(unit);
        if(aliases != null)
        {
            out.clear();
            Object next;
            for(Iterator iterator1 = aliases.iterator(); iterator1.hasNext(); out.add(next))
                next = iterator1.next();

        } else
        if(unit instanceof DefinitionStmt)
        {
            EquivalentValue ev;
            for(Iterator iterator2 = newDefs.iterator(); iterator2.hasNext(); out.remove(ev))
                ev = (EquivalentValue)iterator2.next();

        }
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected FlowSet entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected FlowSet newInitialFlow()
    {
        return new ArraySparseSet();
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

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/CommonPrecedingEqualValueAnalysis);
    protected Map unitToAliasSet;
    protected Stmt s;

}
