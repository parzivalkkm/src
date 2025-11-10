// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhiNodeManager.java

package soot.shimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.Jimple;
import soot.shimple.*;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.ValueUnitPair;
import soot.util.*;

public class PhiNodeManager
{

    public PhiNodeManager(ShimpleBody body, ShimpleFactory sf)
    {
        this.body = body;
        this.sf = sf;
    }

    public void update()
    {
        BlockGraph oldCfg = cfg;
        cfg = sf.getBlockGraph();
        if(oldCfg != cfg)
        {
            unitToBlock = null;
            varToBlocks = null;
        }
    }

    public boolean insertTrivialPhiNodes()
    {
        update();
        varToBlocks = new HashMultiMap();
        Map localsToDefPoints = new LinkedHashMap();
        for(Iterator iterator = cfg.iterator(); iterator.hasNext();)
        {
            Block block = (Block)iterator.next();
            Iterator iterator1 = block.iterator();
            while(iterator1.hasNext()) 
            {
                Unit unit = (Unit)iterator1.next();
                Iterator iterator2 = unit.getDefBoxes().iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    ValueBox vb = (ValueBox)iterator2.next();
                    Value def = vb.getValue();
                    if(def instanceof Local)
                    {
                        Local local = (Local)def;
                        List def_points = (List)localsToDefPoints.get(local);
                        if(def_points == null)
                        {
                            def_points = new ArrayList();
                            localsToDefPoints.put(local, def_points);
                        }
                        def_points.add(block);
                    }
                } while(true);
                if(Shimple.isPhiNode(unit))
                    varToBlocks.put(Shimple.getLhsLocal(unit), block);
            }
        }

        boolean change = false;
        DominatorTree dt = sf.getDominatorTree();
        DominanceFrontier df = sf.getDominanceFrontier();
        int iterCount = 0;
        int workFlags[] = new int[cfg.size()];
        Stack workList = new Stack();
        Map has_already = new HashMap();
        Block block;
        for(Iterator iterator3 = cfg.iterator(); iterator3.hasNext(); has_already.put(Integer.valueOf(block.getIndexInMethod()), Integer.valueOf(0)))
            block = (Block)iterator3.next();

        for(Iterator iterator4 = localsToDefPoints.entrySet().iterator(); iterator4.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator4.next();
            iterCount++;
            if(!$assertionsDisabled && !workList.isEmpty())
                throw new AssertionError();
            List def_points = (List)e.getValue();
            if(def_points.size() != 1)
            {
                Block block;
                for(Iterator iterator5 = def_points.iterator(); iterator5.hasNext(); workList.push(block))
                {
                    block = (Block)iterator5.next();
                    workFlags[block.getIndexInMethod()] = iterCount;
                }

                Local local = (Local)e.getKey();
                while(!workList.empty()) 
                {
                    Block block = (Block)workList.pop();
                    Iterator iterator6 = df.getDominanceFrontierOf(dt.getDode(block)).iterator();
                    while(iterator6.hasNext()) 
                    {
                        DominatorNode dn = (DominatorNode)iterator6.next();
                        Block frontierBlock = (Block)dn.getGode();
                        if(frontierBlock.iterator().hasNext())
                        {
                            int fBIndex = frontierBlock.getIndexInMethod();
                            if(((Integer)has_already.get(Integer.valueOf(fBIndex))).intValue() < iterCount)
                            {
                                has_already.put(Integer.valueOf(fBIndex), Integer.valueOf(iterCount));
                                prependTrivialPhiNode(local, frontierBlock);
                                change = true;
                                if(workFlags[fBIndex] < iterCount)
                                {
                                    workFlags[fBIndex] = iterCount;
                                    workList.push(frontierBlock);
                                }
                            }
                        }
                    }
                }
            }
        }

        return change;
    }

    public void prependTrivialPhiNode(Local local, Block frontierBlock)
    {
        PhiExpr pe = Shimple.v().newPhiExpr(local, frontierBlock.getPreds());
        pe.setBlockId(frontierBlock.getIndexInMethod());
        Unit trivialPhi = Jimple.v().newAssignStmt(local, pe);
        Unit head = frontierBlock.getHead();
        if(head instanceof IdentityUnit)
            frontierBlock.insertAfter(trivialPhi, head);
        else
            frontierBlock.insertBefore(trivialPhi, head);
        varToBlocks.put(local, frontierBlock);
    }

    public void trimExceptionalPhiNodes()
    {
        Set handlerUnits = new HashSet();
        Trap trap;
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext(); handlerUnits.add(trap.getHandlerUnit()))
            trap = (Trap)iterator.next();

        for(Iterator iterator1 = cfg.iterator(); iterator1.hasNext();)
        {
            Block block = (Block)iterator1.next();
            if(handlerUnits.contains(block.getHead()))
            {
                Iterator iterator2 = block.iterator();
                while(iterator2.hasNext()) 
                {
                    Unit unit = (Unit)iterator2.next();
                    PhiExpr phi = Shimple.getPhiExpr(unit);
                    if(phi != null)
                        trimPhiNode(phi);
                }
            }
        }

    }

    public void trimPhiNode(PhiExpr phiExpr)
    {
        MultiMap valueToPairs;
        Iterator iterator1;
        valueToPairs = new HashMultiMap();
        ValueUnitPair argPair;
        for(Iterator iterator = phiExpr.getArgs().iterator(); iterator.hasNext(); valueToPairs.put(argPair.getValue(), argPair))
            argPair = (ValueUnitPair)iterator.next();

        iterator1 = valueToPairs.keySet().iterator();
_L2:
        List champs;
        List challengers;
        ValueUnitPair champ;
        Unit champU;
        boolean retry;
        if(!iterator1.hasNext())
            break MISSING_BLOCK_LABEL_317;
        Value value = (Value)iterator1.next();
        Set pairsSet = valueToPairs.get(value);
        champs = new LinkedList(pairsSet);
        challengers = new LinkedList(pairsSet);
        champ = (ValueUnitPair)champs.remove(0);
        champU = champ.getUnit();
        retry = true;
_L4:
        if(!retry) goto _L2; else goto _L1
_L1:
        retry = false;
        Iterator itr = challengers.iterator();
        do
        {
            if(!itr.hasNext())
                break;
            ValueUnitPair challenger = (ValueUnitPair)itr.next();
            if(!challenger.equals(champ))
            {
                Unit challengerU = challenger.getUnit();
                if(dominates(champU, challengerU))
                {
                    phiExpr.removeArg(challenger);
                    itr.remove();
                } else
                if(dominates(challengerU, champU))
                {
                    phiExpr.removeArg(champ);
                    champ = challenger;
                    champU = champ.getUnit();
                } else
                {
                    retry = true;
                }
            }
        } while(true);
        if(!retry) goto _L4; else goto _L3
_L3:
        if(!champs.isEmpty()) goto _L5; else goto _L2
_L5:
        champ = (ValueUnitPair)champs.remove(0);
        champU = champ.getUnit();
          goto _L4
    }

    public boolean dominates(Unit champ, Unit challenger)
    {
        if(champ == null || challenger == null)
            throw new RuntimeException("Assertion failed.");
        if(champ.equals(challenger))
            return true;
        Map unitToBlock = this.unitToBlock;
        if(unitToBlock == null)
        {
            unitToBlock = getUnitToBlockMap(cfg);
            this.unitToBlock = unitToBlock;
        }
        Block champBlock = (Block)unitToBlock.get(champ);
        Block challengerBlock = (Block)unitToBlock.get(challenger);
        if(champBlock.equals(challengerBlock))
        {
            for(Iterator iterator = champBlock.iterator(); iterator.hasNext();)
            {
                Unit unit = (Unit)iterator.next();
                if(unit.equals(champ))
                    return true;
                if(unit.equals(challenger))
                    return false;
            }

            throw new RuntimeException("Assertion failed.");
        } else
        {
            DominatorTree dt = sf.getDominatorTree();
            DominatorNode champNode = dt.getDode(champBlock);
            DominatorNode challengerNode = dt.getDode(challengerBlock);
            return dt.isDominatorOf(champNode, challengerNode);
        }
    }

    public boolean doEliminatePhiNodes()
    {
        boolean addedNewLocals = false;
        List phiNodes = new ArrayList();
        List equivStmts = new ArrayList();
        List predBoxes = new ArrayList();
        Jimple jimp = Jimple.v();
        Chain units = body.getUnits();
        Iterator iterator = units.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            PhiExpr phi = Shimple.getPhiExpr(unit);
            if(phi != null)
            {
                Local lhsLocal = Shimple.getLhsLocal(unit);
                ValueUnitPair vup;
                for(Iterator iterator2 = phi.getArgs().iterator(); iterator2.hasNext(); equivStmts.add(jimp.newAssignStmt(lhsLocal, vup.getValue())))
                {
                    vup = (ValueUnitPair)iterator2.next();
                    predBoxes.add(vup);
                }

                phiNodes.add(unit);
            }
        } while(true);
        if(equivStmts.size() != predBoxes.size())
            throw new RuntimeException("Assertion failed.");
        for(ListIterator it = predBoxes.listIterator(); it.hasNext();)
        {
            Unit pred = ((ValueUnitPair)it.next()).getUnit();
            if(pred == null)
                throw new RuntimeException("Assertion failed.");
            AssignStmt stmt = (AssignStmt)equivStmts.get(it.previousIndex());
            if(pred.branches())
            {
                boolean needPriming = false;
                Local lhsLocal = (Local)stmt.getLeftOp();
                Local savedLocal = jimp.newLocal((new StringBuilder()).append(lhsLocal.getName()).append("_").toString(), lhsLocal.getType());
                Iterator iterator3 = pred.getUseBoxes().iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    ValueBox useBox = (ValueBox)iterator3.next();
                    if(lhsLocal.equals(useBox.getValue()))
                    {
                        needPriming = true;
                        addedNewLocals = true;
                        useBox.setValue(savedLocal);
                    }
                } while(true);
                if(needPriming)
                {
                    body.getLocals().add(savedLocal);
                    units.insertBefore(jimp.newAssignStmt(savedLocal, lhsLocal), pred);
                }
                units.insertBefore(stmt, pred);
            } else
            {
                units.insertAfter(stmt, pred);
            }
        }

        Unit removeMe;
        for(Iterator iterator1 = phiNodes.iterator(); iterator1.hasNext(); removeMe.clearUnitBoxes())
        {
            removeMe = (Unit)iterator1.next();
            units.remove(removeMe);
        }

        return addedNewLocals;
    }

    public static Map getUnitToBlockMap(BlockGraph blocks)
    {
        Map unitToBlock = new HashMap();
        for(Iterator iterator = blocks.iterator(); iterator.hasNext();)
        {
            Block block = (Block)iterator.next();
            Iterator iterator1 = block.iterator();
            while(iterator1.hasNext()) 
            {
                Unit unit = (Unit)iterator1.next();
                unitToBlock.put(unit, block);
            }
        }

        return unitToBlock;
    }

    protected final ShimpleBody body;
    protected final ShimpleFactory sf;
    protected BlockGraph cfg;
    protected MultiMap varToBlocks;
    protected Map unitToBlock;
    static final boolean $assertionsDisabled = !soot/shimple/internal/PhiNodeManager.desiredAssertionStatus();

}
