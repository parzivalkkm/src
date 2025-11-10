// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StronglyConnectedComponents.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;
import soot.util.StationaryArrayList;

// Referenced classes of package soot.toolkits.graph:
//            HashMutableDirectedGraph, DirectedGraph, MutableDirectedGraph

/**
 * @deprecated Class StronglyConnectedComponents is deprecated
 */

public class StronglyConnectedComponents
{

    public StronglyConnectedComponents(DirectedGraph g)
    {
        componentList = new ArrayList();
        sccGraph = new HashMutableDirectedGraph();
        nodeToColor = new HashMap((3 * g.size()) / 2, 0.7F);
        indexStack = new int[g.size()];
        nodeStack = new Object[g.size()];
        Iterator nodeIt = g.iterator();
        do
        {
            if(!nodeIt.hasNext())
                break;
            Object s = nodeIt.next();
            if(nodeToColor.get(s) == null)
                visitNode(g, s);
        } while(true);
        nodeToColor = new HashMap(3 * g.size(), 0.7F);
        Iterator revNodeIt = finishingOrder.iterator();
        do
        {
            if(!revNodeIt.hasNext())
                break;
            Object s = revNodeIt.next();
            if(nodeToColor.get(s) == null)
            {
                List currentComponent = null;
                currentComponent = new StationaryArrayList();
                nodeToComponent.put(s, currentComponent);
                sccGraph.addNode(currentComponent);
                componentList.add(currentComponent);
                visitRevNode(g, s, currentComponent);
            }
        } while(true);
        componentList = Collections.unmodifiableList(componentList);
        if(Options.v().verbose())
        {
            logger.debug("Done computing scc components");
            logger.debug((new StringBuilder()).append("number of nodes in underlying graph: ").append(g.size()).toString());
            logger.debug((new StringBuilder()).append("number of components: ").append(sccGraph.size()).toString());
        }
    }

    private void visitNode(DirectedGraph graph, Object startNode)
    {
        last = 0;
        nodeToColor.put(startNode, Visited);
        nodeStack[last] = startNode;
        indexStack[last++] = -1;
        do
        {
            if(last <= 0)
                break;
            int toVisitIndex = ++indexStack[last - 1];
            Object toVisitNode = nodeStack[last - 1];
            if(toVisitIndex >= graph.getSuccsOf(toVisitNode).size())
            {
                finishingOrder.addFirst(toVisitNode);
                last--;
            } else
            {
                Object childNode = graph.getSuccsOf(toVisitNode).get(toVisitIndex);
                if(nodeToColor.get(childNode) == null)
                {
                    nodeToColor.put(childNode, Visited);
                    nodeStack[last] = childNode;
                    indexStack[last++] = -1;
                }
            }
        } while(true);
    }

    private void visitRevNode(DirectedGraph graph, Object startNode, List currentComponent)
    {
        last = 0;
        nodeToColor.put(startNode, Visited);
        nodeStack[last] = startNode;
        indexStack[last++] = -1;
        do
        {
            if(last <= 0)
                break;
            int toVisitIndex = ++indexStack[last - 1];
            Object toVisitNode = nodeStack[last - 1];
            if(toVisitIndex >= graph.getPredsOf(toVisitNode).size())
            {
                currentComponent.add(toVisitNode);
                nodeToComponent.put(toVisitNode, currentComponent);
                nodeToColor.put(toVisitNode, Black);
                last--;
            } else
            {
                Object childNode = graph.getPredsOf(toVisitNode).get(toVisitIndex);
                if(nodeToColor.get(childNode) == null)
                {
                    nodeToColor.put(childNode, Visited);
                    nodeStack[last] = childNode;
                    indexStack[last++] = -1;
                } else
                if(nodeToColor.get(childNode) == Black && nodeToComponent.get(childNode) != currentComponent)
                    sccGraph.addEdge(nodeToComponent.get(childNode), currentComponent);
            }
        } while(true);
    }

    public boolean equivalent(Object a, Object b)
    {
        return nodeToComponent.get(a) == nodeToComponent.get(b);
    }

    public List getComponents()
    {
        return componentList;
    }

    public List getComponentOf(Object a)
    {
        return (List)nodeToComponent.get(a);
    }

    public DirectedGraph getSuperGraph()
    {
        return sccGraph;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/StronglyConnectedComponents);
    private HashMap nodeToColor;
    private static final Object Visited = new Object();
    private static final Object Black = new Object();
    private final LinkedList finishingOrder = new LinkedList();
    private List componentList;
    private final HashMap nodeToComponent = new HashMap();
    MutableDirectedGraph sccGraph;
    private final int indexStack[];
    private final Object nodeStack[];
    private int last;

}
