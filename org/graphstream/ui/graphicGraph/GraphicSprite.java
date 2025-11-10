// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphicSprite.java

package org.graphstream.ui.graphicGraph;

import java.util.Iterator;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            GraphicElement, GraphicNode, GraphicGraph, GraphicEdge

public class GraphicSprite extends GraphicElement
{

    public GraphicSprite(String id, GraphicGraph graph)
    {
        super(id, graph);
        position = new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
            0.0D, 0.0D, 0.0D
        });
        if(graph.getNodeCount() > 0)
        {
            Iterator nodes = graph.getNodeIterator();
            GraphicNode node = (GraphicNode)nodes.next();
            position.setValue(0, node.x);
            position.setValue(1, node.y);
            position.setValue(2, node.z);
        }
        String myPrefix = String.format("ui.sprite.%s", new Object[] {
            id
        });
        if(mygraph.getAttribute(myPrefix) == null)
            mygraph.addAttribute(myPrefix, new Object[] {
                position
            });
    }

    public GraphicNode getNodeAttachment()
    {
        return node;
    }

    public GraphicEdge getEdgeAttachment()
    {
        return edge;
    }

    public GraphicElement getAttachment()
    {
        GraphicNode n = getNodeAttachment();
        if(n != null)
            return n;
        else
            return getEdgeAttachment();
    }

    public boolean isAttached()
    {
        return edge != null || node != null;
    }

    public boolean isAttachedToNode()
    {
        return node != null;
    }

    public boolean isAttachedToEdge()
    {
        return edge != null;
    }

    public org.graphstream.ui.graphicGraph.stylesheet.Selector.Type getSelectorType()
    {
        return org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE;
    }

    public double getX()
    {
        return position.get(0);
    }

    public double getY()
    {
        return position.get(1);
    }

    public double getZ()
    {
        return position.get(2);
    }

    public org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units getUnits()
    {
        return position.getUnits();
    }

    public void move(double x, double y, double z)
    {
        setPosition(x, y, z, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU);
    }

    public void attachToNode(GraphicNode node)
    {
        edge = null;
        this.node = node;
        String prefix = String.format("ui.sprite.%s", new Object[] {
            getId()
        });
        if(this.node.getAttribute(prefix) == null)
            this.node.addAttribute(prefix, new Object[0]);
        mygraph.graphChanged = true;
    }

    public void attachToEdge(GraphicEdge edge)
    {
        node = null;
        this.edge = edge;
        String prefix = String.format("ui.sprite.%s", new Object[] {
            getId()
        });
        if(this.edge.getAttribute(prefix) == null)
            this.edge.addAttribute(prefix, new Object[0]);
        mygraph.graphChanged = true;
    }

    public void detach()
    {
        String prefix = String.format("ui.sprite.%s", new Object[] {
            getId()
        });
        if(node != null)
            node.removeAttribute(prefix);
        else
        if(edge != null)
            edge.removeAttribute(prefix);
        edge = null;
        node = null;
        mygraph.graphChanged = true;
    }

    public void setPosition(double value)
    {
        setPosition(value, 0.0D, 0.0D, getUnits());
    }

    public void setPosition(double x, double y, double z, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        if(edge != null)
            if(x < 0.0D)
                x = 0.0D;
            else
            if(x > 1.0D)
                x = 1.0D;
        boolean changed = false;
        if(getX() != x)
        {
            changed = true;
            position.setValue(0, x);
        }
        if(getY() != y)
        {
            changed = true;
            position.setValue(1, y);
        }
        if(getZ() != z)
        {
            changed = true;
            position.setValue(2, z);
        }
        if(getUnits() != units)
        {
            changed = true;
            position.setUnits(units);
        }
        if(changed)
        {
            mygraph.graphChanged = true;
            mygraph.boundsChanged = true;
            String prefix = String.format("ui.sprite.%s", new Object[] {
                getId()
            });
            mygraph.setAttribute(prefix, new Object[] {
                position
            });
        }
    }

    public void setPosition(Values values)
    {
        double x = 0.0D;
        double y = 0.0D;
        double z = 0.0D;
        if(values.getValueCount() > 0)
            x = values.get(0);
        if(values.getValueCount() > 1)
            y = values.get(1);
        if(values.getValueCount() > 2)
            z = values.get(2);
        if(x == 1.0D && y == 1.0D && z == 1.0D)
        {
            throw new RuntimeException("WTF !!!");
        } else
        {
            setPosition(x, y, z, values.units);
            return;
        }
    }

    protected double checkAngle(double angle)
    {
        if(angle > 6.2831853071795862D)
            angle %= 6.2831853071795862D;
        else
        if(angle < 0.0D)
            angle = 6.2831853071795862D - angle % 6.2831853071795862D;
        return angle;
    }

    protected void attributeChanged(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        super.attributeChanged(event, attribute, oldValue, newValue);
        String completeAttr = String.format("ui.sprite.%s.%s", new Object[] {
            getId(), attribute
        });
        mygraph.listeners.sendAttributeChangedEvent(mygraph.getId(), org.graphstream.stream.SourceBase.ElementType.GRAPH, completeAttr, event, oldValue, newValue);
    }

    protected void removed()
    {
    }

    protected GraphicNode node;
    protected GraphicEdge edge;
    public Values position;
}
