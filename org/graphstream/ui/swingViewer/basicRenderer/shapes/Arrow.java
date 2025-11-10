// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Arrow.java

package org.graphstream.ui.swingViewer.basicRenderer.shapes;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.swingViewer.util.GraphMetrics;

// Referenced classes of package org.graphstream.ui.swingViewer.basicRenderer.shapes:
//            Shape

public class Arrow extends Shape
{

    public Arrow()
    {
        fillColor = Color.BLACK;
        strokeColor = Color.BLACK;
        lengthGu = 0;
        widthGu = 0;
        path = new java.awt.geom.Path2D.Float();
    }

    public void setArrowLengthGu(int lengthGu)
    {
        this.lengthGu = lengthGu;
    }

    public void setArrowWidthGu(int widthGu)
    {
        this.widthGu = widthGu;
    }

    public void setFillColor(Color color)
    {
        fillColor = color;
    }

    public void setStrokeColor(Color color)
    {
        strokeColor = color;
    }

    public void renderFill(Graphics2D g, GraphMetrics metrics)
    {
        g.setColor(fillColor);
        g.fill(path);
    }

    public void renderStroke(Graphics2D g, GraphMetrics metrics)
    {
        g.setColor(strokeColor);
        g.draw(path);
    }

    protected void setPositionAndShape(GraphicEdge edge, GraphMetrics metrics)
    {
        x = edge.to.x;
        y = edge.to.y;
        double vx = x - edge.from.x;
        double vy = y - edge.from.y;
        double off = evalTargetRadius(edge, metrics);
        double d = Math.sqrt(vx * vx + vy * vy);
        vx /= d;
        vy /= d;
        x -= vx * off;
        y -= vy * off;
        setShapeAt(x, y, vx, vy);
    }

    protected void setShapeAt(double x, double y, double dx, double dy)
    {
        double dx2 = dy;
        double dy2 = -dx;
        double d2 = Math.sqrt(dx2 * dx2 + dy2 * dy2);
        dx2 /= d2;
        dy2 /= d2;
        dx2 *= widthGu;
        dy2 *= widthGu;
        path.reset();
        path.moveTo(x, y);
        path.lineTo((x - dx) + dx2, (y - dy) + dy2);
        path.lineTo(x - dx - dx2, y - dy - dy2);
        path.closePath();
    }

    protected double evalTargetRadius(GraphicEdge edge, GraphMetrics metrics)
    {
        GraphicNode target = edge.to;
        StyleGroup group = target.getStyle();
        double w = metrics.lengthToGu(group.getSize(), 0);
        double h = group.getSize().size() <= 1 ? w : metrics.lengthToGu(group.getSize(), 1);
        if(w == h)
        {
            double b = group.getStrokeMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE ? 0.0D : metrics.lengthToGu(group.getStrokeWidth());
            return w / 2D + b;
        } else
        {
            return evalEllipseRadius(edge, w, h);
        }
    }

    protected double evalEllipseRadius(GraphicEdge edge, double w, double h)
    {
        double dx = edge.to.x - edge.from.x;
        double dy = edge.to.y - edge.from.y;
        dy *= w / h;
        double d = Math.sqrt(dx * dx + dy * dy);
        double a = dx / d;
        a = Math.acos(a);
        dx = Math.cos(a) * w;
        dy = Math.sin(a) * h;
        return Math.sqrt(dx * dx + dy * dy);
    }

    protected Color fillColor;
    protected Color strokeColor;
    protected int lengthGu;
    protected int widthGu;
    protected double x;
    protected double y;
    protected java.awt.geom.Path2D.Float path;
}
