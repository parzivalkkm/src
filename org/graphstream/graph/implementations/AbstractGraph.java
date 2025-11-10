// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGraph.java

package org.graphstream.graph.implementations;

import java.io.IOException;
import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.stream.*;
import org.graphstream.stream.file.*;
import org.graphstream.ui.layout.Layouts;
import org.graphstream.ui.swingViewer.GraphRenderer;
import org.graphstream.ui.view.Viewer;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.graph.implementations:
//            AbstractElement, AbstractNode, AbstractEdge

public abstract class AbstractGraph extends AbstractElement
    implements Graph, Replayable
{
    class GraphReplayController extends SourceBase
        implements org.graphstream.stream.Replayable.Controller
    {

        public void replay()
        {
            String sourceId = String.format("%s-replay-%x", new Object[] {
                id, Long.valueOf(replayId++)
            });
            replay(sourceId);
        }

        public void replay(String sourceId)
        {
            String key;
            for(Iterator i$ = getAttributeKeySet().iterator(); i$.hasNext(); sendGraphAttributeAdded(sourceId, key, getAttribute(key)))
                key = (String)i$.next();

            for(int i = 0; i < getNodeCount(); i++)
            {
                Node node = getNode(i);
                String nodeId = node.getId();
                sendNodeAdded(sourceId, nodeId);
                if(node.getAttributeCount() <= 0)
                    continue;
                String key;
                for(Iterator i$ = node.getAttributeKeySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(sourceId, nodeId, key, node.getAttribute(key)))
                    key = (String)i$.next();

            }

            for(int i = 0; i < getEdgeCount(); i++)
            {
                Edge edge = getEdge(i);
                String edgeId = edge.getId();
                sendEdgeAdded(sourceId, edgeId, edge.getNode0().getId(), edge.getNode1().getId(), edge.isDirected());
                if(edge.getAttributeCount() <= 0)
                    continue;
                String key;
                for(Iterator i$ = edge.getAttributeKeySet().iterator(); i$.hasNext(); sendEdgeAttributeAdded(sourceId, edgeId, key, edge.getAttribute(key)))
                    key = (String)i$.next();

            }

        }

        final AbstractGraph this$0;

        GraphReplayController()
        {
            this$0 = AbstractGraph.this;
            super((new StringBuilder()).append(id).append("replay").toString());
        }
    }


    public AbstractGraph(String id)
    {
        this(id, true, false);
    }

    public AbstractGraph(String id, boolean strictChecking, boolean autoCreate)
    {
        super(id);
        step = 0.0D;
        replayId = 0L;
        this.strictChecking = strictChecking;
        this.autoCreate = autoCreate;
        listeners = new GraphListeners(this);
    }

    protected void attributeChanged(AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        listeners.sendAttributeChangedEvent(id, org.graphstream.stream.SourceBase.ElementType.GRAPH, attribute, event, oldValue, newValue);
    }

    public boolean nullAttributesAreErrors()
    {
        return nullAttributesAreErrors;
    }

    public abstract Node getNode(String s);

    public abstract Node getNode(int i);

    public abstract Edge getEdge(String s);

    public abstract Edge getEdge(int i);

    public abstract int getNodeCount();

    public abstract int getEdgeCount();

    public abstract Iterator getNodeIterator();

    public abstract Iterator getEdgeIterator();

    public Iterable getEachNode()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getNodeIterator();
            }

            final AbstractGraph this$0;

            
            {
                this$0 = AbstractGraph.this;
                super();
            }
        }
;
    }

    public Iterable getEachEdge()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getEdgeIterator();
            }

            final AbstractGraph this$0;

            
            {
                this$0 = AbstractGraph.this;
                super();
            }
        }
;
    }

    public Collection getNodeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getNodeIterator();
            }

            public int size()
            {
                return getNodeCount();
            }

            final AbstractGraph this$0;

            
            {
                this$0 = AbstractGraph.this;
                super();
            }
        }
;
    }

    public Collection getEdgeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getEdgeIterator();
            }

            public int size()
            {
                return getEdgeCount();
            }

            final AbstractGraph this$0;

            
            {
                this$0 = AbstractGraph.this;
                super();
            }
        }
;
    }

    public Iterator iterator()
    {
        return getNodeIterator();
    }

    public NodeFactory nodeFactory()
    {
        return nodeFactory;
    }

    public EdgeFactory edgeFactory()
    {
        return edgeFactory;
    }

    public void setNodeFactory(NodeFactory nf)
    {
        nodeFactory = nf;
    }

    public void setEdgeFactory(EdgeFactory ef)
    {
        edgeFactory = ef;
    }

    public boolean isStrict()
    {
        return strictChecking;
    }

    public boolean isAutoCreationEnabled()
    {
        return autoCreate;
    }

    public double getStep()
    {
        return step;
    }

    public void setNullAttributesAreErrors(boolean on)
    {
        nullAttributesAreErrors = on;
    }

    public void setStrict(boolean on)
    {
        strictChecking = on;
    }

    public void setAutoCreate(boolean on)
    {
        autoCreate = on;
    }

    public void stepBegins(double time)
    {
        listeners.sendStepBegins(time);
        step = time;
    }

    public void clear()
    {
        listeners.sendGraphCleared();
        for(Iterator it = getNodeIterator(); it.hasNext(); ((AbstractNode)it.next()).clearCallback());
        clearCallback();
        clearAttributesWithNoEvent();
    }

    public Node addNode(String id)
    {
        AbstractNode node = (AbstractNode)getNode(id);
        if(node != null)
        {
            if(strictChecking)
                throw new IdAlreadyInUseException((new StringBuilder()).append("id \"").append(id).append("\" already in use. Cannot create a node.").toString());
            else
                return node;
        } else
        {
            node = (AbstractNode)nodeFactory.newInstance(id, this);
            addNodeCallback(node);
            listeners.sendNodeAdded(id);
            return node;
        }
    }

    public Edge addEdge(String id, String node1, String node2)
    {
        return addEdge(id, node1, node2, false);
    }

    public Edge addEdge(String id, String from, String to, boolean directed)
    {
        return addEdge(id, (AbstractNode)getNode(from), from, (AbstractNode)getNode(to), to, directed);
    }

    public Edge addEdge(String id, int index1, int index2)
    {
        return addEdge(id, index1, index2, false);
    }

    public Edge addEdge(String id, int fromIndex, int toIndex, boolean directed)
    {
        return addEdge(id, getNode(fromIndex), getNode(toIndex), directed);
    }

    public Edge addEdge(String id, Node node1, Node node2)
    {
        return addEdge(id, node1, node2, false);
    }

    public Edge addEdge(String id, Node from, Node to, boolean directed)
    {
        return addEdge(id, (AbstractNode)from, from.getId(), (AbstractNode)to, to.getId(), directed);
    }

    public Node removeNode(String id)
    {
        AbstractNode node = (AbstractNode)getNode(id);
        if(node == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException((new StringBuilder()).append("Node \"").append(id).append("\" not found. Cannot remove it.").toString(), new Object[0]);
            else
                return null;
        } else
        {
            return removeNode(((Node) (node)));
        }
    }

    public Node removeNode(int index)
    {
        Node node = getNode(index);
        if(node == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException((new StringBuilder()).append("Node #").append(index).append(" not found. Cannot remove it.").toString(), new Object[0]);
            else
                return null;
        } else
        {
            return removeNode(node);
        }
    }

    public Node removeNode(Node node)
    {
        if(node == null)
        {
            return null;
        } else
        {
            removeNode((AbstractNode)node, true);
            return node;
        }
    }

    public Edge removeEdge(String id)
    {
        Edge edge = getEdge(id);
        if(edge == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException((new StringBuilder()).append("Edge \"").append(id).append("\" not found. Cannot remove it.").toString(), new Object[0]);
            else
                return null;
        } else
        {
            return removeEdge(edge);
        }
    }

    public Edge removeEdge(int index)
    {
        Edge edge = getEdge(index);
        if(edge == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException((new StringBuilder()).append("Edge #").append(index).append(" not found. Cannot remove it.").toString(), new Object[0]);
            else
                return null;
        } else
        {
            return removeEdge(edge);
        }
    }

    public Edge removeEdge(Edge edge)
    {
        if(edge == null)
        {
            return null;
        } else
        {
            removeEdge((AbstractEdge)edge, true, true, true);
            return edge;
        }
    }

    public Edge removeEdge(String from, String to)
    {
        Node fromNode = getNode(from);
        Node toNode = getNode(to);
        if(fromNode == null || toNode == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException("Cannot remove the edge. The node \"%s\" does not exist", new Object[] {
                    fromNode != null ? to : from
                });
            else
                return null;
        } else
        {
            return removeEdge(fromNode, toNode);
        }
    }

    public Edge removeEdge(int fromIndex, int toIndex)
    {
        Node fromNode = getNode(fromIndex);
        Node toNode = getNode(toIndex);
        if(fromNode == null || toNode == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException("Cannot remove the edge. The node #%d does not exist", new Object[] {
                    Integer.valueOf(fromNode != null ? toIndex : fromIndex)
                });
            else
                return null;
        } else
        {
            return removeEdge(fromNode, toNode);
        }
    }

    public Edge removeEdge(Node node1, Node node2)
    {
        AbstractEdge edge = (AbstractEdge)node1.getEdgeToward(node2);
        if(edge == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException("There is no edge from \"%s\" to \"%s\". Cannot remove it.", new Object[] {
                    node1.getId(), node2.getId()
                });
            else
                return null;
        } else
        {
            return removeEdge(((Edge) (edge)));
        }
    }

    public Iterable attributeSinks()
    {
        return listeners.attributeSinks();
    }

    public Iterable elementSinks()
    {
        return listeners.elementSinks();
    }

    public void addAttributeSink(AttributeSink sink)
    {
        listeners.addAttributeSink(sink);
    }

    public void addElementSink(ElementSink sink)
    {
        listeners.addElementSink(sink);
    }

    public void addSink(Sink sink)
    {
        listeners.addSink(sink);
    }

    public void clearAttributeSinks()
    {
        listeners.clearAttributeSinks();
    }

    public void clearElementSinks()
    {
        listeners.clearElementSinks();
    }

    public void clearSinks()
    {
        listeners.clearSinks();
    }

    public void removeAttributeSink(AttributeSink sink)
    {
        listeners.removeAttributeSink(sink);
    }

    public void removeElementSink(ElementSink sink)
    {
        listeners.removeElementSink(sink);
    }

    public void removeSink(Sink sink)
    {
        listeners.removeSink(sink);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        listeners.edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        listeners.edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        listeners.graphAttributeAdded(sourceId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        listeners.graphAttributeRemoved(sourceId, timeId, attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        listeners.nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        listeners.nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        listeners.edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        listeners.edgeRemoved(sourceId, timeId, edgeId);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        listeners.graphCleared(sourceId, timeId);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        listeners.nodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        listeners.nodeRemoved(sourceId, timeId, nodeId);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        listeners.stepBegins(sourceId, timeId, step);
    }

    public Viewer display()
    {
        return display(true);
    }

    public Viewer display(boolean autoLayout)
    {
        Viewer viewer = new Viewer(this, org.graphstream.ui.view.Viewer.ThreadingModel.GRAPH_IN_ANOTHER_THREAD);
        GraphRenderer renderer = Viewer.newGraphRenderer();
        viewer.addView(Viewer.DEFAULT_VIEW_ID, renderer);
        if(autoLayout)
        {
            org.graphstream.ui.layout.Layout layout = Layouts.newLayoutAlgorithm();
            viewer.enableAutoLayout(layout);
        }
        return viewer;
    }

    public void read(FileSource input, String filename)
        throws IOException, GraphParseException
    {
        input.readAll(filename);
    }

    public void read(String filename)
        throws IOException, GraphParseException, ElementNotFoundException
    {
        FileSource input = FileSourceFactory.sourceFor(filename);
        if(input != null)
        {
            input.addSink(this);
            read(input, filename);
            input.removeSink(this);
        } else
        {
            throw new IOException((new StringBuilder()).append("No source reader for ").append(filename).toString());
        }
    }

    public void write(FileSink output, String filename)
        throws IOException
    {
        output.writeAll(this, filename);
    }

    public void write(String filename)
        throws IOException
    {
        FileSink output = FileSinkFactory.sinkFor(filename);
        if(output != null)
            write(output, filename);
        else
            throw new IOException((new StringBuilder()).append("No sink writer for ").append(filename).toString());
    }

    public org.graphstream.stream.Replayable.Controller getReplayController()
    {
        return new GraphReplayController();
    }

    protected abstract void addNodeCallback(AbstractNode abstractnode);

    protected abstract void addEdgeCallback(AbstractEdge abstractedge);

    protected abstract void removeNodeCallback(AbstractNode abstractnode);

    protected abstract void removeEdgeCallback(AbstractEdge abstractedge);

    protected abstract void clearCallback();

    protected Edge addEdge(String edgeId, AbstractNode src, String srcId, AbstractNode dst, String dstId, boolean directed)
    {
        AbstractEdge edge = (AbstractEdge)getEdge(edgeId);
        if(edge != null)
        {
            if(strictChecking)
                throw new IdAlreadyInUseException((new StringBuilder()).append("id \"").append(edgeId).append("\" already in use. Cannot create an edge.").toString());
            if(edge.getSourceNode() == src && edge.getTargetNode() == dst || !directed && edge.getTargetNode() == src && edge.getSourceNode() == dst)
                return edge;
            else
                return null;
        }
        if(src == null || dst == null)
        {
            if(strictChecking)
                throw new ElementNotFoundException(String.format("Cannot create edge %s[%s-%s%s]. Node '%s' does not exist.", new Object[] {
                    edgeId, srcId, directed ? ">" : "-", dstId, src != null ? dstId : srcId
                }), new Object[0]);
            if(!autoCreate)
                return null;
            if(src == null)
                src = (AbstractNode)addNode(srcId);
            if(dst == null)
                dst = (AbstractNode)addNode(dstId);
        }
        edge = (AbstractEdge)edgeFactory.newInstance(edgeId, src, dst, directed);
        if(!src.addEdgeCallback(edge))
            if(strictChecking)
                throw new EdgeRejectedException((new StringBuilder()).append("Edge ").append(edge).append(" was rejected by node ").append(src).toString());
            else
                return null;
        if(src != dst && !dst.addEdgeCallback(edge))
        {
            src.removeEdgeCallback(edge);
            if(strictChecking)
                throw new EdgeRejectedException((new StringBuilder()).append("Edge ").append(edge).append(" was rejected by node ").append(dst).toString());
            else
                return null;
        } else
        {
            addEdgeCallback(edge);
            listeners.sendEdgeAdded(edgeId, srcId, dstId, directed);
            return edge;
        }
    }

    private void removeAllEdges(AbstractNode node)
    {
        Iterator edgeIt = node.getEdgeIterator();
        boolean supportsRemove = true;
        if(!edgeIt.hasNext())
            return;
        try
        {
            edgeIt.next();
            edgeIt.remove();
        }
        catch(UnsupportedOperationException e)
        {
            supportsRemove = false;
        }
        if(supportsRemove)
            for(; edgeIt.hasNext(); edgeIt.remove())
                edgeIt.next();

        else
            for(; node.getDegree() > 0; removeEdge(node.getEdge(0)));
    }

    protected void removeNode(AbstractNode node, boolean graphCallback)
    {
        if(node == null)
            return;
        removeAllEdges(node);
        listeners.sendNodeRemoved(node.getId());
        if(graphCallback)
            removeNodeCallback(node);
    }

    protected void removeEdge(AbstractEdge edge, boolean graphCallback, boolean sourceCallback, boolean targetCallback)
    {
        if(edge == null)
            return;
        AbstractNode src = (AbstractNode)edge.getSourceNode();
        AbstractNode dst = (AbstractNode)edge.getTargetNode();
        listeners.sendEdgeRemoved(edge.getId());
        if(sourceCallback)
            src.removeEdgeCallback(edge);
        if(src != dst && targetCallback)
            dst.removeEdgeCallback(edge);
        if(graphCallback)
            removeEdgeCallback(edge);
    }

    private boolean strictChecking;
    private boolean autoCreate;
    GraphListeners listeners;
    private NodeFactory nodeFactory;
    private EdgeFactory edgeFactory;
    private double step;
    private boolean nullAttributesAreErrors;
    private long replayId;

}
