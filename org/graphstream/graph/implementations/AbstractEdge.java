// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractEdge.java

package org.graphstream.graph.implementations;

import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.stream.SourceBase;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.graph.implementations:
//            AbstractElement, AbstractGraph, AbstractNode

public class AbstractEdge extends AbstractElement
    implements Edge
{

    protected AbstractEdge(String id, AbstractNode source, AbstractNode target, boolean directed)
    {
        super(id);
        if(!$assertionsDisabled && (source == null || target == null))
        {
            throw new AssertionError("An edge cannot have null endpoints");
        } else
        {
            this.source = source;
            this.target = target;
            this.directed = directed;
            graph = (AbstractGraph)source.getGraph();
            return;
        }
    }

    protected void attributeChanged(AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        graph.listeners.sendAttributeChangedEvent(id, org.graphstream.stream.SourceBase.ElementType.EDGE, attribute, event, oldValue, newValue);
    }

    protected boolean nullAttributesAreErrors()
    {
        return graph.nullAttributesAreErrors();
    }

    public String toString()
    {
        return String.format("%s[%s-%s%s]", new Object[] {
            getId(), source, directed ? ">" : "-", target
        });
    }

    public Node getNode0()
    {
        return source;
    }

    public Node getNode1()
    {
        return target;
    }

    public Node getOpposite(Node node)
    {
        if(node == source)
            return target;
        if(node == target)
            return source;
        else
            return null;
    }

    public Node getSourceNode()
    {
        return source;
    }

    public Node getTargetNode()
    {
        return target;
    }

    public boolean isDirected()
    {
        return directed;
    }

    public boolean isLoop()
    {
        return source == target;
    }

    protected AbstractNode source;
    protected AbstractNode target;
    protected boolean directed;
    protected AbstractGraph graph;
    static final boolean $assertionsDisabled = !org/graphstream/graph/implementations/AbstractEdge.desiredAssertionStatus();

}
