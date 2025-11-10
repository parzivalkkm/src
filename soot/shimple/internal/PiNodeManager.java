// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PiNodeManager.java

package soot.shimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.CopyPropagator;
import soot.jimple.toolkits.scalar.DeadAssignmentEliminator;
import soot.shimple.*;
import soot.toolkits.graph.*;
import soot.util.*;

// Referenced classes of package soot.shimple.internal:
//            SHashMultiMap

public class PiNodeManager
{

    public PiNodeManager(ShimpleBody body, boolean trimmed, ShimpleFactory sf)
    {
        this.body = body;
        this.trimmed = trimmed;
        this.sf = sf;
    }

    public void update()
    {
        ReversibleGraph oldCfg = cfg;
        cfg = sf.getReverseBlockGraph();
        if(oldCfg != cfg)
            varToBlocks = null;
    }

    public boolean insertTrivialPiNodes()
    {
        update();
        varToBlocks = new HashMultiMap();
        MultiMap localsToUsePoints = new SHashMultiMap();
        for(Iterator iterator = cfg.iterator(); iterator.hasNext();)
        {
            Block block = (Block)iterator.next();
            Iterator iterator1 = block.iterator();
            while(iterator1.hasNext()) 
            {
                Unit unit = (Unit)iterator1.next();
                Iterator iterator2 = unit.getUseBoxes().iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    ValueBox next = (ValueBox)iterator2.next();
                    Value use = next.getValue();
                    if(use instanceof Local)
                        localsToUsePoints.put((Local)use, block);
                } while(true);
                if(Shimple.isPiNode(unit))
                    varToBlocks.put(Shimple.getLhsLocal(unit), block);
            }
        }

        boolean change = false;
        DominatorTree dt = sf.getReverseDominatorTree();
        DominanceFrontier df = sf.getReverseDominanceFrontier();
        int iterCount = 0;
        int workFlags[] = new int[cfg.size()];
        int hasAlreadyFlags[] = new int[cfg.size()];
        Stack workList = new Stack();
        for(Iterator iterator3 = localsToUsePoints.keySet().iterator(); iterator3.hasNext();)
        {
            Local local = (Local)iterator3.next();
            iterCount++;
            Block block;
            for(Iterator iterator4 = localsToUsePoints.get(local).iterator(); iterator4.hasNext(); workList.push(block))
            {
                block = (Block)iterator4.next();
                workFlags[block.getIndexInMethod()] = iterCount;
            }

            while(!workList.empty()) 
            {
                Block block = (Block)workList.pop();
                Iterator iterator5 = df.getDominanceFrontierOf(dt.getDode(block)).iterator();
                while(iterator5.hasNext()) 
                {
                    DominatorNode frontierNode = (DominatorNode)iterator5.next();
                    Block frontierBlock = (Block)frontierNode.getGode();
                    int fBIndex = frontierBlock.getIndexInMethod();
                    if(hasAlreadyFlags[fBIndex] < iterCount)
                    {
                        hasAlreadyFlags[fBIndex] = iterCount;
                        insertPiNodes(local, frontierBlock);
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

        if(change)
            sf.clearCache();
        return change;
    }

    public void insertPiNodes(Local local, Block frontierBlock)
    {
        Unit u;
label0:
        {
            if(varToBlocks.get(local).contains(frontierBlock.getSuccs().get(0)))
                return;
            u = frontierBlock.getTail();
            if(!trimmed)
                break label0;
            for(Iterator iterator = u.getUseBoxes().iterator(); iterator.hasNext();)
            {
                ValueBox vb = (ValueBox)iterator.next();
                if(vb.getValue().equals(local))
                    break label0;
            }

            return;
        }
        if(u instanceof IfStmt)
            piHandleIfStmt(local, (IfStmt)u);
        else
        if((u instanceof LookupSwitchStmt) || (u instanceof TableSwitchStmt))
            piHandleSwitchStmt(local, u);
        else
            throw new RuntimeException((new StringBuilder()).append("Assertion failed: Unhandled stmt: ").append(u).toString());
    }

    public void piHandleIfStmt(Local local, IfStmt u)
    {
        PatchingChain units = body.getUnits();
        Unit target = u.getTarget();
        Unit addt = Jimple.v().newAssignStmt(local, Shimple.v().newPiExpr(local, u, Boolean.TRUE));
        Unit addf = Jimple.v().newAssignStmt(local, Shimple.v().newPiExpr(local, u, Boolean.FALSE));
        units.insertAfter(addf, u);
        Unit predOfTarget;
        try
        {
            predOfTarget = units.getPredOf(target);
        }
        catch(NoSuchElementException e)
        {
            predOfTarget = null;
        }
        if(predOfTarget != null && predOfTarget.fallsThrough())
            units.insertAfter(Jimple.v().newGotoStmt(target), predOfTarget);
        units.getNonPatchingChain().insertBefore(addt, target);
        u.setTarget(addt);
    }

    public void piHandleSwitchStmt(Local local, Unit u)
    {
        List targetBoxes = new ArrayList();
        List targetKeys = new ArrayList();
        if(u instanceof LookupSwitchStmt)
        {
            LookupSwitchStmt lss = (LookupSwitchStmt)u;
            targetBoxes.add(lss.getDefaultTargetBox());
            targetKeys.add("default");
            int i = 0;
            for(int e = lss.getTargetCount(); i < e; i++)
                targetBoxes.add(lss.getTargetBox(i));

            targetKeys.addAll(lss.getLookupValues());
        } else
        if(u instanceof TableSwitchStmt)
        {
            TableSwitchStmt tss = (TableSwitchStmt)u;
            int low = tss.getLowIndex();
            int hi = tss.getHighIndex();
            targetBoxes.add(tss.getDefaultTargetBox());
            targetKeys.add("default");
            int i = 0;
            for(int e = hi - low; i <= e; i++)
                targetBoxes.add(tss.getTargetBox(i));

            for(i = low; i <= hi; i++)
                targetKeys.add(Integer.valueOf(i));

        } else
        {
            throw new RuntimeException("Assertion failed.");
        }
        int count = 0;
        for(int e = targetBoxes.size(); count < e; count++)
        {
            UnitBox targetBox = (UnitBox)targetBoxes.get(count);
            Unit target = targetBox.getUnit();
            PatchingChain units = body.getUnits();
            Unit predOfTarget;
            try
            {
                predOfTarget = units.getPredOf(target);
            }
            catch(NoSuchElementException ex)
            {
                predOfTarget = null;
            }
            if(predOfTarget != null && predOfTarget.fallsThrough())
                units.insertAfter(Jimple.v().newGotoStmt(target), predOfTarget);
            Unit add1 = Jimple.v().newAssignStmt(local, Shimple.v().newPiExpr(local, u, targetKeys.get(count)));
            units.getNonPatchingChain().insertBefore(add1, target);
            targetBox.setUnit(add1);
        }

    }

    public void eliminatePiNodes(boolean smart)
    {
        if(smart)
        {
            Map newToOld = new HashMap();
            List boxes = new ArrayList();
            for(Iterator unitsIt = body.getUnits().iterator(); unitsIt.hasNext();)
            {
                Unit u = (Unit)unitsIt.next();
                PiExpr pe = Shimple.getPiExpr(u);
                if(pe != null)
                {
                    newToOld.put(Shimple.getLhsLocal(u), pe.getValue());
                    unitsIt.remove();
                } else
                {
                    boxes.addAll(u.getUseBoxes());
                }
            }

            Iterator iterator1 = boxes.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ValueBox box = (ValueBox)iterator1.next();
                Value value = box.getValue();
                Value old = (Value)newToOld.get(value);
                if(old != null)
                    box.setValue(old);
            } while(true);
            DeadAssignmentEliminator.v().transform(body);
            CopyPropagator.v().transform(body);
            DeadAssignmentEliminator.v().transform(body);
        } else
        {
            Iterator iterator = body.getUnits().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit u = (Unit)iterator.next();
                PiExpr pe = Shimple.getPiExpr(u);
                if(pe != null)
                    ((AssignStmt)u).setRightOp(pe.getValue());
            } while(true);
        }
    }

    public static List getUseBoxesFromBlock(Block block)
    {
        List useBoxesList = new ArrayList();
        Unit next;
        for(Iterator iterator = block.iterator(); iterator.hasNext(); useBoxesList.addAll(next.getUseBoxes()))
            next = (Unit)iterator.next();

        return useBoxesList;
    }

    protected final ShimpleBody body;
    protected final ShimpleFactory sf;
    protected final boolean trimmed;
    protected ReversibleGraph cfg;
    protected MultiMap varToBlocks;
}
