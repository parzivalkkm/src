// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SPatchingChain.java

package soot.shimple.internal;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.options.ShimpleOptions;
import soot.shimple.*;
import soot.util.*;

// Referenced classes of package soot.shimple.internal:
//            SUnitBox

public class SPatchingChain extends UnitPatchingChain
{
    protected class SPatchingIterator extends soot.PatchingChain.PatchingIterator
    {

        public void remove()
        {
            if(!state)
            {
                throw new IllegalStateException("remove called before first next() call");
            } else
            {
                state = false;
                Unit victim = lastObject;
                Shimple.redirectToPreds(body, victim);
                SPatchingChain.patchBeforeRemoval(innerChain, victim);
                innerIterator.remove();
                SPatchingChain.patchAfterRemoval(victim);
                return;
            }
        }

        final SPatchingChain this$0;

        SPatchingIterator(Chain innerChain)
        {
            this.this$0 = SPatchingChain.this;
            super(SPatchingChain.this, innerChain);
        }

        SPatchingIterator(Chain innerChain, Unit u)
        {
            this.this$0 = SPatchingChain.this;
            super(SPatchingChain.this, innerChain, u);
        }

        SPatchingIterator(Chain innerChain, Unit head, Unit tail)
        {
            this.this$0 = SPatchingChain.this;
            super(SPatchingChain.this, innerChain, head, tail);
        }
    }


    public SPatchingChain(Body aBody, Chain aChain)
    {
        super(aChain);
        boxToPhiNode = new HashMap();
        phiNodeSet = new HashSet();
        boxToNeedsPatching = new HashMap();
        body = aBody;
        boolean debug = Options.v().debug();
        if(aBody instanceof ShimpleBody)
            debug |= ((ShimpleBody)aBody).getOptions().debug();
        this.debug = debug;
    }

    public boolean add(Unit o)
    {
        processPhiNode(o);
        return super.add(o);
    }

    public void swapWith(Unit out, Unit in)
    {
        processPhiNode(in);
        Shimple.redirectPointers(out, in);
        super.insertBefore(in, out);
        remove(out);
    }

    public void insertAfter(Unit toInsert, Unit point)
    {
        processPhiNode(toInsert);
        super.insertAfter(toInsert, point);
        if(!point.fallsThrough())
            return;
        if(!point.branches() && (body == null || !TrapManager.getTrappedUnitsOf(body).contains(point)))
        {
            Shimple.redirectPointers(point, toInsert);
            return;
        }
        Iterator iterator1 = (new ArrayList(point.getBoxesPointingToThis())).iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            UnitBox ub = (UnitBox)iterator1.next();
            if(ub.getUnit() != point)
                throw new RuntimeException("Assertion failed.");
            if(ub.isBranchTarget())
                continue;
            SUnitBox box = getSBox(ub);
            Boolean needsPatching = (Boolean)boxToNeedsPatching.get(box);
            if(needsPatching == null || box.isUnitChanged())
            {
                if(!boxToPhiNode.containsKey(box))
                {
                    reprocessPhiNodes();
                    if(!boxToPhiNode.containsKey(box) && debug)
                        throw new RuntimeException("SPatchingChain has pointers from a Phi node that has never been seen.");
                }
                computeNeedsPatching();
                needsPatching = (Boolean)boxToNeedsPatching.get(box);
                if(needsPatching == null)
                {
                    if(debug)
                        logger.warn((new StringBuilder()).append("Orphaned UnitBox to ").append(point).append("?  SPatchingChain will not move the pointer.").toString());
                    continue;
                }
            }
            if(needsPatching.booleanValue())
            {
                box.setUnit(toInsert);
                box.setUnitChanged(false);
            }
        } while(true);
    }

    public void insertAfter(List toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertAfter(toInsert, point);
    }

    public void insertAfter(Chain toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertAfter(toInsert, point);
    }

    public void insertAfter(Collection toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertAfter(toInsert, point);
    }

    public void insertBefore(Unit toInsert, Unit point)
    {
        processPhiNode(toInsert);
        super.insertBefore(toInsert, point);
    }

    public void insertBefore(List toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertBefore(toInsert, point);
    }

    public void insertBefore(Chain toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertBefore(toInsert, point);
    }

    public void insertBefore(Collection toInsert, Unit point)
    {
        Unit unit;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); processPhiNode(unit))
            unit = (Unit)iterator1.next();

        super.insertBefore(toInsert, point);
    }

    public void addFirst(Unit u)
    {
        processPhiNode(u);
        super.addFirst(u);
    }

    public void addLast(Unit u)
    {
        processPhiNode(u);
        super.addLast(u);
    }

    public boolean remove(Unit u)
    {
        if(contains(u))
        {
            Shimple.redirectToPreds(body, u);
            boolean ret = super.remove(u);
            patchAfterRemoval(u);
            return ret;
        } else
        {
            return false;
        }
    }

    public boolean remove(Object obj)
    {
        return (obj instanceof Unit) ? remove((Unit)obj) : false;
    }

    protected static void patchAfterRemoval(Unit removing)
    {
        if(removing != null)
        {
            Iterator iterator1 = removing.getUnitBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                UnitBox ub = (UnitBox)iterator1.next();
                Unit u = ub.getUnit();
                if(u != null)
                    u.removeBoxPointingToThis(ub);
            } while(true);
        }
    }

    protected void processPhiNode(Unit phiNode)
    {
        PhiExpr phi = Shimple.getPhiExpr(phiNode);
        if(phi == null || phiNodeSet.contains(phiNode))
            return;
        for(Iterator iterator1 = phi.getUnitBoxes().iterator(); iterator1.hasNext(); phiNodeSet.add(phiNode))
        {
            UnitBox box = (UnitBox)iterator1.next();
            boxToPhiNode.put(box, phiNode);
        }

    }

    protected void reprocessPhiNodes()
    {
        Set phiNodes = new HashSet(boxToPhiNode.values());
        boxToPhiNode = new HashMap();
        phiNodeSet = new HashSet();
        boxToNeedsPatching = new HashMap();
        Unit next;
        for(Iterator iterator1 = phiNodes.iterator(); iterator1.hasNext(); processPhiNode(next))
            next = (Unit)iterator1.next();

    }

    protected void computeNeedsPatching()
    {
        if(boxToPhiNode.isEmpty())
            return;
        MultiMap trackedPhiToBoxes = new HashMultiMap();
        Set trackedBranchTargets = new HashSet();
        Iterator iterator1 = iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            List boxesToTrack = u.getBoxesPointingToThis();
            if(boxesToTrack != null)
            {
                Iterator iterator3 = boxesToTrack.iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    UnitBox boxToTrack = (UnitBox)iterator3.next();
                    if(!boxToTrack.isBranchTarget())
                        trackedPhiToBoxes.put(boxToPhiNode.get(boxToTrack), boxToTrack);
                } while(true);
            }
            if(u.fallsThrough() && u.branches())
            {
                UnitBox ub;
                for(Iterator iterator4 = u.getUnitBoxes().iterator(); iterator4.hasNext(); trackedBranchTargets.add(ub.getUnit()))
                    ub = (UnitBox)iterator4.next();

            }
            if(!u.fallsThrough() || trackedBranchTargets.contains(u))
            {
                SUnitBox box;
                for(Iterator iterator5 = trackedPhiToBoxes.values().iterator(); iterator5.hasNext(); box.setUnitChanged(false))
                {
                    UnitBox next = (UnitBox)iterator5.next();
                    box = getSBox(next);
                    boxToNeedsPatching.put(box, Boolean.FALSE);
                }

                trackedPhiToBoxes.clear();
            } else
            {
                Set boxes = trackedPhiToBoxes.get(u);
                if(boxes != null)
                {
                    SUnitBox box;
                    for(Iterator iterator6 = boxes.iterator(); iterator6.hasNext(); box.setUnitChanged(false))
                    {
                        UnitBox ub = (UnitBox)iterator6.next();
                        box = getSBox(ub);
                        boxToNeedsPatching.put(box, Boolean.TRUE);
                    }

                    trackedPhiToBoxes.remove(u);
                }
            }
        } while(true);
        SUnitBox box;
        for(Iterator iterator2 = trackedPhiToBoxes.values().iterator(); iterator2.hasNext(); box.setUnitChanged(false))
        {
            UnitBox next = (UnitBox)iterator2.next();
            box = getSBox(next);
            boxToNeedsPatching.put(box, Boolean.FALSE);
        }

    }

    protected SUnitBox getSBox(UnitBox box)
    {
        if(box instanceof SUnitBox)
            return (SUnitBox)box;
        else
            throw new RuntimeException("Shimple box not an SUnitBox?");
    }

    public Iterator iterator()
    {
        return new SPatchingIterator(innerChain);
    }

    public Iterator iterator(Unit u)
    {
        return new SPatchingIterator(innerChain, u);
    }

    public Iterator iterator(Unit head, Unit tail)
    {
        return new SPatchingIterator(innerChain, head, tail);
    }

    public volatile Iterator iterator(Object obj, Object obj1)
    {
        return iterator((Unit)obj, (Unit)obj1);
    }

    public volatile Iterator iterator(Object obj)
    {
        return iterator((Unit)obj);
    }

    public volatile void addLast(Object obj)
    {
        addLast((Unit)obj);
    }

    public volatile void addFirst(Object obj)
    {
        addFirst((Unit)obj);
    }

    public volatile void swapWith(Object obj, Object obj1)
    {
        swapWith((Unit)obj, (Unit)obj1);
    }

    public volatile void insertAfter(Collection collection, Object obj)
    {
        insertAfter(collection, (Unit)obj);
    }

    public volatile void insertBefore(Collection collection, Object obj)
    {
        insertBefore(collection, (Unit)obj);
    }

    public volatile void insertAfter(List list, Object obj)
    {
        insertAfter(list, (Unit)obj);
    }

    public volatile void insertBefore(List list, Object obj)
    {
        insertBefore(list, (Unit)obj);
    }

    public volatile void insertAfter(Chain chain, Object obj)
    {
        insertAfter(chain, (Unit)obj);
    }

    public volatile void insertBefore(Chain chain, Object obj)
    {
        insertBefore(chain, (Unit)obj);
    }

    public volatile void insertAfter(Object obj, Object obj1)
    {
        insertAfter((Unit)obj, (Unit)obj1);
    }

    public volatile void insertBefore(Object obj, Object obj1)
    {
        insertBefore((Unit)obj, (Unit)obj1);
    }

    public volatile boolean add(Object obj)
    {
        return add((Unit)obj);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/internal/SPatchingChain);
    protected final Body body;
    protected final boolean debug;
    protected Map boxToPhiNode;
    protected Set phiNodeSet;
    protected Map boxToNeedsPatching;


}
