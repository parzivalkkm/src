// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalEdgeRemover.java

package soot.jimple.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Jimple;
import soot.options.Options;
import soot.util.Chain;

public class CriticalEdgeRemover extends BodyTransformer
{

    public CriticalEdgeRemover(soot.Singletons.Global g)
    {
    }

    public static CriticalEdgeRemover v()
    {
        return G.v().soot_jimple_toolkits_graph_CriticalEdgeRemover();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Removing Critical Edges...").toString());
        removeCriticalEdges(b);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Removing Critical Edges done.").toString());
    }

    private static Unit insertGotoAfter(Chain unitChain, Unit node, Unit target)
    {
        Unit newGoto = Jimple.v().newGotoStmt(target);
        unitChain.insertAfter(newGoto, node);
        return newGoto;
    }

    private static Unit insertGotoBefore(Chain unitChain, Unit node, Unit target)
    {
        Unit newGoto = Jimple.v().newGotoStmt(target);
        unitChain.insertBefore(newGoto, node);
        newGoto.redirectJumpsToThisTo(node);
        return newGoto;
    }

    private static void redirectBranch(Unit node, Unit oldTarget, Unit newTarget)
    {
        Iterator iterator = node.getUnitBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            UnitBox targetBox = (UnitBox)iterator.next();
            if(targetBox.getUnit() == oldTarget)
                targetBox.setUnit(newTarget);
        } while(true);
    }

    private void removeCriticalEdges(Body b)
    {
        Chain unitChain = b.getUnits();
        Map predecessors = new HashMap(2 * unitChain.size() + 1, 0.7F);
        for(Iterator unitIt = unitChain.snapshotIterator(); unitIt.hasNext();)
        {
            Unit currentUnit = (Unit)unitIt.next();
            Iterator iterator = currentUnit.getUnitBoxes().iterator();
            while(iterator.hasNext()) 
            {
                UnitBox ub = (UnitBox)iterator.next();
                Unit target = ub.getUnit();
                List predList = (List)predecessors.get(target);
                if(predList == null)
                    predecessors.put(target, predList = new ArrayList());
                predList.add(currentUnit);
            }
        }

        Unit currentUnit = null;
        for(Iterator unitIt = unitChain.snapshotIterator(); unitIt.hasNext();)
        {
            Unit directPredecessor = currentUnit;
            currentUnit = (Unit)unitIt.next();
            List predList = (List)predecessors.get(currentUnit);
            int nbPreds = predList != null ? predList.size() : 0;
            if(directPredecessor != null && directPredecessor.fallsThrough())
                nbPreds++;
            if(nbPreds >= 2)
            {
                if(!$assertionsDisabled && predList == null)
                    throw new AssertionError();
                if(directPredecessor != null && directPredecessor.fallsThrough())
                    directPredecessor = insertGotoAfter(unitChain, directPredecessor, currentUnit);
                Iterator iterator1 = predList.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit predecessor = (Unit)iterator1.next();
                    int nbSuccs = predecessor.getUnitBoxes().size() + (predecessor.fallsThrough() ? 1 : 0);
                    if(nbSuccs >= 2)
                    {
                        if(directPredecessor == null)
                            directPredecessor = insertGotoBefore(unitChain, currentUnit, currentUnit);
                        else
                            directPredecessor = insertGotoAfter(unitChain, directPredecessor, currentUnit);
                        redirectBranch(predecessor, currentUnit, directPredecessor);
                    }
                }
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/graph/CriticalEdgeRemover);
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/graph/CriticalEdgeRemover.desiredAssertionStatus();

}
