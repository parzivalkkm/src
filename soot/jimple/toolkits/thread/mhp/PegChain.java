// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegChain.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JIdentityStmt;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.thread.mhp.stmt.BeginStmt;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.jimple.toolkits.thread.mhp.stmt.JoinStmt;
import soot.jimple.toolkits.thread.mhp.stmt.MonitorEntryStmt;
import soot.jimple.toolkits.thread.mhp.stmt.MonitorExitStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifiedEntryStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifyAllStmt;
import soot.jimple.toolkits.thread.mhp.stmt.NotifyStmt;
import soot.jimple.toolkits.thread.mhp.stmt.OtherStmt;
import soot.jimple.toolkits.thread.mhp.stmt.StartStmt;
import soot.jimple.toolkits.thread.mhp.stmt.WaitStmt;
import soot.jimple.toolkits.thread.mhp.stmt.WaitingStmt;
import soot.tagkit.StringTag;
import soot.toolkits.graph.CompleteUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;
import soot.util.HashChain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            TargetMethodsFinder, PegGraph, Counter

public class PegChain extends HashChain
{

    PegChain(CallGraph callGraph, Hierarchy hierarchy, PAG pag, Set threadAllocSites, Set methodsNeedingInlining, Set allocNodes, List inlineSites, 
            Map synchObj, Set multiRunAllocNodes, Map allocNodeToObj, Body unitBody, SootMethod sm, String threadName, boolean addBeginNode, 
            PegGraph pegGraph)
    {
        this.allocNodeToObj = allocNodeToObj;
        this.multiRunAllocNodes = multiRunAllocNodes;
        this.synchObj = synchObj;
        this.inlineSites = inlineSites;
        this.allocNodes = allocNodes;
        this.methodsNeedingInlining = methodsNeedingInlining;
        this.threadAllocSites = threadAllocSites;
        this.hierarchy = hierarchy;
        this.pag = pag;
        this.callGraph = callGraph;
        body = unitBody;
        pg = pegGraph;
        waitingNodes = pegGraph.getWaitingNodes();
        Iterator trapIt = unitBody.getTraps().iterator();
        Set exceHandlers = pg.getExceHandlers();
        Unit handlerUnit;
        for(; trapIt.hasNext(); exceHandlers.add(handlerUnit))
        {
            Trap trap = (Trap)trapIt.next();
            handlerUnit = trap.getHandlerUnit();
        }

        UnitGraph graph = new CompleteUnitGraph(unitBody);
        Iterator unitIt = graph.iterator();
        if(addBeginNode)
        {
            JPegStmt beginStmt = new BeginStmt("*", threadName, graph, sm);
            pg.getCanNotBeCompacted().add(beginStmt);
            addNode(beginStmt);
            heads.add(beginStmt);
        }
        for(Iterator it = graph.getHeads().iterator(); it.hasNext();)
        {
            Object head = it.next();
            Set gray = new HashSet();
            LinkedList queue = new LinkedList();
            queue.add(head);
            visit((Unit)queue.getFirst(), graph, sm, threadName, addBeginNode);
            while(queue.size() > 0) 
            {
                Unit root = (Unit)queue.getFirst();
                Iterator succsIt = graph.getSuccsOf(root).iterator();
                do
                {
                    if(!succsIt.hasNext())
                        break;
                    Unit succ = (Unit)succsIt.next();
                    if(!gray.contains(succ))
                    {
                        gray.add(succ);
                        queue.addLast(succ);
                        visit(succ, graph, sm, threadName, addBeginNode);
                    }
                } while(true);
                queue.remove(root);
            }
        }

        postHandleJoinStmt();
        pg.getUnitToPegMap().put(this, unitToPeg);
    }

    private void visit(Unit unit, UnitGraph graph, SootMethod sm, String threadName, boolean addBeginNode)
    {
label0:
        {
label1:
            {
                Value invokeExpr;
                SootMethod method;
                String name;
                Value value;
                Type type;
                List paras;
                String objName;
                boolean find;
label2:
                {
                    if(unit instanceof MonitorStmt)
                    {
                        Value value = ((MonitorStmt)unit).getOp();
                        if(value instanceof Local)
                        {
                            Type type = ((Local)value).getType();
                            if(type instanceof RefType)
                            {
                                SootClass sc = ((RefType)type).getSootClass();
                                if(unit instanceof EnterMonitorStmt)
                                {
                                    String objName = makeObjName(value, type, unit);
                                    JPegStmt pegStmt = new MonitorEntryStmt(objName, threadName, unit, graph, sm);
                                    addAndPutNonCompacted(unit, pegStmt);
                                    return;
                                }
                                if(unit instanceof ExitMonitorStmt)
                                {
                                    String objName = makeObjName(value, type, unit);
                                    JPegStmt pegStmt = new MonitorExitStmt(objName, threadName, unit, graph, sm);
                                    addAndPutNonCompacted(unit, pegStmt);
                                    return;
                                }
                            }
                        }
                    }
                    if(!((Stmt)unit).containsInvokeExpr())
                        break label1;
                    invokeExpr = ((Stmt)unit).getInvokeExpr();
                    method = ((InvokeExpr)invokeExpr).getMethod();
                    name = method.getName();
                    value = null;
                    type = null;
                    paras = method.getParameterTypes();
                    objName = null;
                    if(invokeExpr instanceof InstanceInvokeExpr)
                    {
                        value = ((InstanceInvokeExpr)invokeExpr).getBase();
                        if(value instanceof Local)
                        {
                            type = ((Local)value).getType();
                            if(type instanceof RefType)
                            {
                                SootClass sc = ((RefType)type).getSootClass();
                                objName = sc.getName();
                            }
                        }
                    } else
                    if(!(invokeExpr instanceof StaticInvokeExpr))
                        throw new RuntimeException((new StringBuilder()).append("Error: new type of invokeExpre: ").append(invokeExpr).toString());
                    find = false;
                    if(!method.getName().equals("start"))
                        break label2;
                    List superClasses = hierarchy.getSuperclassesOfIncluding(method.getDeclaringClass());
                    Iterator it = superClasses.iterator();
                    String className;
                    do
                    {
                        if(!it.hasNext())
                            break label2;
                        className = ((SootClass)it.next()).getName();
                    } while(!className.equals("java.lang.Thread"));
                    find = true;
                }
                if(method.getName().equals("run") && method.getDeclaringClass().getName().equals("java.lang.Runnable"))
                    find = true;
                if(name.equals("wait") && (paras.size() == 0 || paras.size() == 1 && ((Type)paras.get(0) instanceof LongType) || paras.size() == 2 && ((Type)paras.get(0) instanceof LongType) && ((Type)paras.get(1) instanceof IntType)))
                {
                    objName = makeObjName(value, type, unit);
                    transformWaitNode(objName, name, threadName, unit, graph, sm);
                } else
                if((name.equals("start") || name.equals("run")) && find)
                {
                    List mayAlias = null;
                    PointsToSetInternal pts = (PointsToSetInternal)pag.reachingObjects((Local)value);
                    mayAlias = findMayAlias(pts, unit);
                    JPegStmt pegStmt = new StartStmt(value.toString(), threadName, unit, graph, sm);
                    if(pg.getStartToThread().containsKey(pegStmt))
                        throw new RuntimeException("map startToThread contain duplicated start() method call");
                    pg.getCanNotBeCompacted().add(pegStmt);
                    addAndPut(unit, pegStmt);
                    List runMethodChainList = new ArrayList();
                    List threadAllocNodesList = new ArrayList();
                    if(mayAlias.size() < 1)
                        throw new RuntimeException((new StringBuilder()).append("The may alias set of ").append(unit).append("is empty!").toString());
                    AllocNode allocNode;
                    for(Iterator mayAliasIt = mayAlias.iterator(); mayAliasIt.hasNext(); threadAllocNodesList.add(allocNode))
                    {
                        allocNode = (AllocNode)mayAliasIt.next();
                        RefType refType = ((NewExpr)allocNode.getNewExpr()).getBaseType();
                        SootClass maySootClass = refType.getSootClass();
                        SootMethod meth = hierarchy.resolveConcreteDispatch(maySootClass, method.getDeclaringClass().getMethodByName("run"));
                        Body mBody = meth.getActiveBody();
                        int threadNo = Counter.getThreadNo();
                        String callerName = (new StringBuilder()).append("thread").append(threadNo).toString();
                        pg.getThreadNameToStart().put(callerName, pegStmt);
                        PegChain newChain = new PegChain(callGraph, hierarchy, pag, threadAllocSites, methodsNeedingInlining, allocNodes, inlineSites, synchObj, multiRunAllocNodes, allocNodeToObj, mBody, sm, callerName, true, pg);
                        pg.getAllocNodeToThread().put(allocNode, newChain);
                        runMethodChainList.add(newChain);
                    }

                    pg.getStartToThread().put(pegStmt, runMethodChainList);
                    pg.getStartToAllocNodes().put(pegStmt, threadAllocNodesList);
                } else
                if(name.equals("join") && method.getDeclaringClass().getName().equals("java.lang.Thread"))
                {
                    PointsToSetInternal pts = (PointsToSetInternal)pag.reachingObjects((Local)value);
                    List mayAlias = findMayAlias(pts, unit);
                    if(mayAlias.size() != 1)
                    {
                        if(mayAlias.size() < 1)
                            throw new RuntimeException((new StringBuilder()).append("==threadAllocaSits==\n").append(threadAllocSites.toString()).toString());
                        JPegStmt pegStmt = new JoinStmt(value.toString(), threadName, unit, graph, sm);
                        addAndPutNonCompacted(unit, pegStmt);
                        pg.getSpecialJoin().add(pegStmt);
                    } else
                    {
                        for(Iterator mayAliasIt = mayAlias.iterator(); mayAliasIt.hasNext();)
                        {
                            AllocNode allocNode = (AllocNode)mayAliasIt.next();
                            JPegStmt pegStmt = new JoinStmt(value.toString(), threadName, unit, graph, sm);
                            if(!pg.getAllocNodeToThread().containsKey(allocNode))
                            {
                                List list = new ArrayList();
                                list.add(pegStmt);
                                list.add(allocNode);
                                list.add(unit);
                                joinNeedReconsidered.add(list);
                            } else
                            {
                                Chain thread = (Chain)pg.getAllocNodeToThread().get(allocNode);
                                addAndPutNonCompacted(unit, pegStmt);
                                pg.getJoinStmtToThread().put(pegStmt, thread);
                            }
                        }

                    }
                } else
                if(name.equals("notifyAll") && paras.size() == 0)
                {
                    objName = makeObjName(value, type, unit);
                    JPegStmt pegStmt = new NotifyAllStmt(objName, threadName, unit, graph, sm);
                    addAndPutNonCompacted(unit, pegStmt);
                    if(pg.getNotifyAll().containsKey(objName))
                    {
                        Set notifyAllSet = (Set)pg.getNotifyAll().get(objName);
                        notifyAllSet.add(pegStmt);
                        pg.getNotifyAll().put(objName, notifyAllSet);
                    } else
                    {
                        Set notifyAllSet = new HashSet();
                        notifyAllSet.add(pegStmt);
                        pg.getNotifyAll().put(objName, notifyAllSet);
                    }
                } else
                if(name.equals("notify") && paras.size() == 0 && method.getDeclaringClass().getName().equals("java.lang.Thread"))
                {
                    objName = makeObjName(value, type, unit);
                    JPegStmt pegStmt = new NotifyStmt(objName, threadName, unit, graph, sm);
                    addAndPutNonCompacted(unit, pegStmt);
                } else
                if(method.isConcrete() && !method.getDeclaringClass().isLibraryClass())
                {
                    List targetList = new LinkedList();
                    SootMethod targetMethod = null;
                    if(invokeExpr instanceof StaticInvokeExpr)
                    {
                        targetMethod = method;
                    } else
                    {
                        TargetMethodsFinder tmd = new TargetMethodsFinder();
                        targetList = tmd.find(unit, callGraph, true, false);
                        if(targetList.size() > 1)
                        {
                            System.out.println((new StringBuilder()).append("target: ").append(targetList).toString());
                            System.out.println((new StringBuilder()).append("unit is: ").append(unit).toString());
                            System.err.println("exit because target is bigger than 1.");
                            System.exit(1);
                        } else
                        if(targetList.size() < 1)
                            System.err.println("targetList size <1");
                        else
                            targetMethod = (SootMethod)targetList.get(0);
                    }
                    if(methodsNeedingInlining == null)
                        System.err.println((new StringBuilder()).append("methodsNeedingInlining is null at ").append(unit).toString());
                    else
                    if(targetMethod == null)
                        System.err.println((new StringBuilder()).append("targetMethod is null at ").append(unit).toString());
                    else
                    if(methodsNeedingInlining.contains(targetMethod))
                    {
                        inlineMethod(targetMethod, objName, name, threadName, unit, graph, sm);
                    } else
                    {
                        JPegStmt pegStmt = new OtherStmt(objName, name, threadName, unit, graph, sm);
                        addAndPut(unit, pegStmt);
                    }
                } else
                {
                    JPegStmt pegStmt = new OtherStmt(objName, name, threadName, unit, graph, sm);
                    addAndPut(unit, pegStmt);
                }
                break label0;
            }
            newAndAddElement(unit, graph, threadName, sm);
        }
    }

    private void transformWaitNode(String objName, String name, String threadName, Unit unit, UnitGraph graph, SootMethod sm)
    {
        JPegStmt pegStmt = new WaitStmt(objName, threadName, unit, graph, sm);
        addAndPutNonCompacted(unit, pegStmt);
        JPegStmt pegWaiting = new WaitingStmt(objName, threadName, sm);
        pg.getCanNotBeCompacted().add(pegWaiting);
        addNode(pegWaiting);
        if(waitingNodes.containsKey(objName))
        {
            FlowSet waitingNodesSet = (FlowSet)waitingNodes.get(objName);
            if(!waitingNodesSet.contains(pegWaiting))
            {
                waitingNodesSet.add(pegWaiting);
                waitingNodes.put(pegWaiting.getObject(), waitingNodesSet);
            }
        } else
        {
            FlowSet waitingNodesSet = new ArraySparseSet();
            waitingNodesSet.add(pegWaiting);
            waitingNodes.put(pegWaiting.getObject(), waitingNodesSet);
        }
        List successors = new ArrayList();
        successors.add(pegWaiting);
        pg.getUnitToSuccs().put(pegStmt, successors);
        JPegStmt pegNotify = new NotifiedEntryStmt(objName, threadName, sm);
        pg.getCanNotBeCompacted().add(pegNotify);
        addNode(pegNotify);
        List successors = new ArrayList();
        successors.add(pegNotify);
        pg.getUnitToSuccs().put(pegWaiting, successors);
    }

    private List findMayAlias(PointsToSetInternal pts, Unit unit)
    {
        List list = new ArrayList();
        AllocNode obj;
        for(Iterator it = makePtsIterator(pts); it.hasNext(); list.add(obj))
            obj = (AllocNode)it.next();

        return list;
    }

    private void inlineMethod(SootMethod targetMethod, String objName, String name, String threadName, Unit unit, UnitGraph graph, SootMethod sm)
    {
        Body unitBody = targetMethod.getActiveBody();
        JPegStmt pegStmt = new OtherStmt(objName, name, threadName, unit, graph, sm);
        if(targetMethod.isSynchronized())
        {
            String synchObj = findSynchObj(targetMethod);
            JPegStmt enter = new MonitorEntryStmt(synchObj, threadName, graph, sm);
            JPegStmt exit = new MonitorExitStmt(synchObj, threadName, graph, sm);
            pg.getCanNotBeCompacted().add(enter);
            pg.getCanNotBeCompacted().add(exit);
            List list = new ArrayList();
            list.add(pegStmt);
            list.add(enter);
            list.add(exit);
            pg.getSynch().add(list);
        }
        addAndPut(unit, pegStmt);
        PegGraph pG = new PegGraph(callGraph, hierarchy, pag, methodsNeedingInlining, allocNodes, inlineSites, this.synchObj, multiRunAllocNodes, allocNodeToObj, unitBody, threadName, targetMethod, true, false);
        List list = new ArrayList();
        list.add(pegStmt);
        list.add(this);
        list.add(pg);
        list.add(pG);
        inlineSites.add(list);
    }

    private String findSynchObj(SootMethod targetMethod)
    {
        String objName;
label0:
        {
            if(synchObj.containsKey(targetMethod))
                return (String)synchObj.get(targetMethod);
            objName = null;
            if(targetMethod.isStatic())
            {
                objName = targetMethod.getDeclaringClass().getName();
                break label0;
            }
            Iterator it = targetMethod.getActiveBody().getUnits().iterator();
            Object obj;
            Value thisRef;
            Type type;
            do
            {
                do
                {
                    do
                    {
                        if(!it.hasNext())
                            break label0;
                        obj = it.next();
                    } while(!(obj instanceof JIdentityStmt));
                    thisRef = ((JIdentityStmt)obj).getLeftOp();
                } while(!(thisRef instanceof Local));
                type = ((Local)thisRef).getType();
            } while(!(type instanceof RefType));
            objName = makeObjName(thisRef, type, (Unit)obj);
            synchObj.put(targetMethod, objName);
        }
        return objName;
    }

    private void addNode(JPegStmt stmt)
    {
        addLast(stmt);
        pegNodes.add(stmt);
        pg.getAllNodes().add(stmt);
    }

    private void addAndPut(Unit unit, JPegStmt stmt)
    {
        unitToPeg.put(unit, stmt);
        addNode(stmt);
    }

    private void addAndPutNonCompacted(Unit unit, JPegStmt stmt)
    {
        pg.getCanNotBeCompacted().add(stmt);
        addAndPut(unit, stmt);
    }

    private void newAndAddElement(Unit unit, UnitGraph graph, String threadName, SootMethod sm)
    {
        JPegStmt pegStmt = new OtherStmt("*", unit.toString(), threadName, unit, graph, sm);
        addAndPut(unit, pegStmt);
    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    protected void addTag()
    {
        JPegStmt stmt;
        StringTag t;
        for(Iterator it = iterator(); it.hasNext(); stmt.addTag(t))
        {
            stmt = (JPegStmt)it.next();
            int count = Counter.getTagNo();
            t = new StringTag(Integer.toString(count));
        }

    }

    private Iterator makePtsIterator(PointsToSetInternal pts)
    {
        final HashSet ret = new HashSet();
        pts.forall(new P2SetVisitor() {

            public void visit(Node n)
            {
                ret.add((AllocNode)n);
            }

            final HashSet val$ret;
            final PegChain this$0;

            
            {
                this.this$0 = PegChain.this;
                ret = hashset;
                super();
            }
        }
);
        return ret.iterator();
    }

    private void postHandleJoinStmt()
    {
        JPegStmt pegStmt;
        Chain thread;
        for(Iterator it = joinNeedReconsidered.iterator(); it.hasNext(); pg.getJoinStmtToThread().put(pegStmt, thread))
        {
            List list = (List)it.next();
            pegStmt = (JPegStmt)list.get(0);
            AllocNode allocNode = (AllocNode)list.get(1);
            Unit unit = (Unit)list.get(2);
            if(!pg.getAllocNodeToThread().containsKey(allocNode))
                throw new RuntimeException((new StringBuilder()).append("allocNodeToThread does not contains key: ").append(allocNode).toString());
            thread = (Chain)pg.getAllocNodeToThread().get(allocNode);
            addAndPutNonCompacted(unit, pegStmt);
        }

    }

    private String makeObjName(Value value, Type type, Unit unit)
    {
        PointsToSetInternal pts = (PointsToSetInternal)pag.reachingObjects((Local)value);
        List mayAlias = findMayAlias(pts, unit);
        String objName = null;
        if(allocNodeToObj == null)
            throw new RuntimeException("allocNodeToObj is null!");
        if(mayAlias.size() == 1)
        {
            AllocNode an = (AllocNode)mayAlias.get(0);
            if(allocNodeToObj.containsKey(an))
            {
                objName = (String)allocNodeToObj.get(an);
            } else
            {
                objName = (new StringBuilder()).append("obj").append(Counter.getObjNo()).toString();
                allocNodeToObj.put(an, objName);
            }
        } else
        {
            AllocNode an = (AllocNode)mayAlias.get(0);
            if(allocNodeToObj.containsKey(an))
            {
                objName = (new StringBuilder()).append("MULTI").append((String)allocNodeToObj.get(an)).toString();
            } else
            {
                objName = (new StringBuilder()).append("MULTIobj").append(Counter.getObjNo()).toString();
                allocNodeToObj.put(an, objName);
            }
        }
        if(objName == null)
            throw new RuntimeException((new StringBuilder()).append("Can not find target object for ").append(unit).toString());
        else
            return objName;
    }

    protected Map getWaitingNodes()
    {
        return waitingNodes;
    }

    protected void testChain()
    {
        System.out.println("******** chain********");
        JPegStmt stmt;
        for(Iterator it = iterator(); it.hasNext(); System.out.println(stmt.toString()))
            stmt = (JPegStmt)it.next();

    }

    CallGraph callGraph;
    private final List heads = new ArrayList();
    private final List tails = new ArrayList();
    private final FlowSet pegNodes = new ArraySparseSet();
    private final Map unitToPeg = new HashMap();
    private final Map waitingNodes;
    private final PegGraph pg;
    private final Set joinNeedReconsidered = new HashSet();
    public Body body;
    Hierarchy hierarchy;
    PAG pag;
    Set threadAllocSites;
    Set methodsNeedingInlining;
    Set allocNodes;
    List inlineSites;
    Map synchObj;
    Set multiRunAllocNodes;
    Map allocNodeToObj;
}
