// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SelectionRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.util.Selection;

public class SelectionRenderer
{

    public Selection selection()
    {
        return selection;
    }

    public GraphicGraph graph()
    {
        return graph;
    }

    public java.awt.geom.Rectangle2D.Double shape()
    {
        return shape;
    }

    public Color linesColor()
    {
        return linesColor;
    }

    public Color linesColorQ()
    {
        return linesColorQ;
    }

    public Color fillColor()
    {
        return fillColor;
    }

    public Color strokeColorQ()
    {
        return strokeColorQ;
    }

    public Color strokeColor()
    {
        return strokeColor;
    }

    public void render(Backend bck, Camera camera, int panelWidth, int panelHeight)
    {
        if(selection().active() && selection().x1() != selection().x2() && selection().y1() != selection().y2())
        {
            Graphics2D g = bck.graphics2D();
            boolean quality = graph().hasAttribute("ui.quality") || graph().hasAttribute("ui.antialias");
            double x1 = selection().x1();
            double y1 = selection().y1();
            double x2 = selection().x2();
            double y2 = selection().y2();
            double t = 0.0D;
            if(x1 > x2)
            {
                t = x1;
                x1 = x2;
                x2 = t;
            }
            if(y1 > y2)
            {
                t = y1;
                y1 = y2;
                y2 = t;
            }
            if(quality)
                g.setColor(linesColorQ());
            else
                g.setColor(linesColor());
            g.setStroke(new BasicStroke(1.0F));
            g.drawLine(0, (int)y1, panelWidth, (int)y1);
            g.drawLine(0, (int)y2, panelWidth, (int)y2);
            g.drawLine((int)x1, 0, (int)x1, panelHeight);
            g.drawLine((int)x2, 0, (int)x2, panelHeight);
            shape().setFrame(x1, y1, x2 - x1, y2 - y1);
            if(quality)
            {
                g.setColor(fillColor());
                g.fill(shape());
                g.setColor(strokeColorQ());
            } else
            {
                g.setColor(strokeColor());
            }
            g.draw(shape());
        }
    }

    public SelectionRenderer(Selection selection, GraphicGraph graph)
    {
        this.selection = selection;
        this.graph = graph;
        super();
    }

    private final Selection selection;
    private final GraphicGraph graph;
    private final java.awt.geom.Rectangle2D.Double shape = new java.awt.geom.Rectangle2D.Double();
    private final Color linesColor = new Color(240, 240, 240);
    private final Color linesColorQ = new Color(0, 0, 0, 64);
    private final Color fillColor = new Color(50, 50, 200, 32);
    private final Color strokeColorQ = new Color(50, 50, 200, 64);
    private final Color strokeColor = new Color(128, 128, 128);
}
