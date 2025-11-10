// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Graphs.java

package org.graphstream.graph.implementations;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;
import org.graphstream.graph.*;
import org.graphstream.stream.*;
import org.graphstream.stream.file.FileSink;
import org.graphstream.stream.file.FileSource;
import org.graphstream.ui.view.Viewer;

// Referenced classes of package org.graphstream.graph.implementations:
//            DefaultGraph, MultiGraph, AdjacencyListGraph

public class Graphs
{
    static class SynchronizedEdge extends SynchronizedElement
        implements Edge
    {

        public Node getNode0()
        {
            sg.elementLock.lock();
            Node n = sg.getNode(((Edge)wrappedElement).getNode0().getIndex());
            sg.elementLock.unlock();
            return n;
        }

        public Node getNode1()
        {
            sg.elementLock.lock();
            Node n = sg.getNode(((Edge)wrappedElement).getNode1().getIndex());
            sg.elementLock.unlock();
            return n;
        }

        public Node getOpposite(Node node)
        {
            if(node instanceof SynchronizedNode)
                node = (Node)((SynchronizedNode)node).wrappedElement;
            sg.elementLock.lock();
            Node n = sg.getNode(((Edge)wrappedElement).getOpposite(node).getIndex());
            sg.elementLock.unlock();
            return n;
        }

        public Node getSourceNode()
        {
            sg.elementLock.lock();
            Node n = sg.getNode(((Edge)wrappedElement).getSourceNode().getIndex());
            sg.elementLock.unlock();
            return n;
        }

        public Node getTargetNode()
        {
            sg.elementLock.lock();
            Node n = sg.getNode(((Edge)wrappedElement).getTargetNode().getIndex());
            sg.elementLock.unlock();
            return n;
        }

        public boolean isDirected()
        {
            return ((Edge)wrappedElement).isDirected();
        }

        public boolean isLoop()
        {
            return ((Edge)wrappedElement).isLoop();
        }

        final SynchronizedGraph sg;

        SynchronizedEdge(SynchronizedGraph sg, Edge e)
        {
            super(e);
            this.sg = sg;
        }
    }

    static class SynchronizedNode extends SynchronizedElement
        implements Node
    {

        public Iterator getBreadthFirstIterator()
        {
            return getBreadthFirstIterator(false);
        }

        public Iterator getBreadthFirstIterator(boolean directed)
        {
            LinkedList l = new LinkedList();
            elementLock.lock();
            sg.elementLock.lock();
            for(Iterator it = ((Node)wrappedElement).getBreadthFirstIterator(directed); it.hasNext(); l.add(sg.getNode(((Node)it.next()).getIndex())));
            sg.elementLock.unlock();
            elementLock.unlock();
            return l.iterator();
        }

        public int getDegree()
        {
            elementLock.lock();
            int d = ((Node)wrappedElement).getDegree();
            elementLock.unlock();
            return d;
        }

        public Iterator getDepthFirstIterator()
        {
            return getDepthFirstIterator(false);
        }

        public Iterator getDepthFirstIterator(boolean directed)
        {
            LinkedList l = new LinkedList();
            elementLock.lock();
            sg.elementLock.lock();
            for(Iterator it = ((Node)wrappedElement).getDepthFirstIterator(); it.hasNext(); l.add(sg.getNode(((Node)it.next()).getIndex())));
            sg.elementLock.unlock();
            elementLock.unlock();
            return l.iterator();
        }

        public Iterable getEachEdge()
        {
            return getEdgeSet();
        }

        public Iterable getEachEnteringEdge()
        {
            return getEnteringEdgeSet();
        }

        public Iterable getEachLeavingEdge()
        {
            return getLeavingEdgeSet();
        }

        public Edge getEdge(int i)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdge(i).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEnteringEdge(int i)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEnteringEdge(i).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getLeavingEdge(int i)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getLeavingEdge(i).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeBetween(String id)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeBetween(id).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeBetween(Node n)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeBetween(n).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeBetween(int index)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeBetween(index).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeFrom(String id)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeFrom(id).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeFrom(Node n)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeFrom(n).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeFrom(int index)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeFrom(index).getIndex());
            elementLock.unlock();
            return e;
        }

        public Iterator getEdgeIterator()
        {
            return getEdgeSet().iterator();
        }

        public Collection getEdgeSet()
        {
            elementLock.lock();
            ArrayList l = new ArrayList(((Node)wrappedElement).getDegree());
            for(Iterator it = ((Node)wrappedElement).getEachEdge().iterator(); it.hasNext(); l.add(sg.getEdge(((Edge)it.next()).getIndex())));
            elementLock.unlock();
            return l;
        }

        public Edge getEdgeToward(String id)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeToward(id).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeToward(Node n)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeToward(n).getIndex());
            elementLock.unlock();
            return e;
        }

        public Edge getEdgeToward(int index)
        {
            elementLock.lock();
            Edge e = sg.getEdge(((Node)wrappedElement).getEdgeToward(index).getIndex());
            elementLock.unlock();
            return e;
        }

        public Iterator getEnteringEdgeIterator()
        {
            return getEnteringEdgeSet().iterator();
        }

        public Collection getEnteringEdgeSet()
        {
            elementLock.lock();
            sg.elementLock.lock();
            ArrayList l = new ArrayList(((Node)wrappedElement).getInDegree());
            for(Iterator it = ((Node)wrappedElement).getEachEnteringEdge().iterator(); it.hasNext(); l.add(sg.getEdge(((Edge)it.next()).getIndex())));
            sg.elementLock.unlock();
            elementLock.unlock();
            return l;
        }

        public Graph getGraph()
        {
            return sg;
        }

        public int getInDegree()
        {
            elementLock.lock();
            int d = ((Node)wrappedElement).getInDegree();
            elementLock.unlock();
            return d;
        }

        public Iterator getLeavingEdgeIterator()
        {
            return getLeavingEdgeSet().iterator();
        }

        public Collection getLeavingEdgeSet()
        {
            elementLock.lock();
            sg.elementLock.lock();
            ArrayList l = new ArrayList(((Node)wrappedElement).getOutDegree());
            for(Iterator it = ((Node)wrappedElement).getEachLeavingEdge().iterator(); it.hasNext(); l.add(sg.getEdge(((Edge)it.next()).getIndex())));
            sg.elementLock.unlock();
            elementLock.unlock();
            return l;
        }

        public Iterator getNeighborNodeIterator()
        {
            elementLock.lock();
            sg.elementLock.lock();
            ArrayList l = new ArrayList(((Node)wrappedElement).getDegree());
            for(Iterator it = ((Node)wrappedElement).getNeighborNodeIterator(); it.hasNext(); l.add(sg.getNode(((Node)it.next()).getIndex())));
            sg.elementLock.unlock();
            elementLock.unlock();
            return l.iterator();
        }

        public int getOutDegree()
        {
            elementLock.lock();
            int d = ((Node)wrappedElement).getOutDegree();
            elementLock.unlock();
            return d;
        }

        public boolean hasEdgeBetween(String id)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeBetween(id);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeBetween(Node node)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeBetween(node);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeBetween(int index)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeBetween(index);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeFrom(String id)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeFrom(id);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeFrom(Node node)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeFrom(node);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeFrom(int index)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeFrom(index);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeToward(String id)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeToward(id);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeToward(Node node)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeToward(node);
            elementLock.unlock();
            return b;
        }

        public boolean hasEdgeToward(int index)
        {
            elementLock.lock();
            boolean b = ((Node)wrappedElement).hasEdgeToward(index);
            elementLock.unlock();
            return b;
        }

        public Iterator iterator()
        {
            return getEdgeSet().iterator();
        }

        private final SynchronizedGraph sg;
        private final ReentrantLock elementLock = new ReentrantLock();

        SynchronizedNode(SynchronizedGraph sg, Node n)
        {
            super(n);
            this.sg = sg;
        }
    }

    static class SynchronizedGraph extends SynchronizedElement
        implements Graph
    {

        public Edge addEdge(String id, String node1, String node2)
            throws IdAlreadyInUseException, ElementNotFoundException, EdgeRejectedException
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, node1, node2);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Edge addEdge(String id, String from, String to, boolean directed)
            throws IdAlreadyInUseException, ElementNotFoundException
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, from, to, directed);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Edge addEdge(String id, int index1, int index2)
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, index1, index2);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Edge addEdge(String id, int fromIndex, int toIndex, boolean directed)
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, fromIndex, toIndex, directed);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Edge addEdge(String id, Node node1, Node node2)
        {
            Node unsyncNode1 = (Node)((SynchronizedElement)node1).wrappedElement;
            Node unsyncNode2 = (Node)((SynchronizedElement)node2).wrappedElement;
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, unsyncNode1, unsyncNode2);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Edge addEdge(String id, Node from, Node to, boolean directed)
        {
            Node unsyncFrom = (Node)((SynchronizedElement)from).wrappedElement;
            Node unsyncTo = (Node)((SynchronizedElement)to).wrappedElement;
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).addEdge(id, unsyncFrom, unsyncTo, directed);
            Edge se = new SynchronizedEdge(this, e);
            synchronizedEdges.put(id, se);
            elementLock.unlock();
            return se;
        }

        public Node addNode(String id)
            throws IdAlreadyInUseException
        {
            elementLock.lock();
            Node n = ((Graph)wrappedElement).addNode(id);
            Node sn = new SynchronizedNode(this, n);
            synchronizedNodes.put(id, sn);
            elementLock.unlock();
            return sn;
        }

        public Iterable attributeSinks()
        {
            LinkedList sinks = new LinkedList();
            elementLock.lock();
            AttributeSink as;
            for(Iterator i$ = ((Graph)wrappedElement).attributeSinks().iterator(); i$.hasNext(); sinks.add(as))
                as = (AttributeSink)i$.next();

            elementLock.unlock();
            return sinks;
        }

        public void clear()
        {
            elementLock.lock();
            ((Graph)wrappedElement).clear();
            elementLock.unlock();
        }

        public Viewer display()
        {
            return ((Graph)wrappedElement).display();
        }

        public Viewer display(boolean autoLayout)
        {
            return ((Graph)wrappedElement).display(autoLayout);
        }

        public EdgeFactory edgeFactory()
        {
            return ((Graph)wrappedElement).edgeFactory();
        }

        public Iterable elementSinks()
        {
            LinkedList sinks = new LinkedList();
            elementLock.lock();
            ElementSink es;
            for(Iterator i$ = ((Graph)wrappedElement).elementSinks().iterator(); i$.hasNext(); sinks.add(es))
                es = (ElementSink)i$.next();

            elementLock.unlock();
            return sinks;
        }

        public Iterable getEachEdge()
        {
            elementLock.lock();
            LinkedList edges = new LinkedList(synchronizedEdges.values());
            elementLock.unlock();
            return edges;
        }

        public Iterable getEachNode()
        {
            elementLock.lock();
            LinkedList nodes = new LinkedList(synchronizedNodes.values());
            elementLock.unlock();
            return nodes;
        }

        public Edge getEdge(String id)
        {
            elementLock.lock();
            Edge e = (Edge)synchronizedEdges.get(id);
            elementLock.unlock();
            return e;
        }

        public Edge getEdge(int index)
            throws IndexOutOfBoundsException
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).getEdge(index);
            elementLock.unlock();
            return e != null ? getEdge(e.getId()) : null;
        }

        public int getEdgeCount()
        {
            elementLock.lock();
            int c = synchronizedEdges.size();
            elementLock.unlock();
            return c;
        }

        public Iterator getEdgeIterator()
        {
            return getEdgeSet().iterator();
        }

        public Collection getEdgeSet()
        {
            elementLock.lock();
            LinkedList l = new LinkedList(synchronizedEdges.values());
            elementLock.unlock();
            return l;
        }

        public Node getNode(String id)
        {
            elementLock.lock();
            Node n = (Node)synchronizedNodes.get(id);
            elementLock.unlock();
            return n;
        }

        public Node getNode(int index)
            throws IndexOutOfBoundsException
        {
            elementLock.lock();
            Node n = ((Graph)wrappedElement).getNode(index);
            elementLock.unlock();
            return n != null ? getNode(n.getId()) : null;
        }

        public int getNodeCount()
        {
            elementLock.lock();
            int c = synchronizedNodes.size();
            elementLock.unlock();
            return c;
        }

        public Iterator getNodeIterator()
        {
            return getNodeSet().iterator();
        }

        public Collection getNodeSet()
        {
            elementLock.lock();
            LinkedList l = new LinkedList(synchronizedNodes.values());
            elementLock.unlock();
            return l;
        }

        public double getStep()
        {
            elementLock.lock();
            double s = ((Graph)wrappedElement).getStep();
            elementLock.unlock();
            return s;
        }

        public boolean isAutoCreationEnabled()
        {
            return ((Graph)wrappedElement).isAutoCreationEnabled();
        }

        public boolean isStrict()
        {
            return ((Graph)wrappedElement).isStrict();
        }

        public NodeFactory nodeFactory()
        {
            return ((Graph)wrappedElement).nodeFactory();
        }

        public boolean nullAttributesAreErrors()
        {
            return ((Graph)wrappedElement).nullAttributesAreErrors();
        }

        public void read(String filename)
            throws IOException, GraphParseException, ElementNotFoundException
        {
            elementLock.lock();
            ((Graph)wrappedElement).read(filename);
            elementLock.unlock();
        }

        public void read(FileSource input, String filename)
            throws IOException, GraphParseException
        {
            elementLock.lock();
            ((Graph)wrappedElement).read(input, filename);
            elementLock.unlock();
        }

        public Edge removeEdge(String from, String to)
            throws ElementNotFoundException
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(from, to);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Edge removeEdge(String id)
            throws ElementNotFoundException
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(id);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Edge removeEdge(int index)
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(index);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Edge removeEdge(int fromIndex, int toIndex)
        {
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(fromIndex, toIndex);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Edge removeEdge(Node node1, Node node2)
        {
            if(node1 instanceof SynchronizedNode)
                node1 = (Node)((SynchronizedNode)node1).wrappedElement;
            if(node2 instanceof SynchronizedNode)
                node2 = (Node)((SynchronizedNode)node1).wrappedElement;
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(node1, node2);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Edge removeEdge(Edge edge)
        {
            if(edge instanceof SynchronizedEdge)
                edge = (Edge)((SynchronizedEdge)edge).wrappedElement;
            elementLock.lock();
            Edge e = ((Graph)wrappedElement).removeEdge(edge);
            Edge se = (Edge)synchronizedEdges.remove(e.getId());
            elementLock.unlock();
            return se;
        }

        public Node removeNode(String id)
            throws ElementNotFoundException
        {
            elementLock.lock();
            Node n = ((Graph)wrappedElement).removeNode(id);
            Node sn = (Node)synchronizedNodes.remove(n.getId());
            elementLock.unlock();
            return sn;
        }

        public Node removeNode(int index)
        {
            elementLock.lock();
            Node n = ((Graph)wrappedElement).removeNode(index);
            Node sn = (Node)synchronizedNodes.remove(n.getId());
            elementLock.unlock();
            return sn;
        }

        public Node removeNode(Node node)
        {
            if(node instanceof SynchronizedNode)
                node = (Node)((SynchronizedNode)node).wrappedElement;
            elementLock.lock();
            Node n = ((Graph)wrappedElement).removeNode(node);
            Node sn = (Node)synchronizedNodes.remove(n.getId());
            elementLock.unlock();
            return sn;
        }

        public void setAutoCreate(boolean on)
        {
            elementLock.lock();
            ((Graph)wrappedElement).setAutoCreate(on);
            elementLock.unlock();
        }

        public void setEdgeFactory(EdgeFactory ef)
        {
            elementLock.lock();
            ((Graph)wrappedElement).setEdgeFactory(ef);
            elementLock.unlock();
        }

        public void setNodeFactory(NodeFactory nf)
        {
            elementLock.lock();
            ((Graph)wrappedElement).setNodeFactory(nf);
            elementLock.unlock();
        }

        public void setNullAttributesAreErrors(boolean on)
        {
            elementLock.lock();
            ((Graph)wrappedElement).setNullAttributesAreErrors(on);
            elementLock.unlock();
        }

        public void setStrict(boolean on)
        {
            elementLock.lock();
            ((Graph)wrappedElement).setStrict(on);
            elementLock.unlock();
        }

        public void stepBegins(double time)
        {
            elementLock.lock();
            ((Graph)wrappedElement).stepBegins(time);
            elementLock.unlock();
        }

        public void write(String filename)
            throws IOException
        {
            elementLock.lock();
            ((Graph)wrappedElement).write(filename);
            elementLock.unlock();
        }

        public void write(FileSink output, String filename)
            throws IOException
        {
            elementLock.lock();
            ((Graph)wrappedElement).write(output, filename);
            elementLock.unlock();
        }

        public void addAttributeSink(AttributeSink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).addAttributeSink(sink);
            elementLock.unlock();
        }

        public void addElementSink(ElementSink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).addElementSink(sink);
            elementLock.unlock();
        }

        public void addSink(Sink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).addSink(sink);
            elementLock.unlock();
        }

        public void clearAttributeSinks()
        {
            elementLock.lock();
            ((Graph)wrappedElement).clearAttributeSinks();
            elementLock.unlock();
        }

        public void clearElementSinks()
        {
            elementLock.lock();
            ((Graph)wrappedElement).clearElementSinks();
            elementLock.unlock();
        }

        public void clearSinks()
        {
            elementLock.lock();
            ((Graph)wrappedElement).clearSinks();
            elementLock.unlock();
        }

        public void removeAttributeSink(AttributeSink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).removeAttributeSink(sink);
            elementLock.unlock();
        }

        public void removeElementSink(ElementSink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).removeElementSink(sink);
            elementLock.unlock();
        }

        public void removeSink(Sink sink)
        {
            elementLock.lock();
            ((Graph)wrappedElement).removeSink(sink);
            elementLock.unlock();
        }

        public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
        {
            ((Graph)wrappedElement).edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
        }

        public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
        {
            ((Graph)wrappedElement).edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
        }

        public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
        {
            ((Graph)wrappedElement).edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
        }

        public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
        {
            ((Graph)wrappedElement).graphAttributeAdded(sourceId, timeId, attribute, value);
        }

        public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
        {
            ((Graph)wrappedElement).graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
        }

        public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
        {
            ((Graph)wrappedElement).graphAttributeRemoved(sourceId, timeId, attribute);
        }

        public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
        {
            ((Graph)wrappedElement).nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
        }

        public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
        {
            ((Graph)wrappedElement).nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
        }

        public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
        {
            ((Graph)wrappedElement).nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
        }

        public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
        {
            ((Graph)wrappedElement).edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
        }

        public void edgeRemoved(String sourceId, long timeId, String edgeId)
        {
            ((Graph)wrappedElement).edgeRemoved(sourceId, timeId, edgeId);
        }

        public void graphCleared(String sourceId, long timeId)
        {
            ((Graph)wrappedElement).graphCleared(sourceId, timeId);
        }

        public void nodeAdded(String sourceId, long timeId, String nodeId)
        {
            ((Graph)wrappedElement).nodeAdded(sourceId, timeId, nodeId);
        }

        public void nodeRemoved(String sourceId, long timeId, String nodeId)
        {
            ((Graph)wrappedElement).nodeRemoved(sourceId, timeId, nodeId);
        }

        public void stepBegins(String sourceId, long timeId, double step)
        {
            ((Graph)wrappedElement).stepBegins(sourceId, timeId, step);
        }

        public Iterator iterator()
        {
            return getEachNode().iterator();
        }

        final ReentrantLock elementLock = new ReentrantLock();
        final HashMap synchronizedNodes = new HashMap();
        final HashMap synchronizedEdges = new HashMap();

        SynchronizedGraph(Graph g)
        {
            super(g);
            Node n;
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext(); synchronizedNodes.put(n.getId(), new SynchronizedNode(this, n)))
                n = (Node)i$.next();

            Edge e;
            for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext(); synchronizedEdges.put(e.getId(), new SynchronizedEdge(this, e)))
                e = (Edge)i$.next();

        }
    }

    static class SynchronizedElement
        implements Element
    {

        public transient void addAttribute(String attribute, Object values[])
        {
            attributeLock.lock();
            wrappedElement.addAttribute(attribute, values);
            attributeLock.unlock();
        }

        public void addAttributes(Map attributes)
        {
            attributeLock.lock();
            wrappedElement.addAttributes(attributes);
            attributeLock.unlock();
        }

        public transient void changeAttribute(String attribute, Object values[])
        {
            attributeLock.lock();
            wrappedElement.changeAttribute(attribute, values);
            attributeLock.unlock();
        }

        public void clearAttributes()
        {
            attributeLock.lock();
            wrappedElement.clearAttributes();
            attributeLock.unlock();
        }

        public Object[] getArray(String key)
        {
            attributeLock.lock();
            Object o[] = wrappedElement.getArray(key);
            attributeLock.unlock();
            return o;
        }

        public Object getAttribute(String key)
        {
            attributeLock.lock();
            Object o = wrappedElement.getAttribute(key);
            attributeLock.unlock();
            return o;
        }

        public Object getAttribute(String key, Class clazz)
        {
            attributeLock.lock();
            Object o = wrappedElement.getAttribute(key, clazz);
            attributeLock.unlock();
            return o;
        }

        public int getAttributeCount()
        {
            attributeLock.lock();
            int c = wrappedElement.getAttributeCount();
            attributeLock.unlock();
            return c;
        }

        public Iterator getAttributeKeyIterator()
        {
            return getAttributeKeySet().iterator();
        }

        public Collection getAttributeKeySet()
        {
            attributeLock.lock();
            ArrayList o = new ArrayList(wrappedElement.getAttributeCount());
            for(Iterator it = wrappedElement.getAttributeKeyIterator(); it.hasNext(); o.add(it.next()));
            attributeLock.unlock();
            return o;
        }

        public Iterable getEachAttributeKey()
        {
            return getAttributeKeySet();
        }

        public transient Object getFirstAttributeOf(String keys[])
        {
            attributeLock.lock();
            Object o = wrappedElement.getFirstAttributeOf(keys);
            attributeLock.unlock();
            return o;
        }

        public transient Object getFirstAttributeOf(Class clazz, String keys[])
        {
            attributeLock.lock();
            Object o = wrappedElement.getFirstAttributeOf(clazz, keys);
            attributeLock.unlock();
            return o;
        }

        public HashMap getHash(String key)
        {
            attributeLock.lock();
            HashMap o = wrappedElement.getHash(key);
            attributeLock.unlock();
            return o;
        }

        public String getId()
        {
            return wrappedElement.getId();
        }

        public int getIndex()
        {
            return wrappedElement.getIndex();
        }

        public CharSequence getLabel(String key)
        {
            attributeLock.lock();
            CharSequence o = wrappedElement.getLabel(key);
            attributeLock.unlock();
            return o;
        }

        public double getNumber(String key)
        {
            attributeLock.lock();
            double o = wrappedElement.getNumber(key);
            attributeLock.unlock();
            return o;
        }

        public ArrayList getVector(String key)
        {
            attributeLock.lock();
            ArrayList o = wrappedElement.getVector(key);
            attributeLock.unlock();
            return o;
        }

        public boolean hasArray(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasArray(key);
            attributeLock.unlock();
            return b;
        }

        public boolean hasAttribute(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasAttribute(key);
            attributeLock.unlock();
            return b;
        }

        public boolean hasAttribute(String key, Class clazz)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasAttribute(key, clazz);
            attributeLock.unlock();
            return b;
        }

        public boolean hasHash(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasHash(key);
            attributeLock.unlock();
            return b;
        }

        public boolean hasLabel(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasLabel(key);
            attributeLock.unlock();
            return b;
        }

        public boolean hasNumber(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasNumber(key);
            attributeLock.unlock();
            return b;
        }

        public boolean hasVector(String key)
        {
            attributeLock.lock();
            boolean b = wrappedElement.hasVector(key);
            attributeLock.unlock();
            return b;
        }

        public void removeAttribute(String attribute)
        {
            attributeLock.lock();
            wrappedElement.removeAttribute(attribute);
            attributeLock.unlock();
        }

        public transient void setAttribute(String attribute, Object values[])
        {
            attributeLock.lock();
            wrappedElement.setAttribute(attribute, values);
            attributeLock.unlock();
        }

        private final ReentrantLock attributeLock = new ReentrantLock();
        protected final Element wrappedElement;

        SynchronizedElement(Element e)
        {
            wrappedElement = e;
        }
    }


    public Graphs()
    {
    }

    public static Graph unmutableGraph(Graph g)
    {
        return null;
    }

    public static Graph synchronizedGraph(Graph g)
    {
        return new SynchronizedGraph(g);
    }

    public static transient Graph merge(Graph graphs[])
    {
        if(graphs == null)
            return new DefaultGraph("void-merge");
        String id = "merge";
        Graph arr$[] = graphs;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Graph g = arr$[i$];
            id = (new StringBuilder()).append(id).append("-").append(g.getId()).toString();
        }

        Graph result;
        try
        {
            Class cls = graphs[0].getClass();
            result = (Graph)cls.getConstructor(new Class[] {
                java/lang/String
            }).newInstance(new Object[] {
                id
            });
        }
        catch(Exception e)
        {
            logger.warning(String.format("Cannot create a graph of %s.", new Object[] {
                graphs[0].getClass().getName()
            }));
            result = new MultiGraph(id);
        }
        mergeIn(result, graphs);
        return result;
    }

    public static transient void mergeIn(Graph result, Graph graphs[])
    {
        boolean strict = result.isStrict();
        GraphReplay replay = new GraphReplay(String.format("replay-%x", new Object[] {
            Long.valueOf(System.nanoTime())
        }));
        replay.addSink(result);
        result.setStrict(false);
        if(graphs != null)
        {
            Graph arr$[] = graphs;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Graph g = arr$[i$];
                replay.replay(g);
            }

        }
        replay.removeSink(result);
        result.setStrict(strict);
    }

    public static Graph clone(Graph g)
    {
        Graph copy;
        try
        {
            Class cls = g.getClass();
            copy = (Graph)cls.getConstructor(new Class[] {
                java/lang/String
            }).newInstance(new Object[] {
                g.getId()
            });
        }
        catch(Exception e)
        {
            logger.warning(String.format("Cannot create a graph of %s.", new Object[] {
                g.getClass().getName()
            }));
            copy = new AdjacencyListGraph(g.getId());
        }
        copyAttributes(g, copy);
        for(int i = 0; i < g.getNodeCount(); i++)
        {
            Node source = g.getNode(i);
            Node target = copy.addNode(source.getId());
            copyAttributes(source, target);
        }

        for(int i = 0; i < g.getEdgeCount(); i++)
        {
            Edge source = g.getEdge(i);
            Edge target = copy.addEdge(source.getId(), source.getSourceNode().getId(), source.getTargetNode().getId(), source.isDirected());
            copyAttributes(source, target);
        }

        return copy;
    }

    public static void copyAttributes(Element source, Element target)
    {
        String key;
        Object value;
        for(Iterator i$ = source.getAttributeKeySet().iterator(); i$.hasNext(); target.setAttribute(key, new Object[] {
    value
}))
        {
            key = (String)i$.next();
            value = source.getAttribute(key);
            value = checkedArrayOrCollectionCopy(value);
        }

    }

    private static Object checkedArrayOrCollectionCopy(Object o)
    {
        if(o == null)
            return null;
        if(o.getClass().isArray())
        {
            Object c = Array.newInstance(o.getClass().getComponentType(), Array.getLength(o));
            for(int i = 0; i < Array.getLength(o); i++)
            {
                Object t = checkedArrayOrCollectionCopy(Array.get(o, i));
                Array.set(c, i, t);
            }

            return c;
        }
        if(java/util/Collection.isAssignableFrom(o.getClass()))
            try
            {
                Collection t = (Collection)o.getClass().newInstance();
                t.addAll((Collection)o);
                return t;
            }
            catch(InstantiationException e)
            {
                e.printStackTrace();
            }
            catch(IllegalAccessException e)
            {
                e.printStackTrace();
            }
        return o;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/graph/implementations/Graphs.getSimpleName());

}
