// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LockAllocator.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.pag.PAG;
import soot.jimple.spark.sets.HashPointsToSet;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.jimple.toolkits.infoflow.*;
import soot.jimple.toolkits.pointer.CodeBlockRWSet;
import soot.jimple.toolkits.pointer.RWSet;
import soot.jimple.toolkits.thread.ThreadLocalObjectsAnalysis;
import soot.jimple.toolkits.thread.mhp.MhpTester;
import soot.jimple.toolkits.thread.mhp.SynchObliviousMhpAnalysis;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            SynchronizedRegionFinder, SynchronizedRegionFlowPair, CriticalSectionAwareSideEffectAnalysis, CriticalSection, 
//            CriticalSectionInterferenceGraph, DeadlockDetector, CriticalSectionDataDependency, CriticalSectionGroup, 
//            LockableReferenceAnalysis, NewStaticLock, LockAllocationBodyTransformer

public class LockAllocator extends SceneTransformer
{

    public LockAllocator(soot.Singletons.Global g)
    {
        criticalSections = null;
        interferenceGraph = null;
        deadlockGraph = null;
        optionOneGlobalLock = false;
        optionStaticLocks = false;
        optionUseLocksets = false;
        optionLeaveOriginalLocks = false;
        optionIncludeEmptyPossibleEdges = false;
        optionAvoidDeadlock = true;
        optionOpenNesting = true;
        optionDoMHP = false;
        optionDoTLO = false;
        optionOnFlyTLO = false;
        optionPrintMhpSummary = true;
        optionPrintGraph = false;
        optionPrintTable = false;
        optionPrintDebug = false;
    }

    public static LockAllocator v()
    {
        return G.v().soot_jimple_toolkits_thread_synchronization_LockAllocator();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        String lockingScheme = PhaseOptions.getString(options, "locking-scheme");
        if(lockingScheme.equals("fine-grained"))
        {
            optionOneGlobalLock = false;
            optionStaticLocks = false;
            optionUseLocksets = true;
            optionLeaveOriginalLocks = false;
        }
        if(lockingScheme.equals("medium-grained"))
        {
            optionOneGlobalLock = false;
            optionStaticLocks = false;
            optionUseLocksets = false;
            optionLeaveOriginalLocks = false;
        }
        if(lockingScheme.equals("coarse-grained"))
        {
            optionOneGlobalLock = false;
            optionStaticLocks = true;
            optionUseLocksets = false;
            optionLeaveOriginalLocks = false;
        }
        if(lockingScheme.equals("single-static"))
        {
            optionOneGlobalLock = true;
            optionStaticLocks = true;
            optionUseLocksets = false;
            optionLeaveOriginalLocks = false;
        }
        if(lockingScheme.equals("leave-original"))
        {
            optionOneGlobalLock = false;
            optionStaticLocks = false;
            optionUseLocksets = false;
            optionLeaveOriginalLocks = true;
        }
        optionAvoidDeadlock = PhaseOptions.getBoolean(options, "avoid-deadlock");
        optionOpenNesting = PhaseOptions.getBoolean(options, "open-nesting");
        optionDoMHP = PhaseOptions.getBoolean(options, "do-mhp");
        optionDoTLO = PhaseOptions.getBoolean(options, "do-tlo");
        optionPrintGraph = PhaseOptions.getBoolean(options, "print-graph");
        optionPrintTable = PhaseOptions.getBoolean(options, "print-table");
        optionPrintDebug = PhaseOptions.getBoolean(options, "print-debug");
        MhpTester mhp = null;
        if(optionDoMHP && (Scene.v().getPointsToAnalysis() instanceof PAG))
        {
            logger.debug((new StringBuilder()).append("[wjtp.tn] *** Build May-Happen-in-Parallel Info *** ").append(new Date()).toString());
            mhp = new SynchObliviousMhpAnalysis();
            if(optionPrintMhpSummary)
                mhp.printMhpSummary();
        }
        ThreadLocalObjectsAnalysis tlo = null;
        if(optionDoTLO)
        {
            logger.debug((new StringBuilder()).append("[wjtp.tn] *** Find Thread-Local Objects *** ").append(new Date()).toString());
            if(mhp != null)
                tlo = new ThreadLocalObjectsAnalysis(mhp);
            else
                tlo = new ThreadLocalObjectsAnalysis(new SynchObliviousMhpAnalysis());
            if(!optionOnFlyTLO)
            {
                tlo.precompute();
                logger.debug((new StringBuilder()).append("[wjtp.tn] TLO totals (#analyzed/#encountered): ").append(SmartMethodInfoFlowAnalysis.counter).append("/").append(ClassInfoFlowAnalysis.methodCount).toString());
            } else
            {
                logger.debug((new StringBuilder()).append("[wjtp.tn] TLO so far (#analyzed/#encountered): ").append(SmartMethodInfoFlowAnalysis.counter).append("/").append(ClassInfoFlowAnalysis.methodCount).toString());
            }
        }
        Date start = new Date();
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Find and Name Transactions *** ").append(start).toString());
        Map methodToFlowSet = new HashMap();
        Map methodToExcUnitGraph = new HashMap();
        for(Iterator runAnalysisClassesIt = Scene.v().getApplicationClasses().iterator(); runAnalysisClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)runAnalysisClassesIt.next();
            Iterator methodsIt = appClass.getMethods().iterator();
            while(methodsIt.hasNext()) 
            {
                SootMethod method = (SootMethod)methodsIt.next();
                if(method.isConcrete())
                {
                    Body b = method.retrieveActiveBody();
                    soot.toolkits.graph.ExceptionalUnitGraph eug = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
                    methodToExcUnitGraph.put(method, eug);
                    SynchronizedRegionFinder ta = new SynchronizedRegionFinder(eug, b, optionPrintDebug, optionOpenNesting, tlo);
                    Chain units = b.getUnits();
                    Unit lastUnit = (Unit)units.getLast();
                    FlowSet fs = (FlowSet)ta.getFlowBefore(lastUnit);
                    methodToFlowSet.put(method, fs);
                }
            }
        }

        criticalSections = new Vector();
        for(Iterator iterator = methodToFlowSet.values().iterator(); iterator.hasNext();)
        {
            FlowSet fs = (FlowSet)iterator.next();
            List fList = fs.toList();
            int i = 0;
            while(i < fList.size()) 
            {
                criticalSections.add(((SynchronizedRegionFlowPair)fList.get(i)).tn);
                i++;
            }
        }

        assignNamesToTransactions(criticalSections);
        if(optionOnFlyTLO)
            logger.debug((new StringBuilder()).append("[wjtp.tn] TLO so far (#analyzed/#encountered): ").append(SmartMethodInfoFlowAnalysis.counter).append("/").append(ClassInfoFlowAnalysis.methodCount).toString());
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Find Transitive Read/Write Sets *** ").append(new Date()).toString());
        PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
        CriticalSectionAwareSideEffectAnalysis tasea = null;
        tasea = new CriticalSectionAwareSideEffectAnalysis(pta, Scene.v().getCallGraph(), optionOpenNesting ? ((Collection) (criticalSections)) : null, tlo);
        for(Iterator tnIt = criticalSections.iterator(); tnIt.hasNext();)
        {
            CriticalSection tn = (CriticalSection)tnIt.next();
            Iterator iterator1 = tn.invokes.iterator();
            while(iterator1.hasNext()) 
            {
                Unit unit = (Unit)iterator1.next();
                Stmt stmt = (Stmt)unit;
                HashSet uses = new HashSet();
                RWSet stmtRead = tasea.readSet(tn.method, stmt, tn, uses);
                if(stmtRead != null)
                    tn.read.union(stmtRead);
                RWSet stmtWrite = tasea.writeSet(tn.method, stmt, tn, uses);
                if(stmtWrite != null)
                    tn.write.union(stmtWrite);
            }
        }

        long longTime = ((new Date()).getTime() - start.getTime()) / 100L;
        float time = (float)longTime / 10F;
        if(optionOnFlyTLO)
        {
            logger.debug((new StringBuilder()).append("[wjtp.tn] TLO totals (#analyzed/#encountered): ").append(SmartMethodInfoFlowAnalysis.counter).append("/").append(ClassInfoFlowAnalysis.methodCount).toString());
            logger.debug((new StringBuilder()).append("[wjtp.tn] Time for stages utilizing on-fly TLO: ").append(time).append("s").toString());
        }
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Calculate Locking Groups *** ").append(new Date()).toString());
        CriticalSectionInterferenceGraph ig = new CriticalSectionInterferenceGraph(criticalSections, mhp, optionOneGlobalLock, optionLeaveOriginalLocks, optionIncludeEmptyPossibleEdges);
        interferenceGraph = ig;
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Detect the Possibility of Deadlock *** ").append(new Date()).toString());
        DeadlockDetector dd = new DeadlockDetector(optionPrintDebug, optionAvoidDeadlock, true, criticalSections);
        if(!optionUseLocksets)
            deadlockGraph = dd.detectComponentBasedDeadlock();
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Calculate Locking Objects *** ").append(new Date()).toString());
        if(!optionStaticLocks)
        {
            Iterator iterator2 = criticalSections.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                CriticalSection tn = (CriticalSection)iterator2.next();
                if(tn.setNumber > 0)
                {
                    Iterator iterator3 = tn.edges.iterator();
                    while(iterator3.hasNext()) 
                    {
                        CriticalSectionDataDependency tdd = (CriticalSectionDataDependency)iterator3.next();
                        tn.group.rwSet.union(tdd.rw);
                    }
                }
            } while(true);
        }
        Map lockToLockNum = null;
        List lockPTSets = null;
        if(optionLeaveOriginalLocks)
            analyzeExistingLocks(criticalSections, ig);
        else
        if(optionStaticLocks)
        {
            setFlagsForStaticAllocations(ig);
        } else
        {
            setFlagsForDynamicAllocations(ig);
            lockPTSets = new ArrayList();
            lockToLockNum = new HashMap();
            findLockableReferences(criticalSections, pta, tasea, lockToLockNum, lockPTSets);
            if(optionUseLocksets)
            {
                Iterator iterator4 = criticalSections.iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    CriticalSection tn = (CriticalSection)iterator4.next();
                    if(tn.group != null)
                        logger.debug((new StringBuilder()).append("[wjtp.tn] ").append(tn.name).append(" lockset: ").append(locksetToLockNumString(tn.lockset, lockToLockNum)).append(tn.group.useLocksets ? "" : " (placeholder)").toString());
                } while(true);
            }
        }
        if(optionUseLocksets)
        {
            logger.debug((new StringBuilder()).append("[wjtp.tn] *** Detect ").append(optionAvoidDeadlock ? "and Correct " : "").append("the Possibility of Deadlock for Locksets *** ").append(new Date()).toString());
            deadlockGraph = dd.detectLocksetDeadlock(lockToLockNum, lockPTSets);
            if(optionPrintDebug)
                ((HashMutableEdgeLabelledDirectedGraph)deadlockGraph).printGraph();
            logger.debug((new StringBuilder()).append("[wjtp.tn] *** Reorder Locksets to Avoid Deadlock *** ").append(new Date()).toString());
            dd.reorderLocksets(lockToLockNum, (HashMutableEdgeLabelledDirectedGraph)deadlockGraph);
        }
        logger.debug((new StringBuilder()).append("[wjtp.tn] *** Print Output and Transform Program *** ").append(new Date()).toString());
        if(optionPrintGraph)
            printGraph(criticalSections, ig, lockToLockNum);
        if(optionPrintTable)
        {
            printTable(criticalSections, mhp);
            printGroups(criticalSections, ig);
        }
        if(!optionLeaveOriginalLocks)
        {
            boolean insertedGlobalLock[] = new boolean[ig.groupCount()];
            insertedGlobalLock[0] = false;
            for(int i = 1; i < ig.groupCount(); i++)
            {
                CriticalSectionGroup tnGroup = (CriticalSectionGroup)ig.groups().get(i);
                insertedGlobalLock[i] = !optionOneGlobalLock && (tnGroup.useDynamicLock || tnGroup.useLocksets);
            }

            for(Iterator iterator5 = Scene.v().getApplicationClasses().iterator(); iterator5.hasNext();)
            {
                SootClass appClass = (SootClass)iterator5.next();
                Iterator iterator6 = appClass.getMethods().iterator();
                while(iterator6.hasNext()) 
                {
                    SootMethod method = (SootMethod)iterator6.next();
                    if(method.isConcrete())
                    {
                        FlowSet fs = (FlowSet)methodToFlowSet.get(method);
                        if(fs != null)
                            LockAllocationBodyTransformer.v().internalTransform(method.getActiveBody(), fs, ig.groups(), insertedGlobalLock);
                    }
                }
            }

        }
    }

    protected void findLockableReferences(List AllTransactions, PointsToAnalysis pta, CriticalSectionAwareSideEffectAnalysis tasea, Map lockToLockNum, List lockPTSets)
    {
        Iterator tnIt9 = AllTransactions.iterator();
label0:
        do
        {
            if(!tnIt9.hasNext())
                break;
            CriticalSection tn = (CriticalSection)tnIt9.next();
            int group = tn.setNumber - 1;
            if(group < 0 || !tn.group.useDynamicLock && !tn.group.useLocksets)
                continue;
            logger.debug((new StringBuilder()).append("[wjtp.tn] * ").append(tn.name).append(" *").toString());
            LockableReferenceAnalysis la = new LockableReferenceAnalysis(new BriefUnitGraph(tn.method.retrieveActiveBody()));
            tn.lockset = la.getLocksetOf(tasea, tn.group.rwSet, tn);
            if(optionUseLocksets)
            {
                if(tn.lockset == null || tn.lockset.size() <= 0)
                {
                    tn.group.useLocksets = false;
                    Value newStaticLock = new NewStaticLock(tn.method.getDeclaringClass());
                    EquivalentValue newStaticLockEqVal = new EquivalentValue(newStaticLock);
                    CriticalSection groupTn;
                    for(Iterator iterator1 = tn.group.iterator(); iterator1.hasNext(); groupTn.lockset.add(newStaticLockEqVal))
                    {
                        groupTn = (CriticalSection)iterator1.next();
                        groupTn.lockset = new ArrayList();
                    }

                    Integer lockNum = new Integer(-lockPTSets.size());
                    logger.debug((new StringBuilder()).append("[wjtp.tn] Lock: num ").append(lockNum).append(" type ").append(newStaticLock.getType()).append(" obj ").append(newStaticLock).toString());
                    lockToLockNum.put(newStaticLockEqVal, lockNum);
                    lockToLockNum.put(newStaticLock, lockNum);
                    PointsToSetInternal dummyLockPT = new HashPointsToSet(newStaticLock.getType(), (PAG)pta);
                    lockPTSets.add(dummyLockPT);
                    continue;
                }
                Iterator iterator = tn.lockset.iterator();
                do
                {
                    if(!iterator.hasNext())
                        continue label0;
                    EquivalentValue lockEqVal = (EquivalentValue)iterator.next();
                    Value lock = lockEqVal.getValue();
                    PointsToSetInternal lockPT;
                    if(lock instanceof Local)
                        lockPT = (PointsToSetInternal)pta.reachingObjects((Local)lock);
                    else
                    if(lock instanceof StaticFieldRef)
                        lockPT = null;
                    else
                    if(lock instanceof InstanceFieldRef)
                    {
                        Local base = (Local)((InstanceFieldRef)lock).getBase();
                        if(base instanceof FakeJimpleLocal)
                            lockPT = (PointsToSetInternal)pta.reachingObjects(((FakeJimpleLocal)base).getRealLocal(), ((FieldRef)lock).getField());
                        else
                            lockPT = (PointsToSetInternal)pta.reachingObjects(base, ((FieldRef)lock).getField());
                    } else
                    if(lock instanceof NewStaticLock)
                        lockPT = null;
                    else
                        lockPT = null;
                    if(lockPT != null)
                    {
                        boolean foundLock = false;
                        int i = 0;
                        do
                        {
                            if(i >= lockPTSets.size())
                                break;
                            PointsToSetInternal otherLockPT = (PointsToSetInternal)lockPTSets.get(i);
                            if(lockPT.hasNonEmptyIntersection(otherLockPT))
                            {
                                logger.debug((new StringBuilder()).append("[wjtp.tn] Lock: num ").append(i).append(" type ").append(lock.getType()).append(" obj ").append(lock).toString());
                                lockToLockNum.put(lock, new Integer(i));
                                otherLockPT.addAll(lockPT, null);
                                foundLock = true;
                                break;
                            }
                            i++;
                        } while(true);
                        if(!foundLock)
                        {
                            logger.debug((new StringBuilder()).append("[wjtp.tn] Lock: num ").append(lockPTSets.size()).append(" type ").append(lock.getType()).append(" obj ").append(lock).toString());
                            lockToLockNum.put(lock, new Integer(lockPTSets.size()));
                            PointsToSetInternal otherLockPT = new HashPointsToSet(lockPT.getType(), (PAG)pta);
                            lockPTSets.add(otherLockPT);
                            otherLockPT.addAll(lockPT, null);
                        }
                    } else
                    if(lockToLockNum.get(lockEqVal) != null)
                    {
                        Integer lockNum = (Integer)lockToLockNum.get(lockEqVal);
                        logger.debug((new StringBuilder()).append("[wjtp.tn] Lock: num ").append(lockNum).append(" type ").append(lock.getType()).append(" obj ").append(lock).toString());
                        lockToLockNum.put(lock, lockNum);
                    } else
                    {
                        Integer lockNum = new Integer(-lockPTSets.size());
                        logger.debug((new StringBuilder()).append("[wjtp.tn] Lock: num ").append(lockNum).append(" type ").append(lock.getType()).append(" obj ").append(lock).toString());
                        lockToLockNum.put(lockEqVal, lockNum);
                        lockToLockNum.put(lock, lockNum);
                        PointsToSetInternal dummyLockPT = new HashPointsToSet(lock.getType(), (PAG)pta);
                        lockPTSets.add(dummyLockPT);
                    }
                } while(true);
            }
            if(tn.lockset == null || tn.lockset.size() != 1)
            {
                tn.lockObject = null;
                tn.group.useDynamicLock = false;
                tn.group.lockObject = null;
            } else
            {
                tn.lockObject = (Value)tn.lockset.get(0);
                if(tn.group.lockObject == null || (tn.lockObject instanceof Ref))
                    tn.group.lockObject = tn.lockObject;
            }
        } while(true);
        if(optionUseLocksets)
        {
            for(int i = 0; i < lockPTSets.size(); i++)
            {
                PointsToSetInternal pts = (PointsToSetInternal)lockPTSets.get(i);
                if(pts.size() != 1);
            }

        }
    }

    public void setFlagsForDynamicAllocations(CriticalSectionInterferenceGraph ig)
    {
        for(int group = 0; group < ig.groupCount() - 1; group++)
        {
            CriticalSectionGroup tnGroup = (CriticalSectionGroup)ig.groups().get(group + 1);
            if(optionUseLocksets)
            {
                tnGroup.useLocksets = true;
            } else
            {
                tnGroup.isDynamicLock = tnGroup.rwSet.getGlobals().size() == 0;
                tnGroup.useDynamicLock = true;
                tnGroup.lockObject = null;
            }
            if(tnGroup.rwSet.size() > 0)
                continue;
            if(optionUseLocksets)
            {
                tnGroup.useLocksets = false;
            } else
            {
                tnGroup.isDynamicLock = false;
                tnGroup.useDynamicLock = false;
            }
        }

    }

    public void setFlagsForStaticAllocations(CriticalSectionInterferenceGraph ig)
    {
        for(int group = 0; group < ig.groupCount() - 1; group++)
        {
            CriticalSectionGroup tnGroup = (CriticalSectionGroup)ig.groups().get(group + 1);
            tnGroup.isDynamicLock = false;
            tnGroup.useDynamicLock = false;
            tnGroup.lockObject = null;
        }

    }

    private void analyzeExistingLocks(List AllTransactions, CriticalSectionInterferenceGraph ig)
    {
        setFlagsForStaticAllocations(ig);
        Iterator tnAIt = AllTransactions.iterator();
        do
        {
            if(!tnAIt.hasNext())
                break;
            CriticalSection tn = (CriticalSection)tnAIt.next();
            if(tn.setNumber > 0)
            {
                LocalDefs ld = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(tn.method.retrieveActiveBody());
                if(tn.origLock != null && (tn.origLock instanceof Local))
                {
                    List rDefs = ld.getDefsOfAt((Local)tn.origLock, tn.entermonitor);
                    if(rDefs != null)
                    {
                        Iterator iterator = rDefs.iterator();
                        while(iterator.hasNext()) 
                        {
                            Unit u = (Unit)iterator.next();
                            Stmt next = (Stmt)u;
                            if(next instanceof DefinitionStmt)
                            {
                                Value rightOp = ((DefinitionStmt)next).getRightOp();
                                if(rightOp instanceof FieldRef)
                                {
                                    if(((FieldRef)rightOp).getField().isStatic())
                                    {
                                        tn.group.lockObject = rightOp;
                                    } else
                                    {
                                        tn.group.isDynamicLock = true;
                                        tn.group.useDynamicLock = true;
                                        tn.group.lockObject = tn.origLock;
                                    }
                                } else
                                {
                                    tn.group.isDynamicLock = true;
                                    tn.group.useDynamicLock = true;
                                    tn.group.lockObject = tn.origLock;
                                }
                            } else
                            {
                                tn.group.isDynamicLock = true;
                                tn.group.useDynamicLock = true;
                                tn.group.lockObject = tn.origLock;
                            }
                        }
                    }
                }
            }
        } while(true);
    }

    public static String locksetToLockNumString(List lockset, Map lockToLockNum)
    {
        if(lockset == null)
            return "null";
        String ret = "[";
        boolean first = true;
        for(Iterator iterator = lockset.iterator(); iterator.hasNext();)
        {
            EquivalentValue lockEqVal = (EquivalentValue)iterator.next();
            if(!first)
                ret = (new StringBuilder()).append(ret).append(" ").toString();
            first = false;
            ret = (new StringBuilder()).append(ret).append(lockToLockNum.get(lockEqVal.getValue())).toString();
        }

        return (new StringBuilder()).append(ret).append("]").toString();
    }

    public void assignNamesToTransactions(List AllTransactions)
    {
        List methodNamesTemp = new ArrayList();
        Iterator tnIt5 = AllTransactions.iterator();
        do
        {
            if(!tnIt5.hasNext())
                break;
            CriticalSection tn1 = (CriticalSection)tnIt5.next();
            String mname = tn1.method.getSignature();
            if(!methodNamesTemp.contains(mname))
                methodNamesTemp.add(mname);
        } while(true);
        String methodNames[] = new String[1];
        methodNames = (String[])methodNamesTemp.toArray(methodNames);
        Arrays.sort(methodNames);
        int identMatrix[][] = new int[methodNames.length][(CriticalSection.nextIDNum - methodNames.length) + 2];
        for(int i = 0; i < methodNames.length; i++)
        {
            identMatrix[i][0] = 0;
            for(int j = 1; j < (CriticalSection.nextIDNum - methodNames.length) + 1; j++)
                identMatrix[i][j] = 50000;

        }

        for(Iterator tnIt0 = AllTransactions.iterator(); tnIt0.hasNext();)
        {
            CriticalSection tn1 = (CriticalSection)tnIt0.next();
            int methodNum = Arrays.binarySearch(methodNames, tn1.method.getSignature());
            identMatrix[methodNum][0]++;
            identMatrix[methodNum][identMatrix[methodNum][0]] = tn1.IDNum;
        }

        for(int j = 0; j < methodNames.length; j++)
        {
            identMatrix[j][0] = 0;
            Arrays.sort(identMatrix[j]);
        }

        for(Iterator tnIt4 = AllTransactions.iterator(); tnIt4.hasNext();)
        {
            CriticalSection tn1 = (CriticalSection)tnIt4.next();
            int methodNum = Arrays.binarySearch(methodNames, tn1.method.getSignature());
            int tnNum = Arrays.binarySearch(identMatrix[methodNum], tn1.IDNum) - 1;
            tn1.name = (new StringBuilder()).append("m").append(methodNum >= 10 ? methodNum >= 100 ? "" : "0" : "00").append(methodNum).append("n").append(tnNum >= 10 ? "" : "0").append(tnNum).toString();
        }

    }

    public void printGraph(Collection AllTransactions, CriticalSectionInterferenceGraph ig, Map lockToLockNum)
    {
        String colors[] = {
            "black", "blue", "blueviolet", "chartreuse", "crimson", "darkgoldenrod1", "darkseagreen", "darkslategray", "deeppink", "deepskyblue1", 
            "firebrick1", "forestgreen", "gold", "gray80", "navy", "pink", "red", "sienna", "turquoise1", "yellow"
        };
        Map lockColors = new HashMap();
        int colorNum = 0;
        HashSet visited = new HashSet();
        logger.debug((new StringBuilder()).append("[transaction-graph]").append(optionUseLocksets ? "" : " strict").append(" graph transactions {").toString());
        for(int group = 0; group < ig.groups().size(); group++)
        {
            boolean printedHeading = false;
            for(Iterator tnIt = AllTransactions.iterator(); tnIt.hasNext();)
            {
                CriticalSection tn = (CriticalSection)tnIt.next();
                if(tn.setNumber == group + 1)
                {
                    if(!printedHeading)
                    {
                        if(tn.group.useDynamicLock && tn.group.lockObject != null)
                        {
                            String typeString = "";
                            if(tn.group.lockObject.getType() instanceof RefType)
                                typeString = ((RefType)tn.group.lockObject.getType()).getSootClass().getShortName();
                            else
                                typeString = tn.group.lockObject.getType().toString();
                            logger.debug((new StringBuilder()).append("[transaction-graph] subgraph cluster_").append(group + 1).append(" {\n[transaction-graph] color=blue;\n[transaction-graph] label=\"Lock: a \\n").append(typeString).append(" object\";").toString());
                        } else
                        if(tn.group.useLocksets)
                        {
                            logger.debug((new StringBuilder()).append("[transaction-graph] subgraph cluster_").append(group + 1).append(" {\n[transaction-graph] color=blue;\n[transaction-graph] label=\"Locksets\";").toString());
                        } else
                        {
                            String objString = "";
                            if(tn.group.lockObject == null)
                                objString = (new StringBuilder()).append("lockObj").append(group + 1).toString();
                            else
                            if(tn.group.lockObject instanceof FieldRef)
                            {
                                SootField field = ((FieldRef)tn.group.lockObject).getField();
                                objString = (new StringBuilder()).append(field.getDeclaringClass().getShortName()).append(".").append(field.getName()).toString();
                            } else
                            {
                                objString = tn.group.lockObject.toString();
                            }
                            logger.debug((new StringBuilder()).append("[transaction-graph] subgraph cluster_").append(group + 1).append(" {\n[transaction-graph] color=blue;\n[transaction-graph] label=\"Lock: \\n").append(objString).append("\";").toString());
                        }
                        printedHeading = true;
                    }
                    if(Scene.v().getReachableMethods().contains(tn.method))
                        logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" [name=\"").append(tn.method.toString()).append("\" style=\"setlinewidth(3)\"];").toString());
                    else
                        logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" [name=\"").append(tn.method.toString()).append("\" color=cadetblue1 style=\"setlinewidth(1)\"];").toString());
                    if(tn.group.useLocksets)
                    {
                        Iterator iterator = tn.lockset.iterator();
                        while(iterator.hasNext()) 
                        {
                            EquivalentValue lockEqVal = (EquivalentValue)iterator.next();
                            Integer lockNum = (Integer)lockToLockNum.get(lockEqVal.getValue());
                            for(Iterator iterator1 = tn.group.iterator(); iterator1.hasNext();)
                            {
                                CriticalSection tn2 = (CriticalSection)iterator1.next();
                                if(!visited.contains(tn2) && ig.mayHappenInParallel(tn, tn2))
                                {
                                    Iterator iterator2 = tn2.lockset.iterator();
                                    while(iterator2.hasNext()) 
                                    {
                                        EquivalentValue lock2EqVal = (EquivalentValue)iterator2.next();
                                        Integer lock2Num = (Integer)lockToLockNum.get(lock2EqVal.getValue());
                                        if(lockNum.intValue() == lock2Num.intValue())
                                        {
                                            if(!lockColors.containsKey(lockNum))
                                            {
                                                lockColors.put(lockNum, colors[colorNum % colors.length]);
                                                colorNum++;
                                            }
                                            String color = (String)lockColors.get(lockNum);
                                            logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" -- ").append(tn2.name).append(" [color=").append(color).append(" style=").append(lockNum.intValue() < 0 ? "solid" : "dashed").append(" exactsize=1 style=\"setlinewidth(3)\"];").toString());
                                        }
                                    }
                                }
                            }

                            visited.add(tn);
                        }
                    } else
                    {
                        Iterator tnedgeit = tn.edges.iterator();
                        while(tnedgeit.hasNext()) 
                        {
                            CriticalSectionDataDependency edge = (CriticalSectionDataDependency)tnedgeit.next();
                            CriticalSection tnedge = edge.other;
                            if(tnedge.setNumber == group + 1)
                                logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" -- ").append(tnedge.name).append(" [color=").append(edge.size <= 0 ? "cadetblue1" : "black").append(" style=").append(tn.setNumber <= 0 || !tn.group.useDynamicLock ? "solid" : "dashed").append(" exactsize=").append(edge.size).append(" style=\"setlinewidth(3)\"];").toString());
                        }
                    }
                }
            }

            if(printedHeading)
                logger.debug("[transaction-graph] }");
        }

        boolean printedHeading = false;
        for(Iterator tnIt = AllTransactions.iterator(); tnIt.hasNext();)
        {
            CriticalSection tn = (CriticalSection)tnIt.next();
            if(tn.setNumber == -1)
            {
                if(!printedHeading)
                {
                    logger.debug("[transaction-graph] subgraph lone {\n[transaction-graph] rank=source;");
                    printedHeading = true;
                }
                if(Scene.v().getReachableMethods().contains(tn.method))
                    logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" [name=\"").append(tn.method.toString()).append("\" style=\"setlinewidth(3)\"];").toString());
                else
                    logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" [name=\"").append(tn.method.toString()).append("\" color=cadetblue1 style=\"setlinewidth(1)\"];").toString());
                Iterator tnedgeit = tn.edges.iterator();
                while(tnedgeit.hasNext()) 
                {
                    CriticalSectionDataDependency edge = (CriticalSectionDataDependency)tnedgeit.next();
                    CriticalSection tnedge = edge.other;
                    if(tnedge.setNumber != tn.setNumber || tnedge.setNumber == -1)
                        logger.debug((new StringBuilder()).append("[transaction-graph] ").append(tn.name).append(" -- ").append(tnedge.name).append(" [color=").append(edge.size <= 0 ? "cadetblue1" : "black").append(" style=").append(tn.setNumber <= 0 || !tn.group.useDynamicLock ? "solid" : "dashed").append(" exactsize=").append(edge.size).append(" style=\"setlinewidth(1)\"];").toString());
                }
            }
        }

        if(printedHeading)
            logger.debug("[transaction-graph] }");
        logger.debug("[transaction-graph] }");
    }

    public void printTable(Collection AllTransactions, MhpTester mhp)
    {
        logger.debug("[transaction-table] ");
        CriticalSection tn;
        for(Iterator tnIt7 = AllTransactions.iterator(); tnIt7.hasNext(); logger.debug((new StringBuilder()).append("[transaction-table] Group: ").append(tn.setNumber).append("\n[transaction-table] ").toString()))
        {
            tn = (CriticalSection)tnIt7.next();
            boolean reachable = false;
            boolean mhpself = false;
            ReachableMethods rm = Scene.v().getReachableMethods();
            reachable = rm.contains(tn.method);
            if(mhp != null)
                mhpself = mhp.mayHappenInParallel(tn.method, tn.method);
            logger.debug((new StringBuilder()).append("[transaction-table] Transaction ").append(tn.name).append(reachable ? " reachable" : " dead").append(mhpself ? " [called from >= 2 threads]" : " [called from <= 1 thread]").toString());
            logger.debug((new StringBuilder()).append("[transaction-table] Where: ").append(tn.method.getDeclaringClass().toString()).append(":").append(tn.method.toString()).append(":  ").toString());
            logger.debug((new StringBuilder()).append("[transaction-table] Orig : ").append(tn.origLock).toString());
            logger.debug((new StringBuilder()).append("[transaction-table] Prep : ").append(tn.prepStmt).toString());
            logger.debug((new StringBuilder()).append("[transaction-table] Begin: ").append(tn.entermonitor).toString());
            logger.debug((new StringBuilder()).append("[transaction-table] End  : early:").append(tn.earlyEnds.toString()).append(" exc:").append(tn.exceptionalEnd).append(" through:").append(tn.end).append(" \n").toString());
            logger.debug((new StringBuilder()).append("[transaction-table] Size : ").append(tn.units.size()).toString());
            if(tn.read.size() < 100)
                logger.debug((new StringBuilder()).append("[transaction-table] Read : ").append(tn.read.size()).append("\n[transaction-table] ").append(tn.read.toString().replaceAll("\\[", "     : [").replaceAll("\n", "\n[transaction-table] ")).toString());
            else
                logger.debug((new StringBuilder()).append("[transaction-table] Read : ").append(tn.read.size()).append("  \n[transaction-table] ").toString());
            if(tn.write.size() < 100)
                logger.debug((new StringBuilder()).append("Write: ").append(tn.write.size()).append("\n[transaction-table] ").append(tn.write.toString().replaceAll("\\[", "     : [").replaceAll("\n", "\n[transaction-table] ")).toString());
            else
                logger.debug((new StringBuilder()).append("Write: ").append(tn.write.size()).append("\n[transaction-table] ").toString());
            logger.debug((new StringBuilder()).append("Edges: (").append(tn.edges.size()).append(") ").toString());
            for(Iterator tnedgeit = tn.edges.iterator(); tnedgeit.hasNext(); logger.debug((new StringBuilder()).append("").append(((CriticalSectionDataDependency)tnedgeit.next()).other.name).append(" ").toString()));
            if(tn.group != null && tn.group.useLocksets)
                logger.debug((new StringBuilder()).append("\n[transaction-table] Locks: ").append(tn.lockset).toString());
            else
                logger.debug((new StringBuilder()).append("\n[transaction-table] Lock : ").append(tn.setNumber != -1 ? tn.lockObject != null ? (new StringBuilder()).append(tn.lockObject.toString()).append(tn.lockObjectArrayIndex != null ? (new StringBuilder()).append("[").append(tn.lockObjectArrayIndex).append("]").toString() : "").toString() : "Global" : "-").toString());
        }

    }

    public void printGroups(Collection AllTransactions, CriticalSectionInterferenceGraph ig)
    {
        logger.debug("[transaction-groups] Group Summaries\n[transaction-groups] ");
        for(int group = 0; group < ig.groupCount() - 1; group++)
        {
            CriticalSectionGroup tnGroup = (CriticalSectionGroup)ig.groups().get(group + 1);
            if(tnGroup.size() <= 0)
                continue;
            logger.debug((new StringBuilder()).append("Group ").append(group + 1).append(" ").toString());
            logger.debug((new StringBuilder()).append("Locking: ").append(tnGroup.useLocksets ? "using " : !tnGroup.isDynamicLock || !tnGroup.useDynamicLock ? "Static on " : "Dynamic on ").append(tnGroup.useLocksets ? "locksets" : tnGroup.lockObject != null ? tnGroup.lockObject.toString() : "null").toString());
            logger.debug("\n[transaction-groups]      : ");
            Iterator tnIt = AllTransactions.iterator();
            do
            {
                if(!tnIt.hasNext())
                    break;
                CriticalSection tn = (CriticalSection)tnIt.next();
                if(tn.setNumber == group + 1)
                    logger.debug((new StringBuilder()).append("").append(tn.name).append(" ").toString());
            } while(true);
            logger.debug((new StringBuilder()).append("\n[transaction-groups] ").append(tnGroup.rwSet.toString().replaceAll("\\[", "     : [").replaceAll("\n", "\n[transaction-groups] ")).toString());
        }

        logger.debug("Erasing \n[transaction-groups]      : ");
        Iterator tnIt = AllTransactions.iterator();
        do
        {
            if(!tnIt.hasNext())
                break;
            CriticalSection tn = (CriticalSection)tnIt.next();
            if(tn.setNumber == -1)
                logger.debug((new StringBuilder()).append("").append(tn.name).append(" ").toString());
        } while(true);
        logger.debug("\n[transaction-groups] ");
    }

    public CriticalSectionInterferenceGraph getInterferenceGraph()
    {
        return interferenceGraph;
    }

    public DirectedGraph getDeadlockGraph()
    {
        return deadlockGraph;
    }

    public List getCriticalSections()
    {
        return criticalSections;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/LockAllocator);
    List criticalSections;
    CriticalSectionInterferenceGraph interferenceGraph;
    DirectedGraph deadlockGraph;
    boolean optionOneGlobalLock;
    boolean optionStaticLocks;
    boolean optionUseLocksets;
    boolean optionLeaveOriginalLocks;
    boolean optionIncludeEmptyPossibleEdges;
    boolean optionAvoidDeadlock;
    boolean optionOpenNesting;
    boolean optionDoMHP;
    boolean optionDoTLO;
    boolean optionOnFlyTLO;
    boolean optionPrintMhpSummary;
    boolean optionPrintGraph;
    boolean optionPrintTable;
    boolean optionPrintDebug;

}
