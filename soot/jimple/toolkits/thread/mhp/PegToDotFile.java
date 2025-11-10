// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegToDotFile.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.tagkit.Tag;
import soot.util.Chain;
import soot.util.dot.*;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            PegGraph

public class PegToDotFile
{

    public PegToDotFile(PegGraph graph, boolean onepage, String name)
    {
        onepage = onepage;
        toDotFile(name, graph, "PEG graph");
    }

    public static void toDotFile(String methodname, PegGraph graph, String graphname)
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
        for(nodesIt = graph.mainIterator(); nodesIt.hasNext();)
        {
            Object node = nodesIt.next();
            String nodeName = null;
            if(node instanceof List)
            {
                nodeName = makeNodeName(getNodeOrder(nodeindex, listNodeName.get(node)));
            } else
            {
                Tag tag = (Tag)((JPegStmt)node).getTags().get(0);
                nodeName = makeNodeName(getNodeOrder(nodeindex, (new StringBuilder()).append(tag).append(" ").append(node).toString()));
                if(((JPegStmt)node).getName().equals("start"))
                    startNodeToName.put(node, nodeName);
            }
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
                    JPegStmt succ = (JPegStmt)s;
                    Tag succTag = (Tag)succ.getTags().get(0);
                    succName = makeNodeName(getNodeOrder(nodeindex, (new StringBuilder()).append(succTag).append(" ").append(succ).toString()));
                }
                canvas.drawEdge(nodeName, succName);
            }
        }

        System.out.println("Drew main chain");
        System.out.println((new StringBuilder()).append("while printing, startToThread has size ").append(graph.getStartToThread().size()).toString());
        Set maps = graph.getStartToThread().entrySet();
        System.out.println((new StringBuilder()).append("maps has size ").append(maps.size()).toString());
        for(Iterator iter = maps.iterator(); iter.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            Object startNode = entry.getKey();
            System.out.println((new StringBuilder()).append("startNode is: ").append(startNode).toString());
            String startNodeName = (String)startNodeToName.get(startNode);
            System.out.println((new StringBuilder()).append("startNodeName is: ").append(startNodeName).toString());
            List runMethodChainList = (List)entry.getValue();
            Iterator it = runMethodChainList.iterator();
            while(it.hasNext()) 
            {
                Chain chain = (Chain)it.next();
                Iterator subNodesIt = chain.iterator();
                boolean firstNode = false;
                while(subNodesIt.hasNext()) 
                {
                    Object node = subNodesIt.next();
                    String nodeName = null;
                    if(node instanceof List)
                    {
                        nodeName = makeNodeName(getNodeOrder(nodeindex, listNodeName.get(node)));
                        System.out.println("Didn't draw list node");
                    } else
                    {
                        if(((JPegStmt)node).getName().equals("begin"))
                            firstNode = true;
                        Tag tag = (Tag)((JPegStmt)node).getTags().get(0);
                        nodeName = makeNodeName(getNodeOrder(nodeindex, (new StringBuilder()).append(tag).append(" ").append(node).toString()));
                        if(((JPegStmt)node).getName().equals("start"))
                            startNodeToName.put(node, nodeName);
                        if(firstNode)
                        {
                            if(startNodeName == null)
                                System.out.println("00000000startNodeName is null ");
                            if(nodeName == null)
                                System.out.println("00000000nodeName is null ");
                            DotGraphEdge startThreadEdge = canvas.drawEdge(startNodeName, nodeName);
                            startThreadEdge.setStyle("dotted");
                            firstNode = false;
                        }
                    }
                    Iterator succsIt = graph.getSuccsOf(node).iterator();
                    while(succsIt.hasNext()) 
                    {
                        Object succ = succsIt.next();
                        String threadNodeName = null;
                        if(succ instanceof List)
                        {
                            threadNodeName = makeNodeName(getNodeOrder(nodeindex, listNodeName.get(succ)));
                        } else
                        {
                            JPegStmt succStmt = (JPegStmt)succ;
                            Tag succTag = (Tag)succStmt.getTags().get(0);
                            threadNodeName = makeNodeName(getNodeOrder(nodeindex, (new StringBuilder()).append(succTag).append(" ").append(succStmt).toString()));
                        }
                        canvas.drawEdge(nodeName, threadNodeName);
                    }
                }
            }
        }

        if(!isBrief)
        {
            Object node;
            DotGraphNode dotnode;
            for(nodesIt = nodeindex.keySet().iterator(); nodesIt.hasNext(); dotnode.setLabel(node.toString()))
            {
                node = nodesIt.next();
                String nodename = makeNodeName(getNodeOrder(nodeindex, node));
                dotnode = canvas.getNode(nodename);
            }

        }
        canvas.plot("peg.dot");
        listNodeName.clear();
        startNodeToName.clear();
    }

    private static int getNodeOrder(Hashtable nodeindex, Object node)
    {
        if(node == null)
        {
            System.out.println("----node is null-----");
            return 0;
        }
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

    public static final int UNITGRAPH = 0;
    public static final int BLOCKGRAPH = 1;
    public static final int ARRAYBLOCK = 2;
    public static int graphtype = 0;
    public static boolean isBrief = false;
    private static final Map listNodeName = new HashMap();
    private static final Map startNodeToName = new HashMap();
    public static boolean onepage = true;
    private static int nodecount = 0;

}
