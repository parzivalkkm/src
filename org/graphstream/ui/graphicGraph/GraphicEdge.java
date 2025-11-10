// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphicEdge.java

package org.graphstream.ui.graphicGraph;

import java.util.*;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            GraphicElement, GraphicNode, GraphicGraph

public class GraphicEdge extends GraphicElement
    implements Edge
{
    public class EdgeGroup
    {

        public GraphicEdge getEdge(int i)
        {
            return (GraphicEdge)edges.get(i);
        }

        public int getCount()
        {
            return edges.size();
        }

        public void increment(GraphicEdge edge)
        {
            edge.multi = getCount();
            edges.add(edge);
        }

        public void decrement(GraphicEdge edge)
        {
            edges.remove(edges.indexOf(edge));
            for(int i = 0; i < edges.size(); i++)
                ((GraphicEdge)edges.get(i)).multi = i;

        }

        public ArrayList edges;
        final GraphicEdge this$0;

        public EdgeGroup(GraphicEdge first, GraphicEdge second)
        {
            this$0 = GraphicEdge.this;
            super();
            edges = new ArrayList();
            first.group = this;
            second.group = this;
            edges.add(first);
            edges.add(second);
            first.multi = 0;
            second.multi = 1;
        }
    }


    public GraphicEdge(String id, GraphicNode from, GraphicNode to, boolean dir, HashMap attributes)
    {
        super(id, from.mygraph);
        this.from = from;
        this.to = to;
        directed = dir;
        if(this.attributes == null)
            this.attributes = new HashMap();
        if(attributes != null)
            addAttributes(attributes);
    }

    public org.graphstream.ui.graphicGraph.stylesheet.Selector.Type getSelectorType()
    {
        return org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE;
    }

    public GraphicNode otherNode(GraphicNode n)
    {
        return (GraphicNode)getOpposite(n);
    }

    public double getX()
    {
        return from.x + (to.x - from.x) / 2D;
    }

    public double getY()
    {
        return from.y + (to.y - from.y) / 2D;
    }

    public double getZ()
    {
        return from.z + (to.z - from.z) / 2D;
    }

    public double[] getControlPoints()
    {
        return ctrl;
    }

    public boolean isCurve()
    {
        return ctrl != null;
    }

    public void setControlPoints(double points[])
    {
        ctrl = points;
    }

    public int getMultiIndex()
    {
        return multi;
    }

    public void move(double d, double d1, double d2)
    {
    }

    protected void attributeChanged(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        super.attributeChanged(event, attribute, oldValue, newValue);
        if(attribute.startsWith("ui.sprite."))
            mygraph.spriteAttribute(event, this, attribute, newValue);
        mygraph.listeners.sendAttributeChangedEvent(getId(), org.graphstream.stream.SourceBase.ElementType.EDGE, attribute, event, oldValue, newValue);
    }

    protected void countSameEdges(Iterable edgeList)
    {
        Iterator i$ = edgeList.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            GraphicEdge other = (GraphicEdge)i$.next();
            if(other == this || (other.from != from || other.to != to) && (other.to != from || other.from != to))
                continue;
            group = other.group;
            if(group == null)
                group = new EdgeGroup(other, this);
            else
                group.increment(this);
            break;
        } while(true);
    }

    public void removed()
    {
        if(group != null)
        {
            group.decrement(this);
            if(group.getCount() == 1)
                group = null;
        }
    }

    public Node getNode0()
    {
        return from;
    }

    public Node getNode1()
    {
        return to;
    }

    public EdgeGroup getGroup()
    {
        return group;
    }

    public Node getOpposite(Node node)
    {
        if(node == from)
            return to;
        else
            return from;
    }

    public Node getSourceNode()
    {
        return from;
    }

    public Node getTargetNode()
    {
        return to;
    }

    public boolean isDirected()
    {
        return directed;
    }

    public boolean isLoop()
    {
        return from == to;
    }

    public void setDirected(boolean on)
    {
        directed = on;
    }

    public void switchDirection()
    {
        GraphicNode tmp = from;
        from = to;
        to = tmp;
    }

    public GraphicNode from;
    public GraphicNode to;
    public boolean directed;
    public int multi;
    public EdgeGroup group;
    public double ctrl[];
}
