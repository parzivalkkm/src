// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AStar.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm, Toolkit

public class AStar
    implements Algorithm
{
    protected class AStarNode
    {

        public Node node;
        public AStarNode parent;
        public Edge edge;
        public double g;
        public double h;
        public double rank;
        final AStar this$0;

        public AStarNode(Node node, Edge edge, AStarNode parent, double g, double h)
        {
            this$0 = AStar.this;
            super();
            this.node = node;
            this.edge = edge;
            this.parent = parent;
            this.g = g;
            this.h = h;
            rank = g + h;
        }
    }

    public static class DistanceCosts
        implements Costs
    {

        public double heuristic(Node node, Node target)
        {
            double xy1[] = Toolkit.nodePosition(node);
            double xy2[] = Toolkit.nodePosition(target);
            double x = xy2[0] - xy1[0];
            double y = xy2[1] - xy1[1];
            double z = xy1.length <= 2 || xy2.length <= 2 ? 0.0D : xy2[2] - xy1[2];
            return Math.sqrt(x * x + y * y + z * z);
        }

        public double cost(Node parent, Edge edge, Node next)
        {
            return Toolkit.edgeLength(edge);
        }

        public DistanceCosts()
        {
        }
    }

    public static class DefaultCosts
        implements Costs
    {

        public double heuristic(Node node, Node target)
        {
            return 0.0D;
        }

        public double cost(Node parent, Edge edge, Node next)
        {
            if(edge != null && edge.hasNumber(weightAttribute))
                return Double.valueOf(edge.getNumber(weightAttribute)).doubleValue();
            else
                return 1.0D;
        }

        protected String weightAttribute;

        public DefaultCosts()
        {
            weightAttribute = "weight";
        }

        public DefaultCosts(String weightAttributeName)
        {
            weightAttribute = "weight";
            weightAttribute = weightAttributeName;
        }
    }

    public static interface Costs
    {

        public abstract double heuristic(Node node, Node node1);

        public abstract double cost(Node node, Edge edge, Node node1);
    }


    public AStar()
    {
        costs = new DefaultCosts();
        open = new HashMap();
        closed = new HashMap();
        pathFound = false;
    }

    public AStar(Graph graph)
    {
        costs = new DefaultCosts();
        open = new HashMap();
        closed = new HashMap();
        pathFound = false;
        init(graph);
    }

    public AStar(Graph graph, String src, String trg)
    {
        this(graph);
        setSource(src);
        setTarget(trg);
    }

    public void setSource(String nodeName)
    {
        clearAll();
        source = nodeName;
    }

    public void setTarget(String nodeName)
    {
        clearAll();
        target = nodeName;
    }

    public void setCosts(Costs costs)
    {
        this.costs = costs;
    }

    public void init(Graph graph)
    {
        clearAll();
        this.graph = graph;
    }

    public void compute()
    {
        if(source != null && target != null)
        {
            Node sourceNode = graph.getNode(source);
            Node targetNode = graph.getNode(target);
            if(sourceNode == null)
                throw new RuntimeException((new StringBuilder()).append("source node '").append(source).append("' does not exist in the graph").toString());
            if(targetNode == null)
                throw new RuntimeException((new StringBuilder()).append("target node '").append(target).append("' does not exist in the graph").toString());
            aStar(sourceNode, targetNode);
        }
    }

    public Path getShortestPath()
    {
        return result;
    }

    public boolean noPathFound()
    {
        return !pathFound;
    }

    public Path buildPath(AStarNode target)
    {
        Path path = new Path();
        ArrayList thePath = new ArrayList();
        for(AStarNode node = target; node != null; node = node.parent)
            thePath.add(node);

        int n = thePath.size();
        if(n > 1)
        {
            AStarNode current = (AStarNode)thePath.get(n - 1);
            AStarNode follow = (AStarNode)thePath.get(n - 2);
            path.add(current.node, follow.edge);
            current = follow;
            for(int i = n - 3; i >= 0; i--)
            {
                follow = (AStarNode)thePath.get(i);
                path.add(follow.edge);
                current = follow;
            }

        }
        return path;
    }

    public void compute(String source, String target)
    {
        setSource(source);
        setTarget(target);
        compute();
    }

    protected void clearAll()
    {
        open.clear();
        closed.clear();
        result = null;
        pathFound = false;
    }

    protected void aStar(Node sourceNode, Node targetNode)
    {
        clearAll();
        open.put(sourceNode, new AStarNode(sourceNode, null, null, 0.0D, costs.heuristic(sourceNode, targetNode)));
        pathFound = false;
        while(!open.isEmpty()) 
        {
            AStarNode current = getNextBetterNode();
            if(!$assertionsDisabled && current == null)
                throw new AssertionError();
            if(current.node == targetNode)
                if(!$assertionsDisabled && current.edge == null)
                {
                    throw new AssertionError();
                } else
                {
                    pathFound = true;
                    result = buildPath(current);
                    return;
                }
            open.remove(current.node);
            closed.put(current.node, current);
            Iterator nexts = current.node.getLeavingEdgeIterator();
            while(nexts.hasNext()) 
            {
                Edge edge = (Edge)nexts.next();
                Node next = edge.getOpposite(current.node);
                double h = costs.heuristic(next, targetNode);
                double g = current.g + costs.cost(current.node, edge, next);
                double f = g + h;
                AStarNode alreadyInOpen = (AStarNode)open.get(next);
                if(alreadyInOpen == null || alreadyInOpen.rank > f)
                {
                    AStarNode alreadyInClosed = (AStarNode)closed.get(next);
                    if(alreadyInClosed == null || alreadyInClosed.rank > f)
                    {
                        closed.remove(next);
                        open.put(next, new AStarNode(next, edge, current, g, h));
                    }
                }
            }
        }
    }

    protected AStarNode getNextBetterNode()
    {
        double min = 3.4028234663852886E+038D;
        AStarNode theChosenOne = null;
        Iterator i$ = open.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            AStarNode node = (AStarNode)i$.next();
            if(node.rank < min)
            {
                theChosenOne = node;
                min = node.rank;
            }
        } while(true);
        return theChosenOne;
    }

    protected Graph graph;
    protected String source;
    protected String target;
    protected Costs costs;
    protected HashMap open;
    protected HashMap closed;
    protected Path result;
    protected boolean pathFound;
    static final boolean $assertionsDisabled = !org/graphstream/algorithm/AStar.desiredAssertionStatus();

}
