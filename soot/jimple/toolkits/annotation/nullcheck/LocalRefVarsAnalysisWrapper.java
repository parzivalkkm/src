// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalRefVarsAnalysisWrapper.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import soot.*;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            BranchedRefVarsAnalysis

/**
 * @deprecated Class LocalRefVarsAnalysisWrapper is deprecated
 */

public class LocalRefVarsAnalysisWrapper
{

    public LocalRefVarsAnalysisWrapper(ExceptionalUnitGraph graph)
    {
        analysis = new BranchedRefVarsAnalysis(graph);
        int size = graph.size() * 2 + 1;
        unitToVarsBefore = new HashMap(size, 0.7F);
        unitToVarsAfterFall = new HashMap(size, 0.7F);
        unitToListsOfVarsAfterBranches = new HashMap(size, 0.7F);
        unitToVarsNeedCheck = new HashMap(size, 0.7F);
        unitToVarsDontNeedCheck = new HashMap(size, 0.7F);
        Unit s;
        ArrayList dontNeedCheckVars;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); unitToVarsDontNeedCheck.put(s, Collections.unmodifiableList(dontNeedCheckVars)))
        {
            s = (Unit)iterator.next();
            unitToVarsAfterFall.put(s, Collections.unmodifiableList(buildList((FlowSet)analysis.getFallFlowAfter(s))));
            List branchesFlowsets = analysis.getBranchFlowAfter(s);
            List lst = new ArrayList(branchesFlowsets.size());
            FlowSet set;
            for(Iterator iterator1 = branchesFlowsets.iterator(); iterator1.hasNext(); lst.add(Collections.unmodifiableList(buildList(set))))
                set = (FlowSet)iterator1.next();

            unitToListsOfVarsAfterBranches.put(s, lst);
            FlowSet set = (FlowSet)analysis.getFlowBefore(s);
            unitToVarsBefore.put(s, Collections.unmodifiableList(buildList(set)));
            dontNeedCheckVars = new ArrayList();
            ArrayList needCheckVars = new ArrayList();
            HashSet allChecksSet = new HashSet(5, 0.7F);
            allChecksSet.addAll((Collection)analysis.unitToArrayRefChecksSet.get(s));
            allChecksSet.addAll((Collection)analysis.unitToInstanceFieldRefChecksSet.get(s));
            allChecksSet.addAll((Collection)analysis.unitToInstanceInvokeExprChecksSet.get(s));
            allChecksSet.addAll((Collection)analysis.unitToLengthExprChecksSet.get(s));
            Iterator iterator2 = allChecksSet.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                Value v = (Value)iterator2.next();
                int vInfo = analysis.anyRefInfo(v, set);
                switch(vInfo)
                {
                case 99: // 'c'
                    needCheckVars.add(v);
                    break;

                case 0: // '\0'
                    needCheckVars.add(analysis.getKRefIntPair(new EquivalentValue(v), vInfo));
                    break;

                default:
                    dontNeedCheckVars.add(analysis.getKRefIntPair(new EquivalentValue(v), vInfo));
                    break;
                }
            } while(true);
            unitToVarsNeedCheck.put(s, Collections.unmodifiableList(needCheckVars));
        }

    }

    private List buildList(FlowSet set)
    {
        List lst = new ArrayList();
        Iterator iterator = analysis.refTypeValues.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            EquivalentValue r = (EquivalentValue)iterator.next();
            int refInfo = analysis.refInfo(r, set);
            if(refInfo != 99)
                lst.add(analysis.getKRefIntPair(r, refInfo));
        } while(true);
        return lst;
    }

    public List getVarsBefore(Unit s)
    {
        return (List)unitToVarsBefore.get(s);
    }

    public List getVarsAfterFall(Unit s)
    {
        return (List)unitToVarsAfterFall.get(s);
    }

    public List getListsOfVarsAfterBranch(Unit s)
    {
        return (List)unitToListsOfVarsAfterBranches.get(s);
    }

    public List getVarsNeedCheck(Unit s)
    {
        return (List)unitToVarsNeedCheck.get(s);
    }

    public List getVarsDontNeedCheck(Unit s)
    {
        return (List)unitToVarsDontNeedCheck.get(s);
    }

    private static final boolean computeChecks = true;
    private static final boolean discardKTop = true;
    private final BranchedRefVarsAnalysis analysis;
    private final Map unitToVarsBefore;
    private final Map unitToVarsAfterFall;
    private final Map unitToListsOfVarsAfterBranches;
    private final Map unitToVarsNeedCheck;
    private final Map unitToVarsDontNeedCheck;
}
