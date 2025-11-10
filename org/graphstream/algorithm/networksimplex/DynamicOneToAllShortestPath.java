// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicOneToAllShortestPath.java

package org.graphstream.algorithm.networksimplex;

import java.util.*;
import org.graphstream.algorithm.Dijkstra;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.networksimplex:
//            NetworkSimplex, BigMNumber

public class DynamicOneToAllShortestPath extends NetworkSimplex
{
    protected class EdgeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return nextNode.parent != root;
        }

        public Edge next()
        {
            if(nextNode.parent == root)
            {
                throw new NoSuchElementException();
            } else
            {
                Edge edge = graph.getEdge(nextNode.arcToParent.getOriginalId());
                nextNode = nextNode.parent;
                return edge;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("This iterator does not support remove");
        }

        public volatile Object next()
        {
            return next();
        }

        protected NetworkSimplex.NSNode nextNode;
        final DynamicOneToAllShortestPath this$0;

        protected EdgeIterator(NetworkSimplex.NSNode target)
        {
            this$0 = DynamicOneToAllShortestPath.this;
            super();
            nextNode = target;
        }
    }

    protected class NodeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return nextNode != root;
        }

        public Node next()
        {
            if(nextNode == root)
            {
                throw new NoSuchElementException();
            } else
            {
                Node node = graph.getNode(nextNode.id);
                nextNode = nextNode.parent;
                return node;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("This iterator does not support remove");
        }

        public volatile Object next()
        {
            return next();
        }

        protected NetworkSimplex.NSNode nextNode;
        final DynamicOneToAllShortestPath this$0;

        protected NodeIterator(NetworkSimplex.NSNode target)
        {
            this$0 = DynamicOneToAllShortestPath.this;
            super();
            if(target.id.equals(sourceId) || target.parent != root)
                nextNode = target;
            else
                nextNode = root;
        }
    }


    public DynamicOneToAllShortestPath(String costName)
    {
        super(null, null, costName);
    }

    public String getSource()
    {
        return sourceId;
    }

    public void setSource(String sourceId)
    {
        this.sourceId = sourceId;
        if(nodes != null)
        {
            NetworkSimplex.NSNode node;
            for(Iterator i$ = nodes.values().iterator(); i$.hasNext(); changeSupply(node, node.id.equals(sourceId) ? nodes.size() - 1 : -1))
                node = (NetworkSimplex.NSNode)i$.next();

        }
    }

    protected void cloneGraph()
    {
        super.cloneGraph();
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext();)
        {
            NetworkSimplex.NSNode node = (NetworkSimplex.NSNode)i$.next();
            node.supply = node.id.equals(sourceId) ? nodes.size() - 1 : -1;
        }

    }

    protected void bfsFromDijkstra()
    {
        if(nodes.get(sourceId) == null)
            return;
        for(Iterator i$ = arcs.values().iterator(); i$.hasNext();)
        {
            NetworkSimplex.NSArc arc = (NetworkSimplex.NSArc)i$.next();
            if(arc.cost.isNegative())
                return;
        }

        Dijkstra dijkstra = new Dijkstra(org.graphstream.algorithm.Dijkstra.Element.EDGE, null, costName);
        dijkstra.init(graph);
        dijkstra.setSource(graph.getNode(sourceId));
        dijkstra.compute();
        Map last = new HashMap((4 * (nodes.size() + 1)) / 3 + 1);
        last.put(root, root);
        root.thread = root;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext();)
        {
            NetworkSimplex.NSNode node = (NetworkSimplex.NSNode)i$.next();
            last.put(node, node);
            node.artificialArc.status = NetworkSimplex.ArcStatus.NONBASIC_LOWER;
            node.artificialArc.flow = 0;
            node.thread = node;
        }

        for(Iterator i$ = nodes.values().iterator(); i$.hasNext();)
        {
            NetworkSimplex.NSNode node = (NetworkSimplex.NSNode)i$.next();
            Node gNode = graph.getNode(node.id);
            Node gParent = dijkstra.getParent(gNode);
            NetworkSimplex.NSNode parent = gParent != null ? (NetworkSimplex.NSNode)nodes.get(gParent.getId()) : root;
            node.parent = parent;
            NetworkSimplex.NSArc arc = node.artificialArc;
            if(gParent != null)
            {
                Edge gEdge = dijkstra.getEdgeFromParent(gNode);
                if(gEdge.getSourceNode() == gParent)
                    arc = (NetworkSimplex.NSArc)arcs.get(gEdge.getId());
                else
                    arc = (NetworkSimplex.NSArc)arcs.get((new StringBuilder()).append("__NS_REVERSE_").append(gEdge.getId()).toString());
            }
            node.arcToParent = arc;
            arc.status = NetworkSimplex.ArcStatus.BASIC;
            nonBasicArcs.remove(arc);
            NetworkSimplex.NSNode nodeLast = (NetworkSimplex.NSNode)last.get(node);
            nodeLast.thread = parent.thread;
            parent.thread = node;
            NetworkSimplex.NSNode x = parent;
            while(last.get(x) == parent) 
            {
                last.put(x, nodeLast);
                x = x.parent;
            }
        }

        last.clear();
        dijkstra.clear();
        for(NetworkSimplex.NSNode node = root.thread; node != root; node = node.thread)
        {
            node.depth = node.parent.depth + 1;
            node.computePotential();
            for(NetworkSimplex.NSNode x = node; x != root; x = x.parent)
                x.arcToParent.flow++;

        }

        NetworkSimplex.NSArc arc = ((NetworkSimplex.NSNode)nodes.get(sourceId)).arcToParent;
        arc.flow = nodes.size() - arc.flow;
        objectiveValue.set(0L);
        for(NetworkSimplex.NSNode node = root.thread; node != root; node = node.thread)
            objectiveValue.plusTimes(node.arcToParent.flow, node.arcToParent.cost);

    }

    public void init(Graph graph)
    {
        this.graph = graph;
        cloneGraph();
        createInitialBFS();
        bfsFromDijkstra();
        graph.addSink(this);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        NetworkSimplex.NSNode node = new NetworkSimplex.NSNode(this, graph.getNode(nodeId));
        if(nodeId.equals(this.sourceId))
        {
            node.supply = nodes.size();
            addNode(node);
        } else
        {
            node.supply = -1;
            addNode(node);
            NetworkSimplex.NSNode source = (NetworkSimplex.NSNode)nodes.get(this.sourceId);
            if(source != null)
                changeSupply(source, nodes.size() - 1);
        }
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        removeNode((NetworkSimplex.NSNode)nodes.get(nodeId));
        if(!nodeId.equals(this.sourceId))
        {
            NetworkSimplex.NSNode source = (NetworkSimplex.NSNode)nodes.get(this.sourceId);
            if(source != null)
                changeSupply(source, nodes.size() - 1);
        }
    }

    public long getPathLength(Node node)
    {
        NetworkSimplex.NSNode nsNode = (NetworkSimplex.NSNode)nodes.get(node.getId());
        if(nsNode.id.equals(sourceId))
            return 0L;
        if(nsNode.parent == root)
            return 0x7fffffffffffffffL;
        else
            return -nsNode.potential.small;
    }

    public Iterator getPathNodesIterator(Node target)
    {
        return new NodeIterator((NetworkSimplex.NSNode)nodes.get(target.getId()));
    }

    public Iterable getPathNodes(final Node target)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getPathNodesIterator(target);
            }

            final Node val$target;
            final DynamicOneToAllShortestPath this$0;

            
            {
                this$0 = DynamicOneToAllShortestPath.this;
                target = node;
                super();
            }
        }
;
    }

    public Iterator getPathEdgesIterator(Node target)
    {
        return new EdgeIterator((NetworkSimplex.NSNode)nodes.get(target.getId()));
    }

    public Iterable getPathEdges(final Node target)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getPathEdgesIterator(target);
            }

            final Node val$target;
            final DynamicOneToAllShortestPath this$0;

            
            {
                this$0 = DynamicOneToAllShortestPath.this;
                target = node;
                super();
            }
        }
;
    }

    public Path getPath(Node target)
    {
        Path path = new Path();
        if(getPathLength(target) == 0x7fffffffffffffffL)
            return path;
        Stack stack = new Stack();
        Edge e;
        for(Iterator i$ = getPathEdges(target).iterator(); i$.hasNext(); stack.push(e))
            e = (Edge)i$.next();

        path.setRoot(graph.getNode(sourceId));
        for(; !stack.isEmpty(); path.add((Edge)stack.pop()));
        return path;
    }

    protected String sourceId;
}
