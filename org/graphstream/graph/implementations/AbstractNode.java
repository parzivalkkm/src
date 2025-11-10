// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNode.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.stream.SourceBase;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.graph.implementations:
//            AbstractElement, AbstractGraph, AbstractEdge

public abstract class AbstractNode extends AbstractElement
    implements Node
{

    protected AbstractNode(AbstractGraph graph, String id)
    {
        super(id);
        this.graph = graph;
    }

    protected void attributeChanged(AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        graph.listeners.sendAttributeChangedEvent(id, org.graphstream.stream.SourceBase.ElementType.NODE, attribute, event, oldValue, newValue);
    }

    protected boolean nullAttributesAreErrors()
    {
        return graph.nullAttributesAreErrors();
    }

    public Graph getGraph()
    {
        return graph;
    }

    public abstract int getDegree();

    public abstract int getInDegree();

    public abstract int getOutDegree();

    public boolean hasEdgeToward(Node node)
    {
        return getEdgeToward(node) != null;
    }

    public boolean hasEdgeToward(int index)
    {
        return getEdgeToward(index) != null;
    }

    public boolean hasEdgeToward(String id)
    {
        return getEdgeToward(id) != null;
    }

    public boolean hasEdgeFrom(Node node)
    {
        return getEdgeFrom(node) != null;
    }

    public boolean hasEdgeFrom(int index)
    {
        return getEdgeFrom(index) != null;
    }

    public boolean hasEdgeFrom(String id)
    {
        return getEdgeFrom(id) != null;
    }

    public boolean hasEdgeBetween(Node node)
    {
        return getEdgeBetween(node) != null;
    }

    public boolean hasEdgeBetween(int index)
    {
        return getEdgeBetween(index) != null;
    }

    public boolean hasEdgeBetween(String id)
    {
        return getEdgeBetween(id) != null;
    }

    public abstract Edge getEdgeToward(Node node);

    public Edge getEdgeToward(int index)
    {
        return getEdgeToward(graph.getNode(index));
    }

    public Edge getEdgeToward(String id)
    {
        return getEdgeToward(graph.getNode(id));
    }

    public abstract Edge getEdgeFrom(Node node);

    public Edge getEdgeFrom(int index)
    {
        return getEdgeFrom(graph.getNode(index));
    }

    public Edge getEdgeFrom(String id)
    {
        return getEdgeFrom(graph.getNode(id));
    }

    public abstract Edge getEdgeBetween(Node node);

    public Edge getEdgeBetween(int index)
    {
        return getEdgeBetween(graph.getNode(index));
    }

    public Edge getEdgeBetween(String id)
    {
        return getEdgeBetween(graph.getNode(id));
    }

    public abstract Iterator getEdgeIterator();

    public abstract Iterator getEnteringEdgeIterator();

    public abstract Iterator getLeavingEdgeIterator();

    public Iterable getEachEdge()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getEdgeIterator();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
            }
        }
;
    }

    public Iterable getEachEnteringEdge()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getEnteringEdgeIterator();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
            }
        }
;
    }

    public Iterable getEachLeavingEdge()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getLeavingEdgeIterator();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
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
                return getDegree();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
            }
        }
;
    }

    public Collection getEnteringEdgeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getEnteringEdgeIterator();
            }

            public int size()
            {
                return getInDegree();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
            }
        }
;
    }

    public Collection getLeavingEdgeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getLeavingEdgeIterator();
            }

            public int size()
            {
                return getOutDegree();
            }

            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
            }
        }
;
    }

    public Iterator iterator()
    {
        return getEdgeIterator();
    }

    public abstract Edge getEdge(int i);

    public abstract Edge getEnteringEdge(int i);

    public abstract Edge getLeavingEdge(int i);

    public Iterator getNeighborNodeIterator()
    {
        return new Iterator() {

            private void gotoNext()
            {
                while(edgeIt.hasNext()) 
                {
                    next = ((Edge)edgeIt.next()).getOpposite(AbstractNode.this);
                    if(!visited.contains(next))
                    {
                        visited.add(next);
                        return;
                    }
                }
                next = null;
            }

            public boolean hasNext()
            {
                return next != null;
            }

            public Node next()
            {
                if(next == null)
                {
                    throw new NoSuchElementException();
                } else
                {
                    Node current = next;
                    gotoNext();
                    return current;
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

            Iterator edgeIt;
            HashSet visited;
            Node next;
            final AbstractNode this$0;

            
            {
                this$0 = AbstractNode.this;
                super();
                edgeIt = getEdgeIterator();
                visited = new HashSet(getDegree());
                gotoNext();
            }
        }
;
    }

    public Iterator getBreadthFirstIterator()
    {
        return new BreadthFirstIterator(this);
    }

    public Iterator getBreadthFirstIterator(boolean directed)
    {
        return new BreadthFirstIterator(this, directed);
    }

    public Iterator getDepthFirstIterator()
    {
        return new DepthFirstIterator(this);
    }

    public Iterator getDepthFirstIterator(boolean directed)
    {
        return new DepthFirstIterator(this, directed);
    }

    protected abstract boolean addEdgeCallback(AbstractEdge abstractedge);

    protected abstract void removeEdgeCallback(AbstractEdge abstractedge);

    protected abstract void clearCallback();

    public boolean isEnteringEdge(Edge e)
    {
        return e.getTargetNode() == this || !e.isDirected() && e.getSourceNode() == this;
    }

    public boolean isLeavingEdge(Edge e)
    {
        return e.getSourceNode() == this || !e.isDirected() && e.getTargetNode() == this;
    }

    public boolean isIncidentEdge(Edge e)
    {
        return e.getSourceNode() == this || e.getTargetNode() == this;
    }

    protected AbstractGraph graph;
}
