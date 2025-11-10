// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopConditionUnroller.java

package soot.jimple.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.*;
import soot.util.Chain;

public class LoopConditionUnroller extends BodyTransformer
{

    public LoopConditionUnroller()
    {
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("]     Unrolling Loop Conditions...").toString());
        visitingSuccs = new HashSet();
        visitedBlocks = new HashSet();
        maxSize = PhaseOptions.getInt(options, "maxSize");
        unitChain = body.getUnits();
        trapChain = body.getTraps();
        unitsToTraps = mapBeginEndUnitToTrap(trapChain);
        BlockGraph bg = new BriefBlockGraph(body);
        Block b;
        for(Iterator iterator = bg.getHeads().iterator(); iterator.hasNext(); unrollConditions(b))
            b = (Block)iterator.next();

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("]     Unrolling Loop Conditions done.").toString());
    }

    private Unit insertGotoAfter(Unit node, Unit target)
    {
        Unit newGoto = Jimple.v().newGotoStmt(target);
        unitChain.insertAfter(newGoto, node);
        return newGoto;
    }

    private Unit insertCloneAfter(Unit node, Unit toClone)
    {
        Unit clone = (Unit)toClone.clone();
        unitChain.insertAfter(clone, node);
        return clone;
    }

    private int getSize(Block block)
    {
        int size = 1;
        Chain chain = unitChain;
        Unit unit = block.getHead();
        for(Unit e = block.getTail(); unit != e; unit = (Unit)chain.getSuccOf(unit))
            size++;

        return size;
    }

    private static Map mapBeginEndUnitToTrap(Chain trapChain)
    {
        Map unitsToTraps = new HashMap();
        Iterator iterator = trapChain.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            Unit beginUnit = trap.getBeginUnit();
            List unitTraps = (List)unitsToTraps.get(beginUnit);
            if(unitTraps == null)
            {
                unitTraps = new ArrayList();
                unitsToTraps.put(beginUnit, unitTraps);
            }
            unitTraps.add(trap);
            Unit endUnit = trap.getEndUnit();
            if(endUnit != beginUnit)
            {
                List unitTraps = (List)unitsToTraps.get(endUnit);
                if(unitTraps == null)
                {
                    unitTraps = new ArrayList();
                    unitsToTraps.put(endUnit, unitTraps);
                }
                unitTraps.add(trap);
            }
        } while(true);
        return unitsToTraps;
    }

    private Unit copyBlock(Block block)
    {
        Set openedTraps = new HashSet();
        Map copiedTraps = new HashMap();
        Chain chain = unitChain;
        Unit tail = block.getTail();
        Unit newGoto = insertGotoAfter(tail, (Unit)chain.getSuccOf(tail));
        Unit last = newGoto;
        Unit copiedHead = null;
label0:
        for(Unit curr = block.getHead(); curr != newGoto; curr = (Unit)chain.getSuccOf(curr))
        {
            last = insertCloneAfter(last, curr);
            if(copiedHead == null)
            {
                copiedHead = last;
                if(!$assertionsDisabled && copiedHead == null)
                    throw new AssertionError();
            }
            List currentTraps = (List)unitsToTraps.get(curr);
            if(currentTraps == null)
                continue;
            Iterator iterator1 = currentTraps.iterator();
            do
            {
                Trap trap;
                Trap copiedTrap;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    trap = (Trap)iterator1.next();
                    if(trap.getBeginUnit() == curr)
                    {
                        copiedTrap = (Trap)trap.clone();
                        copiedTrap.setBeginUnit(last);
                        copiedTraps.put(trap, copiedTrap);
                        openedTraps.add(copiedTrap);
                        trapChain.insertAfter(copiedTrap, trap);
                    }
                } while(trap.getEndUnit() != curr);
                copiedTrap = (Trap)copiedTraps.get(trap);
                if(copiedTrap == null)
                {
                    copiedTrap = (Trap)trap.clone();
                    copiedTrap.setBeginUnit(copiedHead);
                    trapChain.insertAfter(copiedTrap, trap);
                } else
                {
                    openedTraps.remove(copiedTrap);
                }
                copiedTrap.setEndUnit(last);
            } while(true);
        }

        Trap t;
        for(Iterator iterator = openedTraps.iterator(); iterator.hasNext(); t.setEndUnit(last))
            t = (Trap)iterator.next();

        return copiedHead;
    }

    private void unrollConditions(Block block)
    {
        if(visitedBlocks.contains(block))
            return;
        visitedBlocks.add(block);
        visitingSuccs.add(block);
        Iterator iterator = block.getSuccs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Block succ = (Block)iterator.next();
            if(visitedBlocks.contains(succ))
            {
                if(succ != block && visitingSuccs.contains(succ) && succ.getPreds().size() >= 2 && succ.getSuccs().size() == 2)
                {
                    Block condition = succ;
                    Block loopTailBlock = block;
                    if(getSize(condition) <= maxSize)
                    {
                        Unit copiedHead = copyBlock(condition);
                        Unit loopTail = loopTailBlock.getTail();
                        if(loopTail instanceof GotoStmt)
                            ((GotoStmt)loopTail).setTarget(copiedHead);
                        else
                        if(loopTail instanceof IfStmt)
                        {
                            IfStmt tailIf = (IfStmt)loopTail;
                            if(tailIf.getTarget() == condition.getHead())
                                tailIf.setTarget(copiedHead);
                            else
                                insertGotoAfter(loopTail, copiedHead);
                        } else
                        {
                            insertGotoAfter(loopTail, copiedHead);
                        }
                    }
                }
            } else
            {
                unrollConditions(succ);
            }
        } while(true);
        visitingSuccs.remove(block);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/graph/LoopConditionUnroller);
    private Set visitingSuccs;
    private Set visitedBlocks;
    private int maxSize;
    private Chain unitChain;
    private Chain trapChain;
    private Map unitsToTraps;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/graph/LoopConditionUnroller.desiredAssertionStatus();

}
