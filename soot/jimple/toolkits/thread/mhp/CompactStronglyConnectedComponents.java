// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactStronglyConnectedComponents.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            SCC, PegGraph

public class CompactStronglyConnectedComponents
{

    public CompactStronglyConnectedComponents(PegGraph pg)
    {
        compactNodes = 0L;
        add = 0L;
        Chain mainPegChain = pg.getMainPegChain();
        compactGraph(mainPegChain, pg);
        compactStartChain(pg);
        System.err.println((new StringBuilder()).append("compact SCC nodes: ").append(compactNodes).toString());
        System.err.println((new StringBuilder()).append(" number of compacting scc nodes: ").append(add).toString());
    }

    private void compactGraph(Chain chain, PegGraph peg)
    {
        Set canNotBeCompacted = peg.getCanNotBeCompacted();
        SCC scc = new SCC(chain.iterator(), peg);
        List sccList = scc.getSccList();
        Iterator sccListIt = sccList.iterator();
        do
        {
            if(!sccListIt.hasNext())
                break;
            List s = (List)sccListIt.next();
            if(s.size() > 1 && !checkIfContainsElemsCanNotBeCompacted(s, canNotBeCompacted))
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

    private boolean checkIfContainsElemsCanNotBeCompacted(List list, Set canNotBeCompacted)
    {
        for(Iterator sccIt = list.iterator(); sccIt.hasNext();)
        {
            JPegStmt node = (JPegStmt)sccIt.next();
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
            JPegStmt s = (JPegStmt)it.next();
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
        JPegStmt s;
        for(it = list.iterator(); it.hasNext(); unitToPreds.remove(s))
        {
            s = (JPegStmt)it.next();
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
