// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiCalledMethods.java

package soot.jimple.toolkits.thread.mhp.findobject;

import java.util.*;
import soot.Scene;
import soot.SootMethod;
import soot.jimple.toolkits.thread.mhp.pegcallgraph.PegCallGraph;
import soot.toolkits.graph.CompleteUnitGraph;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.findobject:
//            MultiRunStatementsFinder

public class MultiCalledMethods
{

    MultiCalledMethods(PegCallGraph pcg, Set mcm)
    {
        multiCalledMethods = new HashSet();
        multiCalledMethods = mcm;
        byMCalledS0(pcg);
        finder1(pcg);
        finder2(pcg);
        propagate(pcg);
    }

    private void byMCalledS0(PegCallGraph pcg)
    {
        for(Iterator it = pcg.iterator(); it.hasNext();)
        {
            SootMethod sm = (SootMethod)it.next();
            soot.toolkits.graph.UnitGraph graph = new CompleteUnitGraph(sm.getActiveBody());
            soot.jimple.toolkits.callgraph.CallGraph callGraph = Scene.v().getCallGraph();
            MultiRunStatementsFinder finder = new MultiRunStatementsFinder(graph, sm, multiCalledMethods, callGraph);
            soot.toolkits.scalar.FlowSet flowset = finder.getMultiRunStatements();
        }

    }

    private void propagate(PegCallGraph pcg)
    {
        Set visited = new HashSet();
        List reachable = new ArrayList();
        reachable.addAll(multiCalledMethods);
        do
        {
            if(reachable.size() < 1)
                break;
            SootMethod popped = (SootMethod)reachable.remove(0);
            if(!visited.contains(popped))
            {
                if(!multiCalledMethods.contains(popped))
                    multiCalledMethods.add(popped);
                visited.add(popped);
                Iterator succIt = pcg.getSuccsOf(popped).iterator();
                while(succIt.hasNext()) 
                {
                    Object succ = succIt.next();
                    reachable.add((SootMethod)succ);
                }
            }
        } while(true);
    }

    private void finder1(PegCallGraph pcg)
    {
        Set clinitMethods = pcg.getClinitMethods();
        for(Iterator it = pcg.iterator(); it.hasNext();)
        {
            Object head = it.next();
            Set gray = new HashSet();
            LinkedList queue = new LinkedList();
            queue.add(head);
            while(queue.size() > 0) 
            {
                Object root = queue.getFirst();
                Iterator succsIt = pcg.getSuccsOf(root).iterator();
                do
                {
                    if(!succsIt.hasNext())
                        break;
                    Object succ = succsIt.next();
                    if(!gray.contains(succ))
                    {
                        gray.add(succ);
                        queue.addLast(succ);
                    } else
                    if(!clinitMethods.contains(succ))
                        multiCalledMethods.add((SootMethod)succ);
                } while(true);
                queue.remove(root);
            }
        }

    }

    private void finder2(PegCallGraph pcg)
    {
        pcg.trim();
        Set first = new HashSet();
        Set second = new HashSet();
        Iterator it = pcg.iterator();
        do
        {
            if(!it.hasNext())
                break;
            SootMethod s = (SootMethod)it.next();
            if(!second.contains(s))
                visitNode(s, pcg, first, second);
        } while(true);
    }

    private void visitNode(SootMethod node, PegCallGraph pcg, Set first, Set second)
    {
        if(first.contains(node))
        {
            second.add(node);
            if(!multiCalledMethods.contains(node))
                multiCalledMethods.add(node);
        } else
        {
            first.add(node);
        }
        Iterator it = pcg.getTrimSuccsOf(node).iterator();
        do
        {
            if(!it.hasNext())
                break;
            SootMethod succ = (SootMethod)it.next();
            if(!second.contains(succ))
                visitNode(succ, pcg, first, second);
        } while(true);
    }

    public Set getMultiCalledMethods()
    {
        return multiCalledMethods;
    }

    Set multiCalledMethods;
}
