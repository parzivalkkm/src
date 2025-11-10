// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadlockDetector.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.spark.pag.PAG;
import soot.jimple.spark.sets.HashPointsToSet;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.Filter;
import soot.jimple.toolkits.callgraph.TransitiveTargets;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSectionVisibleEdgesPred, CriticalSection, CriticalSectionGroup, DeadlockAvoidanceEdge, 
//            LockAllocator

public class DeadlockDetector
{

    public DeadlockDetector(boolean optionPrintDebug, boolean optionRepairDeadlock, boolean optionAllowSelfEdges, List criticalSections)
    {
        this.optionPrintDebug = optionPrintDebug;
        this.optionRepairDeadlock = optionRepairDeadlock;
        this.optionAllowSelfEdges = optionAllowSelfEdges && !optionRepairDeadlock;
        this.criticalSections = criticalSections;
        tt = new TransitiveTargets(Scene.v().getCallGraph(), new Filter(new CriticalSectionVisibleEdgesPred(null)));
    }

    public MutableDirectedGraph detectComponentBasedDeadlock()
    {
        int iteration = 0;
        MutableDirectedGraph lockOrder;
        boolean foundDeadlock;
label0:
        do
        {
            iteration++;
            logger.debug((new StringBuilder()).append("[DeadlockDetector] Deadlock Iteration #").append(iteration).toString());
            foundDeadlock = false;
            lockOrder = new HashMutableDirectedGraph();
            Iterator deadlockIt1 = criticalSections.iterator();
            do
            {
                CriticalSection tn1;
                do
                {
                    if(!deadlockIt1.hasNext() || foundDeadlock)
                        continue label0;
                    tn1 = (CriticalSection)deadlockIt1.next();
                } while(tn1.setNumber <= 0);
                if(!lockOrder.containsNode(tn1.group))
                    lockOrder.addNode(tn1.group);
                if(tn1.transitiveTargets == null)
                {
                    tn1.transitiveTargets = new HashSet();
                    for(Iterator iterator = tn1.invokes.iterator(); iterator.hasNext();)
                    {
                        Unit tn1Invoke = (Unit)iterator.next();
                        Iterator targetIt = tt.iterator(tn1Invoke);
                        while(targetIt.hasNext()) 
                            tn1.transitiveTargets.add(targetIt.next());
                    }

                }
                Iterator deadlockIt2 = criticalSections.iterator();
                while(deadlockIt2.hasNext() && (!optionRepairDeadlock || !foundDeadlock)) 
                {
                    CriticalSection tn2 = (CriticalSection)deadlockIt2.next();
                    if(tn2.setNumber > 0 && (tn2.setNumber != tn1.setNumber || optionAllowSelfEdges))
                    {
                        if(!lockOrder.containsNode(tn2.group))
                            lockOrder.addNode(tn2.group);
                        if(tn1.transitiveTargets.contains(tn2.method))
                        {
                            if(optionPrintDebug)
                                logger.debug((new StringBuilder()).append("group").append(tn1.setNumber).append(" before group").append(tn2.setNumber).append(": outer: ").append(tn1.name).append(" inner: ").append(tn2.name).toString());
                            List afterTn2 = new ArrayList();
                            afterTn2.addAll(lockOrder.getSuccsOf(tn2.group));
label1:
                            for(int i = 0; i < afterTn2.size(); i++)
                            {
                                Iterator iterator1 = lockOrder.getSuccsOf(afterTn2.get(i)).iterator();
                                do
                                {
                                    if(!iterator1.hasNext())
                                        continue label1;
                                    CriticalSectionGroup o = (CriticalSectionGroup)iterator1.next();
                                    if(!afterTn2.contains(o))
                                        afterTn2.add(o);
                                } while(true);
                            }

                            if(afterTn2.contains(tn1.group))
                                if(!optionRepairDeadlock)
                                {
                                    logger.debug("[DeadlockDetector]  DEADLOCK HAS BEEN DETECTED: not correcting");
                                    foundDeadlock = true;
                                } else
                                {
                                    logger.debug((new StringBuilder()).append("[DeadlockDetector]  DEADLOCK HAS BEEN DETECTED: merging group").append(tn1.setNumber).append(" and group").append(tn2.setNumber).append(" and restarting deadlock detection").toString());
                                    if(optionPrintDebug)
                                    {
                                        logger.debug((new StringBuilder()).append("tn1.setNumber was ").append(tn1.setNumber).append(" and tn2.setNumber was ").append(tn2.setNumber).toString());
                                        logger.debug((new StringBuilder()).append("tn1.group.size was ").append(tn1.group.criticalSections.size()).append(" and tn2.group.size was ").append(tn2.group.criticalSections.size()).toString());
                                        logger.debug((new StringBuilder()).append("tn1.group.num was  ").append(tn1.group.num()).append(" and tn2.group.num was  ").append(tn2.group.num()).toString());
                                    }
                                    tn1.group.mergeGroups(tn2.group);
                                    if(optionPrintDebug)
                                    {
                                        logger.debug((new StringBuilder()).append("tn1.setNumber is  ").append(tn1.setNumber).append(" and tn2.setNumber is  ").append(tn2.setNumber).toString());
                                        logger.debug((new StringBuilder()).append("tn1.group.size is  ").append(tn1.group.criticalSections.size()).append(" and tn2.group.size is  ").append(tn2.group.criticalSections.size()).toString());
                                    }
                                    foundDeadlock = true;
                                }
                            lockOrder.addEdge(tn1.group, tn2.group);
                        }
                    }
                }
            } while(true);
        } while(foundDeadlock && optionRepairDeadlock);
        return lockOrder;
    }

    public MutableEdgeLabelledDirectedGraph detectLocksetDeadlock(Map lockToLockNum, List lockPTSets)
    {
        HashMutableEdgeLabelledDirectedGraph permanentOrder = new HashMutableEdgeLabelledDirectedGraph();
        int iteration = 0;
        MutableEdgeLabelledDirectedGraph lockOrder;
        boolean foundDeadlock;
label0:
        do
        {
            iteration++;
            logger.debug((new StringBuilder()).append("[DeadlockDetector] Deadlock Iteration #").append(iteration).toString());
            foundDeadlock = false;
            lockOrder = permanentOrder.clone();
            Iterator deadlockIt1 = criticalSections.iterator();
            do
            {
                CriticalSection tn1;
                do
                {
                    if(!deadlockIt1.hasNext() || foundDeadlock)
                        continue label0;
                    tn1 = (CriticalSection)deadlockIt1.next();
                } while(tn1.group == null);
                Iterator deadlockIt2 = tn1.lockset.iterator();
                do
                {
                    if(!deadlockIt2.hasNext())
                        break;
                    EquivalentValue lockEqVal = (EquivalentValue)deadlockIt2.next();
                    Value lock = lockEqVal.getValue();
                    if(!lockOrder.containsNode(lockToLockNum.get(lock)))
                        lockOrder.addNode(lockToLockNum.get(lock));
                } while(true);
                if(tn1.transitiveTargets == null)
                {
                    tn1.transitiveTargets = new HashSet();
                    for(deadlockIt2 = tn1.invokes.iterator(); deadlockIt2.hasNext();)
                    {
                        Unit tn1Invoke = (Unit)deadlockIt2.next();
                        Iterator targetIt = tt.iterator(tn1Invoke);
                        while(targetIt.hasNext()) 
                            tn1.transitiveTargets.add(targetIt.next());
                    }

                }
                deadlockIt2 = criticalSections.iterator();
                while(deadlockIt2.hasNext() && !foundDeadlock) 
                {
                    CriticalSection tn2 = (CriticalSection)deadlockIt2.next();
                    if(tn2.group == null)
                        break;
                    Iterator iterator = tn2.lockset.iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        EquivalentValue lockEqVal = (EquivalentValue)iterator.next();
                        Value lock = lockEqVal.getValue();
                        if(!lockOrder.containsNode(lockToLockNum.get(lock)))
                            lockOrder.addNode(lockToLockNum.get(lock));
                    } while(true);
                    if(!tn1.transitiveTargets.contains(tn2.method) || foundDeadlock)
                        break;
                    logger.debug((new StringBuilder()).append("[DeadlockDetector] locks in ").append(tn1.name).append(" before locks in ").append(tn2.name).append(": outer: ").append(tn1.name).append(" inner: ").append(tn2.name).toString());
                    iterator = tn2.lockset.iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        EquivalentValue lock2EqVal = (EquivalentValue)iterator.next();
                        Value lock2 = lock2EqVal.getValue();
                        Integer lock2Num = (Integer)lockToLockNum.get(lock2);
                        List afterTn2 = new ArrayList();
                        afterTn2.addAll(lockOrder.getSuccsOf(lock2Num));
                        ListIterator lit = afterTn2.listIterator();
label1:
                        do
                        {
                            boolean keep;
label2:
                            {
                                if(!lit.hasNext())
                                    break label1;
                                Integer to = (Integer)lit.next();
                                List labels = lockOrder.getLabelsForEdges(lock2Num, to);
                                keep = false;
                                if(labels == null)
                                    break label2;
                                Iterator iterator2 = labels.iterator();
                                boolean tnsShareAStaticLock;
label3:
                                do
                                {
                                    if(iterator2.hasNext())
                                    {
                                        CriticalSection labelTn = (CriticalSection)iterator2.next();
                                        tnsShareAStaticLock = false;
                                        Iterator iterator3 = tn1.lockset.iterator();
                                        do
                                        {
                                            Integer tn1LockNum;
                                            do
                                            {
                                                if(!iterator3.hasNext())
                                                    continue label3;
                                                EquivalentValue tn1LockEqVal = (EquivalentValue)iterator3.next();
                                                tn1LockNum = (Integer)lockToLockNum.get(tn1LockEqVal.getValue());
                                            } while(tn1LockNum.intValue() >= 0);
                                            Iterator iterator5 = labelTn.lockset.iterator();
                                            while(iterator5.hasNext()) 
                                            {
                                                EquivalentValue labelTnLockEqVal = (EquivalentValue)iterator5.next();
                                                if(Objects.equals(lockToLockNum.get(labelTnLockEqVal.getValue()), tn1LockNum))
                                                    tnsShareAStaticLock = true;
                                            }
                                        } while(true);
                                    }
                                    break label2;
                                } while(tnsShareAStaticLock);
                                keep = true;
                            }
                            if(!keep)
                                lit.remove();
                        } while(true);
                        Iterator iterator1 = tn1.lockset.iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            EquivalentValue lock1EqVal = (EquivalentValue)iterator1.next();
                            Value lock1 = lock1EqVal.getValue();
                            Integer lock1Num = (Integer)lockToLockNum.get(lock1);
                            if((!Objects.equals(lock1Num, lock2Num) || lock1Num.intValue() > 0) && afterTn2.contains(lock1Num))
                                if(!optionRepairDeadlock)
                                {
                                    logger.debug("[DeadlockDetector] DEADLOCK HAS BEEN DETECTED: not correcting");
                                    foundDeadlock = true;
                                } else
                                {
                                    logger.debug((new StringBuilder()).append("[DeadlockDetector] DEADLOCK HAS BEEN DETECTED while inspecting ").append(lock1Num).append(" (").append(lock1).append(") and ").append(lock2Num).append(" (").append(lock2).append(") ").toString());
                                    DeadlockAvoidanceEdge dae = new DeadlockAvoidanceEdge(tn1.method.getDeclaringClass());
                                    EquivalentValue daeEqVal = new EquivalentValue(dae);
                                    Integer daeNum = Integer.valueOf(-lockPTSets.size());
                                    permanentOrder.addNode(daeNum);
                                    lockToLockNum.put(dae, daeNum);
                                    PointsToSetInternal dummyLockPT = new HashPointsToSet(lock1.getType(), (PAG)Scene.v().getPointsToAnalysis());
                                    lockPTSets.add(dummyLockPT);
                                    Integer lockNum;
                                    for(Iterator iterator4 = tn1.lockset.iterator(); iterator4.hasNext(); permanentOrder.addEdge(daeNum, lockNum, tn1))
                                    {
                                        EquivalentValue lockEqVal = (EquivalentValue)iterator4.next();
                                        lockNum = (Integer)lockToLockNum.get(lockEqVal.getValue());
                                        if(!permanentOrder.containsNode(lockNum))
                                            permanentOrder.addNode(lockNum);
                                    }

                                    tn1.lockset.add(daeEqVal);
                                    List forwardLabels = lockOrder.getLabelsForEdges(lock1Num, lock2Num);
                                    if(forwardLabels != null)
                                    {
                                        Iterator iterator6 = forwardLabels.iterator();
                                        do
                                        {
                                            if(!iterator6.hasNext())
                                                break;
                                            CriticalSection tn = (CriticalSection)iterator6.next();
                                            if(!tn.lockset.contains(daeEqVal))
                                            {
                                                Integer lockNum;
                                                for(Iterator iterator8 = tn.lockset.iterator(); iterator8.hasNext(); permanentOrder.addEdge(daeNum, lockNum, tn))
                                                {
                                                    EquivalentValue lockEqVal = (EquivalentValue)iterator8.next();
                                                    lockNum = (Integer)lockToLockNum.get(lockEqVal.getValue());
                                                    if(!permanentOrder.containsNode(lockNum))
                                                        permanentOrder.addNode(lockNum);
                                                }

                                                tn.lockset.add(daeEqVal);
                                            }
                                        } while(true);
                                    }
                                    List backwardLabels = lockOrder.getLabelsForEdges(lock2Num, lock1Num);
                                    if(backwardLabels != null)
                                    {
                                        Iterator iterator7 = backwardLabels.iterator();
                                        do
                                        {
                                            if(!iterator7.hasNext())
                                                break;
                                            CriticalSection tn = (CriticalSection)iterator7.next();
                                            if(!tn.lockset.contains(daeEqVal))
                                            {
                                                Integer lockNum;
                                                for(Iterator iterator9 = tn.lockset.iterator(); iterator9.hasNext(); permanentOrder.addEdge(daeNum, lockNum, tn))
                                                {
                                                    EquivalentValue lockEqVal = (EquivalentValue)iterator9.next();
                                                    lockNum = (Integer)lockToLockNum.get(lockEqVal.getValue());
                                                    if(!permanentOrder.containsNode(lockNum))
                                                        permanentOrder.addNode(lockNum);
                                                }

                                                tn.lockset.add(daeEqVal);
                                                logger.debug((new StringBuilder()).append("[DeadlockDetector]   Adding deadlock avoidance edge between ").append(tn1.name).append(" and ").append(tn.name).toString());
                                            }
                                        } while(true);
                                        logger.debug("[DeadlockDetector]   Restarting deadlock detection");
                                    }
                                    foundDeadlock = true;
                                    break;
                                }
                            if(!Objects.equals(lock1Num, lock2Num))
                                lockOrder.addEdge(lock1Num, lock2Num, tn1);
                        } while(true);
                    } while(!foundDeadlock);
                }
            } while(true);
        } while(foundDeadlock && optionRepairDeadlock);
        return lockOrder;
    }

    public void reorderLocksets(Map lockToLockNum, MutableEdgeLabelledDirectedGraph lockOrder)
    {
        Iterator iterator = criticalSections.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            CriticalSection tn = (CriticalSection)iterator.next();
            HashMutableDirectedGraph visibleOrder = new HashMutableDirectedGraph();
            if(tn.group != null)
            {
                List newLockset = criticalSections.iterator();
                do
                {
                    if(!newLockset.hasNext())
                        break;
                    CriticalSection otherTn = (CriticalSection)newLockset.next();
                    boolean tnsShareAStaticLock = false;
                    Iterator iterator2 = tn.lockset.iterator();
label0:
                    do
                    {
                        if(!iterator2.hasNext())
                            break;
                        EquivalentValue tnLockEqVal = (EquivalentValue)iterator2.next();
                        Integer tnLockNum = (Integer)lockToLockNum.get(tnLockEqVal.getValue());
                        if(tnLockNum.intValue() >= 0)
                            continue;
                        if(otherTn.group != null)
                        {
                            Iterator iterator4 = otherTn.lockset.iterator();
                            do
                            {
                                EquivalentValue otherTnLockEqVal;
                                do
                                {
                                    if(!iterator4.hasNext())
                                        continue label0;
                                    otherTnLockEqVal = (EquivalentValue)iterator4.next();
                                } while(!Objects.equals(lockToLockNum.get(otherTnLockEqVal.getValue()), tnLockNum));
                                tnsShareAStaticLock = true;
                            } while(true);
                        }
                        tnsShareAStaticLock = true;
                    } while(true);
                    if(!tnsShareAStaticLock || tn == otherTn)
                    {
                        DirectedGraph orderings = lockOrder.getEdgesForLabel(otherTn);
                        Iterator iterator3 = orderings.iterator();
                        while(iterator3.hasNext()) 
                        {
                            Integer node1 = (Integer)iterator3.next();
                            if(!visibleOrder.containsNode(node1))
                                visibleOrder.addNode(node1);
                            Iterator iterator5 = orderings.getSuccsOf(node1).iterator();
                            while(iterator5.hasNext()) 
                            {
                                Integer node2 = (Integer)iterator5.next();
                                if(!visibleOrder.containsNode(node2))
                                    visibleOrder.addNode(node2);
                                visibleOrder.addEdge(node1, node2);
                            }
                        }
                    }
                } while(true);
                logger.debug((new StringBuilder()).append("VISIBLE ORDER FOR ").append(tn.name).toString());
                visibleOrder.printGraph();
                newLockset = new ArrayList();
                EquivalentValue lockEqVal;
                int i;
label1:
                for(Iterator iterator1 = tn.lockset.iterator(); iterator1.hasNext(); newLockset.add(i, lockEqVal))
                {
                    lockEqVal = (EquivalentValue)iterator1.next();
                    Value lockToInsert = lockEqVal.getValue();
                    Integer lockNumToInsert = (Integer)lockToLockNum.get(lockToInsert);
                    i = 0;
                    do
                    {
                        if(i >= newLockset.size())
                            continue label1;
                        EquivalentValue existingLockEqVal = (EquivalentValue)newLockset.get(i);
                        Value existingLock = existingLockEqVal.getValue();
                        Integer existingLockNum = (Integer)lockToLockNum.get(existingLock);
                        if(visibleOrder.containsEdge(lockNumToInsert, existingLockNum) || lockNumToInsert.intValue() < existingLockNum.intValue())
                            continue label1;
                        i++;
                    } while(true);
                }

                logger.debug((new StringBuilder()).append("reordered from ").append(LockAllocator.locksetToLockNumString(tn.lockset, lockToLockNum)).append(" to ").append(LockAllocator.locksetToLockNumString(newLockset, lockToLockNum)).toString());
                tn.lockset = newLockset;
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/DeadlockDetector);
    boolean optionPrintDebug;
    boolean optionRepairDeadlock;
    boolean optionAllowSelfEdges;
    List criticalSections;
    TransitiveTargets tt;

}
