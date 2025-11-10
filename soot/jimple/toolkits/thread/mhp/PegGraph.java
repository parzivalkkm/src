// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegGraph.java

package soot.jimple.toolkits.thread.mhp;

import java.io.*;
import java.util.*;
import soot.*;
import soot.jimple.ExitMonitorStmt;
import soot.jimple.spark.pag.PAG;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.jimple.toolkits.thread.mhp.stmt.StartStmt;
import soot.tagkit.StringTag;
import soot.tagkit.Tag;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            PegChain, Counter

public class PegGraph
    implements DirectedGraph
{

    public PegGraph(CallGraph callGraph, Hierarchy hierarchy, PAG pag, Set methodsNeedingInlining, Set allocNodes, List inlineSites, Map synchObj, 
            Set multiRunAllocNodes, Map allocNodeToObj, Body unitBody, SootMethod sm, boolean addExceptionEdges, boolean dontAddEdgeFromStmtBeforeAreaOfProtectionToCatchBlock)
    {
        this(callGraph, hierarchy, pag, methodsNeedingInlining, allocNodes, inlineSites, synchObj, multiRunAllocNodes, allocNodeToObj, unitBody, "main", sm, addExceptionEdges, dontAddEdgeFromStmtBeforeAreaOfProtectionToCatchBlock);
    }

    public PegGraph(CallGraph callGraph, Hierarchy hierarchy, PAG pag, Set methodsNeedingInlining, Set allocNodes, List inlineSites, Map synchObj, 
            Set multiRunAllocNodes, Map allocNodeToObj, Body unitBody, String threadName, SootMethod sm, boolean addExceEdge, boolean dontAddEdgeFromStmtBeforeAreaOfProtectionToCatchBlock)
    {
        this.allocNodeToObj = allocNodeToObj;
        this.multiRunAllocNodes = multiRunAllocNodes;
        this.synchObj = synchObj;
        this.inlineSites = inlineSites;
        this.allocNodes = allocNodes;
        this.methodsNeedingInlining = methodsNeedingInlining;
        logFile = new File("log.txt");
        try
        {
            fileWriter = new FileWriter(logFile);
        }
        catch(IOException io)
        {
            System.err.println("Errors occur during create FileWriter !");
        }
        body = unitBody;
        synch = new HashSet();
        exceHandlers = new HashSet();
        needInlining = true;
        monitorObjs = new HashSet();
        startToBeginNodes = new HashMap();
        unitChain = body.getUnits();
        int size = unitChain.size();
        unitToSuccs = new HashMap(size * 2 + 1, 0.7F);
        unitToPreds = new HashMap(size * 2 + 1, 0.7F);
        unitToPegMap = new HashMap(size * 2 + 1, 0.7F);
        startToThread = new HashMap(size * 2 + 1, 0.7F);
        startToAllocNodes = new HashMap(size * 2 + 1, 0.7F);
        waitingNodes = new HashMap(size * 2 + 1, 0.7F);
        joinStmtToThread = new HashMap();
        threadNo = new HashMap();
        threadNameToStart = new HashMap();
        this.allocNodeToObj = new HashMap(size * 2 + 1, 0.7F);
        allocNodeToThread = new HashMap(size * 2 + 1, 0.7F);
        notifyAll = new HashMap(size * 2 + 1, 0.7F);
        methodsNeedingInlining = new HashSet();
        allNodes = new ArraySparseSet();
        canNotBeCompacted = new HashSet();
        threadAllocSites = new HashSet();
        specialJoin = new HashSet();
        UnitGraph mainUnitGraph = new CompleteUnitGraph(body);
        mainPegChain = new PegChain(callGraph, hierarchy, pag, threadAllocSites, methodsNeedingInlining, allocNodes, inlineSites, synchObj, multiRunAllocNodes, allocNodeToObj, body, sm, threadName, true, this);
        buildSuccessor(mainPegChain);
        buildPredecessor(mainPegChain);
        addMonitorStmt();
        addTag();
        buildHeadsAndTails();
        try
        {
            fileWriter.flush();
            fileWriter.close();
        }
        catch(IOException io)
        {
            System.err.println((new StringBuilder()).append("Errors occur during close file  ").append(logFile.getName()).toString());
        }
    }

    protected Map getStartToBeginNodes()
    {
        return startToBeginNodes;
    }

    protected Map getJoinStmtToThread()
    {
        return joinStmtToThread;
    }

    protected Map getUnitToPegMap()
    {
        return unitToPegMap;
    }

    protected void addMonitorStmt()
    {
        if(synch.size() > 0)
        {
            JPegStmt node;
            JPegStmt exit;
            for(Iterator it = synch.iterator(); it.hasNext(); insertAfter(node, exit))
            {
                List list = (List)it.next();
                node = (JPegStmt)list.get(0);
                JPegStmt enter = (JPegStmt)list.get(1);
                exit = (JPegStmt)list.get(2);
                if(!mainPegChain.contains(node))
                {
                    boolean find = false;
                    Set maps = startToThread.entrySet();
                    Iterator iter = maps.iterator();
label0:
                    do
                    {
                        if(!iter.hasNext())
                            break;
                        java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
                        Object startNode = entry.getKey();
                        Iterator runIt = ((List)entry.getValue()).iterator();
                        Chain chain;
                        do
                        {
                            if(!runIt.hasNext())
                                continue label0;
                            chain = (Chain)runIt.next();
                        } while(!chain.contains(node));
                        find = true;
                        chain.add(enter);
                        chain.add(exit);
                    } while(true);
                    if(!find)
                        throw new RuntimeException((new StringBuilder()).append("fail to find stmt: ").append(node).append(" in chains!").toString());
                } else
                {
                    mainPegChain.add(enter);
                    mainPegChain.add(exit);
                }
                allNodes.add(enter);
                allNodes.add(exit);
                insertBefore(node, enter);
            }

        }
    }

    private void insertBefore(JPegStmt node, JPegStmt enter)
    {
        List predOfBefore = new ArrayList();
        predOfBefore.addAll(getPredsOf(node));
        unitToPreds.put(enter, predOfBefore);
        List succ;
        for(Iterator predsIt = getPredsOf(node).iterator(); predsIt.hasNext(); succ.add(enter))
        {
            Object pred = predsIt.next();
            succ = getSuccsOf(pred);
            succ.remove(node);
        }

        List succOfBefore = new ArrayList();
        succOfBefore.add(node);
        unitToSuccs.put(enter, succOfBefore);
        List predOfNode = new ArrayList();
        predOfNode.add(enter);
        unitToPreds.put(node, predOfNode);
    }

    private void insertAfter(JPegStmt node, JPegStmt after)
    {
        List succOfAfter = new ArrayList();
        succOfAfter.addAll(getSuccsOf(node));
        unitToSuccs.put(after, succOfAfter);
        List pred;
        for(Iterator succsIt = getSuccsOf(node).iterator(); succsIt.hasNext(); pred.add(after))
        {
            Object succ = succsIt.next();
            pred = getPredsOf(succ);
            pred.remove(node);
        }

        List succOfNode = new ArrayList();
        succOfNode.add(after);
        unitToSuccs.put(node, succOfNode);
        List predOfAfter = new ArrayList();
        predOfAfter.add(node);
        unitToPreds.put(after, predOfAfter);
    }

    private void buildSuccessor(Chain pegChain)
    {
        HashMap unitToPeg = (HashMap)unitToPegMap.get(pegChain);
        Iterator pegIt = pegChain.iterator();
        JPegStmt currentNode = pegIt.hasNext() ? (JPegStmt)pegIt.next() : null;
        if(currentNode != null)
        {
            JPegStmt nextNode = pegIt.hasNext() ? (JPegStmt)pegIt.next() : null;
            if(currentNode.getName().equals("begin"))
            {
                List successors = new ArrayList();
                successors.add(nextNode);
                unitToSuccs.put(currentNode, successors);
                currentNode = nextNode;
            }
            while(currentNode != null) 
                if(unitToSuccs.containsKey(currentNode) && !currentNode.getName().equals("wait"))
                {
                    currentNode = pegIt.hasNext() ? (JPegStmt)pegIt.next() : null;
                } else
                {
                    List successors = new ArrayList();
                    Unit unit = currentNode.getUnit();
                    UnitGraph unitGraph = currentNode.getUnitGraph();
                    List unitSucc = unitGraph.getSuccsOf(unit);
                    Iterator succIt = unitSucc.iterator();
                    do
                    {
                        if(!succIt.hasNext())
                            break;
                        Unit un = (Unit)succIt.next();
                        if((!(unit instanceof ExitMonitorStmt) || !exceHandlers.contains(un)) && unitToPeg.containsKey(un))
                        {
                            JPegStmt pp = (JPegStmt)(JPegStmt)unitToPeg.get(un);
                            if(pp != null && !successors.contains(pp))
                                successors.add(pp);
                        }
                    } while(true);
                    if(currentNode.getName().equals("wait"))
                    {
                        for(; !currentNode.getName().equals("notified-entry"); currentNode = pegIt.hasNext() ? (JPegStmt)pegIt.next() : null);
                        unitToSuccs.put(currentNode, successors);
                    } else
                    {
                        unitToSuccs.put(currentNode, successors);
                    }
                    if(currentNode.getName().equals("start") && startToThread.containsKey(currentNode))
                    {
                        List runMethodChainList = (List)startToThread.get(currentNode);
                        for(Iterator possibleMethodIt = runMethodChainList.iterator(); possibleMethodIt.hasNext();)
                        {
                            Chain subChain = (Chain)possibleMethodIt.next();
                            if(subChain != null)
                                buildSuccessor(subChain);
                            else
                                System.out.println("*********subgraph is null!!!");
                        }

                    }
                    currentNode = pegIt.hasNext() ? (JPegStmt)pegIt.next() : null;
                }
        }
    }

    private void buildPredecessor(Chain pegChain)
    {
        JPegStmt s = null;
        for(Iterator unitIt = pegChain.iterator(); unitIt.hasNext(); unitToPreds.put(s, new ArrayList()))
            s = (JPegStmt)unitIt.next();

        for(Iterator unitIt = pegChain.iterator(); unitIt.hasNext();)
        {
            Object s = unitIt.next();
            if(unitToSuccs.containsKey(s))
            {
                List succList = (List)unitToSuccs.get(s);
                Iterator succIt = succList.iterator();
                while(succIt.hasNext()) 
                {
                    JPegStmt successor = (JPegStmt)succIt.next();
                    List predList = (List)unitToPreds.get(successor);
                    if(predList != null && !predList.contains(s))
                    {
                        try
                        {
                            predList.add(s);
                        }
                        catch(NullPointerException e)
                        {
                            System.out.println((new StringBuilder()).append(s).append("successor: ").append(successor).toString());
                            throw e;
                        }
                        if(successor instanceof StartStmt)
                        {
                            List runMethodChainList = (List)startToThread.get(successor);
                            if(runMethodChainList == null)
                                throw new RuntimeException((new StringBuilder()).append("null runmehtodchain: \n").append(successor.getUnit()).toString());
                            Iterator possibleMethodIt = runMethodChainList.iterator();
                            while(possibleMethodIt.hasNext()) 
                            {
                                Chain subChain = (Chain)possibleMethodIt.next();
                                buildPredecessor(subChain);
                            }
                        }
                    } else
                    {
                        System.err.println((new StringBuilder()).append("predlist of ").append(s).append(" is null").toString());
                    }
                }
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("unitToSuccs does not contains key").append(s).toString());
            }
        }

    }

    private void buildHeadsAndTails()
    {
        List tailList = new ArrayList();
        List headList = new ArrayList();
        Iterator unitIt = mainPegChain.iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            JPegStmt s = (JPegStmt)unitIt.next();
            List succs = (List)unitToSuccs.get(s);
            if(succs.size() == 0)
                tailList.add(s);
            if(!unitToPreds.containsKey(s))
                throw new RuntimeException((new StringBuilder()).append("unitToPreds does not contain key: ").append(s).toString());
            List preds = (List)unitToPreds.get(s);
            if(preds.size() == 0)
                headList.add(s);
        } while(true);
        tails = tailList;
        heads = headList;
        Object obj;
        for(Iterator tmpIt = heads.iterator(); tmpIt.hasNext();)
            obj = tmpIt.next();

        buildPredecessor(mainPegChain);
    }

    public boolean addPeg(PegGraph pg, Chain chain)
    {
        if(!pg.removeBeginNode())
            return false;
        JPegStmt s;
        for(Iterator mainIt = pg.mainIterator(); mainIt.hasNext(); mainPegChain.addLast(s))
            s = (JPegStmt)mainIt.next();

        JPegStmt s;
        for(Iterator it = pg.iterator(); it.hasNext(); allNodes.add(s))
        {
            s = (JPegStmt)it.next();
            if(allNodes.contains(s))
                throw new RuntimeException((new StringBuilder()).append("error! allNodes contains: ").append(s).toString());
        }

        unitToSuccs.putAll(pg.getUnitToSuccs());
        unitToPreds.putAll(pg.getUnitToPreds());
        return true;
    }

    private boolean removeBeginNode()
    {
        List heads = getHeads();
        if(heads.size() != 1)
            return false;
        JPegStmt head = (JPegStmt)heads.get(0);
        if(!head.getName().equals("begin"))
            throw new RuntimeException("Error: the head is not begin node!");
        heads.remove(0);
        JPegStmt succOfHead;
        for(Iterator succOfHeadIt = getSuccsOf(head).iterator(); succOfHeadIt.hasNext(); heads.add(succOfHead))
        {
            succOfHead = (JPegStmt)succOfHeadIt.next();
            unitToPreds.put(succOfHead, new ArrayList());
        }

        if(!mainPegChain.remove(head))
            throw new RuntimeException("fail to remove begin node in from mainPegChain!");
        if(!allNodes.contains(head))
            throw new RuntimeException("fail to find begin node in FlowSet allNodes!");
        allNodes.remove(head);
        if(unitToSuccs.containsKey(head))
            unitToSuccs.remove(head);
        return true;
    }

    protected void buildSuccsForInlining(JPegStmt stmt, Chain chain, PegGraph inlinee)
    {
        Tag tag = (Tag)stmt.getTags().get(0);
        Iterator predIt = getPredsOf(stmt).iterator();
        Iterator headsIt = inlinee.getHeads().iterator();
        JPegStmt pred;
        List succList;
        for(; predIt.hasNext(); unitToSuccs.put(pred, succList))
        {
            pred = (JPegStmt)predIt.next();
            succList = getSuccsOf(pred);
            int pos = succList.indexOf(stmt);
            succList.remove(pos);
            for(; headsIt.hasNext(); succList.add(headsIt.next()));
        }

        Object head;
        List predsOfHeads;
        for(; headsIt.hasNext(); unitToPreds.put(head, predsOfHeads))
        {
            head = headsIt.next();
            predsOfHeads = new ArrayList();
            predsOfHeads.addAll(getPredsOf(head));
        }

        JPegStmt tail;
        List succList;
        for(Iterator tailsIt = inlinee.getTails().iterator(); tailsIt.hasNext(); unitToSuccs.put(tail, succList))
        {
            Iterator succIt = getSuccsOf(stmt).iterator();
            tail = (JPegStmt)tailsIt.next();
            succList = null;
            if(unitToSuccs.containsKey(tail))
                succList = getSuccsOf(tail);
            else
                succList = new ArrayList();
            JPegStmt succ;
            List predListOfSucc;
            for(; succIt.hasNext(); unitToPreds.put(succ, predListOfSucc))
            {
                succ = (JPegStmt)succIt.next();
                succList.add(succ);
                predListOfSucc = getPredsOf(succ);
                if(predListOfSucc == null)
                    throw new RuntimeException("Error: predListOfSucc is null!");
                if(predListOfSucc.size() == 0)
                    continue;
                int pos = predListOfSucc.indexOf(stmt);
                if(pos > 0 || pos == 0)
                    predListOfSucc.remove(pos);
            }

        }

        for(Iterator tailsIt = inlinee.getTails().iterator(); tailsIt.hasNext();)
        {
            JPegStmt s = (JPegStmt)tailsIt.next();
            if(unitToSuccs.containsKey(s))
            {
                Iterator succIt = ((List)unitToSuccs.get(s)).iterator();
                while(succIt.hasNext()) 
                {
                    JPegStmt successor = (JPegStmt)succIt.next();
                    List predList = (List)unitToPreds.get(successor);
                    if(predList != null && !predList.contains(s))
                        try
                        {
                            predList.add(s);
                        }
                        catch(NullPointerException e)
                        {
                            System.out.println((new StringBuilder()).append(s).append("successor: ").append(successor).toString());
                            throw e;
                        }
                }
            }
        }

        if(!allNodes.contains(stmt))
            throw new RuntimeException("fail to find begin node in  allNodes!");
        allNodes.remove(stmt);
        if(!chain.contains(stmt))
            throw new RuntimeException("Error! Chain does not contains stmt (extending point)!");
        if(!chain.remove(stmt))
            throw new RuntimeException("fail to remove invoke stmt in from Chain!");
        if(unitToSuccs.containsKey(stmt))
            unitToSuccs.remove(stmt);
        if(unitToPreds.containsKey(stmt))
            unitToPreds.remove(stmt);
    }

    protected void buildMaps(PegGraph pg)
    {
        exceHandlers.addAll(pg.getExceHandlers());
        startToThread.putAll(pg.getStartToThread());
        startToAllocNodes.putAll(pg.getStartToAllocNodes());
        startToBeginNodes.putAll(pg.getStartToBeginNodes());
        waitingNodes.putAll(pg.getWaitingNodes());
        notifyAll.putAll(pg.getNotifyAll());
        canNotBeCompacted.addAll(pg.getCanNotBeCompacted());
        synch.addAll(pg.getSynch());
        threadNameToStart.putAll(pg.getThreadNameToStart());
        specialJoin.addAll(pg.getSpecialJoin());
        joinStmtToThread.putAll(pg.getJoinStmtToThread());
        threadAllocSites.addAll(pg.getThreadAllocSites());
        allocNodeToThread.putAll(pg.getAllocNodeToThread());
    }

    protected void buildPreds()
    {
        buildPredecessor(mainPegChain);
        Set maps = getStartToThread().entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            List runMethodChainList = (List)entry.getValue();
            Iterator it = runMethodChainList.iterator();
            while(it.hasNext()) 
            {
                Chain chain = (Chain)it.next();
                buildPredecessor(chain);
            }
        }

    }

    public void computeMonitorObjs()
    {
        Set maps = monitor.entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            FlowSet fs = (FlowSet)entry.getValue();
            Iterator it = fs.iterator();
            while(it.hasNext()) 
            {
                Object obj = it.next();
                if(!monitorObjs.contains(obj))
                    monitorObjs.add(obj);
            }
        }

    }

    protected boolean getNeedInlining()
    {
        return needInlining;
    }

    protected FlowSet getAllNodes()
    {
        return allNodes;
    }

    protected HashMap getUnitToSuccs()
    {
        return unitToSuccs;
    }

    protected HashMap getUnitToPreds()
    {
        return unitToPreds;
    }

    public Body getBody()
    {
        return body;
    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    public List getPredsOf(Object s)
    {
        if(!unitToPreds.containsKey(s))
            throw new RuntimeException((new StringBuilder()).append("Invalid stmt").append(s).toString());
        else
            return (List)unitToPreds.get(s);
    }

    public List getSuccsOf(Object s)
    {
        if(!unitToSuccs.containsKey(s))
            return new ArrayList();
        else
            return (List)unitToSuccs.get(s);
    }

    public Set getCanNotBeCompacted()
    {
        return canNotBeCompacted;
    }

    public int size()
    {
        return allNodes.size();
    }

    public Iterator mainIterator()
    {
        return mainPegChain.iterator();
    }

    public Iterator iterator()
    {
        return allNodes.iterator();
    }

    public String toString()
    {
        Iterator it = iterator();
        StringBuffer buf = new StringBuffer();
        List l;
        for(; it.hasNext(); buf.append((new StringBuilder()).append("succs: ").append(l).append("\n").toString()))
        {
            JPegStmt u = (JPegStmt)it.next();
            buf.append((new StringBuilder()).append("u is: ").append(u).append("\n").toString());
            l = new ArrayList();
            l.addAll(getPredsOf(u));
            buf.append((new StringBuilder()).append("preds: ").append(l).append("\n").toString());
            l = new ArrayList();
            l.addAll(getSuccsOf(u));
        }

        return buf.toString();
    }

    protected Set getExceHandlers()
    {
        return exceHandlers;
    }

    protected void setMonitor(Map m)
    {
        monitor = m;
    }

    public Map getMonitor()
    {
        return monitor;
    }

    public Set getMonitorObjs()
    {
        return monitorObjs;
    }

    protected Set getThreadAllocSites()
    {
        return threadAllocSites;
    }

    protected Set getSpecialJoin()
    {
        return specialJoin;
    }

    public HashSet getSynch()
    {
        return (HashSet)synch;
    }

    public Map getStartToThread()
    {
        return startToThread;
    }

    public Map getStartToAllocNodes()
    {
        return startToAllocNodes;
    }

    protected Map getWaitingNodes()
    {
        return waitingNodes;
    }

    public Map getNotifyAll()
    {
        return notifyAll;
    }

    protected Map getAllocNodeToObj()
    {
        return allocNodeToObj;
    }

    public Map getAllocNodeToThread()
    {
        return allocNodeToThread;
    }

    protected Map getThreadNameToStart()
    {
        return threadNameToStart;
    }

    public PegChain getMainPegChain()
    {
        return (PegChain)mainPegChain;
    }

    public Set getMethodsNeedingInlining()
    {
        return methodsNeedingInlining;
    }

    protected void testIterator()
    {
        System.out.println("********begin test iterator*******");
        for(Iterator testIt = iterator(); testIt.hasNext(); System.out.println(testIt.next()));
        System.out.println("********end test iterator*******");
        System.out.println((new StringBuilder()).append("=======size is: ").append(size()).toString());
    }

    public void testWaitingNodes()
    {
        System.out.println("------waiting---begin");
        Set maps = waitingNodes.entrySet();
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            System.out.println((new StringBuilder()).append("---key=  ").append(entry.getKey()).toString());
            FlowSet fs = (FlowSet)entry.getValue();
            if(fs.size() > 0)
            {
                System.out.println("**waiting nodes set:");
                Iterator it = fs.iterator();
                while(it.hasNext()) 
                {
                    JPegStmt unit = (JPegStmt)it.next();
                    System.out.println(unit.toString());
                }
            }
        } while(true);
        System.out.println("------------waitingnodes---ends--------");
    }

    protected void testStartToThread()
    {
        System.out.println("=====test startToThread ");
        Set maps = startToThread.entrySet();
        JPegStmt key;
        Tag tag;
        for(Iterator iter = maps.iterator(); iter.hasNext(); System.out.println((new StringBuilder()).append("---key=  ").append(tag).append(" ").append(key).toString()))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            key = (JPegStmt)entry.getKey();
            tag = (Tag)key.getTags().get(0);
        }

        System.out.println("=========startToThread--ends--------");
    }

    protected void testUnitToPeg(HashMap unitToPeg)
    {
        System.out.println("=====test unitToPeg ");
        Set maps = unitToPeg.entrySet();
        JPegStmt s;
        for(Iterator iter = maps.iterator(); iter.hasNext(); System.out.println((new StringBuilder()).append("--value= ").append(s).toString()))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            System.out.println((new StringBuilder()).append("---key=  ").append(entry.getKey()).toString());
            s = (JPegStmt)entry.getValue();
        }

        System.out.println("=========unitToPeg--ends--------");
    }

    protected void testUnitToSucc()
    {
        System.out.println("=====test unitToSucc ");
        Set maps = unitToSuccs.entrySet();
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            JPegStmt key = (JPegStmt)entry.getKey();
            Tag tag = (Tag)key.getTags().get(0);
            System.out.println((new StringBuilder()).append("---key=  ").append(tag).append(" ").append(key).toString());
            List list = (List)entry.getValue();
            if(list.size() > 0)
            {
                System.out.println((new StringBuilder()).append("**succ set: size: ").append(list.size()).toString());
                Iterator it = list.iterator();
                while(it.hasNext()) 
                {
                    JPegStmt stmt = (JPegStmt)it.next();
                    Tag tag1 = (Tag)stmt.getTags().get(0);
                    System.out.println((new StringBuilder()).append(tag1).append(" ").append(stmt).toString());
                }
            }
        } while(true);
        System.out.println("=========unitToSucc--ends--------");
    }

    protected void testUnitToPred()
    {
        System.out.println("=====test unitToPred ");
        Set maps = unitToPreds.entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            JPegStmt key = (JPegStmt)entry.getKey();
            Tag tag = (Tag)key.getTags().get(0);
            System.out.println((new StringBuilder()).append("---key=  ").append(tag).append(" ").append(key).toString());
            List list = (List)entry.getValue();
            System.out.println((new StringBuilder()).append("**pred set: size: ").append(list.size()).toString());
            Iterator it = list.iterator();
            while(it.hasNext()) 
            {
                JPegStmt stmt = (JPegStmt)it.next();
                Tag tag1 = (Tag)stmt.getTags().get(0);
                System.out.println((new StringBuilder()).append(tag1).append(" ").append(stmt).toString());
            }
        }

        System.out.println("=========unitToPred--ends--------");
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

    protected void testSynch()
    {
        Iterator it = synch.iterator();
        System.out.println("========test synch======");
        for(; it.hasNext(); System.out.println(it.next()));
        System.out.println("========end test synch======");
    }

    protected void testThreadNameToStart()
    {
        System.out.println("=====test ThreadNameToStart");
        Set maps = threadNameToStart.entrySet();
        JPegStmt stmt;
        Tag tag1;
        for(Iterator iter = maps.iterator(); iter.hasNext(); System.out.println((new StringBuilder()).append("value: ").append(tag1).append(" ").append(stmt).toString()))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            Object key = entry.getKey();
            System.out.println((new StringBuilder()).append("---key=  ").append(key).toString());
            stmt = (JPegStmt)entry.getValue();
            tag1 = (Tag)stmt.getTags().get(0);
        }

        System.out.println("=========ThreadNameToStart--ends--------");
    }

    protected void testJoinStmtToThread()
    {
        System.out.println("=====test JoinStmtToThread");
        Set maps = threadNameToStart.entrySet();
        java.util.Map.Entry entry;
        for(Iterator iter = maps.iterator(); iter.hasNext(); System.out.println((new StringBuilder()).append("value: ").append(entry.getValue()).toString()))
        {
            entry = (java.util.Map.Entry)iter.next();
            Object key = entry.getKey();
            System.out.println((new StringBuilder()).append("---key=  ").append(key).toString());
        }

        System.out.println("=========JoinStmtToThread--ends--------");
    }

    protected void testPegChain(Chain chain)
    {
        System.out.println("******** chain********");
        JPegStmt stmt;
        for(Iterator it = chain.iterator(); it.hasNext(); System.out.println(stmt.toString()))
            stmt = (JPegStmt)it.next();

    }

    protected void computeEdgeAndThreadNo()
    {
        Iterator it = iterator();
        int numberOfEdge;
        List succList;
        for(numberOfEdge = 0; it.hasNext(); numberOfEdge += succList.size())
            succList = getSuccsOf(it.next());

        numberOfEdge += startToThread.size();
        System.err.println((new StringBuilder()).append("**number of edges: ").append(numberOfEdge).toString());
        System.err.println((new StringBuilder()).append("**number of threads: ").append(startToThread.size() + 1).toString());
    }

    protected void testList(List list)
    {
        for(Iterator listIt = list.iterator(); listIt.hasNext(); System.out.println(listIt.next()));
    }

    protected void testSet(Set set, String name)
    {
        System.out.println((new StringBuilder()).append("$test set ").append(name).toString());
        Object s;
        for(Iterator setIt = set.iterator(); setIt.hasNext(); System.out.println(s))
            s = setIt.next();

    }

    public void testMonitor()
    {
        System.out.println((new StringBuilder()).append("=====test monitor size: ").append(monitor.size()).toString());
        Set maps = monitor.entrySet();
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            String key = (String)entry.getKey();
            System.out.println((new StringBuilder()).append("---key=  ").append(key).toString());
            FlowSet list = (FlowSet)entry.getValue();
            if(list.size() > 0)
            {
                System.out.println((new StringBuilder()).append("**set:  ").append(list.size()).toString());
                Iterator it = list.iterator();
                while(it.hasNext()) 
                {
                    Object obj = it.next();
                    if(obj instanceof JPegStmt)
                    {
                        JPegStmt stmt = (JPegStmt)obj;
                        Tag tag1 = (Tag)stmt.getTags().get(0);
                        System.out.println((new StringBuilder()).append(tag1).append(" ").append(stmt).toString());
                    } else
                    {
                        System.out.println("---list---");
                        for(Iterator listIt = ((List)obj).iterator(); listIt.hasNext();)
                        {
                            Object oo = listIt.next();
                            if(oo instanceof JPegStmt)
                            {
                                JPegStmt unit = (JPegStmt)oo;
                                Tag tag = (Tag)unit.getTags().get(0);
                                System.out.println((new StringBuilder()).append(tag).append(" ").append(unit).toString());
                            } else
                            {
                                System.out.println(oo);
                            }
                        }

                        System.out.println("---list--end-");
                    }
                }
            }
        } while(true);
        System.out.println("=========monitor--ends--------");
    }

    private List heads;
    private List tails;
    protected HashMap unitToSuccs;
    protected HashMap unitToPreds;
    private HashMap unitToPegMap;
    public HashMap startToThread;
    public HashMap startToAllocNodes;
    private HashMap waitingNodes;
    private Map startToBeginNodes;
    private HashMap notifyAll;
    private Set methodsNeedingInlining;
    private boolean needInlining;
    private Set synch;
    private Set specialJoin;
    private Body body;
    private Chain unitChain;
    private Chain mainPegChain;
    private FlowSet allNodes;
    private Map monitor;
    private Set canNotBeCompacted;
    private Set threadAllocSites;
    private File logFile;
    private FileWriter fileWriter;
    private Set monitorObjs;
    private Set exceHandlers;
    protected Map threadNo;
    protected Map threadNameToStart;
    protected Map allocNodeToObj;
    protected Map allocNodeToThread;
    protected Map joinStmtToThread;
    Set allocNodes;
    List inlineSites;
    Map synchObj;
    Set multiRunAllocNodes;
}
