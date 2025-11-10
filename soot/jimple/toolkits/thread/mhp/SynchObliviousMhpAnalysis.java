// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchObliviousMhpAnalysis.java

package soot.jimple.toolkits.thread.mhp;

import heros.util.SootThreadGroup;
import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.spark.ondemand.DemandCSPointsTo;
import soot.jimple.spark.pag.PAG;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.jimple.toolkits.thread.AbstractRuntimeThread;
import soot.jimple.toolkits.thread.mhp.findobject.AllocNodesFinder;
import soot.jimple.toolkits.thread.mhp.findobject.MultiRunStatementsFinder;
import soot.jimple.toolkits.thread.mhp.pegcallgraph.PegCallGraph;
import soot.options.SparkOptions;
import soot.toolkits.graph.CompleteUnitGraph;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            StartJoinFinder, MhpTester

public class SynchObliviousMhpAnalysis
    implements MhpTester, Runnable
{

    public SynchObliviousMhpAnalysis()
    {
        optionThreaded = false;
        threadList = new ArrayList();
        optionPrintDebug = false;
        self = null;
        buildThreadList();
    }

    protected void buildThreadList()
    {
        if(optionThreaded)
        {
            if(self != null)
                return;
            self = new Thread(new SootThreadGroup(), this);
            self.start();
        } else
        {
            run();
        }
    }

    public void run()
    {
        SootMethod mainMethod = Scene.v().getMainClass().getMethodByName("main");
        PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
        if(pta instanceof DemandCSPointsTo)
        {
            DemandCSPointsTo demandCSPointsTo = (DemandCSPointsTo)pta;
            pta = demandCSPointsTo.getPAG();
        }
        if(!(pta instanceof PAG))
            throw new RuntimeException("You must use Spark for points-to analysis when computing MHP information!");
        PAG pag = (PAG)pta;
        SparkOptions so = pag.getOpts();
        if(so.rta())
            throw new RuntimeException("MHP cannot be calculated using RTA due to incomplete call graph");
        CallGraph callGraph = Scene.v().getCallGraph();
        PegCallGraph pecg = new PegCallGraph(callGraph);
        AllocNodesFinder anf = new AllocNodesFinder(pecg, callGraph, (PAG)pta);
        Set multiRunAllocNodes = anf.getMultiRunAllocNodes();
        Set multiCalledMethods = anf.getMultiCalledMethods();
        StartJoinFinder sjf = new StartJoinFinder(callGraph, (PAG)pta);
        Map startToAllocNodes = sjf.getStartToAllocNodes();
        Map startToRunMethods = sjf.getStartToRunMethods();
        Map startToContainingMethod = sjf.getStartToContainingMethod();
        Map startToJoin = sjf.getStartToJoin();
        List runAtOnceCandidates = new ArrayList();
        Iterator threadIt = startToRunMethods.entrySet().iterator();
        for(int threadNum = 0; threadIt.hasNext(); threadNum++)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)threadIt.next();
            Stmt startStmt = (Stmt)e.getKey();
            List runMethods = (List)e.getValue();
            List threadAllocNodes = (List)startToAllocNodes.get(e.getKey());
            AbstractRuntimeThread thread = new AbstractRuntimeThread();
            thread.setStartStmt(startStmt);
            Iterator runMethodsIt = runMethods.iterator();
            do
            {
                if(!runMethodsIt.hasNext())
                    break;
                SootMethod method = (SootMethod)runMethodsIt.next();
                if(!thread.containsMethod(method))
                {
                    thread.addMethod(method);
                    thread.addRunMethod(method);
                }
            } while(true);
label0:
            for(int methodNum = 0; methodNum < thread.methodCount(); methodNum++)
            {
                Iterator succMethodsIt = pecg.getSuccsOf(thread.getMethod(methodNum)).iterator();
                do
                {
                    if(!succMethodsIt.hasNext())
                        continue label0;
                    SootMethod method = (SootMethod)succMethodsIt.next();
                    boolean ignoremethod = true;
                    Iterator edgeInIt = callGraph.edgesInto(method);
                    do
                    {
                        if(!edgeInIt.hasNext())
                            break;
                        Edge edge = (Edge)edgeInIt.next();
                        if(edge.kind() != Kind.THREAD && edge.kind() != Kind.EXECUTOR && edge.kind() != Kind.ASYNCTASK && thread.containsMethod(edge.src()))
                            ignoremethod = false;
                    } while(true);
                    if(!ignoremethod && !thread.containsMethod(method))
                        thread.addMethod(method);
                } while(true);
            }

            threadList.add(thread);
            if(optionPrintDebug)
                System.out.println(thread.toString());
            boolean mayStartMultipleThreadObjects = threadAllocNodes.size() > 1 || so.types_for_sites();
            if(!mayStartMultipleThreadObjects && multiRunAllocNodes.contains(threadAllocNodes.iterator().next()))
                mayStartMultipleThreadObjects = true;
            if(mayStartMultipleThreadObjects)
                thread.setStartStmtHasMultipleReachingObjects();
            SootMethod startStmtMethod = (SootMethod)startToContainingMethod.get(startStmt);
            thread.setStartStmtMethod(startStmtMethod);
            boolean mayBeRunMultipleTimes = multiCalledMethods.contains(startStmtMethod);
            if(!mayBeRunMultipleTimes)
            {
                soot.toolkits.graph.UnitGraph graph = new CompleteUnitGraph(startStmtMethod.getActiveBody());
                MultiRunStatementsFinder finder = new MultiRunStatementsFinder(graph, startStmtMethod, multiCalledMethods, callGraph);
                FlowSet multiRunStatements = finder.getMultiRunStatements();
                if(multiRunStatements.contains(startStmt))
                    mayBeRunMultipleTimes = true;
            }
            if(mayBeRunMultipleTimes)
                thread.setStartStmtMayBeRunMultipleTimes();
            if(mayBeRunMultipleTimes && startToJoin.containsKey(startStmt))
            {
                thread.setJoinStmt((Stmt)startToJoin.get(startStmt));
                mayBeRunMultipleTimes = false;
                int methodNum = 0;
                List containingMethodCalls = new ArrayList();
                containingMethodCalls.add(startStmtMethod);
label1:
                for(; methodNum < containingMethodCalls.size(); methodNum++)
                {
                    Iterator succMethodsIt = pecg.getSuccsOf(containingMethodCalls.get(methodNum)).iterator();
                    do
                    {
                        SootMethod method;
                        do
                        {
                            if(!succMethodsIt.hasNext())
                                continue label1;
                            method = (SootMethod)succMethodsIt.next();
                            if(method == startStmtMethod)
                            {
                                mayBeRunMultipleTimes = true;
                                thread.setStartMethodIsReentrant();
                                thread.setRunsMany();
                                continue label1;
                            }
                        } while(containingMethodCalls.contains(method));
                        containingMethodCalls.add(method);
                    } while(true);
                }

                if(!mayBeRunMultipleTimes)
                    runAtOnceCandidates.add(thread);
            }
            if(optionPrintDebug)
                System.out.println((new StringBuilder()).append("Start Stmt ").append(startStmt.toString()).append(" mayStartMultipleThreadObjects=").append(mayStartMultipleThreadObjects).append(" mayBeRunMultipleTimes=").append(mayBeRunMultipleTimes).toString());
            if(mayStartMultipleThreadObjects && mayBeRunMultipleTimes)
            {
                threadList.add(thread);
                thread.setRunsMany();
                if(optionPrintDebug)
                    System.out.println(thread.toString());
            } else
            {
                thread.setRunsOnce();
            }
        }

        AbstractRuntimeThread mainThread = new AbstractRuntimeThread();
        threadList.add(mainThread);
        mainThread.setRunsOnce();
        mainThread.addMethod(mainMethod);
        mainThread.addRunMethod(mainMethod);
        mainThread.setIsMainThread();
label2:
        for(int methodNum = 0; methodNum < mainThread.methodCount(); methodNum++)
        {
            Iterator succMethodsIt = pecg.getSuccsOf(mainThread.getMethod(methodNum)).iterator();
            do
            {
                if(!succMethodsIt.hasNext())
                    continue label2;
                SootMethod method = (SootMethod)succMethodsIt.next();
                boolean ignoremethod = true;
                Iterator edgeInIt = callGraph.edgesInto(method);
                do
                {
                    if(!edgeInIt.hasNext())
                        break;
                    if(((Edge)edgeInIt.next()).kind() != Kind.THREAD)
                        ignoremethod = false;
                } while(true);
                if(!ignoremethod && !mainThread.containsMethod(method))
                    mainThread.addMethod(method);
            } while(true);
        }

        if(optionPrintDebug)
            logger.debug((new StringBuilder()).append("").append(mainThread.toString()).toString());
        for(boolean addedNew = true; addedNew;)
        {
            addedNew = false;
            ListIterator it = runAtOnceCandidates.listIterator();
            while(it.hasNext()) 
            {
                AbstractRuntimeThread someThread = (AbstractRuntimeThread)it.next();
                SootMethod someStartMethod = someThread.getStartStmtMethod();
                if(mayHappenInParallelInternal(someStartMethod, someStartMethod))
                {
                    threadList.add(someThread);
                    someThread.setStartMethodMayHappenInParallel();
                    someThread.setRunsMany();
                    it.remove();
                    if(optionPrintDebug)
                        logger.debug((new StringBuilder()).append("").append(someThread.toString()).toString());
                    addedNew = true;
                }
            }
        }

        AbstractRuntimeThread someThread;
        for(Iterator it = runAtOnceCandidates.iterator(); it.hasNext(); someThread.setRunsOneAtATime())
            someThread = (AbstractRuntimeThread)it.next();

    }

    public boolean mayHappenInParallel(SootMethod m1, Unit u1, SootMethod m2, Unit u2)
    {
        if(optionThreaded)
        {
            if(self == null)
                return true;
            logger.debug("[mhp] waiting for analysis thread to finish");
            try
            {
                self.join();
            }
            catch(InterruptedException ie)
            {
                return true;
            }
        }
        return mayHappenInParallelInternal(m1, m2);
    }

    public boolean mayHappenInParallel(SootMethod m1, SootMethod m2)
    {
        if(optionThreaded)
        {
            if(self == null)
                return true;
            logger.debug("[mhp] waiting for thread to finish");
            try
            {
                self.join();
            }
            catch(InterruptedException ie)
            {
                return true;
            }
        }
        return mayHappenInParallelInternal(m1, m2);
    }

    private boolean mayHappenInParallelInternal(SootMethod m1, SootMethod m2)
    {
        if(threadList == null)
            return true;
        int size = threadList.size();
label0:
        for(int i = 0; i < size; i++)
        {
            if(!((AbstractRuntimeThread)threadList.get(i)).containsMethod(m1))
                continue;
            int j = 0;
            do
            {
                if(j >= size)
                    continue label0;
                if(((AbstractRuntimeThread)threadList.get(j)).containsMethod(m2) && i != j)
                    return true;
                j++;
            } while(true);
        }

        return false;
    }

    public void printMhpSummary()
    {
        if(optionThreaded)
        {
            if(self == null)
                return;
            logger.debug("[mhp] waiting for thread to finish");
            try
            {
                self.join();
            }
            catch(InterruptedException ie)
            {
                return;
            }
        }
        List threads = new ArrayList();
        int size = threadList.size();
        logger.debug("[mhp]");
        for(int i = 0; i < size; i++)
        {
            if(!threads.contains(threadList.get(i)))
            {
                logger.debug((new StringBuilder()).append("[mhp] ").append(((AbstractRuntimeThread)threadList.get(i)).toString().replaceAll("\n", "\n[mhp] ").replaceAll(">,", ">\n[mhp]  ")).toString());
                logger.debug("[mhp]");
            }
            threads.add(threadList.get(i));
        }

    }

    public List getThreadClassList()
    {
        if(optionThreaded)
        {
            if(self == null)
                return null;
            logger.debug("[mhp] waiting for thread to finish");
            try
            {
                self.join();
            }
            catch(InterruptedException ie)
            {
                return null;
            }
        }
        if(threadList == null)
            return null;
        List threadClasses = new ArrayList();
        int size = threadList.size();
label0:
        for(int i = 0; i < size; i++)
        {
            AbstractRuntimeThread thread = (AbstractRuntimeThread)threadList.get(i);
            Iterator threadRunMethodIt = thread.getRunMethods().iterator();
            do
            {
                if(!threadRunMethodIt.hasNext())
                    continue label0;
                SootClass threadClass = ((SootMethod)threadRunMethodIt.next()).getDeclaringClass();
                if(!threadClasses.contains(threadClass) && threadClass.isApplicationClass())
                    threadClasses.add(threadClass);
            } while(true);
        }

        return threadClasses;
    }

    public List getThreads()
    {
        if(optionThreaded)
        {
            if(self == null)
                return null;
            logger.debug("[mhp] waiting for thread to finish");
            try
            {
                self.join();
            }
            catch(InterruptedException ie)
            {
                return null;
            }
        }
        if(threadList == null)
            return null;
        List threads = new ArrayList();
        int size = threadList.size();
        for(int i = 0; i < size; i++)
            if(!threads.contains(threadList.get(i)))
                threads.add(threadList.get(i));

        return threads;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/mhp/SynchObliviousMhpAnalysis);
    List threadList;
    boolean optionPrintDebug;
    boolean optionThreaded;
    Thread self;

}
