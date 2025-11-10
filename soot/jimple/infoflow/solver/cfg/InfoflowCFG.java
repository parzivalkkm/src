// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowCFG.java

package soot.jimple.infoflow.solver.cfg;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.jimple.toolkits.ide.icfg.JimpleBasedInterproceduralCFG;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.infoflow.solver.cfg:
//            IInfoflowCFG

public class InfoflowCFG
    implements IInfoflowCFG
{
    private static final class StaticFieldUse extends Enum
    {

        public static StaticFieldUse[] values()
        {
            return (StaticFieldUse[])$VALUES.clone();
        }

        public static StaticFieldUse valueOf(String name)
        {
            return (StaticFieldUse)Enum.valueOf(soot/jimple/infoflow/solver/cfg/InfoflowCFG$StaticFieldUse, name);
        }

        public static final StaticFieldUse Unknown;
        public static final StaticFieldUse Unused;
        public static final StaticFieldUse Read;
        public static final StaticFieldUse Write;
        public static final StaticFieldUse ReadWrite;
        private static final StaticFieldUse $VALUES[];

        static 
        {
            Unknown = new StaticFieldUse("Unknown", 0);
            Unused = new StaticFieldUse("Unused", 1);
            Read = new StaticFieldUse("Read", 2);
            Write = new StaticFieldUse("Write", 3);
            ReadWrite = new StaticFieldUse("ReadWrite", 4);
            $VALUES = (new StaticFieldUse[] {
                Unknown, Unused, Read, Write, ReadWrite
            });
        }

        private StaticFieldUse(String s, int i)
        {
            super(s, i);
        }
    }


    public InfoflowCFG()
    {
        this(((BiDiInterproceduralCFG) (new JimpleBasedInterproceduralCFG(true, true))));
    }

    public InfoflowCFG(BiDiInterproceduralCFG delegate)
    {
        staticFieldUses = new ConcurrentHashMap();
        methodSideEffects = new ConcurrentHashMap();
        unitToPostdominator = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public IInfoflowCFG.UnitContainer load(Unit unit)
                throws Exception
            {
                SootMethod method = getMethodOf(unit);
                DirectedGraph graph = _flddelegate.getOrCreateUnitGraph(method);
                MHGPostDominatorsFinder postdominatorFinder = new MHGPostDominatorsFinder(graph);
                Unit postdom = (Unit)postdominatorFinder.getImmediateDominator(unit);
                if(postdom == null)
                    return new IInfoflowCFG.UnitContainer(method);
                else
                    return new IInfoflowCFG.UnitContainer(postdom);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((Unit)obj);
            }

            final InfoflowCFG this$0;

            
            {
                this.this$0 = InfoflowCFG.this;
                super();
            }
        }
);
        methodToUsedLocals = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Local[] load(SootMethod method)
                throws Exception
            {
                List lcs;
                Iterator iterator;
                if(!method.isConcrete() || !method.hasActiveBody())
                    return new Local[0];
                lcs = new ArrayList(method.getParameterCount() + (method.isStatic() ? 0 : 1));
                iterator = method.getActiveBody().getUnits().iterator();
_L2:
                Iterator iterator1;
                ValueBox vb;
                int i;
                if(iterator.hasNext())
                {
                    Unit u = (Unit)iterator.next();
                    iterator1 = u.getUseBoxes().iterator();
                } else
                {
                    if(!method.isStatic())
                        lcs.add(method.getActiveBody().getThisLocal());
                    return (Local[])lcs.toArray(new Local[lcs.size()]);
                }
_L3:
                if(!iterator1.hasNext()) goto _L2; else goto _L1
_L1:
                vb = (ValueBox)iterator1.next();
                i = 0;
_L4:
                if(i < method.getParameterCount())
                {
label0:
                    {
                        if(method.getActiveBody().getParameterLocal(i) != vb.getValue())
                            break label0;
                        lcs.add((Local)vb.getValue());
                    }
                }
                  goto _L3
                  goto _L2
                i++;
                  goto _L4
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final InfoflowCFG this$0;

            
            {
                this.this$0 = InfoflowCFG.this;
                super();
            }
        }
);
        methodToWrittenLocals = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Local[] load(SootMethod method)
                throws Exception
            {
                if(!method.isConcrete() || !method.hasActiveBody())
                    return new Local[0];
                List lcs = new ArrayList(method.getActiveBody().getLocalCount());
                Iterator iterator = method.getActiveBody().getUnits().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Unit u = (Unit)iterator.next();
                    if(u instanceof AssignStmt)
                    {
                        AssignStmt assignStmt = (AssignStmt)u;
                        if(assignStmt.getLeftOp() instanceof Local)
                            lcs.add((Local)assignStmt.getLeftOp());
                    }
                } while(true);
                return (Local[])lcs.toArray(new Local[lcs.size()]);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final InfoflowCFG this$0;

            
            {
                this.this$0 = InfoflowCFG.this;
                super();
            }
        }
);
        _flddelegate = delegate;
    }

    public IInfoflowCFG.UnitContainer getPostdominatorOf(Unit u)
    {
        return (IInfoflowCFG.UnitContainer)unitToPostdominator.getUnchecked(u);
    }

    public SootMethod getMethodOf(Unit u)
    {
        return (SootMethod)_flddelegate.getMethodOf(u);
    }

    public List getSuccsOf(Unit u)
    {
        return _flddelegate.getSuccsOf(u);
    }

    public boolean isExitStmt(Unit u)
    {
        return _flddelegate.isExitStmt(u);
    }

    public boolean isStartPoint(Unit u)
    {
        return _flddelegate.isStartPoint(u);
    }

    public boolean isFallThroughSuccessor(Unit u, Unit succ)
    {
        return _flddelegate.isFallThroughSuccessor(u, succ);
    }

    public boolean isBranchTarget(Unit u, Unit succ)
    {
        return _flddelegate.isBranchTarget(u, succ);
    }

    public Collection getStartPointsOf(SootMethod m)
    {
        return _flddelegate.getStartPointsOf(m);
    }

    public boolean isCallStmt(Unit u)
    {
        return _flddelegate.isCallStmt(u);
    }

    public Set allNonCallStartNodes()
    {
        return _flddelegate.allNonCallStartNodes();
    }

    public Collection getCalleesOfCallAt(Unit u)
    {
        return _flddelegate.getCalleesOfCallAt(u);
    }

    public Collection getCallersOf(SootMethod m)
    {
        return _flddelegate.getCallersOf(m);
    }

    public Collection getReturnSitesOfCallAt(Unit u)
    {
        return _flddelegate.getReturnSitesOfCallAt(u);
    }

    public Set getCallsFromWithin(SootMethod m)
    {
        return _flddelegate.getCallsFromWithin(m);
    }

    public List getPredsOf(Unit u)
    {
        return _flddelegate.getPredsOf(u);
    }

    public Collection getEndPointsOf(SootMethod m)
    {
        return _flddelegate.getEndPointsOf(m);
    }

    public List getPredsOfCallAt(Unit u)
    {
        return _flddelegate.getPredsOf(u);
    }

    public Set allNonCallEndNodes()
    {
        return _flddelegate.allNonCallEndNodes();
    }

    public DirectedGraph getOrCreateUnitGraph(SootMethod m)
    {
        return _flddelegate.getOrCreateUnitGraph(m);
    }

    public List getParameterRefs(SootMethod m)
    {
        return _flddelegate.getParameterRefs(m);
    }

    public boolean isReturnSite(Unit n)
    {
        return _flddelegate.isReturnSite(n);
    }

    public boolean isStaticFieldRead(SootMethod method, SootField variable)
    {
        StaticFieldUse use = checkStaticFieldUsed(method, variable);
        return use == StaticFieldUse.Read || use == StaticFieldUse.ReadWrite || use == StaticFieldUse.Unknown;
    }

    public boolean isStaticFieldUsed(SootMethod method, SootField variable)
    {
        StaticFieldUse use = checkStaticFieldUsed(method, variable);
        return use == StaticFieldUse.Write || use == StaticFieldUse.ReadWrite || use == StaticFieldUse.Unknown;
    }

    protected synchronized StaticFieldUse checkStaticFieldUsed(SootMethod smethod, SootField variable)
    {
        if(!smethod.isConcrete() || !smethod.hasActiveBody())
            return StaticFieldUse.Unused;
        List workList = new ArrayList();
        workList.add(smethod);
        Map tempUses = new HashMap();
        int processedMethods = 0;
        do
        {
            if(workList.isEmpty())
                break;
            SootMethod method = (SootMethod)workList.remove(workList.size() - 1);
            processedMethods++;
            if(!method.hasActiveBody())
                continue;
            if(processedMethods > 50)
                return StaticFieldUse.Unknown;
            boolean hasInvocation = false;
            boolean reads = false;
            boolean writes = false;
            Map entry = (Map)staticFieldUses.get(method);
            if(entry != null)
            {
                StaticFieldUse b = (StaticFieldUse)entry.get(variable);
                if(b != null && b != StaticFieldUse.Unknown)
                {
                    tempUses.put(method, b);
                    continue;
                }
            }
            StaticFieldUse oldUse = (StaticFieldUse)tempUses.get(method);
            for(Iterator iterator1 = method.getActiveBody().getUnits().iterator(); iterator1.hasNext();)
            {
                Unit u = (Unit)iterator1.next();
                if(u instanceof AssignStmt)
                {
                    AssignStmt assign = (AssignStmt)u;
                    if(assign.getLeftOp() instanceof StaticFieldRef)
                    {
                        SootField sf = ((StaticFieldRef)assign.getLeftOp()).getField();
                        registerStaticVariableUse(method, sf, StaticFieldUse.Write);
                        if(variable.equals(sf))
                            writes = true;
                    }
                    if(assign.getRightOp() instanceof StaticFieldRef)
                    {
                        SootField sf = ((StaticFieldRef)assign.getRightOp()).getField();
                        registerStaticVariableUse(method, sf, StaticFieldUse.Read);
                        if(variable.equals(sf))
                            reads = true;
                    }
                }
                if(((Stmt)u).containsInvokeExpr())
                {
                    Iterator edgeIt = Scene.v().getCallGraph().edgesOutOf(u);
                    while(edgeIt.hasNext()) 
                    {
                        Edge e = (Edge)edgeIt.next();
                        SootMethod callee = e.getTgt().method();
                        if(callee.isConcrete())
                        {
                            StaticFieldUse calleeUse = (StaticFieldUse)tempUses.get(callee);
                            if(calleeUse == null)
                            {
                                if(!hasInvocation)
                                    workList.add(method);
                                workList.add(callee);
                                hasInvocation = true;
                            } else
                            {
                                reads |= calleeUse == StaticFieldUse.Read || calleeUse == StaticFieldUse.ReadWrite;
                                writes |= calleeUse == StaticFieldUse.Write || calleeUse == StaticFieldUse.ReadWrite;
                            }
                        }
                    }
                }
            }

            StaticFieldUse fieldUse = StaticFieldUse.Unused;
            if(reads && writes)
                fieldUse = StaticFieldUse.ReadWrite;
            else
            if(reads)
                fieldUse = StaticFieldUse.Read;
            else
            if(writes)
                fieldUse = StaticFieldUse.Write;
            if(fieldUse != oldUse)
                tempUses.put(method, fieldUse);
        } while(true);
        java.util.Map.Entry tempEntry;
        for(Iterator iterator = tempUses.entrySet().iterator(); iterator.hasNext(); registerStaticVariableUse((SootMethod)tempEntry.getKey(), variable, (StaticFieldUse)tempEntry.getValue()))
            tempEntry = (java.util.Map.Entry)iterator.next();

        StaticFieldUse outerUse = (StaticFieldUse)tempUses.get(smethod);
        return outerUse != null ? outerUse : StaticFieldUse.Unknown;
    }

    protected void registerStaticVariableUse(SootMethod method, SootField variable, StaticFieldUse fieldUse)
    {
        Map entry;
label0:
        {
            entry = (Map)staticFieldUses.get(method);
            synchronized(staticFieldUses)
            {
                if(entry != null)
                    break label0;
                entry = new ConcurrentHashMap();
                staticFieldUses.put(method, entry);
                entry.put(variable, fieldUse);
            }
            return;
        }
        StaticFieldUse oldUse;
        oldUse = (StaticFieldUse)entry.get(variable);
        if(oldUse != null)
            break MISSING_BLOCK_LABEL_96;
        entry.put(variable, fieldUse);
        map;
        JVM INSTR monitorexit ;
        return;
        map;
        JVM INSTR monitorexit ;
          goto _L1
        exception;
        throw exception;
_L1:
        static class _cls4
        {

            static final int $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse = new int[StaticFieldUse.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[StaticFieldUse.Unknown.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[StaticFieldUse.Unused.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[StaticFieldUse.ReadWrite.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[StaticFieldUse.Read.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$solver$cfg$InfoflowCFG$StaticFieldUse[StaticFieldUse.Write.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        StaticFieldUse newUse;
        switch(_cls4..SwitchMap.soot.jimple.infoflow.solver.cfg.InfoflowCFG.StaticFieldUse[oldUse.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            newUse = fieldUse;
            break;

        case 4: // '\004'
            newUse = fieldUse != StaticFieldUse.Read ? StaticFieldUse.ReadWrite : oldUse;
            break;

        case 5: // '\005'
            newUse = fieldUse != StaticFieldUse.Write ? StaticFieldUse.ReadWrite : oldUse;
            break;

        default:
            throw new RuntimeException("Invalid field use");
        }
        entry.put(variable, newUse);
        return;
    }

    public boolean hasSideEffects(SootMethod method)
    {
        return hasSideEffects(method, ((Set) (new HashSet())), 0);
    }

    protected boolean hasSideEffects(SootMethod method, Set runList, int depth)
    {
        if(!method.hasActiveBody())
            return false;
        if(!runList.add(method))
            return false;
        Boolean hasSideEffects = (Boolean)methodSideEffects.get(method);
        if(hasSideEffects != null)
            return hasSideEffects.booleanValue();
        if(depth > 25)
            return true;
        Iterator iterator = method.getActiveBody().getUnits().iterator();
label0:
        do
            if(iterator.hasNext())
            {
                Unit u = (Unit)iterator.next();
                if(u instanceof AssignStmt)
                {
                    AssignStmt assign = (AssignStmt)u;
                    if(assign.getLeftOp() instanceof FieldRef)
                    {
                        methodSideEffects.put(method, Boolean.valueOf(true));
                        return true;
                    }
                }
                if(!((Stmt)u).containsInvokeExpr())
                    continue;
                Iterator edgeIt = Scene.v().getCallGraph().edgesOutOf(u);
                Edge e;
                do
                {
                    if(!edgeIt.hasNext())
                        continue label0;
                    e = (Edge)edgeIt.next();
                } while(!hasSideEffects(e.getTgt().method(), runList, depth++));
                break;
            } else
            {
                methodSideEffects.put(method, Boolean.valueOf(false));
                return false;
            }
        while(true);
        return true;
    }

    public void notifyMethodChanged(SootMethod m)
    {
        if(_flddelegate instanceof JimpleBasedInterproceduralCFG)
            ((JimpleBasedInterproceduralCFG)_flddelegate).initializeUnitToOwner(m);
    }

    public boolean methodReadsValue(SootMethod m, Value v)
    {
        Local reads[] = (Local[])methodToUsedLocals.getUnchecked(m);
        if(reads != null)
        {
            Local alocal[] = reads;
            int i = alocal.length;
            for(int j = 0; j < i; j++)
            {
                Local l = alocal[j];
                if(l == v)
                    return true;
            }

        }
        return false;
    }

    public boolean methodWritesValue(SootMethod m, Value v)
    {
        Local writes[] = (Local[])methodToWrittenLocals.getUnchecked(m);
        if(writes != null)
        {
            Local alocal[] = writes;
            int i = alocal.length;
            for(int j = 0; j < i; j++)
            {
                Local l = alocal[j];
                if(l == v)
                    return true;
            }

        }
        return false;
    }

    public boolean isExceptionalEdgeBetween(Unit u1, Unit u2)
    {
        SootMethod m1 = getMethodOf(u1);
        SootMethod m2 = getMethodOf(u2);
        if(m1 != m2)
            throw new RuntimeException("Exceptional edges are only supported inside the same method");
        DirectedGraph ug1 = getOrCreateUnitGraph(m1);
        if(!(ug1 instanceof ExceptionalUnitGraph))
            return false;
        ExceptionalUnitGraph eug = (ExceptionalUnitGraph)ug1;
        if(!eug.getExceptionalSuccsOf(u1).contains(u2))
            return false;
        Collection dests = eug.getExceptionDests(u1);
        if(dests != null && !dests.isEmpty())
        {
            ThrowableSet ts = Scene.v().getDefaultThrowAnalysis().mightThrow(u1);
            if(ts != null)
            {
                boolean hasTraps = false;
                for(Iterator iterator = dests.iterator(); iterator.hasNext();)
                {
                    soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest dest = (soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest)iterator.next();
                    Trap trap = dest.getTrap();
                    if(trap != null)
                    {
                        hasTraps = true;
                        if(!ts.catchableAs(trap.getException().getType()))
                            return false;
                    }
                }

                if(!hasTraps)
                    return false;
            }
        }
        return true;
    }

    public boolean isReachable(Unit u)
    {
        return _flddelegate.isReachable(u);
    }

    public boolean isExecutorExecute(InvokeExpr ie, SootMethod dest)
    {
        if(ie == null || dest == null)
            return false;
        SootMethod ieMethod = ie.getMethod();
        if(!ieMethod.getName().equals("execute") && !ieMethod.getName().equals("doPrivileged"))
            return false;
        String ieSubSig = ieMethod.getSubSignature();
        String calleeSubSig = dest.getSubSignature();
        if(ieSubSig.equals("void execute(java.lang.Runnable)") && calleeSubSig.equals("void run()"))
            return true;
        if(dest.getName().equals("run") && dest.getParameterCount() == 0 && (dest.getReturnType() instanceof RefType))
        {
            if(ieSubSig.equals("java.lang.Object doPrivileged(java.security.PrivilegedAction)"))
                return true;
            if(ieSubSig.equals("java.lang.Object doPrivileged(java.security.PrivilegedAction,java.security.AccessControlContext)"))
                return true;
            if(ieSubSig.equals("java.lang.Object doPrivileged(java.security.PrivilegedExceptionAction)"))
                return true;
            if(ieSubSig.equals("java.lang.Object doPrivileged(java.security.PrivilegedExceptionAction,java.security.AccessControlContext)"))
                return true;
        }
        return false;
    }

    public Collection getOrdinaryCalleesOfCallAt(Unit u)
    {
        InvokeExpr iexpr = ((Stmt)u).getInvokeExpr();
        Collection originalCallees = getCalleesOfCallAt(u);
        List callees = new ArrayList(originalCallees.size());
        Iterator iterator = originalCallees.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator.next();
            if(!sm.isStaticInitializer() && !isExecutorExecute(iexpr, sm))
                callees.add(sm);
        } while(true);
        return callees;
    }

    public boolean isReflectiveCallSite(Unit u)
    {
        if(isCallStmt(u))
        {
            InvokeExpr iexpr = ((Stmt)u).getInvokeExpr();
            return isReflectiveCallSite(iexpr);
        } else
        {
            return false;
        }
    }

    public boolean isReflectiveCallSite(InvokeExpr iexpr)
    {
        if(iexpr instanceof VirtualInvokeExpr)
        {
            VirtualInvokeExpr viexpr = (VirtualInvokeExpr)iexpr;
            if((viexpr.getBase().getType() instanceof RefType) && ((RefType)viexpr.getBase().getType()).getSootClass().getName().equals("java.lang.reflect.Method") && viexpr.getMethod().getName().equals("invoke"))
                return true;
        }
        return false;
    }

    public void purge()
    {
        methodSideEffects.clear();
        staticFieldUses.clear();
        methodToUsedLocals.invalidateAll();
        methodToUsedLocals.cleanUp();
        methodToWrittenLocals.invalidateAll();
        methodToWrittenLocals.cleanUp();
        unitToPostdominator.invalidateAll();
        unitToPostdominator.cleanUp();
    }

    public volatile boolean isReachable(Object obj)
    {
        return isReachable((Unit)obj);
    }

    public volatile boolean isReturnSite(Object obj)
    {
        return isReturnSite((Unit)obj);
    }

    public volatile List getParameterRefs(Object obj)
    {
        return getParameterRefs((SootMethod)obj);
    }

    public volatile DirectedGraph getOrCreateUnitGraph(Object obj)
    {
        return getOrCreateUnitGraph((SootMethod)obj);
    }

    public volatile List getPredsOfCallAt(Object obj)
    {
        return getPredsOfCallAt((Unit)obj);
    }

    public volatile Collection getEndPointsOf(Object obj)
    {
        return getEndPointsOf((SootMethod)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((Unit)obj);
    }

    public volatile boolean isBranchTarget(Object obj, Object obj1)
    {
        return isBranchTarget((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isFallThroughSuccessor(Object obj, Object obj1)
    {
        return isFallThroughSuccessor((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isStartPoint(Object obj)
    {
        return isStartPoint((Unit)obj);
    }

    public volatile boolean isExitStmt(Object obj)
    {
        return isExitStmt((Unit)obj);
    }

    public volatile boolean isCallStmt(Object obj)
    {
        return isCallStmt((Unit)obj);
    }

    public volatile Collection getReturnSitesOfCallAt(Object obj)
    {
        return getReturnSitesOfCallAt((Unit)obj);
    }

    public volatile Collection getStartPointsOf(Object obj)
    {
        return getStartPointsOf((SootMethod)obj);
    }

    public volatile Set getCallsFromWithin(Object obj)
    {
        return getCallsFromWithin((SootMethod)obj);
    }

    public volatile Collection getCallersOf(Object obj)
    {
        return getCallersOf((SootMethod)obj);
    }

    public volatile Collection getCalleesOfCallAt(Object obj)
    {
        return getCalleesOfCallAt((Unit)obj);
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((Unit)obj);
    }

    public volatile Object getMethodOf(Object obj)
    {
        return getMethodOf((Unit)obj);
    }

    private static final int MAX_SIDE_EFFECT_ANALYSIS_DEPTH = 25;
    private static final int MAX_STATIC_USE_ANALYSIS_DEPTH = 50;
    protected final Map staticFieldUses;
    protected final Map methodSideEffects;
    protected final BiDiInterproceduralCFG _flddelegate;
    protected final LoadingCache unitToPostdominator;
    protected final LoadingCache methodToUsedLocals;
    protected final LoadingCache methodToWrittenLocals;
}
