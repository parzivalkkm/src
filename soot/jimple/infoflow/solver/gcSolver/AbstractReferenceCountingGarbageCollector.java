// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractReferenceCountingGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import heros.solver.PathEdge;
import java.io.PrintStream;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import soot.SootMethod;
import soot.jimple.infoflow.collect.ConcurrentCountingMap;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.util.ExtendedAtomicInteger;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.ConcurrentHashMultiMap;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractGarbageCollector, IGarbageCollectorPeer, GarbageCollectionTrigger, IGCReferenceProvider, 
//            GarbageCollectorPeerGroup

public abstract class AbstractReferenceCountingGarbageCollector extends AbstractGarbageCollector
    implements IGarbageCollectorPeer
{

    public AbstractReferenceCountingGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions, IGCReferenceProvider referenceProvider)
    {
        super(icfg, jumpFunctions, referenceProvider);
        jumpFnCounter = new ConcurrentCountingMap();
        gcScheduleSet = new ConcurrentHashSet();
        gcedMethods = new AtomicInteger();
        gcedEdges = new AtomicInteger();
        edgeCounterForThreshold = new ExtendedAtomicInteger();
        trigger = GarbageCollectionTrigger.Immediate;
        peerGroup = null;
        checkChangeCounter = false;
        validateEdges = false;
        oldEdges = new HashSet();
        methodThreshold = 0;
        edgeThreshold = 0;
    }

    public AbstractReferenceCountingGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions)
    {
        super(icfg, jumpFunctions);
        jumpFnCounter = new ConcurrentCountingMap();
        gcScheduleSet = new ConcurrentHashSet();
        gcedMethods = new AtomicInteger();
        gcedEdges = new AtomicInteger();
        edgeCounterForThreshold = new ExtendedAtomicInteger();
        trigger = GarbageCollectionTrigger.Immediate;
        peerGroup = null;
        checkChangeCounter = false;
        validateEdges = false;
        oldEdges = new HashSet();
        methodThreshold = 0;
        edgeThreshold = 0;
    }

    public void notifyEdgeSchedule(PathEdge edge)
    {
        SootMethod sm = (SootMethod)icfg.getMethodOf(edge.getTarget());
        jumpFnCounter.increment(sm);
        gcScheduleSet.add(sm);
        if(trigger == GarbageCollectionTrigger.EdgeThreshold)
            edgeCounterForThreshold.incrementAndGet();
        if(validateEdges && oldEdges.contains(edge))
            System.out.println("Edge re-scheduled");
    }

    public void notifyTaskProcessed(PathEdge edge)
    {
        jumpFnCounter.decrement(icfg.getMethodOf(edge.getTarget()));
    }

    private boolean hasActiveDependencies(SootMethod method, ConcurrentCountingMap referenceCounter)
    {
        int changeCounter = -1;
label0:
        do
        {
            changeCounter = referenceCounter.getChangeCounter();
            if(referenceCounter.get(method).intValue() > 0)
                return true;
            Set references = referenceProvider.getMethodReferences(method, null);
            Iterator iterator = references.iterator();
            SootMethod ref;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                ref = (SootMethod)iterator.next();
            } while(referenceCounter.get(ref).intValue() <= 0);
            return true;
        } while(checkChangeCounter && changeCounter != referenceCounter.getChangeCounter());
        return false;
    }

    public boolean hasActiveDependencies(SootMethod method)
    {
        return hasActiveDependencies(method, jumpFnCounter);
    }

    protected void gcImmediate()
    {
        if(gcScheduleSet != null && !gcScheduleSet.isEmpty())
        {
            boolean gc = trigger == GarbageCollectionTrigger.Immediate;
            gc |= trigger == GarbageCollectionTrigger.MethodThreshold && gcScheduleSet.size() > methodThreshold;
            gc |= trigger == GarbageCollectionTrigger.EdgeThreshold && edgeCounterForThreshold.get() > edgeThreshold;
            if(gc)
            {
                int tempMethods = 0;
                onBeforeRemoveEdges();
                Iterator iterator = gcScheduleSet.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    SootMethod sm = (SootMethod)iterator.next();
                    if(peerGroup == null ? !hasActiveDependencies(sm) : !peerGroup.hasActiveDependencies(sm))
                    {
                        Set oldFunctions = jumpFunctions.get(sm);
                        if(oldFunctions != null)
                        {
                            int gcedSize = oldFunctions.size();
                            gcedEdges.addAndGet(gcedSize);
                            if(trigger == GarbageCollectionTrigger.EdgeThreshold)
                                edgeCounterForThreshold.subtract(gcedSize);
                        }
                        gcScheduleSet.remove(sm);
                        if(jumpFunctions.remove(sm))
                        {
                            gcedMethods.incrementAndGet();
                            tempMethods++;
                            if(validateEdges)
                                oldEdges.addAll(oldFunctions);
                        }
                    }
                } while(true);
                onAfterRemoveEdges(tempMethods);
            }
        }
    }

    protected void onBeforeRemoveEdges()
    {
    }

    protected void onAfterRemoveEdges(int i)
    {
    }

    public int getGcedMethods()
    {
        return gcedMethods.get();
    }

    public int getGcedEdges()
    {
        return gcedEdges.get();
    }

    public void setMethodThreshold(int threshold)
    {
        methodThreshold = threshold;
    }

    public void setEdgeThreshold(int threshold)
    {
        edgeThreshold = threshold;
    }

    public void setTrigger(GarbageCollectionTrigger trigger)
    {
        this.trigger = trigger;
    }

    public void setPeerGroup(GarbageCollectorPeerGroup peerGroup)
    {
        this.peerGroup = peerGroup;
        peerGroup.addGarbageCollector(this);
    }

    public void setCheckChangeCounter(boolean checkChangeCounter)
    {
        this.checkChangeCounter = checkChangeCounter;
    }

    private ConcurrentCountingMap jumpFnCounter;
    private final Set gcScheduleSet;
    private final AtomicInteger gcedMethods;
    private final AtomicInteger gcedEdges;
    private final ExtendedAtomicInteger edgeCounterForThreshold;
    private GarbageCollectionTrigger trigger;
    private GarbageCollectorPeerGroup peerGroup;
    private boolean checkChangeCounter;
    protected boolean validateEdges;
    protected Set oldEdges;
    protected int methodThreshold;
    protected int edgeThreshold;
}
