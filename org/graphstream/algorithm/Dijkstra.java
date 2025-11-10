// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dijkstra.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.algorithm.util.FibonacciHeap;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm:
//            AbstractSpanningTree

public class Dijkstra extends AbstractSpanningTree
{
    protected class TreeIterator
        implements Iterator
    {

        protected void findNextEdge()
        {
            for(nextEdge = null; nodeIt.hasNext() && nextEdge == null; nextEdge = getEdgeFromParent((Node)nodeIt.next()));
        }

        public boolean hasNext()
        {
            return nextEdge != null;
        }

        public Edge next()
        {
            if(nextEdge == null)
            {
                throw new NoSuchElementException();
            } else
            {
                Edge edge = nextEdge;
                findNextEdge();
                return edge;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("remove is not supported by this iterator");
        }

        public volatile Object next()
        {
            return next();
        }

        Iterator nodeIt;
        Edge nextEdge;
        final Dijkstra this$0;

        protected TreeIterator()
        {
            this$0 = Dijkstra.this;
            super();
            nodeIt = graph.getNodeIterator();
            findNextEdge();
        }
    }

    protected class PathIterator
        implements Iterator
    {

        protected void extendPathStep()
        {
            int last = nodes.size() - 1;
            Node v = (Node)nodes.get(last);
            double lengthV = getPathLength(v);
            for(Iterator it = (Iterator)iterators.get(last); it.hasNext();)
            {
                Edge e = (Edge)it.next();
                Node u = e.getOpposite(v);
                if(getPathLength(u) + getLength(e, v) == lengthV)
                {
                    nodes.add(u);
                    iterators.add(u.getEnteringEdgeIterator());
                    return;
                }
            }

            nodes.remove(last);
            iterators.remove(last);
        }

        protected void extendPath()
        {
            for(; !nodes.isEmpty() && nodes.get(nodes.size() - 1) != source; extendPathStep());
        }

        protected void constructNextPath()
        {
            if(nodes.isEmpty())
            {
                nextPath = null;
                return;
            }
            nextPath = new Path();
            nextPath.setRoot(source);
            for(int i = nodes.size() - 1; i > 0; i--)
                nextPath.add(((Node)nodes.get(i)).getEdgeToward(((Node)nodes.get(i - 1)).getId()));

        }

        public boolean hasNext()
        {
            return nextPath != null;
        }

        public Path next()
        {
            if(nextPath == null)
            {
                throw new NoSuchElementException();
            } else
            {
                nodes.remove(nodes.size() - 1);
                iterators.remove(iterators.size() - 1);
                extendPath();
                Path path = nextPath;
                constructNextPath();
                return path;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("remove is not supported by this iterator");
        }

        public volatile Object next()
        {
            return next();
        }

        protected List nodes;
        protected List iterators;
        protected Path nextPath;
        final Dijkstra this$0;

        public PathIterator(Node target)
        {
            this$0 = Dijkstra.this;
            super();
            nodes = new ArrayList();
            iterators = new ArrayList();
            if(Double.isInfinite(getPathLength(target)))
            {
                nextPath = null;
                return;
            } else
            {
                nodes.add(target);
                iterators.add(target.getEnteringEdgeIterator());
                extendPath();
                constructNextPath();
                return;
            }
        }
    }

    protected class EdgeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return nextEdge != null;
        }

        public Edge next()
        {
            if(nextEdge == null)
            {
                throw new NoSuchElementException();
            } else
            {
                Edge edge = nextEdge;
                nextNode = getParent(nextNode);
                nextEdge = getEdgeFromParent(nextNode);
                return edge;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("remove is not supported by this iterator");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Node nextNode;
        protected Edge nextEdge;
        final Dijkstra this$0;

        protected EdgeIterator(Node target)
        {
            this$0 = Dijkstra.this;
            super();
            nextNode = target;
            nextEdge = getEdgeFromParent(nextNode);
        }
    }

    protected class NodeIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return nextNode != null;
        }

        public Node next()
        {
            if(nextNode == null)
            {
                throw new NoSuchElementException();
            } else
            {
                Node node = nextNode;
                nextNode = getParent(nextNode);
                return node;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException("remove is not supported by this iterator");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Node nextNode;
        final Dijkstra this$0;

        protected NodeIterator(Node target)
        {
            this$0 = Dijkstra.this;
            super();
            nextNode = Double.isInfinite(getPathLength(target)) ? null : target;
        }
    }

    public static final class Element extends Enum
    {

        public static Element[] values()
        {
            return (Element[])$VALUES.clone();
        }

        public static Element valueOf(String name)
        {
            return (Element)Enum.valueOf(org/graphstream/algorithm/Dijkstra$Element, name);
        }

        public static final Element EDGE;
        public static final Element NODE;
        public static final Element EDGE_AND_NODE;
        private static final Element $VALUES[];

        static 
        {
            EDGE = new Element("EDGE", 0);
            NODE = new Element("NODE", 1);
            EDGE_AND_NODE = new Element("EDGE_AND_NODE", 2);
            $VALUES = (new Element[] {
                EDGE, NODE, EDGE_AND_NODE
            });
        }

        private Element(String s, int i)
        {
            super(s, i);
        }
    }

    protected static class Data
    {

        org.graphstream.algorithm.util.FibonacciHeap.Node fn;
        Edge edgeFromParent;
        double distance;

        protected Data()
        {
        }
    }


    protected double getLength(Edge edge, Node dest)
    {
        double lenght = 0.0D;
        if(element != Element.NODE)
            lenght += lengthAttribute != null ? edge.getNumber(lengthAttribute) : 1.0D;
        if(element != Element.EDGE)
            lenght += lengthAttribute != null ? dest.getNumber(lengthAttribute) : 1.0D;
        if(lenght < 0.0D)
            throw new IllegalStateException((new StringBuilder()).append("Edge ").append(edge.getId()).append(" has negative lenght ").append(lenght).toString());
        else
            return lenght;
    }

    protected double getSourceLength()
    {
        if(element == Element.EDGE)
            return 0.0D;
        else
            return lengthAttribute != null ? source.getNumber(lengthAttribute) : 1.0D;
    }

    public Dijkstra(Element element, String resultAttribute, String lengthAttribute)
    {
        this(element, resultAttribute, lengthAttribute, null, null, null);
    }

    public Dijkstra()
    {
        this(null, null, null, null, null, null);
    }

    public Dijkstra(Element element, String resultAttribute, String lengthAttribute, String flagAttribute, Object flagOn, Object flagOff)
    {
        super(flagAttribute, flagOn, flagOff);
        this.element = element != null ? element : Element.EDGE;
        this.resultAttribute = resultAttribute != null ? resultAttribute : (new StringBuilder()).append(toString()).append("_result_").toString();
        this.lengthAttribute = lengthAttribute;
        graph = null;
        source = null;
    }

    public Node getSource()
    {
        return source;
    }

    public void setSource(Node source)
    {
        this.source = source;
    }

    public void clear()
    {
        super.clear();
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); node.removeAttribute(resultAttribute))
        {
            node = (Node)i$.next();
            Data data = (Data)node.getAttribute(resultAttribute);
            if(data != null)
            {
                data.fn = null;
                data.edgeFromParent = null;
            }
        }

    }

    public void compute()
    {
        if(graph == null)
            throw new IllegalStateException("No graph specified. Call init() first.");
        if(source == null)
        {
            throw new IllegalStateException("No source specified. Call setSource() first.");
        } else
        {
            resetFlags();
            makeTree();
            return;
        }
    }

    protected void makeTree()
    {
        FibonacciHeap heap = new FibonacciHeap();
        Node node;
        Data data;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); node.addAttribute(resultAttribute, new Object[] {
    data
}))
        {
            node = (Node)i$.next();
            data = new Data();
            double v = node != source ? (1.0D / 0.0D) : getSourceLength();
            data.fn = heap.add(Double.valueOf(v), node);
            data.edgeFromParent = null;
        }

        while(!heap.isEmpty()) 
        {
            Node u = (Node)heap.extractMin();
            Data dataU = (Data)u.getAttribute(resultAttribute);
            dataU.distance = ((Double)dataU.fn.getKey()).doubleValue();
            dataU.fn = null;
            if(dataU.edgeFromParent != null)
                edgeOn(dataU.edgeFromParent);
            Iterator i$ = u.getEachLeavingEdge().iterator();
            while(i$.hasNext()) 
            {
                Edge e = (Edge)i$.next();
                Node v = e.getOpposite(u);
                Data dataV = (Data)v.getAttribute(resultAttribute);
                if(dataV.fn != null)
                {
                    double tryDist = dataU.distance + getLength(e, v);
                    if(tryDist < ((Double)dataV.fn.getKey()).doubleValue())
                    {
                        dataV.edgeFromParent = e;
                        heap.decreaseKey(dataV.fn, Double.valueOf(tryDist));
                    }
                }
            }
        }
    }

    public double getPathLength(Node target)
    {
        return ((Data)target.getAttribute(resultAttribute)).distance;
    }

    public double getTreeLength()
    {
        double length = getSourceLength();
        for(Iterator i$ = getTreeEdges().iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            Node node = edge.getNode0();
            if(getEdgeFromParent(node) != edge)
                node = edge.getNode1();
            length += getLength(edge, node);
        }

        return length;
    }

    public Edge getEdgeFromParent(Node target)
    {
        return ((Data)target.getAttribute(resultAttribute)).edgeFromParent;
    }

    public Node getParent(Node target)
    {
        Edge edge = getEdgeFromParent(target);
        if(edge == null)
            return null;
        else
            return edge.getOpposite(target);
    }

    public Iterator getPathNodesIterator(Node target)
    {
        return new NodeIterator(target);
    }

    public Iterable getPathNodes(final Node target)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getPathNodesIterator(target);
            }

            final Node val$target;
            final Dijkstra this$0;

            
            {
                this$0 = Dijkstra.this;
                target = node;
                super();
            }
        }
;
    }

    public Iterator getPathEdgesIterator(Node target)
    {
        return new EdgeIterator(target);
    }

    public Iterable getPathEdges(final Node target)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getPathEdgesIterator(target);
            }

            final Node val$target;
            final Dijkstra this$0;

            
            {
                this$0 = Dijkstra.this;
                target = node;
                super();
            }
        }
;
    }

    public Iterator getAllPathsIterator(Node target)
    {
        return new PathIterator(target);
    }

    public Iterable getAllPaths(final Node target)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getAllPathsIterator(target);
            }

            final Node val$target;
            final Dijkstra this$0;

            
            {
                this$0 = Dijkstra.this;
                target = node;
                super();
            }
        }
;
    }

    public Iterator getTreeEdgesIterator()
    {
        return new TreeIterator();
    }

    public Path getPath(Node target)
    {
        Path path = new Path();
        if(Double.isInfinite(getPathLength(target)))
            return path;
        Stack stack = new Stack();
        Edge e;
        for(Iterator i$ = getPathEdges(target).iterator(); i$.hasNext(); stack.push(e))
            e = (Edge)i$.next();

        path.setRoot(source);
        for(; !stack.isEmpty(); path.add((Edge)stack.pop()));
        return path;
    }

    protected Element element;
    protected String resultAttribute;
    protected String lengthAttribute;
    protected Node source;
}
