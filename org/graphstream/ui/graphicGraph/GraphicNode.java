// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphicNode.java

package org.graphstream.ui.graphicGraph;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            GraphicElement, GraphicGraph, GraphPosLengthUtils

public class GraphicNode extends GraphicElement
    implements Node
{

    public GraphicNode(GraphicGraph graph, String id, HashMap attributes)
    {
        super(id, graph);
        positionned = false;
        if(attributes != null)
            addAttributes(attributes);
    }

    public org.graphstream.ui.graphicGraph.stylesheet.Selector.Type getSelectorType()
    {
        return org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getZ()
    {
        return z;
    }

    protected Point3 getPosition()
    {
        return new Point3(x, y, z);
    }

    protected void moveFromEvent(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
        if(!positionned)
            positionned = true;
        mygraph.graphChanged = true;
        mygraph.boundsChanged = true;
    }

    public void move(double x, double y, double z)
    {
        moveFromEvent(x, y, z);
        if(mygraph.feedbackXYZ)
            setAttribute("xyz", new Object[] {
                Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)
            });
    }

    protected void attributeChanged(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        super.attributeChanged(event, attribute, oldValue, newValue);
        char c = attribute.charAt(0);
        if(attribute.length() > 2 && c == 'u' && attribute.charAt(1) == 'i' && attribute.startsWith("ui.sprite."))
            mygraph.spriteAttribute(event, this, attribute, newValue);
        else
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD || event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE)
            if(attribute.length() == 1)
                switch(c)
                {
                case 120: // 'x'
                    moveFromEvent(numberAttribute(newValue), y, z);
                    break;

                case 121: // 'y'
                    moveFromEvent(x, numberAttribute(newValue), z);
                    break;

                case 122: // 'z'
                    moveFromEvent(x, y, numberAttribute(newValue));
                    break;
                }
            else
            if(c == 'x' && attribute.length() > 1 && attribute.charAt(1) == 'y' && (attribute.length() == 2 || attribute.length() == 3 && attribute.charAt(2) == 'z'))
            {
                double pos[] = GraphPosLengthUtils.nodePosition(this);
                moveFromEvent(pos[0], pos[1], pos[2]);
            }
        mygraph.listeners.sendAttributeChangedEvent(getId(), org.graphstream.stream.SourceBase.ElementType.NODE, attribute, event, oldValue, newValue);
    }

    protected double numberAttribute(Object value)
    {
        if(value instanceof Number)
            return ((Number)value).doubleValue();
        if(value instanceof String)
            try
            {
                return Double.parseDouble((String)value);
            }
            catch(NumberFormatException e) { }
        else
        if(value instanceof CharSequence)
            try
            {
                return Double.parseDouble(((CharSequence)value).toString());
            }
            catch(NumberFormatException e) { }
        return 0.0D;
    }

    protected void removed()
    {
    }

    public Iterator getBreadthFirstIterator()
    {
        throw new RuntimeException("not implemented !");
    }

    public Iterator getBreadthFirstIterator(boolean directed)
    {
        throw new RuntimeException("not implemented !");
    }

    public Iterator getDepthFirstIterator()
    {
        throw new RuntimeException("not implemented !");
    }

    public Iterator getDepthFirstIterator(boolean directed)
    {
        throw new RuntimeException("not implemented !");
    }

    public int getDegree()
    {
        List edges = (List)mygraph.connectivity.get(this);
        if(edges != null)
            return edges.size();
        else
            return 0;
    }

    public Edge getEdge(int i)
    {
        List edges = (List)mygraph.connectivity.get(this);
        if(edges != null && i >= 0 && i < edges.size())
            return (Edge)edges.get(i);
        else
            return null;
    }

    public Edge getEdgeBetween(String id)
    {
        if(hasEdgeToward(id))
            return getEdgeToward(id);
        else
            return getEdgeFrom(id);
    }

    public Edge getEdgeFrom(String id)
    {
        return null;
    }

    public Iterator getEdgeIterator()
    {
        List edges = (List)mygraph.connectivity.get(this);
        if(edges != null)
            return edges.iterator();
        else
            return null;
    }

    public Iterator iterator()
    {
        return getEdgeIterator();
    }

    public Iterable getEachEdge()
    {
        return (Iterable)mygraph.connectivity.get(this);
    }

    public Collection getEdgeSet()
    {
        return Collections.unmodifiableCollection((Collection)mygraph.connectivity.get(this));
    }

    public Edge getEdgeToward(String id)
    {
        List edges = (List)mygraph.connectivity.get(this);
        for(Iterator i$ = edges.iterator(); i$.hasNext();)
        {
            Edge edge = (Edge)i$.next();
            if(edge.getOpposite(this).getId().equals(id))
                return edge;
        }

        return null;
    }

    public Iterator getEnteringEdgeIterator()
    {
        return getEdgeIterator();
    }

    public Iterable getEachEnteringEdge()
    {
        return getEdgeSet();
    }

    public Collection getEnteringEdgeSet()
    {
        return Collections.unmodifiableCollection(getEdgeSet());
    }

    public Graph getGraph()
    {
        return mygraph;
    }

    public String getGraphName()
    {
        throw new RuntimeException("impossible with GraphicGraph");
    }

    public String getHost()
    {
        throw new RuntimeException("impossible with GraphicGraph");
    }

    public int getInDegree()
    {
        return getDegree();
    }

    public Iterator getLeavingEdgeIterator()
    {
        return getEdgeIterator();
    }

    public Iterable getEachLeavingEdge()
    {
        return getEdgeSet();
    }

    public Collection getLeavingEdgeSet()
    {
        return Collections.unmodifiableCollection(getEdgeSet());
    }

    public Iterator getNeighborNodeIterator()
    {
        return null;
    }

    public int getOutDegree()
    {
        return getDegree();
    }

    public boolean hasEdgeBetween(String id)
    {
        return hasEdgeToward(id) || hasEdgeFrom(id);
    }

    public boolean hasEdgeFrom(String id)
    {
        return false;
    }

    public boolean hasEdgeToward(String id)
    {
        return false;
    }

    public boolean isDistributed()
    {
        return false;
    }

    public void setGraph(Graph graph)
    {
        throw new RuntimeException("impossible with GraphicGraph");
    }

    public void setGraphName(String newHost)
    {
        throw new RuntimeException("impossible with GraphicGraph");
    }

    public void setHost(String newHost)
    {
        throw new RuntimeException("impossible with GraphicGraph");
    }

    public Edge getEdgeBetween(Node Node)
    {
        return null;
    }

    public Edge getEdgeBetween(int index)
    {
        return null;
    }

    public Edge getEdgeFrom(Node Node)
    {
        return null;
    }

    public Edge getEdgeFrom(int index)
    {
        return null;
    }

    public Edge getEdgeToward(Node Node)
    {
        return null;
    }

    public Edge getEdgeToward(int index)
    {
        return null;
    }

    public boolean hasEdgeBetween(Node node)
    {
        return false;
    }

    public boolean hasEdgeBetween(int index)
    {
        return false;
    }

    public boolean hasEdgeFrom(Node node)
    {
        return false;
    }

    public boolean hasEdgeFrom(int index)
    {
        return false;
    }

    public boolean hasEdgeToward(Node node)
    {
        return false;
    }

    public boolean hasEdgeToward(int index)
    {
        return false;
    }

    public Edge getEnteringEdge(int i)
    {
        return null;
    }

    public Edge getLeavingEdge(int i)
    {
        return null;
    }

    public double x;
    public double y;
    public double z;
    public boolean positionned;
}
