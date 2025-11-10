// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeRenderer.java

package org.graphstream.ui.swingViewer.basicRenderer;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import org.graphstream.ui.geom.Vector2;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.view.Camera;

// Referenced classes of package org.graphstream.ui.swingViewer.basicRenderer:
//            ElementRenderer

public class EdgeRenderer extends ElementRenderer
{

    public EdgeRenderer()
    {
        shape = new java.awt.geom.Line2D.Double();
        width = 1.0D;
        arrowLength = 0.0D;
        arrowWidth = 0.0D;
    }

    protected void setupRenderingPass(StyleGroup group, Graphics2D g, Camera camera)
    {
        configureText(group, camera);
    }

    protected void pushDynStyle(StyleGroup group, Graphics2D g, Camera camera, GraphicElement element)
    {
        Color color = group.getFillColor(0);
        if(element != null && group.getFillMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN)
            color = interpolateColor(group, element);
        g.setColor(color);
        if(group.getSizeMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.DYN_SIZE)
        {
            width = camera.getMetrics().lengthToGu(StyleConstants.convertValue(element.getAttribute("ui.size")));
            g.setStroke(new BasicStroke((float)width, 0, 2));
        }
    }

    protected void pushStyle(StyleGroup group, Graphics2D g, Camera camera)
    {
        width = camera.getMetrics().lengthToGu(group.getSize(), 0);
        arrowLength = camera.getMetrics().lengthToGu(group.getArrowSize(), 0);
        arrowWidth = camera.getMetrics().lengthToGu(group.getArrowSize(), group.getArrowSize().size() <= 1 ? 0 : 1);
        g.setColor(group.getFillColor(0));
        g.setStroke(new BasicStroke((float)width, 0, 2));
    }

    protected void elementInvisible(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera1, GraphicElement graphicelement)
    {
    }

    protected void renderElement(StyleGroup group, Graphics2D g, Camera camera, GraphicElement element)
    {
        GraphicEdge edge = (GraphicEdge)element;
        GraphicNode node0 = (GraphicNode)edge.getNode0();
        GraphicNode node1 = (GraphicNode)edge.getNode1();
        shape.setLine(node0.x, node0.y, node1.x, node1.y);
        g.draw(shape);
        renderArrow(group, g, camera, edge);
        renderText(group, g, camera, element);
    }

    protected void renderArrow(StyleGroup group, Graphics2D g, Camera camera, GraphicEdge edge)
    {
        if(edge.isDirected() && arrowWidth > 0.0D && arrowLength > 0.0D && group.getArrowShape() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.NONE)
        {
            Path2D shape = new java.awt.geom.Path2D.Double();
            GraphicNode node0 = (GraphicNode)edge.getNode0();
            GraphicNode node1 = (GraphicNode)edge.getNode1();
            double off = evalEllipseRadius(edge, node0, node1, camera);
            Vector2 theDirection = new Vector2(node1.getX() - node0.getX(), node1.getY() - node0.getY());
            theDirection.normalize();
            double x = node1.x - theDirection.data[0] * off;
            double y = node1.y - theDirection.data[1] * off;
            Vector2 perp = new Vector2(theDirection.data[1], -theDirection.data[0]);
            perp.normalize();
            theDirection.scalarMult(arrowLength);
            perp.scalarMult(arrowWidth);
            shape.reset();
            shape.moveTo(x, y);
            shape.lineTo((x - theDirection.data[0]) + perp.data[0], (y - theDirection.data[1]) + perp.data[1]);
            shape.lineTo(x - theDirection.data[0] - perp.data[0], y - theDirection.data[1] - perp.data[1]);
            shape.closePath();
            g.fill(shape);
        }
    }

    protected double evalEllipseRadius(GraphicEdge edge, GraphicNode node0, GraphicNode node1, Camera camera)
    {
        Values size = node1.getStyle().getSize();
        double w = camera.getMetrics().lengthToGu(size.get(0), size.getUnits());
        double h = size.size() <= 1 ? w : camera.getMetrics().lengthToGu(size.get(1), size.getUnits());
        w /= 2D;
        h /= 2D;
        if(w == h)
        {
            return w;
        } else
        {
            double dx = node1.getX() - node0.getX();
            double dy = node1.getY() - node0.getY();
            dy *= w / h;
            double d = Math.sqrt(dx * dx + dy * dy);
            double a = dx / d;
            a = Math.acos(a);
            dx = Math.cos(a) * w;
            dy = Math.sin(a) * h;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    protected Line2D shape;
    protected double width;
    protected double arrowLength;
    protected double arrowWidth;
}
