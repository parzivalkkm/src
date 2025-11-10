// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeRenderer.java

package org.graphstream.ui.swingViewer.basicRenderer;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.view.Camera;

// Referenced classes of package org.graphstream.ui.swingViewer.basicRenderer:
//            ElementRenderer

public class NodeRenderer extends ElementRenderer
{

    public NodeRenderer()
    {
    }

    protected void setupRenderingPass(StyleGroup group, Graphics2D g, Camera camera)
    {
        metrics = camera.getMetrics();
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
            Object s = element.getAttribute("ui.size");
            if(s != null)
            {
                width = metrics.lengthToGu(StyleConstants.convertValue(s));
                height = width;
                w2 = width / 2D;
                h2 = height / 2D;
            } else
            {
                size = group.getSize();
                width = metrics.lengthToGu(size, 0);
                height = size.size() <= 1 ? width : metrics.lengthToGu(size, 1);
                w2 = width / 2D;
                h2 = height / 2D;
            }
        }
    }

    protected void pushStyle(StyleGroup group, Graphics2D g, Camera camera)
    {
        size = group.getSize();
        shape = new java.awt.geom.Ellipse2D.Double();
        width = metrics.lengthToGu(size, 0);
        height = size.size() <= 1 ? width : metrics.lengthToGu(size, 1);
        w2 = width / 2D;
        h2 = height / 2D;
        Color color = group.getFillColor(0);
        g.setColor(color);
    }

    protected void elementInvisible(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera1, GraphicElement graphicelement)
    {
    }

    protected void renderElement(StyleGroup group, Graphics2D g, Camera camera, GraphicElement element)
    {
        GraphicNode node = (GraphicNode)element;
        shape.setFrame(node.x - w2, node.y - h2, width, height);
        g.fill(shape);
        renderText(group, g, camera, element);
    }

    protected GraphMetrics metrics;
    protected Values size;
    protected Ellipse2D shape;
    protected double width;
    protected double height;
    protected double w2;
    protected double h2;
}
