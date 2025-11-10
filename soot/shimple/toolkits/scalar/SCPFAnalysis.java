// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SConstantPropagatorAndFolder.java

package soot.shimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.shimple.toolkits.scalar:
//            SEvaluator

class SCPFAnalysis extends ForwardBranchedFlowAnalysis
{

    public SCPFAnalysis(UnitGraph graph)
    {
        super(graph);
        localToConstant = new HashMap(graph.size() * 2 + 1, 0.7F);
        Map ref = localToConstant;
        Local local;
        for(Iterator iterator = graph.getBody().getLocals().iterator(); iterator.hasNext(); ref.put(local, SEvaluator.TopConstant.v()))
            local = (Local)iterator.next();

        doAnalysis();
    }

    public Map getResults()
    {
        return localToConstant;
    }

    public List getDeadStmts()
    {
        return deadStmts;
    }

    public Map getStmtsToReplace()
    {
        return stmtToReplacement;
    }

    protected boolean treatTrapHandlersAsEntries()
    {
        return true;
    }

    protected FlowSet entryInitialFlow()
    {
        FlowSet entrySet = EMPTY_SET.emptySet();
        entrySet.add(SEvaluator.TopConstant.v());
        return entrySet;
    }

    protected FlowSet newInitialFlow()
    {
        return EMPTY_SET.emptySet();
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.union(in2, out);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected void flowThrough(FlowSet in, Unit s, List fallOut, List branchOuts)
    {
        if(in.isEmpty())
            return;
        FlowSet fin = in.clone();
        Pair pair = processDefinitionStmt(s);
        if(pair != null)
            fin.add(pair);
        if(!s.branches() && s.fallsThrough())
        {
            FlowSet fallSet;
            for(Iterator iterator = fallOut.iterator(); iterator.hasNext(); fallSet.union(fin))
                fallSet = (FlowSet)iterator.next();

            return;
        }
        boolean conservative = true;
        boolean fall = false;
        boolean branch = false;
        FlowSet oneBranch = null;
        if(s instanceof IfStmt)
        {
            IfStmt ifStmt = (IfStmt)s;
            Constant constant = SEvaluator.getFuzzyConstantValueOf(ifStmt.getCondition(), localToConstant);
            if(constant instanceof SEvaluator.TopConstant)
                return;
            if(constant instanceof SEvaluator.BottomConstant)
            {
                deadStmts.remove(ifStmt);
                stmtToReplacement.remove(ifStmt);
            } else
            {
                conservative = false;
                if(IntConstant.v(0).equals(constant))
                {
                    fall = true;
                    deadStmts.add(ifStmt);
                } else
                if(IntConstant.v(1).equals(constant))
                {
                    branch = true;
                    stmtToReplacement.put(ifStmt, Jimple.v().newGotoStmt(ifStmt.getTargetBox()));
                } else
                {
                    throw new RuntimeException((new StringBuilder()).append("IfStmt condition must be 0 or 1! Found: ").append(constant).toString());
                }
            }
        } else
        if(s instanceof TableSwitchStmt)
        {
            TableSwitchStmt table = (TableSwitchStmt)s;
            Constant keyC = SEvaluator.getFuzzyConstantValueOf(table.getKey(), localToConstant);
            if(keyC instanceof SEvaluator.TopConstant)
                return;
            if(keyC instanceof SEvaluator.BottomConstant)
                stmtToReplacement.remove(table);
            else
            if(keyC instanceof IntConstant)
            {
                conservative = false;
                int index = ((IntConstant)keyC).value - table.getLowIndex();
                UnitBox branchBox = index >= 0 && index <= table.getHighIndex() ? table.getTargetBox(index) : table.getDefaultTargetBox();
                stmtToReplacement.put(table, Jimple.v().newGotoStmt(branchBox));
                oneBranch = (FlowSet)branchOuts.get(table.getUnitBoxes().indexOf(branchBox));
            }
        } else
        if(s instanceof LookupSwitchStmt)
        {
            LookupSwitchStmt lookup = (LookupSwitchStmt)s;
            Constant keyC = SEvaluator.getFuzzyConstantValueOf(lookup.getKey(), localToConstant);
            if(keyC instanceof SEvaluator.TopConstant)
                return;
            if(keyC instanceof SEvaluator.BottomConstant)
                stmtToReplacement.remove(lookup);
            else
            if(keyC instanceof IntConstant)
            {
                conservative = false;
                int index = lookup.getLookupValues().indexOf(keyC);
                UnitBox branchBox = index >= 0 ? lookup.getTargetBox(index) : lookup.getDefaultTargetBox();
                stmtToReplacement.put(lookup, Jimple.v().newGotoStmt(branchBox));
                oneBranch = (FlowSet)branchOuts.get(lookup.getUnitBoxes().indexOf(branchBox));
            }
        }
        if(conservative)
        {
            fall = s.fallsThrough();
            branch = s.branches();
        }
        if(fall)
        {
            FlowSet fallSet;
            for(Iterator iterator1 = fallOut.iterator(); iterator1.hasNext(); fallSet.union(fin))
                fallSet = (FlowSet)iterator1.next();

        }
        if(branch)
        {
            FlowSet branchSet;
            for(Iterator iterator2 = branchOuts.iterator(); iterator2.hasNext(); branchSet.union(fin))
                branchSet = (FlowSet)iterator2.next();

        }
        if(oneBranch != null)
            oneBranch.union(fin);
    }

    protected Pair processDefinitionStmt(Unit u)
    {
        if(u instanceof DefinitionStmt)
        {
            DefinitionStmt dStmt = (DefinitionStmt)u;
            soot.Value value = dStmt.getLeftOp();
            if(value instanceof Local)
            {
                Local local = (Local)value;
                if(merge(local, SEvaluator.getFuzzyConstantValueOf(dStmt.getRightOp(), localToConstant)))
                    return new Pair(u, localToConstant.get(local));
            }
        }
        return null;
    }

    protected boolean merge(Local local, Constant constant)
    {
        Constant current = (Constant)localToConstant.get(local);
        if(current instanceof SEvaluator.BottomConstant)
            return false;
        if(current instanceof SEvaluator.TopConstant)
        {
            localToConstant.put(local, constant);
            return true;
        }
        if(current.equals(constant))
        {
            return false;
        } else
        {
            localToConstant.put(local, SEvaluator.BottomConstant.v());
            return true;
        }
    }

    protected volatile void flowThrough(Object obj, Unit unit, List list, List list1)
    {
        flowThrough((FlowSet)obj, unit, list, list1);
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

    protected static final ArraySparseSet EMPTY_SET = new ArraySparseSet();
    protected final Map localToConstant;
    protected final Map stmtToReplacement = new HashMap();
    protected final List deadStmts = new ArrayList();

}
