// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegCallGraphToDot.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.toolkits.graph.DirectedGraph;
import soot.util.dot.*;

public class PegCallGraphToDot
{

    public PegCallGraphToDot(DirectedGraph graph, boolean onepage, String name)
    {
        onepage = onepage;
        toDotFile(name, graph, "PegCallGraph");
    }

    public static void toDotFile(String methodname, DirectedGraph graph, String graphname)
    {
        int sequence = 0;
        nodecount = 0;
        Hashtable nodeindex = new Hashtable(graph.size());
        DotGraph canvas = new DotGraph(methodname);
        if(!onepage)
            canvas.setPageSize(8.5D, 11D);
        canvas.setNodeShape("box");
        canvas.setGraphLabel(graphname);
        Iterator nodesIt = graph.iterator();
        do
        {
            if(!nodesIt.hasNext())
                break;
            Object node = nodesIt.next();
            if(node instanceof List)
            {
                String listName = (new StringBuilder()).append("list").append((new Integer(sequence++)).toString()).toString();
                String nodeName = makeNodeName(getNodeOrder(nodeindex, listName));
                listNodeName.put(node, listName);
            }
        } while(true);
        for(nodesIt = graph.iterator(); nodesIt.hasNext();)
        {
            Object node = nodesIt.next();
            String nodeName = null;
            if(node instanceof List)
                nodeName = makeNodeName(getNodeOrder(nodeindex, listNodeName.get(node)));
            else
                nodeName = makeNodeName(getNodeOrder(nodeindex, node));
            Iterator succsIt = graph.getSuccsOf(node).iterator();
            while(succsIt.hasNext()) 
            {
                Object s = succsIt.next();
                String succName = null;
                if(s instanceof List)
                {
                    succName = makeNodeName(getNodeOrder(nodeindex, listNodeName.get(s)));
                } else
                {
                    Object succ = s;
                    succName = makeNodeName(getNodeOrder(nodeindex, succ));
                }
                canvas.drawEdge(nodeName, succName);
            }
        }

        if(!isBrief)
        {
            nodesIt = nodeindex.keySet().iterator();
            do
            {
                if(!nodesIt.hasNext())
                    break;
                Object node = nodesIt.next();
                if(node != null)
                {
                    String nodename = makeNodeName(getNodeOrder(nodeindex, node));
                    DotGraphNode dotnode = canvas.getNode(nodename);
                    if(dotnode != null)
                        dotnode.setLabel(node.toString());
                }
            } while(true);
        }
        canvas.plot("pecg.dot");
        listNodeName.clear();
    }

    private static int getNodeOrder(Hashtable nodeindex, Object node)
    {
        Integer index = (Integer)nodeindex.get(node);
        if(index == null)
        {
            index = new Integer(nodecount++);
            nodeindex.put(node, index);
        }
        return index.intValue();
    }

    private static String makeNodeName(int index)
    {
        return (new StringBuilder()).append("N").append(index).toString();
    }

    public static boolean isBrief = false;
    private static final Map listNodeName = new HashMap();
    public static boolean onepage = true;
    private static int nodecount = 0;

}
