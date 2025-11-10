// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnhancedUnitGraph.java

package soot.toolkits.graph.pdg;

import java.util.*;
import soot.*;
import soot.jimple.ThrowStmt;
import soot.toolkits.graph.*;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.graph.pdg:
//            ExitStmt, MHGDominatorTree, EHNopStmt

public class EnhancedUnitGraph extends UnitGraph
{

    public EnhancedUnitGraph(Body body)
    {
        super(body);
        int size = unitChain.size() + body.getTraps().size() + 2;
        unitToSuccs = new HashMap(size * 2 + 1, 0.7F);
        unitToPreds = new HashMap(size * 2 + 1, 0.7F);
        Unit u;
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext(); unitToPreds.put(u, new ArrayList()))
        {
            u = (Unit)iterator.next();
            unitToSuccs.put(u, new ArrayList());
        }

        buildUnexceptionalEdges(unitToSuccs, unitToPreds);
        addAuxiliaryExceptionalEdges();
        buildHeadsAndTails();
        handleExplicitThrowEdges();
        buildHeadsAndTails();
        handleMultipleReturns();
        buildHeadsAndTails();
        removeBogusHeads();
        buildHeadsAndTails();
    }

    protected void handleMultipleReturns()
    {
        if(getTails().size() > 1)
        {
            Unit stop = new ExitStmt();
            List predsOfstop = new ArrayList();
            List tailSuccs;
            for(Iterator iterator = getTails().iterator(); iterator.hasNext(); tailSuccs.add(stop))
            {
                Unit tail = (Unit)iterator.next();
                predsOfstop.add(tail);
                tailSuccs = (List)unitToSuccs.get(tail);
                if(tailSuccs == null)
                {
                    tailSuccs = new ArrayList();
                    unitToSuccs.put(tail, tailSuccs);
                }
            }

            unitToPreds.put(stop, predsOfstop);
            unitToSuccs.put(stop, new ArrayList());
            Chain units = body.getUnits().getNonPatchingChain();
            if(!units.contains(stop))
                units.addLast(stop);
        }
    }

    protected void removeBogusHeads()
    {
        Chain units = body.getUnits();
        Unit trueHead = (Unit)units.getFirst();
label0:
        for(; getHeads().size() > 1; buildHeadsAndTails())
        {
            Iterator iterator = getHeads().iterator();
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                Unit head = (Unit)iterator.next();
                if(trueHead != head)
                {
                    unitToPreds.remove(head);
                    Iterator iterator1 = ((List)unitToSuccs.get(head)).iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        Unit succ = (Unit)iterator1.next();
                        List tobeRemoved = new ArrayList();
                        List predOfSuccs = (List)unitToPreds.get(succ);
                        if(predOfSuccs != null)
                        {
                            Iterator iterator2 = predOfSuccs.iterator();
                            do
                            {
                                if(!iterator2.hasNext())
                                    break;
                                Unit pred = (Unit)iterator2.next();
                                if(pred == head)
                                    tobeRemoved.add(pred);
                            } while(true);
                            predOfSuccs.removeAll(tobeRemoved);
                        }
                    } while(true);
                    unitToSuccs.remove(head);
                    if(units.contains(head))
                        units.remove(head);
                }
            } while(true);
        }

    }

    protected void handleExplicitThrowEdges()
    {
        MHGDominatorTree dom = new MHGDominatorTree(new MHGDominatorsFinder(this));
        MHGDominatorTree pdom = new MHGDominatorTree(new MHGPostDominatorsFinder(this));
        Hashtable x2mergePoint = new Hashtable();
        Iterator iterator = getTails().iterator();
label0:
        do
        {
            Unit tail;
            Unit mergePoint;
label1:
            {
                Unit xgode;
label2:
                {
                    if(!iterator.hasNext())
                        break label0;
                    tail = (Unit)iterator.next();
                    if(!(tail instanceof ThrowStmt))
                        continue;
                    DominatorNode x = dom.getDode(tail);
                    DominatorNode parentOfX = dom.getParentOf(x);
                    xgode = (Unit)x.getGode();
                    DominatorNode xpdomDode = pdom.getDode(xgode);
                    Unit parentXGode = (Unit)parentOfX.getGode();
                    DominatorNode parentpdomDode = pdom.getDode(parentXGode);
                    do
                    {
                        if(!pdom.isDominatorOf(xpdomDode, parentpdomDode))
                            break;
                        x = parentOfX;
                        parentOfX = dom.getParentOf(x);
                        if(parentOfX == null)
                            break;
                        xgode = (Unit)x.getGode();
                        xpdomDode = pdom.getDode(xgode);
                        parentXGode = (Unit)parentOfX.getGode();
                        parentpdomDode = pdom.getDode(parentXGode);
                    } while(true);
                    if(parentOfX != null)
                        x = parentOfX;
                    xgode = (Unit)x.getGode();
                    xpdomDode = pdom.getDode(xgode);
                    mergePoint = null;
                    if(x2mergePoint.containsKey(xgode))
                    {
                        mergePoint = (Unit)x2mergePoint.get(xgode);
                        break label1;
                    }
                    List domChilds = dom.getChildrenOf(x);
                    Unit child1god = null;
                    Unit child2god = null;
                    Iterator iterator1 = domChilds.iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        DominatorNode child = (DominatorNode)iterator1.next();
                        Unit childGode = (Unit)child.getGode();
                        DominatorNode childpdomDode = pdom.getDode(childGode);
                        List path = getExtendedBasicBlockPathBetween(childGode, tail);
                        if(path != null && !path.isEmpty())
                            continue;
                        if(pdom.isDominatorOf(childpdomDode, xpdomDode))
                        {
                            mergePoint = (Unit)child.getGode();
                            break;
                        }
                        if(child1god == null)
                            child1god = childGode;
                        else
                        if(child2god == null)
                            child2god = childGode;
                    } while(true);
                    if(mergePoint == null)
                        if(child1god != null && child2god != null)
                        {
                            DominatorNode child1 = pdom.getDode(child1god);
                            DominatorNode child2 = pdom.getDode(child2god);
                            DominatorNode comParent = child1.getParent();
                            do
                            {
                                if(comParent == null)
                                    break;
                                if(pdom.isDominatorOf(comParent, child2))
                                {
                                    mergePoint = (Unit)comParent.getGode();
                                    break;
                                }
                                comParent = comParent.getParent();
                            } while(true);
                        } else
                        if(child1god != null || child2god != null)
                        {
                            DominatorNode y = null;
                            if(child1god != null)
                            {
                                y = pdom.getDode(child1god);
                            } else
                            {
                                if(!$assertionsDisabled && child2god == null)
                                    throw new AssertionError();
                                y = pdom.getDode(child2god);
                            }
                            DominatorNode initialY = dom.getDode(y.getGode());
                            DominatorNode yDodeInDom = initialY;
                            do
                            {
                                if(!dom.isDominatorOf(x, yDodeInDom))
                                    break;
                                y = y.getParent();
                                if(y == null)
                                    break;
                                yDodeInDom = dom.getDode(y.getGode());
                            } while(true);
                            mergePoint = y != null ? (Unit)y.getGode() : (Unit)initialY.getGode();
                        }
                    if(mergePoint == null)
                    {
                        List xSucc = (List)unitToSuccs.get(x.getGode());
                        if(xSucc == null)
                            break label2;
                        Iterator iterator2 = xSucc.iterator();
                        Unit u;
                        do
                        {
                            if(!iterator2.hasNext())
                                break label2;
                            u = (Unit)iterator2.next();
                        } while(dom.isDominatorOf(dom.getDode(u), dom.getDode(tail)));
                        DominatorNode y;
                        for(y = pdom.getDode(u); dom.isDominatorOf(x, y);)
                        {
                            y = y.getParent();
                            if(y == null)
                                continue label0;
                        }

                        mergePoint = (Unit)y.getGode();
                    } else
                    if(dom.isDominatorOf(dom.getDode(mergePoint), dom.getDode(tail)))
                        continue;
                }
                if(mergePoint == null)
                    continue;
                x2mergePoint.put(xgode, mergePoint);
            }
            List throwSuccs = (List)unitToSuccs.get(tail);
            if(throwSuccs == null)
            {
                throwSuccs = new ArrayList();
                unitToSuccs.put(tail, throwSuccs);
            }
            throwSuccs.add(mergePoint);
            List mergePreds = (List)unitToPreds.get(mergePoint);
            if(mergePreds == null)
            {
                mergePreds = new ArrayList();
                unitToPreds.put(mergePoint, mergePreds);
            }
            mergePreds.add(tail);
        } while(true);
    }

    protected void addAuxiliaryExceptionalEdges()
    {
        Hashtable nop2added = body.getTraps().iterator();
        do
        {
            if(!nop2added.hasNext())
                break;
            Trap trap = (Trap)nop2added.next();
            Unit handler = trap.getHandlerUnit();
            Unit pred;
            List preds;
            for(pred = handler; !(preds = (List)unitToPreds.get(pred)).isEmpty(); pred = (Unit)preds.get(0));
            handler2header.put(handler, pred);
            Unit trapBegin = trap.getBeginUnit();
            if(!try2nop.containsKey(trapBegin))
                try2nop.put(trapBegin, new EHNopStmt());
        } while(true);
        nop2added = new Hashtable();
        Iterator iterator = body.getTraps().iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            Unit b = trap.getBeginUnit();
            Unit handler = trap.getHandlerUnit();
            handler = (Unit)handler2header.get(handler);
            if(!unitToPreds.containsKey(handler))
                continue;
            for(Iterator iterator1 = ((List)unitToPreds.get(handler)).iterator(); iterator1.hasNext();)
            {
                Unit u = (Unit)iterator1.next();
                if(try2nop.containsValue(u))
                    continue label0;
            }

            Unit ehnop = (Unit)try2nop.get(b);
            if(!nop2added.containsKey(ehnop))
            {
                List predsOfB = getPredsOf(b);
                List predsOfehnop = new ArrayList(predsOfB);
                List succsOfA;
                for(Iterator iterator2 = predsOfB.iterator(); iterator2.hasNext(); succsOfA.add(ehnop))
                {
                    Unit a = (Unit)iterator2.next();
                    succsOfA = (List)unitToSuccs.get(a);
                    if(succsOfA == null)
                    {
                        succsOfA = new ArrayList();
                        unitToSuccs.put(a, succsOfA);
                    } else
                    {
                        succsOfA.remove(b);
                    }
                }

                predsOfB.clear();
                predsOfB.add(ehnop);
                unitToPreds.put(ehnop, predsOfehnop);
            }
            List succsOfehnop = (List)unitToSuccs.get(ehnop);
            if(succsOfehnop == null)
            {
                succsOfehnop = new ArrayList();
                unitToSuccs.put(ehnop, succsOfehnop);
            }
            if(!succsOfehnop.contains(b))
                succsOfehnop.add(b);
            succsOfehnop.add(handler);
            List predsOfhandler = (List)unitToPreds.get(handler);
            if(predsOfhandler == null)
            {
                predsOfhandler = new ArrayList();
                unitToPreds.put(handler, predsOfhandler);
            }
            predsOfhandler.add(ehnop);
            Chain units = body.getUnits().getNonPatchingChain();
            if(!units.contains(ehnop))
                units.insertBefore(ehnop, b);
            nop2added.put(ehnop, Boolean.TRUE);
        } while(true);
    }

    protected final Hashtable try2nop = new Hashtable();
    protected final Hashtable handler2header = new Hashtable();
    static final boolean $assertionsDisabled = !soot/toolkits/graph/pdg/EnhancedUnitGraph.desiredAssertionStatus();

}
