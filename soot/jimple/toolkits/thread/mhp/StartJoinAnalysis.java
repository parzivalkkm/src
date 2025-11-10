// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartJoinAnalysis.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.*;
import soot.jimple.toolkits.pointer.LocalMustAliasAnalysis;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            RunMethodsPred

public class StartJoinAnalysis extends ForwardFlowAnalysis
{

    public StartJoinAnalysis(UnitGraph g, SootMethod sm, CallGraph callGraph, PAG pag)
    {
        super(g);
        startStatements = new HashSet();
        joinStatements = new HashSet();
        hierarchy = Scene.v().getActiveHierarchy();
        startToRunMethods = new HashMap();
        startToAllocNodes = new HashMap();
        startToJoin = new HashMap();
        doFlowInsensitiveSingleIterationAnalysis();
        if(!startStatements.isEmpty())
        {
            MHGPostDominatorsFinder pd = new MHGPostDominatorsFinder(new BriefUnitGraph(sm.getActiveBody()));
            LocalMustAliasAnalysis lma = new LocalMustAliasAnalysis(g);
            TransitiveTargets runMethodTargets = new TransitiveTargets(callGraph, new Filter(new RunMethodsPred()));
            for(Iterator startIt = startStatements.iterator(); startIt.hasNext();)
            {
                Stmt start = (Stmt)startIt.next();
                List runMethodsList = new ArrayList();
                List allocNodesList = new ArrayList();
                Value startObject = ((InstanceInvokeExpr)start.getInvokeExpr()).getBase();
                PointsToSetInternal pts = (PointsToSetInternal)pag.reachingObjects((Local)startObject);
                List mayAlias = getMayAliasList(pts);
                if(mayAlias.size() >= 1)
                {
                    Iterator mayRunIt = runMethodTargets.iterator(start);
                    do
                    {
                        if(!mayRunIt.hasNext())
                            break;
                        SootMethod runMethod = (SootMethod)mayRunIt.next();
                        if(runMethod.getSubSignature().equals("void run()"))
                            runMethodsList.add(runMethod);
                    } while(true);
                    if(runMethodsList.isEmpty() && ((RefType)startObject.getType()).getSootClass().isApplicationClass())
                    {
                        List threadClasses = hierarchy.getSubclassesOfIncluding(((RefType)startObject.getType()).getSootClass());
                        Iterator threadClassesIt = threadClasses.iterator();
                        do
                        {
                            if(!threadClassesIt.hasNext())
                                break;
                            SootClass currentClass = (SootClass)threadClassesIt.next();
                            SootMethod currentMethod = currentClass.getMethodUnsafe("void run()");
                            if(currentMethod != null)
                                runMethodsList.add(currentMethod);
                        } while(true);
                    }
                    for(Iterator mayAliasIt = mayAlias.iterator(); mayAliasIt.hasNext();)
                    {
                        AllocNode allocNode = (AllocNode)mayAliasIt.next();
                        allocNodesList.add(allocNode);
                        if(runMethodsList.isEmpty())
                            throw new RuntimeException((new StringBuilder()).append("Can't find run method for: ").append(startObject).toString());
                    }

                    startToRunMethods.put(start, runMethodsList);
                    startToAllocNodes.put(start, allocNodesList);
                    Iterator joinIt = joinStatements.iterator();
                    while(joinIt.hasNext()) 
                    {
                        Stmt join = (Stmt)joinIt.next();
                        Value joinObject = ((InstanceInvokeExpr)join.getInvokeExpr()).getBase();
                        List barriers = new ArrayList();
                        barriers.addAll(g.getSuccsOf(join));
                        if(lma.mustAlias((Local)startObject, start, (Local)joinObject, join) && pd.getDominators(start).contains(join))
                            startToJoin.put(start, join);
                    }
                }
            }

        }
    }

    private List getMayAliasList(PointsToSetInternal pts)
    {
        List list = new ArrayList();
        final HashSet ret = new HashSet();
        pts.forall(new P2SetVisitor() {

            public void visit(Node n)
            {
                ret.add((AllocNode)n);
            }

            final HashSet val$ret;
            final StartJoinAnalysis this$0;

            
            {
                this.this$0 = StartJoinAnalysis.this;
                ret = hashset;
                super();
            }
        }
);
        for(Iterator it = ret.iterator(); it.hasNext(); list.add(it.next()));
        return list;
    }

    public Set getStartStatements()
    {
        return startStatements;
    }

    public Set getJoinStatements()
    {
        return joinStatements;
    }

    public Map getStartToRunMethods()
    {
        return startToRunMethods;
    }

    public Map getStartToAllocNodes()
    {
        return startToAllocNodes;
    }

    public Map getStartToJoin()
    {
        return startToJoin;
    }

    public void doFlowInsensitiveSingleIterationAnalysis()
    {
        FlowSet fs = (FlowSet)newInitialFlow();
        Stmt s;
        for(Iterator stmtIt = graph.iterator(); stmtIt.hasNext(); flowThrough(fs, s, fs))
            s = (Stmt)stmtIt.next();

    }

    protected void merge(Object in1, Object in2, Object out)
    {
        FlowSet inSet1 = (FlowSet)in1;
        FlowSet inSet2 = (FlowSet)in2;
        FlowSet outSet = (FlowSet)out;
        inSet1.intersection(inSet2, outSet);
    }

    protected void flowThrough(Object inValue, Object unit, Object outValue)
    {
        Stmt stmt = (Stmt)unit;
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr ie = stmt.getInvokeExpr();
            if(ie instanceof InstanceInvokeExpr)
            {
                InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                SootMethod invokeMethod = ie.getMethod();
                if(invokeMethod.getName().equals("start"))
                {
                    RefType baseType = (RefType)iie.getBase().getType();
                    if(!baseType.getSootClass().isInterface())
                    {
                        List superClasses = hierarchy.getSuperclassesOfIncluding(baseType.getSootClass());
                        Iterator it = superClasses.iterator();
                        do
                        {
                            if(!it.hasNext())
                                break;
                            if(((SootClass)it.next()).getName().equals("java.lang.Thread") && !startStatements.contains(stmt))
                                startStatements.add(stmt);
                        } while(true);
                    }
                }
                if(invokeMethod.getName().equals("join"))
                {
                    RefType baseType = (RefType)iie.getBase().getType();
                    if(!baseType.getSootClass().isInterface())
                    {
                        List superClasses = hierarchy.getSuperclassesOfIncluding(baseType.getSootClass());
                        Iterator it = superClasses.iterator();
                        do
                        {
                            if(!it.hasNext())
                                break;
                            if(((SootClass)it.next()).getName().equals("java.lang.Thread") && !joinStatements.contains(stmt))
                                joinStatements.add(stmt);
                        } while(true);
                    }
                }
            }
        }
    }

    protected void copy(Object source, Object dest)
    {
        FlowSet sourceSet = (FlowSet)source;
        FlowSet destSet = (FlowSet)dest;
        sourceSet.copy(destSet);
    }

    protected Object entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected Object newInitialFlow()
    {
        return new ArraySparseSet();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/mhp/StartJoinAnalysis);
    Set startStatements;
    Set joinStatements;
    Hierarchy hierarchy;
    Map startToRunMethods;
    Map startToAllocNodes;
    Map startToJoin;

}
