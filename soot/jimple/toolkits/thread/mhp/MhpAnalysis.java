// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MhpAnalysis.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.BeginStmt;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.jimple.toolkits.thread.mhp.stmt.JoinStmt;
import soot.jimple.toolkits.thread.mhp.stmt.MonitorEntryStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifiedEntryStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifyAllStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifyStmt;
import soot.jimple.toolkits.thread.mhp.stmt.StartStmt;
import soot.jimple.toolkits.thread.mhp.stmt.WaitingStmt;
import soot.tagkit.Tag;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            PegChain, PegGraph

class MhpAnalysis
{

    MhpAnalysis(PegGraph g)
    {
        fullSet = new ArraySparseSet();
        workList = new LinkedList();
        this.g = g;
        int size = g.size();
        Map startToThread = g.getStartToThread();
        unitToGen = new HashMap(size * 2 + 1, 0.7F);
        unitToKill = new HashMap(size * 2 + 1, 0.7F);
        unitToM = new HashMap(size * 2 + 1, 0.7F);
        unitToOut = new HashMap(size * 2 + 1, 0.7F);
        notifySucc = new HashMap(size * 2 + 1, 0.7F);
        notifyPred = new HashMap(size * 2 + 1, 0.7F);
        monitor = g.getMonitor();
        Iterator it;
        Object stmt;
        FlowSet notifySuccSet;
        for(it = g.iterator(); it.hasNext(); notifySucc.put(stmt, notifySuccSet))
        {
            stmt = it.next();
            FlowSet genSet = new ArraySparseSet();
            FlowSet killSet = new ArraySparseSet();
            FlowSet mSet = new ArraySparseSet();
            FlowSet outSet = new ArraySparseSet();
            notifySuccSet = new ArraySparseSet();
            unitToGen.put(stmt, genSet);
            unitToKill.put(stmt, killSet);
            unitToM.put(stmt, mSet);
            unitToOut.put(stmt, outSet);
        }

        Set keys = startToThread.keySet();
        Iterator keysIt = keys.iterator();
        do
        {
            if(!keysIt.hasNext())
                break;
            JPegStmt stmt = (JPegStmt)keysIt.next();
            if(!workList.contains(stmt))
                workList.addLast(stmt);
        } while(true);
        it = g.iterator();
        do
        {
            if(!it.hasNext())
                break;
            FlowSet genSet = new ArraySparseSet();
            FlowSet killSet = new ArraySparseSet();
            Object o = it.next();
            if(o instanceof JPegStmt)
            {
                JPegStmt s = (JPegStmt)o;
                if(s instanceof JoinStmt)
                {
                    if(!g.getSpecialJoin().contains(s))
                    {
                        Chain chain = (Chain)g.getJoinStmtToThread().get(s);
                        Iterator nodesIt = chain.iterator();
                        if(nodesIt.hasNext())
                            for(; nodesIt.hasNext(); killSet.add(nodesIt.next()));
                        unitToGen.put(s, genSet);
                        unitToKill.put(s, killSet);
                    }
                } else
                if((s instanceof MonitorEntryStmt) || (s instanceof NotifiedEntryStmt))
                {
                    Iterator It = g.iterator();
                    if(monitor.containsKey(s.getObject()))
                        killSet = (FlowSet)monitor.get(s.getObject());
                    unitToGen.put(s, genSet);
                    unitToKill.put(s, killSet);
                } else
                if(s instanceof NotifyAllStmt)
                {
                    Map waitingNodes = g.getWaitingNodes();
                    if(waitingNodes.containsKey(s.getObject()))
                    {
                        FlowSet killNodes = (FlowSet)waitingNodes.get(s.getObject());
                        for(Iterator nodesIt = killNodes.iterator(); nodesIt.hasNext(); killSet.add(nodesIt.next()));
                    }
                    unitToGen.put(s, genSet);
                    unitToKill.put(s, killSet);
                } else
                if(s instanceof NotifyStmt)
                {
                    Map waitingNodes = g.getWaitingNodes();
                    if(waitingNodes.containsKey(s.getObject()))
                    {
                        FlowSet killNodes = (FlowSet)waitingNodes.get(s.getObject());
                        if(killNodes.size() == 1)
                        {
                            for(Iterator nodesIt = killNodes.iterator(); nodesIt.hasNext(); killSet.add(nodesIt.next()));
                        }
                    }
                    unitToGen.put(s, genSet);
                    unitToKill.put(s, killSet);
                } else
                if((s instanceof StartStmt) && g.getStartToThread().containsKey(s))
                {
                    for(Iterator chainIt = ((List)g.getStartToThread().get(s)).iterator(); chainIt.hasNext();)
                    {
                        PegChain chain = (PegChain)chainIt.next();
                        Iterator beginNodesIt = chain.getHeads().iterator();
                        while(beginNodesIt.hasNext()) 
                            genSet.add(beginNodesIt.next());
                    }

                    unitToGen.put(s, genSet);
                    unitToKill.put(s, killSet);
                }
            }
        } while(true);
        doAnalysis();
        long beginTime = System.currentTimeMillis();
        computeMPairs();
        computeMSet();
        long buildPegDuration = System.currentTimeMillis() - beginTime;
        System.err.println((new StringBuilder()).append("compute parir + mset: ").append(buildPegDuration).toString());
    }

    protected void doAnalysis()
    {
        do
        {
            if(workList.size() <= 0)
                break MISSING_BLOCK_LABEL_2664;
            Object currentObj = workList.removeFirst();
            FlowSet killSet = (FlowSet)unitToKill.get(currentObj);
            FlowSet genSet = (FlowSet)unitToGen.get(currentObj);
            FlowSet mSet = new ArraySparseSet();
            FlowSet outSet = (FlowSet)unitToOut.get(currentObj);
            FlowSet notifySuccSet = (FlowSet)notifySucc.get(currentObj);
            FlowSet mOld = (FlowSet)unitToM.get(currentObj);
            FlowSet outOld = outSet.clone();
            FlowSet notifySuccSetOld = notifySuccSet.clone();
            FlowSet genNotifyAllSet = new ArraySparseSet();
            JPegStmt waitingPred = null;
            if(!(currentObj instanceof JPegStmt))
            {
                Iterator localPredIt = g.getPredsOf(currentObj).iterator();
                do
                {
                    if(!localPredIt.hasNext())
                        break;
                    Object tempStmt = localPredIt.next();
                    FlowSet out = (FlowSet)unitToOut.get(tempStmt);
                    if(out != null)
                        mSet.union(out);
                } while(true);
                mSet.union(mOld);
                unitToM.put(currentObj, mSet);
                mSet.union(genSet, outSet);
                if(killSet.size() > 0)
                {
                    Iterator killIt = killSet.iterator();
                    do
                    {
                        if(!killIt.hasNext())
                            break;
                        Object tempStmt = killIt.next();
                        if(outSet.contains(tempStmt))
                            outSet.remove(tempStmt);
                    } while(true);
                }
                if(!mOld.equals(mSet))
                {
                    Iterator mSetIt = mSet.iterator();
                    do
                    {
                        if(!mSetIt.hasNext())
                            break;
                        Object tempM = mSetIt.next();
                        if(!mOld.contains(tempM) && unitToM.containsKey(tempM))
                        {
                            FlowSet mSetMSym = (FlowSet)unitToM.get(tempM);
                            if(mSetMSym.size() != 0)
                            {
                                if(!mSetMSym.contains(currentObj))
                                    mSetMSym.add(currentObj);
                            } else
                            {
                                mSetMSym.add(currentObj);
                            }
                        }
                        if(!workList.contains(tempM))
                            workList.addLast(tempM);
                    } while(true);
                }
                if(!outOld.equals(outSet))
                {
                    Iterator localSuccIt = g.getSuccsOf(currentObj).iterator();
                    while(localSuccIt.hasNext()) 
                    {
                        Object localSucc = localSuccIt.next();
                        if(localSucc instanceof JPegStmt)
                        {
                            if(!((JPegStmt)localSucc instanceof NotifiedEntryStmt) && !workList.contains(localSucc))
                                workList.addLast(localSucc);
                        } else
                        if(!workList.contains(localSucc))
                            workList.addLast(localSucc);
                    }
                }
            } else
            {
                JPegStmt currentNode = (JPegStmt)currentObj;
                Tag tag = (Tag)currentNode.getTags().get(0);
                if((currentNode instanceof NotifyStmt) || (currentNode instanceof NotifyAllStmt))
                {
                    Map waitingNodes = g.getWaitingNodes();
                    if(waitingNodes.containsKey(currentNode.getObject()))
                    {
                        FlowSet waitingNodeSet = (FlowSet)waitingNodes.get(currentNode.getObject());
                        for(Iterator waitingNodesIt = waitingNodeSet.iterator(); waitingNodesIt.hasNext();)
                        {
                            JPegStmt tempNode = (JPegStmt)waitingNodesIt.next();
                            if(mOld.contains(tempNode))
                            {
                                List waitingSuccList = g.getSuccsOf(tempNode);
                                Iterator waitingSuccIt = waitingSuccList.iterator();
                                while(waitingSuccIt.hasNext()) 
                                {
                                    JPegStmt waitingSucc = (JPegStmt)waitingSuccIt.next();
                                    notifySuccSet.add(waitingSucc);
                                    if(waitingSucc instanceof NotifiedEntryStmt)
                                    {
                                        FlowSet notifySet = (FlowSet)notifySucc.get(currentNode);
                                        notifySet.add(waitingSucc);
                                        notifySucc.put(currentNode, notifySet);
                                        if(this.notifyPred.containsKey(waitingSucc))
                                        {
                                            Set notifyPredSet = (Set)this.notifyPred.get(waitingSucc);
                                            notifyPredSet.add(currentNode);
                                            this.notifyPred.put(waitingSucc, notifyPredSet);
                                        } else
                                        {
                                            Set notifyPredSet = new HashSet();
                                            notifyPredSet.add(currentNode);
                                            this.notifyPred.put(waitingSucc, notifyPredSet);
                                        }
                                    }
                                }
                            }
                        }

                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("Fail to find waiting node for: ").append(currentObj).toString());
                    }
                }
                if(!notifySuccSetOld.equals(notifySuccSet))
                {
                    Iterator notifySuccIt = notifySuccSet.iterator();
                    do
                    {
                        if(!notifySuccIt.hasNext())
                            break;
                        Object notifySuccNode = notifySuccIt.next();
                        if(!workList.contains(notifySuccNode))
                            workList.addLast(notifySuccNode);
                    } while(true);
                }
                if(currentNode instanceof NotifiedEntryStmt)
                {
                    Iterator waitingPredIt = g.getPredsOf(currentNode).iterator();
                    do
                    {
                        if(!waitingPredIt.hasNext())
                            break;
                        waitingPred = (JPegStmt)waitingPredIt.next();
                    } while(!(waitingPred instanceof WaitingStmt) || !waitingPred.getObject().equals(currentNode.getObject()) || !waitingPred.getCaller().equals(currentNode.getCaller()));
                    Map waitingNodes = g.getWaitingNodes();
                    FlowSet notifyEntrySet = new ArraySparseSet();
                    if(waitingNodes.containsKey(currentNode.getObject()))
                    {
                        FlowSet waitingNodesSet = (FlowSet)waitingNodes.get(currentNode.getObject());
                        for(Iterator waitingNodesIt = waitingNodesSet.iterator(); waitingNodesIt.hasNext();)
                        {
                            List waitingNodesSucc = g.getSuccsOf(waitingNodesIt.next());
                            Iterator waitingNodesSuccIt = waitingNodesSucc.iterator();
                            while(waitingNodesSuccIt.hasNext()) 
                            {
                                JPegStmt notifyEntry = (JPegStmt)waitingNodesSuccIt.next();
                                if(notifyEntry instanceof NotifiedEntryStmt)
                                    notifyEntrySet.add(notifyEntry);
                            }
                        }

                    }
                    for(Iterator notifyEntrySetIt = notifyEntrySet.iterator(); notifyEntrySetIt.hasNext();)
                    {
                        JPegStmt notifyEntry = (JPegStmt)notifyEntrySetIt.next();
                        Iterator waitingPredIterator = g.getPredsOf(notifyEntry).iterator();
                        JPegStmt waitingPredNode = null;
                        do
                        {
                            if(!waitingPredIterator.hasNext())
                                break;
                            waitingPredNode = (JPegStmt)waitingPredIterator.next();
                        } while(!(waitingPredNode instanceof WaitingStmt) || !waitingPredNode.getObject().equals(currentNode.getObject()) || !waitingPredNode.getCaller().equals(currentNode.getCaller()));
                        if(unitToM.containsKey(waitingPredNode))
                        {
                            FlowSet mWaitingPredM = (FlowSet)unitToM.get(waitingPredNode);
                            if(mWaitingPredM.contains(waitingPred))
                            {
                                Map notifyAll = g.getNotifyAll();
                                if(notifyAll.containsKey(currentNode.getObject()))
                                {
                                    Set notifyAllSet = (Set)notifyAll.get(currentNode.getObject());
                                    Iterator notifyAllIt = notifyAllSet.iterator();
                                    while(notifyAllIt.hasNext()) 
                                    {
                                        JPegStmt notifyAllStmt = (JPegStmt)notifyAllIt.next();
                                        if(unitToM.containsKey(waitingPred))
                                        {
                                            FlowSet mWaitingPredN = (FlowSet)unitToM.get(waitingPred);
                                            if(mWaitingPredM.contains(notifyAllStmt) && mWaitingPredN.contains(notifyAllStmt))
                                                genNotifyAllSet.add(notifyEntry);
                                        }
                                    }
                                }
                            }
                        }
                    }

                }
                FlowSet notifyPredUnion = new ArraySparseSet();
                if(currentNode instanceof NotifiedEntryStmt)
                {
                    if(!unitToOut.containsKey(waitingPred))
                        throw new RuntimeException((new StringBuilder()).append("unitToOut does not contains ").append(waitingPred).toString());
                    FlowSet mSetOfNotifyEntry = new ArraySparseSet();
                    Set notifyPredSet = (Set)this.notifyPred.get(currentNode);
                    if(notifyPredSet != null)
                    {
                        FlowSet outWaitingPredTemp;
                        for(Iterator notifyPredSetIt = notifyPredSet.iterator(); notifyPredSetIt.hasNext(); outWaitingPredTemp.copy(notifyPredUnion))
                        {
                            JPegStmt notifyPred = (JPegStmt)notifyPredSetIt.next();
                            outWaitingPredTemp = (FlowSet)unitToOut.get(notifyPred);
                        }

                        FlowSet outWaitingPredSet = (FlowSet)unitToOut.get(waitingPred);
                        notifyPredUnion.intersection(outWaitingPredSet, mSetOfNotifyEntry);
                        mSetOfNotifyEntry.union(genNotifyAllSet, mSet);
                    }
                } else
                if(currentNode instanceof BeginStmt)
                {
                    mSet = new ArraySparseSet();
                    Map startToThread = g.getStartToThread();
                    Set keySet = startToThread.keySet();
                    for(Iterator it = keySet.iterator(); it.hasNext();)
                    {
                        JPegStmt tempStmt = (JPegStmt)it.next();
                        Iterator chainListIt = ((List)startToThread.get(tempStmt)).iterator();
                        while(chainListIt.hasNext()) 
                        {
                            List beginNodes = ((PegChain)chainListIt.next()).getHeads();
                            if(beginNodes.contains(currentNode))
                            {
                                Iterator outStartPredIt = ((FlowSet)unitToOut.get(tempStmt)).iterator();
                                while(outStartPredIt.hasNext()) 
                                {
                                    Object startPred = outStartPredIt.next();
                                    mSet.add(startPred);
                                }
                            }
                        }
                    }

                    for(Iterator iter = startToThread.keySet().iterator(); iter.hasNext();)
                    {
                        JPegStmt tempStmt = (JPegStmt)iter.next();
                        Iterator chainListIt = ((List)startToThread.get(tempStmt)).iterator();
                        while(chainListIt.hasNext()) 
                        {
                            Chain chain = (Chain)chainListIt.next();
                            if(chain.contains(currentNode))
                            {
                                Iterator nodesIt = chain.iterator();
                                while(nodesIt.hasNext()) 
                                {
                                    Object stmt = nodesIt.next();
                                    if(mSet.contains(stmt))
                                        mSet.remove(stmt);
                                }
                            }
                        }
                    }

                } else
                {
                    Iterator localPredIt = g.getPredsOf(currentNode).iterator();
                    if(!(currentNode instanceof NotifiedEntryStmt))
                        do
                        {
                            if(!localPredIt.hasNext())
                                break;
                            Object tempStmt = localPredIt.next();
                            FlowSet out = (FlowSet)unitToOut.get(tempStmt);
                            if(out != null)
                                mSet.union(out);
                        } while(true);
                }
                mSet.union(mOld);
                unitToM.put(currentNode, mSet);
                if((currentNode instanceof NotifyStmt) || (currentNode instanceof NotifyAllStmt))
                {
                    notifySuccSet.copy(genSet);
                    unitToGen.put(currentNode, genSet);
                }
                mSet.union(genSet, outSet);
                if(killSet.size() > 0)
                {
                    Iterator killIt = killSet.iterator();
                    do
                    {
                        if(!killIt.hasNext())
                            break;
                        Object tempStmt = killIt.next();
                        if(outSet.contains(tempStmt))
                            outSet.remove(tempStmt);
                    } while(true);
                }
                if(!mOld.equals(mSet))
                {
                    Iterator mSetIt = mSet.iterator();
                    do
                    {
                        if(!mSetIt.hasNext())
                            break;
                        Object tempM = mSetIt.next();
                        if(!mOld.contains(tempM))
                        {
                            if(!unitToM.containsKey(tempM))
                                throw new RuntimeException((new StringBuilder()).append("unitToM does not contain: ").append(tempM).toString());
                            FlowSet mSetMSym = (FlowSet)unitToM.get(tempM);
                            if(mSetMSym.size() != 0)
                            {
                                if(!mSetMSym.contains(currentNode))
                                    mSetMSym.add(currentNode);
                            } else
                            {
                                mSetMSym.add(currentNode);
                            }
                        }
                        if(!workList.contains(tempM))
                            workList.addLast(tempM);
                    } while(true);
                }
                if(!outOld.equals(outSet))
                {
                    Iterator localSuccIt = g.getSuccsOf(currentNode).iterator();
                    do
                    {
                        if(!localSuccIt.hasNext())
                            break;
                        Object localSucc = localSuccIt.next();
                        if(localSucc instanceof JPegStmt)
                        {
                            if(!((JPegStmt)localSucc instanceof NotifiedEntryStmt) && !workList.contains(localSucc))
                                workList.addLast(localSucc);
                        } else
                        if(!workList.contains(localSucc))
                            workList.addLast(localSucc);
                    } while(true);
                    if(currentNode instanceof StartStmt)
                    {
                        Map startToThread = g.getStartToThread();
                        if(startToThread.containsKey(currentNode))
                        {
                            Iterator it = ((List)startToThread.get(currentNode)).iterator();
label0:
                            do
                            {
                                if(!it.hasNext())
                                    break;
                                Iterator chainIt = ((Chain)it.next()).iterator();
                                Object tempStmt;
                                do
                                {
                                    if(!chainIt.hasNext())
                                        continue label0;
                                    tempStmt = chainIt.next();
                                } while(!(tempStmt instanceof JPegStmt) || !((JPegStmt)tempStmt instanceof BeginStmt));
                                if(!workList.contains(tempStmt))
                                    workList.addLast(tempStmt);
                            } while(true);
                        }
                    }
                }
            }
        } while(true);
    }

    protected Object entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected Object newInitialFlow()
    {
        return fullSet.clone();
    }

    protected Map getUnitToM()
    {
        return unitToM;
    }

    private void computeMPairs()
    {
        Set mSetPairs = new HashSet();
        Set maps = unitToM.entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            Object obj = entry.getKey();
            FlowSet fs = (FlowSet)entry.getValue();
            Iterator it = fs.iterator();
            while(it.hasNext()) 
            {
                Object m = it.next();
                Set pair = new HashSet();
                pair.add(obj);
                pair.add(m);
                if(!mSetPairs.contains(pair))
                    mSetPairs.add(pair);
            }
        }

        System.err.println((new StringBuilder()).append("Number of pairs: ").append(mSetPairs.size()).toString());
    }

    private void computeMSet()
    {
        long min = 0L;
        long max = 0L;
        long nodes = 0L;
        long totalNodes = 0L;
        Set maps = unitToM.entrySet();
        boolean first = true;
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            Object obj = entry.getKey();
            FlowSet fs = (FlowSet)entry.getValue();
            if(fs.size() > 0)
            {
                totalNodes += fs.size();
                nodes++;
                if((long)fs.size() > max)
                    max = fs.size();
                if(first)
                {
                    min = fs.size();
                    first = false;
                } else
                if((long)fs.size() < min)
                    min = fs.size();
            }
        } while(true);
        System.err.println((new StringBuilder()).append("average: ").append(totalNodes / nodes).toString());
        System.err.println((new StringBuilder()).append("min: ").append(min).toString());
        System.err.println((new StringBuilder()).append("max: ").append(max).toString());
    }

    private PegGraph g;
    private final Map unitToGen;
    private final Map unitToKill;
    private final Map unitToM;
    private final Map unitToOut;
    private final Map notifySucc;
    private final Map monitor;
    private final Map notifyPred;
    FlowSet fullSet;
    LinkedList workList;
}
