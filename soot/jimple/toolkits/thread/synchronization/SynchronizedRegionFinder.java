// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedRegionFinder.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JNopStmt;
import soot.jimple.toolkits.pointer.*;
import soot.jimple.toolkits.thread.ThreadLocalObjectsAnalysis;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSectionAwareSideEffectAnalysis, CriticalSection, SynchronizedRegionFlowPair

public class SynchronizedRegionFinder extends ForwardFlowAnalysis
{

    SynchronizedRegionFinder(UnitGraph graph, Body b, boolean optionPrintDebug, boolean optionOpenNesting, ThreadLocalObjectsAnalysis tlo)
    {
        super(graph);
        emptySet = new ArraySparseSet();
        this.optionPrintDebug = false;
        this.optionOpenNesting = true;
        this.optionPrintDebug = optionPrintDebug;
        this.optionOpenNesting = optionOpenNesting;
        body = b;
        units = b.getUnits();
        method = body.getMethod();
        if(graph instanceof ExceptionalUnitGraph)
            egraph = (ExceptionalUnitGraph)graph;
        else
            egraph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
        slu = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(egraph);
        if(G.v().Union_factory == null)
            G.v().Union_factory = new UnionFactory() {

                public Union newUnion()
                {
                    return FullObjectSet.v();
                }

                final SynchronizedRegionFinder this$0;

            
            {
                this.this$0 = SynchronizedRegionFinder.this;
                super();
            }
            }
;
        tasea = new CriticalSectionAwareSideEffectAnalysis(Scene.v().getPointsToAnalysis(), Scene.v().getCallGraph(), null, tlo);
        prepUnits = new ArrayList();
        methodTn = null;
        if(method.isSynchronized())
        {
            methodTn = new CriticalSection(true, method, 1);
            methodTn.beginning = ((JimpleBody)body).getFirstNonIdentityStmt();
        }
        doAnalysis();
        if(method.isSynchronized() && methodTn != null)
        {
            Stmt tail;
            for(Iterator tailIt = graph.getTails().iterator(); tailIt.hasNext(); methodTn.earlyEnds.add(new Pair(tail, null)))
                tail = (Stmt)tailIt.next();

        }
    }

    protected FlowSet newInitialFlow()
    {
        FlowSet ret = emptySet.clone();
        if(method.isSynchronized() && methodTn != null)
            ret.add(new SynchronizedRegionFlowPair(methodTn, true));
        return ret;
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        Stmt stmt = (Stmt)unit;
        copy(in, out);
        if(unit instanceof AssignStmt)
        {
            boolean isPrep = true;
            Iterator uses = slu.getUsesOf(unit).iterator();
            if(!uses.hasNext())
                isPrep = false;
            do
            {
                if(!uses.hasNext())
                    break;
                UnitValueBoxPair use = (UnitValueBoxPair)uses.next();
                Unit useStmt = use.getUnit();
                if((useStmt instanceof EnterMonitorStmt) || (useStmt instanceof ExitMonitorStmt))
                    continue;
                isPrep = false;
                break;
            } while(true);
            if(isPrep)
            {
                prepUnits.add(unit);
                if(optionPrintDebug)
                    logger.debug((new StringBuilder()).append("prep: ").append(unit.toString()).toString());
                return;
            }
        }
        boolean addSelf = unit instanceof EnterMonitorStmt;
        int nestLevel = 0;
        Iterator outIt0 = out.iterator();
        do
        {
            if(!outIt0.hasNext())
                break;
            SynchronizedRegionFlowPair srfp = (SynchronizedRegionFlowPair)outIt0.next();
            if(srfp.tn.nestLevel > nestLevel && srfp.inside)
                nestLevel = srfp.tn.nestLevel;
        } while(true);
        RWSet stmtRead = null;
        RWSet stmtWrite = null;
        Iterator outIt = out.iterator();
        boolean printed = false;
        do
        {
            if(!outIt.hasNext())
                break;
            SynchronizedRegionFlowPair srfp = (SynchronizedRegionFlowPair)outIt.next();
            CriticalSection tn = srfp.tn;
            if(tn.entermonitor == stmt)
            {
                srfp.inside = true;
                addSelf = false;
            }
            if(srfp.inside && (tn.nestLevel == nestLevel || !optionOpenNesting))
            {
                printed = true;
                if(!tn.units.contains(unit))
                    tn.units.add(unit);
                if(stmt.containsInvokeExpr())
                {
                    String InvokeSig = stmt.getInvokeExpr().getMethod().getSubSignature();
                    if((InvokeSig.equals("void notify()") || InvokeSig.equals("void notifyAll()")) && tn.nestLevel == nestLevel)
                    {
                        if(!tn.notifys.contains(unit))
                            tn.notifys.add(unit);
                        if(optionPrintDebug)
                            logger.debug("{x,x} ");
                    } else
                    if((InvokeSig.equals("void wait()") || InvokeSig.equals("void wait(long)") || InvokeSig.equals("void wait(long,int)")) && tn.nestLevel == nestLevel)
                    {
                        if(!tn.waits.contains(unit))
                            tn.waits.add(unit);
                        if(optionPrintDebug)
                            logger.debug("{x,x} ");
                    }
                    if(!tn.invokes.contains(unit))
                    {
                        tn.invokes.add(unit);
                        if(optionPrintDebug)
                        {
                            stmtRead = tasea.readSet(tn.method, stmt, tn, new HashSet());
                            stmtWrite = tasea.writeSet(tn.method, stmt, tn, new HashSet());
                            logger.debug("{");
                            if(stmtRead != null)
                                logger.debug((new StringBuilder()).append("").append((stmtRead.getGlobals() == null ? 0 : stmtRead.getGlobals().size()) + (stmtRead.getFields() == null ? 0 : stmtRead.getFields().size())).toString());
                            else
                                logger.debug("0");
                            logger.debug(",");
                            if(stmtWrite != null)
                                logger.debug((new StringBuilder()).append("").append((stmtWrite.getGlobals() == null ? 0 : stmtWrite.getGlobals().size()) + (stmtWrite.getFields() == null ? 0 : stmtWrite.getFields().size())).toString());
                            else
                                logger.debug("0");
                            logger.debug("} ");
                        }
                    }
                } else
                if((unit instanceof ExitMonitorStmt) && tn.nestLevel == nestLevel)
                {
                    srfp.inside = false;
                    Stmt nextUnit = stmt;
                    do
                        nextUnit = (Stmt)units.getSuccOf(nextUnit);
                    while(nextUnit instanceof JNopStmt);
                    if((nextUnit instanceof ReturnStmt) || (nextUnit instanceof ReturnVoidStmt) || (nextUnit instanceof ExitMonitorStmt))
                        tn.earlyEnds.add(new Pair(nextUnit, stmt));
                    else
                    if(nextUnit instanceof GotoStmt)
                    {
                        tn.end = new Pair(nextUnit, stmt);
                        tn.after = (Stmt)((GotoStmt)nextUnit).getTarget();
                    } else
                    if(nextUnit instanceof ThrowStmt)
                        tn.exceptionalEnd = new Pair(nextUnit, stmt);
                    else
                        throw new RuntimeException("Unknown bytecode pattern: exitmonitor not followed by return, exitmonitor, goto, or throw");
                    if(optionPrintDebug)
                        logger.debug("[0,0] ");
                } else
                {
                    HashSet uses = new HashSet();
                    stmtRead = tasea.readSet(method, stmt, tn, uses);
                    stmtWrite = tasea.writeSet(method, stmt, tn, uses);
                    tn.read.union(stmtRead);
                    tn.write.union(stmtWrite);
                    if(optionPrintDebug)
                    {
                        logger.debug("[");
                        if(stmtRead != null)
                            logger.debug((new StringBuilder()).append("").append((stmtRead.getGlobals() == null ? 0 : stmtRead.getGlobals().size()) + (stmtRead.getFields() == null ? 0 : stmtRead.getFields().size())).toString());
                        else
                            logger.debug("0");
                        logger.debug(",");
                        if(stmtWrite != null)
                            logger.debug((new StringBuilder()).append("").append((stmtWrite.getGlobals() == null ? 0 : stmtWrite.getGlobals().size()) + (stmtWrite.getFields() == null ? 0 : stmtWrite.getFields().size())).toString());
                        else
                            logger.debug("0");
                        logger.debug("] ");
                    }
                }
            }
        } while(true);
        if(optionPrintDebug)
        {
            if(!printed)
                logger.debug("[0,0] ");
            logger.debug((new StringBuilder()).append("").append(unit.toString()).toString());
            if(stmt.containsInvokeExpr() && stmt.getInvokeExpr().getMethod().getDeclaringClass().toString().startsWith("java.") && stmtRead != null && stmtWrite != null && stmtRead.size() < 25 && stmtWrite.size() < 25)
            {
                logger.debug("        Read/Write Set for LibInvoke:");
                logger.debug((new StringBuilder()).append("Read Set:(").append(stmtRead.size()).append(")").append(stmtRead.toString().replaceAll("\n", "\n        ")).toString());
                logger.debug((new StringBuilder()).append("Write Set:(").append(stmtWrite.size()).append(")").append(stmtWrite.toString().replaceAll("\n", "\n        ")).toString());
            }
        }
        if(addSelf)
        {
            CriticalSection newTn = new CriticalSection(false, method, nestLevel + 1);
            newTn.entermonitor = stmt;
            newTn.beginning = (Stmt)units.getSuccOf(stmt);
            if(stmt instanceof EnterMonitorStmt)
                newTn.origLock = ((EnterMonitorStmt)stmt).getOp();
            if(optionPrintDebug)
                logger.debug((new StringBuilder()).append("Transaction found in method: ").append(newTn.method.toString()).toString());
            out.add(new SynchronizedRegionFlowPair(newTn, true));
            for(Iterator prepUnitsIt = prepUnits.iterator(); prepUnitsIt.hasNext();)
            {
                Unit prepUnit = (Unit)prepUnitsIt.next();
                Iterator uses = slu.getUsesOf(prepUnit).iterator();
                while(uses.hasNext()) 
                {
                    UnitValueBoxPair use = (UnitValueBoxPair)uses.next();
                    if(use.getUnit() == unit)
                        newTn.prepStmt = (Stmt)prepUnit;
                }
            }

        }
    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.union(inSet2, outSet);
    }

    protected void copy(FlowSet sourceSet, FlowSet destSet)
    {
        destSet.clear();
        SynchronizedRegionFlowPair tfp;
        for(Iterator it = sourceSet.iterator(); it.hasNext(); destSet.add(tfp.clone()))
            tfp = (SynchronizedRegionFlowPair)it.next();

    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/SynchronizedRegionFinder);
    FlowSet emptySet;
    Map unitToGenerateSet;
    Body body;
    Chain units;
    SootMethod method;
    ExceptionalUnitGraph egraph;
    LocalUses slu;
    CriticalSectionAwareSideEffectAnalysis tasea;
    List prepUnits;
    CriticalSection methodTn;
    public boolean optionPrintDebug;
    public boolean optionOpenNesting;

}
