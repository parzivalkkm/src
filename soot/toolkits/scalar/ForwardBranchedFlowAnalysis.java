// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardBranchedFlowAnalysis.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.*;
import soot.toolkits.graph.interaction.FlowInfo;
import soot.toolkits.graph.interaction.InteractionHandler;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.scalar:
//            BranchedFlowAnalysis

public abstract class ForwardBranchedFlowAnalysis extends BranchedFlowAnalysis
{

    public ForwardBranchedFlowAnalysis(UnitGraph graph)
    {
        super(graph);
    }

    protected boolean isForward()
    {
        return true;
    }

    private void accumulateAfterFlowSets(Unit s, Object flowRepositories[], List previousAfterFlows)
    {
        int repCount = 0;
        previousAfterFlows.clear();
        if(s.fallsThrough())
        {
            copy(((List)unitToAfterFallFlow.get(s)).get(0), flowRepositories[repCount]);
            previousAfterFlows.add(flowRepositories[repCount++]);
        }
        if(s.branches())
        {
            for(Iterator iterator = getBranchFlowAfter(s).iterator(); iterator.hasNext(); previousAfterFlows.add(flowRepositories[repCount++]))
            {
                Object fs = iterator.next();
                copy(fs, flowRepositories[repCount]);
            }

        }
    }

    protected void doAnalysis()
    {
        TreeSet changedUnits = new TreeSet(new Comparator() {

            public int compare(Unit o1, Unit o2)
            {
                return ((Integer)numbers.get(o1)).intValue() - ((Integer)numbers.get(o2)).intValue();
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((Unit)obj, (Unit)obj1);
            }

            final Map numbers = new HashMap();
            final ForwardBranchedFlowAnalysis this$0;

            
            {
                this.this$0 = ForwardBranchedFlowAnalysis.this;
                super();
                int i = 1;
                for(Iterator iterator = (new PseudoTopologicalOrderer()).newList(graph, false).iterator(); iterator.hasNext();)
                {
                    Unit u = (Unit)iterator.next();
                    numbers.put(u, Integer.valueOf(i));
                    i++;
                }

            }
        }
);
        int numNodes = graph.size();
        Map unitToIncomingFlowSets = new HashMap(numNodes * 2 + 1, 0.7F);
        Unit s;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); unitToIncomingFlowSets.put(s, new ArrayList()))
            s = (Unit)iterator.next();

        int numComputations = 0;
        int maxBranchSize = 0;
        Chain sl = ((UnitGraph)graph).getBody().getUnits();
        Iterator iterator1 = graph.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit s = (Unit)iterator1.next();
            changedUnits.add(s);
            unitToBeforeFlow.put(s, newInitialFlow());
            if(s.fallsThrough())
            {
                List fl = new ArrayList();
                fl.add(newInitialFlow());
                unitToAfterFallFlow.put(s, fl);
                Unit succ = (Unit)sl.getSuccOf(s);
                if(succ != null)
                    ((ArrayList)unitToIncomingFlowSets.get(succ)).addAll(fl);
            } else
            {
                unitToAfterFallFlow.put(s, new ArrayList());
            }
            List unitBoxes = s.getUnitBoxes();
            List l = new ArrayList();
            if(s.branches())
            {
                UnitBox ub;
                Object f;
                for(Iterator iterator4 = unitBoxes.iterator(); iterator4.hasNext(); ((ArrayList)unitToIncomingFlowSets.get(ub.getUnit())).add(f))
                {
                    ub = (UnitBox)iterator4.next();
                    f = newInitialFlow();
                    l.add(f);
                }

            }
            unitToAfterBranchFlow.put(s, l);
            if(unitBoxes.size() > maxBranchSize)
                maxBranchSize = unitBoxes.size();
        } while(true);
        List heads = graph.getHeads();
        Unit s;
        for(Iterator iterator2 = heads.iterator(); iterator2.hasNext(); unitToBeforeFlow.put(s, entryInitialFlow()))
            s = (Unit)iterator2.next();

        if(treatTrapHandlersAsEntries())
        {
            Trap trap;
            for(Iterator iterator3 = ((UnitGraph)graph).getBody().getTraps().iterator(); iterator3.hasNext(); unitToBeforeFlow.put(trap.getHandlerUnit(), entryInitialFlow()))
                trap = (Trap)iterator3.next();

        }
        Object flowRepositories[] = (Object[])new Object[maxBranchSize + 1];
        Object previousFlowRepositories[] = (Object[])new Object[maxBranchSize + 1];
        for(int i = 0; i < maxBranchSize + 1; i++)
        {
            flowRepositories[i] = newInitialFlow();
            previousFlowRepositories[i] = newInitialFlow();
        }

        List previousAfterFlows = new ArrayList();
        List afterFlows = new ArrayList();
        do
        {
            if(changedUnits.isEmpty())
                break;
            Unit s = (Unit)changedUnits.first();
            changedUnits.remove(s);
            accumulateAfterFlowSets(s, previousFlowRepositories, previousAfterFlows);
            Object beforeFlow = getFlowBefore(s);
            Iterator preds = ((ArrayList)unitToIncomingFlowSets.get(s)).iterator();
            if(preds.hasNext())
            {
                copy(preds.next(), beforeFlow);
                Object newBeforeFlow;
                for(; preds.hasNext(); copy(newBeforeFlow, beforeFlow))
                {
                    Object otherBranchFlow = preds.next();
                    newBeforeFlow = newInitialFlow();
                    merge(s, beforeFlow, otherBranchFlow, newBeforeFlow);
                }

                if(heads.contains(s))
                    mergeInto(s, beforeFlow, entryInitialFlow());
            }
            List afterFallFlow = (List)unitToAfterFallFlow.get(s);
            List afterBranchFlow = getBranchFlowAfter(s);
            if(Options.v().interactive_mode())
            {
                InteractionHandler ih = InteractionHandler.v();
                Object savedFlow = newInitialFlow();
                copy(beforeFlow, savedFlow);
                FlowInfo fi = new FlowInfo(savedFlow, s, true);
                if(ih.getStopUnitList() != null && ih.getStopUnitList().contains(s))
                    ih.handleStopAtNodeEvent(s);
                ih.handleBeforeAnalysisEvent(fi);
            }
            flowThrough(beforeFlow, s, afterFallFlow, afterBranchFlow);
            if(Options.v().interactive_mode())
            {
                List l = new ArrayList();
                if(!afterFallFlow.isEmpty())
                    l.addAll(afterFallFlow);
                if(!afterBranchFlow.isEmpty())
                    l.addAll(afterBranchFlow);
                FlowInfo fi = new FlowInfo(l, s, false);
                InteractionHandler.v().handleAfterAnalysisEvent(fi);
            }
            numComputations++;
            accumulateAfterFlowSets(s, flowRepositories, afterFlows);
            if(!afterFlows.equals(previousAfterFlows))
            {
                Iterator iterator5 = graph.getSuccsOf(s).iterator();
                while(iterator5.hasNext()) 
                {
                    Unit succ = (Unit)iterator5.next();
                    changedUnits.add(succ);
                }
            }
        } while(true);
        Timers.v().totalFlowNodes += numNodes;
        Timers.v().totalFlowComputations += numComputations;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/ForwardBranchedFlowAnalysis);

}
