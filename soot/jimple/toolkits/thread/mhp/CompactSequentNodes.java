// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactSequentNodes.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            TopologicalSorter, PegGraph

public class CompactSequentNodes
{

    public CompactSequentNodes(PegGraph pg)
    {
        compactNodes = 0L;
        add = 0L;
        Chain mainPegChain = pg.getMainPegChain();
        compactGraph(mainPegChain, pg);
        compactStartChain(pg);
        System.err.println((new StringBuilder()).append("compact seq. node: ").append(compactNodes).toString());
        System.err.println((new StringBuilder()).append("number of compacting seq. nodes: ").append(add).toString());
    }

    private void compactGraph(Chain chain, PegGraph peg)
    {
        Set canNotBeCompacted = peg.getCanNotBeCompacted();
        List list = computeSequentNodes(chain, peg);
        Iterator it = list.iterator();
        do
        {
            if(!it.hasNext())
                break;
            List s = (List)it.next();
            if(!checkIfContainsElemsCanNotBeCompacted(s, canNotBeCompacted))
            {
                add++;
                compact(s, chain, peg);
            }
        } while(true);
    }

    private void compactStartChain(PegGraph graph)
    {
        Set maps = graph.getStartToThread().entrySet();
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            List runMethodChainList = (List)entry.getValue();
            Iterator it = runMethodChainList.iterator();
            while(it.hasNext()) 
            {
                Chain chain = (Chain)it.next();
                compactGraph(chain, graph);
            }
        }

    }

    private List computeSequentNodes(Chain chain, PegGraph pg)
    {
        Set gray = new HashSet();
        List sequentNodes = new ArrayList();
        Set canNotBeCompacted = pg.getCanNotBeCompacted();
        TopologicalSorter ts = new TopologicalSorter(chain, pg);
        ListIterator it = ts.sorter().listIterator();
        do
        {
            if(!it.hasNext())
                break;
            Object node = it.next();
            List list = new ArrayList();
            if(!gray.contains(node))
            {
                visitNode(pg, node, list, canNotBeCompacted, gray);
                if(list.size() > 1)
                {
                    gray.addAll(list);
                    sequentNodes.add(list);
                }
            }
        } while(true);
        return sequentNodes;
    }

    private void visitNode(PegGraph pg, Object node, List list, Set canNotBeCompacted, Set gray)
    {
        if(pg.getPredsOf(node).size() == 1 && pg.getSuccsOf(node).size() == 1 && !canNotBeCompacted.contains(node) && !gray.contains(node))
        {
            list.add(node);
            Object o;
            for(Iterator it = pg.getSuccsOf(node).iterator(); it.hasNext(); visitNode(pg, o, list, canNotBeCompacted, gray))
                o = it.next();

        }
    }

    private boolean checkIfContainsElemsCanNotBeCompacted(List list, Set canNotBeCompacted)
    {
        for(Iterator sccIt = list.iterator(); sccIt.hasNext();)
        {
            Object node = sccIt.next();
            if(canNotBeCompacted.contains(node))
                return true;
        }

        return false;
    }

    private void compact(List list, Chain chain, PegGraph peg)
    {
        Iterator it = list.iterator();
        FlowSet allNodes = peg.getAllNodes();
        HashMap unitToSuccs = peg.getUnitToSuccs();
        HashMap unitToPreds = peg.getUnitToPreds();
        List newPreds = new ArrayList();
        List newSuccs = new ArrayList();
        while(it.hasNext()) 
        {
            Object s = it.next();
            Iterator predsIt = peg.getPredsOf(s).iterator();
            do
            {
                if(!predsIt.hasNext())
                    break;
                Object pred = predsIt.next();
                List succsOfPred = peg.getSuccsOf(pred);
                succsOfPred.remove(s);
                if(!list.contains(pred))
                {
                    newPreds.add(pred);
                    succsOfPred.add(list);
                }
            } while(true);
            Iterator succsIt = peg.getSuccsOf(s).iterator();
            while(succsIt.hasNext()) 
            {
                Object succ = succsIt.next();
                List predsOfSucc = peg.getPredsOf(succ);
                predsOfSucc.remove(s);
                if(!list.contains(succ))
                {
                    newSuccs.add(succ);
                    predsOfSucc.add(list);
                }
            }
        }
        unitToSuccs.put(list, newSuccs);
        unitToPreds.put(list, newPreds);
        allNodes.add(list);
        chain.add(list);
        updateMonitor(peg, list);
        Object s;
        for(it = list.iterator(); it.hasNext(); unitToPreds.remove(s))
        {
            s = it.next();
            chain.remove(s);
            allNodes.remove(s);
            unitToSuccs.remove(s);
        }

        compactNodes += list.size();
    }

    private void updateMonitor(PegGraph pg, List list)
    {
        Set maps = pg.getMonitor().entrySet();
        Iterator iter = maps.iterator();
label0:
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            FlowSet fs = (FlowSet)entry.getValue();
            Iterator it = list.iterator();
            Object obj;
            do
            {
                if(!it.hasNext())
                    continue label0;
                obj = it.next();
            } while(!fs.contains(obj));
            fs.add(list);
        } while(true);
    }

    long compactNodes;
    long add;
}
