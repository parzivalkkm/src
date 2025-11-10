// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorAnalysis.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Timers;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.tagkit.Tag;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            MonitorSet, MonitorDepth, PegChain, PegGraph

public class MonitorAnalysis extends ForwardFlowAnalysis
{

    public MonitorAnalysis(PegGraph g)
    {
        super(g);
        this.g = g;
        doAnalysis();
        g.setMonitor(monitor);
    }

    protected void doAnalysis()
    {
        LinkedList changedUnits = new LinkedList();
        HashSet changedUnitsSet = new HashSet();
        int numNodes = graph.size();
        int numComputations = 0;
        createWorkList(changedUnits, changedUnitsSet);
        for(Iterator it = graph.getHeads().iterator(); it.hasNext(); valueBefore.add(entryInitialFlow()))
        {
            Object s = it.next();
            nodes.add(s);
        }

        Object previousAfterFlow = newInitialFlow();
        while(!changedUnits.isEmpty()) 
        {
            Object s = changedUnits.removeFirst();
            changedUnitsSet.remove(s);
            int pos = nodes.indexOf(s);
            copy(valueAfter.elementAt(pos), previousAfterFlow);
            List preds = graph.getPredsOf(s);
            Object beforeFlow = valueBefore.elementAt(pos);
            if(preds.size() == 1)
                copy(valueAfter.elementAt(nodes.indexOf(preds.get(0))), beforeFlow);
            else
            if(preds.size() != 0)
            {
                Iterator predIt = preds.iterator();
                Object obj = predIt.next();
                copy(valueAfter.elementAt(nodes.indexOf(obj)), beforeFlow);
                do
                {
                    if(!predIt.hasNext())
                        break;
                    JPegStmt stmt = (JPegStmt)predIt.next();
                    if(!stmt.equals(obj) && nodes.indexOf(stmt) >= 0)
                    {
                        Object otherBranchFlow = valueAfter.elementAt(nodes.indexOf(stmt));
                        merge(beforeFlow, otherBranchFlow, beforeFlow);
                    }
                } while(true);
            }
            Object afterFlow = valueAfter.elementAt(nodes.indexOf(s));
            flowThrough(beforeFlow, s, afterFlow);
            valueAfter.set(nodes.indexOf(s), afterFlow);
            numComputations++;
            if(!afterFlow.equals(previousAfterFlow))
            {
                Iterator succIt = graph.getSuccsOf(s).iterator();
                while(succIt.hasNext()) 
                {
                    Object succ = succIt.next();
                    if(!changedUnitsSet.contains(succ))
                    {
                        changedUnits.addLast(succ);
                        changedUnitsSet.add(succ);
                    }
                }
            }
        }
        Timers.v().totalFlowNodes += numNodes;
        Timers.v().totalFlowComputations += numComputations;
    }

    protected void merge(Object in1, Object in2, Object out)
    {
        MonitorSet inSet1 = (MonitorSet)in1;
        MonitorSet inSet2 = (MonitorSet)in2;
        MonitorSet outSet = (MonitorSet)out;
        inSet1.intersection(inSet2, outSet);
    }

    protected void flowThrough(Object inValue, Object unit, Object outValue)
    {
        MonitorSet in = (MonitorSet)inValue;
        MonitorSet out = (MonitorSet)outValue;
        JPegStmt s = (JPegStmt)unit;
        Tag tag = (Tag)s.getTags().get(0);
        in.copy(out);
        if(in.size() > 0 && !s.getName().equals("waiting") && !s.getName().equals("notified-entry"))
            updateMonitor(in, unit);
        String objName = s.getObject();
        if(s.getName().equals("entry") || s.getName().equals("exit"))
        {
            if(out.contains("&"))
                out.remove("&");
            Object obj = out.getMonitorDepth(objName);
            if(obj == null)
            {
                if(s.getName().equals("entry"))
                {
                    MonitorDepth md = new MonitorDepth(objName, 1);
                    out.add(md);
                }
            } else
            if(obj instanceof MonitorDepth)
            {
                MonitorDepth md = (MonitorDepth)obj;
                if(s.getName().equals("entry"))
                    md.increaseDepth();
                else
                if(md.getDepth() > 1)
                    md.decreaseDepth();
                else
                if(md.getDepth() == 1)
                    out.remove(md);
                else
                    throw new RuntimeException((new StringBuilder()).append("The monitor depth can not be decreased at  ").append(unit).toString());
            } else
            {
                throw new RuntimeException("MonitorSet contains non MonitorDepth element!");
            }
        }
    }

    protected void copy(Object source, Object dest)
    {
        MonitorSet sourceSet = (MonitorSet)source;
        MonitorSet destSet = (MonitorSet)dest;
        sourceSet.copy(destSet);
    }

    protected Object entryInitialFlow()
    {
        return new MonitorSet();
    }

    protected Object newInitialFlow()
    {
        MonitorSet fullSet = new MonitorSet();
        fullSet.add("&");
        return fullSet;
    }

    private void updateMonitor(MonitorSet ms, Object unit)
    {
        Iterator it = ms.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object obj = it.next();
            if(obj instanceof MonitorDepth)
            {
                MonitorDepth md = (MonitorDepth)obj;
                String objName = md.getObjName();
                if(monitor.containsKey(objName))
                {
                    if(md.getDepth() > 0)
                        ((FlowSet)monitor.get(objName)).add(unit);
                } else
                {
                    FlowSet monitorObjs = new ArraySparseSet();
                    monitorObjs.add(unit);
                    monitor.put(objName, monitorObjs);
                }
            }
        } while(true);
    }

    private void createWorkList(LinkedList changedUnits, HashSet changedUnitsSet)
    {
        createWorkList(changedUnits, changedUnitsSet, g.getMainPegChain());
        Set maps = g.getStartToThread().entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            List runMethodChainList = (List)entry.getValue();
            Iterator it = runMethodChainList.iterator();
            while(it.hasNext()) 
            {
                PegChain chain = (PegChain)it.next();
                createWorkList(changedUnits, changedUnitsSet, chain);
            }
        }

    }

    public void computeSynchNodes()
    {
        int num = 0;
        Set maps = monitor.entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            FlowSet fs = (FlowSet)entry.getValue();
            num += fs.size();
        }

        System.err.println((new StringBuilder()).append("synch objects: ").append(num).toString());
    }

    private void createWorkList(LinkedList changedUnits, HashSet changedUnitsSet, PegChain chain)
    {
        Iterator it = chain.getHeads().iterator();
        Set gray = new HashSet();
        do
        {
            if(!it.hasNext())
                break;
            Object head = it.next();
            if(!gray.contains(head))
                visitNode(gray, head, changedUnits, changedUnitsSet);
        } while(true);
    }

    private void visitNode(Set gray, Object obj, LinkedList changedUnits, HashSet changedUnitsSet)
    {
        gray.add(obj);
        changedUnits.addLast(obj);
        changedUnitsSet.add(obj);
        nodes.add(obj);
        valueBefore.add(newInitialFlow());
        valueAfter.add(newInitialFlow());
        Iterator succsIt = graph.getSuccsOf(obj).iterator();
        if(g.getSuccsOf(obj).size() > 0)
            do
            {
                if(!succsIt.hasNext())
                    break;
                Object succ = succsIt.next();
                if(!gray.contains(succ))
                    visitNode(gray, succ, changedUnits, changedUnitsSet);
            } while(true);
    }

    public Map getMonitor()
    {
        return monitor;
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
                    JPegStmt stmt = (JPegStmt)it.next();
                    Tag tag1 = (Tag)stmt.getTags().get(0);
                    System.out.println((new StringBuilder()).append(tag1).append(" ").append(stmt).toString());
                }
            }
        } while(true);
        System.out.println("=========monitor--ends--------");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/mhp/MonitorAnalysis);
    private PegGraph g;
    private final HashMap monitor = new HashMap();
    private final Vector nodes = new Vector();
    private final Vector valueBefore = new Vector();
    private final Vector valueAfter = new Vector();

}
