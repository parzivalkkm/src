// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultCamera.java

package org.graphstream.ui.swingViewer.util;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.graph.Node;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector2;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.graphicGraph.GraphicNode;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.view.Camera;
import org.graphstream.ui.view.util.CubicCurve;

// Referenced classes of package org.graphstream.ui.swingViewer.util:
//            GraphMetrics

public class DefaultCamera
    implements Camera
{

    public DefaultCamera(GraphicGraph graph)
    {
        this.graph = null;
        metrics = new GraphMetrics();
        autoFit = true;
        center = new Point3();
        Tx = new AffineTransform();
        padding = new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
            0.0D, 0.0D, 0.0D
        });
        nodeInvisible = new HashSet();
        gviewport = null;
        gviewportDiagonal = 0.0D;
        this.graph = graph;
    }

    public Point3 getViewCenter()
    {
        return center;
    }

    public void setViewCenter(double x, double y, double z)
    {
        setAutoFitView(false);
        center.set(x, y, z);
        graph.graphChanged = true;
    }

    public void setViewCenter(double x, double y)
    {
        setViewCenter(x, y, 0.0D);
    }

    public double getViewPercent()
    {
        return zoom;
    }

    public void setViewPercent(double percent)
    {
        setAutoFitView(false);
        setZoom(percent);
        graph.graphChanged = true;
    }

    public double getViewRotation()
    {
        return rotation;
    }

    public GraphMetrics getMetrics()
    {
        return metrics;
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder(String.format("Camera :%n", new Object[0]));
        builder.append(String.format("    autoFit  = %b%n", new Object[] {
            Boolean.valueOf(autoFit)
        }));
        builder.append(String.format("    center   = %s%n", new Object[] {
            center
        }));
        builder.append(String.format("    rotation = %f%n", new Object[] {
            java.lang.Double.valueOf(rotation)
        }));
        builder.append(String.format("    zoom     = %f%n", new Object[] {
            java.lang.Double.valueOf(zoom)
        }));
        builder.append(String.format("    padding  = %s%n", new Object[] {
            padding
        }));
        builder.append(String.format("    metrics  = %s%n", new Object[] {
            metrics
        }));
        return builder.toString();
    }

    public void resetView()
    {
        setAutoFitView(true);
        setViewRotation(0.0D);
    }

    public void setBounds(double minx, double miny, double minz, double maxx, double maxy, double maxz)
    {
        metrics.setBounds(minx, miny, minz, maxx, maxy, maxz);
    }

    public double getGraphDimension()
    {
        if(gviewport != null)
            return gviewportDiagonal;
        else
            return metrics.diagonal;
    }

    public boolean isVisible(GraphicElement element)
    {
        if(autoFit)
            return !element.hidden && element.style.getVisibilityMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.HIDDEN;
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[element.getSelectorType().ordinal()])
        {
        case 1: // '\001'
            return !nodeInvisible.contains(element.getId());

        case 2: // '\002'
            return isEdgeVisible((GraphicEdge)element);

        case 3: // '\003'
            return isSpriteVisible((GraphicSprite)element);
        }
        return false;
    }

    public Point3 transformPxToGu(double x, double y)
    {
        java.awt.geom.Point2D.Double p = new java.awt.geom.Point2D.Double(x, y);
        xT.transform(p, p);
        return new Point3(p.x, p.y, 0.0D);
    }

    public Point3 transformGuToPx(double x, double y, double z)
    {
        java.awt.geom.Point2D.Double p = new java.awt.geom.Point2D.Double(x, y);
        Tx.transform(p, p);
        return new Point3(p.x, p.y, 0.0D);
    }

    public void checkVisibility(GraphicGraph graph)
    {
        double X = metrics.viewport[0];
        double Y = metrics.viewport[1];
        double W = metrics.viewport[2];
        double H = metrics.viewport[3];
        nodeInvisible.clear();
        Iterator i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            boolean visible = isNodeIn((GraphicNode)node, X, Y, X + W, Y + H) && !((GraphicNode)node).hidden && ((GraphicNode)node).positionned;
            if(!visible)
                nodeInvisible.add(node.getId());
        } while(true);
    }

    public GraphicElement findNodeOrSpriteAt(GraphicGraph graph, double x, double y)
    {
        for(Iterator i$ = graph.iterator(); i$.hasNext();)
        {
            Node n = (Node)i$.next();
            GraphicNode node = (GraphicNode)n;
            if(nodeContains(node, x, y))
                return node;
        }

        for(Iterator i$ = graph.spriteSet().iterator(); i$.hasNext();)
        {
            GraphicSprite sprite = (GraphicSprite)i$.next();
            if(spriteContains(sprite, x, y))
                return sprite;
        }

        return null;
    }

    public Collection allNodesOrSpritesIn(GraphicGraph graph, double x1, double y1, double x2, 
            double y2)
    {
        java.util.List elts = new ArrayList();
        Iterator i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            if(isNodeIn((GraphicNode)node, x1, y1, x2, y2))
                elts.add((GraphicNode)node);
        } while(true);
        i$ = graph.spriteSet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            GraphicSprite sprite = (GraphicSprite)i$.next();
            if(isSpriteIn(sprite, x1, y1, x2, y2))
                elts.add(sprite);
        } while(true);
        return Collections.unmodifiableList(elts);
    }

    public java.awt.geom.Point2D.Double getSpritePosition(GraphicSprite sprite, java.awt.geom.Point2D.Double pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        if(sprite.isAttachedToNode())
            return getSpritePositionNode(sprite, pos, units);
        if(sprite.isAttachedToEdge())
            return getSpritePositionEdge(sprite, pos, units);
        else
            return getSpritePositionFree(sprite, pos, units);
    }

    public double[] getGraphViewport()
    {
        return gviewport;
    }

    public void setGraphViewport(double minx, double miny, double maxx, double maxy)
    {
        setAutoFitView(false);
        setViewCenter(minx + (maxx - minx) / 2D, miny + (maxy - miny) / 2D);
        gviewport = new double[4];
        gviewport[0] = minx;
        gviewport[1] = miny;
        gviewport[2] = maxx;
        gviewport[3] = maxy;
        gviewportDiagonal = Math.sqrt((maxx - minx) * (maxx - minx) + (maxy - miny) * (maxy - miny));
        setZoom(1.0D);
    }

    public void removeGraphViewport()
    {
        logger.fine((new StringBuilder()).append("Graph viewport removed for [").append(this).append("].").toString());
        gviewport = null;
        resetView();
    }

    public void pushView(GraphicGraph graph, Graphics2D g2)
    {
        if(oldTx == null)
        {
            oldTx = g2.getTransform();
            if(autoFit)
                autoFitView(g2);
            else
                userView(g2);
        } else
        {
            throw new RuntimeException("DefaultCamera.pushView() / popView() wrongly nested");
        }
        checkVisibility(graph);
    }

    public void popView(Graphics2D g2)
    {
        if(oldTx != null)
        {
            g2.setTransform(oldTx);
            oldTx = null;
        }
    }

    protected void autoFitView(Graphics2D g2)
    {
        double padXgu = getPaddingXgu() * 2D;
        double padYgu = getPaddingYgu() * 2D;
        double padXpx = getPaddingXpx() * 2D;
        double padYpx = getPaddingYpx() * 2D;
        double sx = (metrics.viewport[2] - padXpx) / (metrics.size.data[0] + padXgu);
        double sy = (metrics.viewport[3] - padYpx) / (metrics.size.data[1] + padYgu);
        double tx = metrics.lo.x + metrics.size.data[0] / 2D;
        double ty = metrics.lo.y + metrics.size.data[1] / 2D;
        if(sx > sy)
            sx = sy;
        else
            sy = sx;
        g2.translate(metrics.viewport[2] / 2D, metrics.viewport[3] / 2D);
        if(rotation != 0.0D)
            g2.rotate(rotation / 57.295779513082323D);
        g2.scale(sx, -sy);
        g2.translate(-tx, -ty);
        Tx = g2.getTransform();
        xT = new AffineTransform(Tx);
        try
        {
            xT.invert();
        }
        catch(NoninvertibleTransformException e)
        {
            logger.warning("Cannot inverse gu2px matrix.");
        }
        zoom = 1.0D;
        center.set(tx, ty, 0.0D);
        metrics.setRatioPx2Gu(sx);
        metrics.loVisible.copy(metrics.lo);
        metrics.hiVisible.copy(metrics.hi);
    }

    protected void userView(Graphics2D g2)
    {
        double padXgu = getPaddingXgu() * 2D;
        double padYgu = getPaddingYgu() * 2D;
        double padXpx = getPaddingXpx() * 2D;
        double padYpx = getPaddingYpx() * 2D;
        double gw = gviewport == null ? metrics.size.data[0] : gviewport[2] - gviewport[0];
        double gh = gviewport == null ? metrics.size.data[1] : gviewport[3] - gviewport[1];
        double sx = (metrics.viewport[2] - padXpx) / ((gw + padXgu) * zoom);
        double sy = (metrics.viewport[3] - padYpx) / ((gh + padYgu) * zoom);
        double tx = center.x;
        double ty = center.y;
        if(sx > sy)
            sx = sy;
        else
            sy = sx;
        g2.translate(metrics.viewport[2] / 2D, metrics.viewport[3] / 2D);
        if(rotation != 0.0D)
            g2.rotate(rotation / 57.295779513082323D);
        g2.scale(sx, -sy);
        g2.translate(-tx, -ty);
        Tx = g2.getTransform();
        xT = new AffineTransform(Tx);
        try
        {
            xT.invert();
        }
        catch(NoninvertibleTransformException e)
        {
            logger.log(Level.WARNING, "Cannot inverse gu2px matrix.", e);
        }
        metrics.setRatioPx2Gu(sx);
        double w2 = metrics.viewport[2] / sx / 2D;
        double h2 = metrics.viewport[3] / sx / 2D;
        metrics.loVisible.set(center.x - w2, center.y - h2);
        metrics.hiVisible.set(center.x + w2, center.y + h2);
    }

    public void setAutoFitView(boolean on)
    {
        if(autoFit && !on)
        {
            zoom = 1.0D;
            center.set(metrics.lo.x + metrics.size.data[0] / 2D, metrics.lo.y + metrics.size.data[1] / 2D, 0.0D);
        }
        autoFit = on;
    }

    public void setZoom(double z)
    {
        zoom = z;
        graph.graphChanged = true;
    }

    public void setViewRotation(double theta)
    {
        rotation = theta;
        graph.graphChanged = true;
    }

    public void setViewport(double viewportX, double viewportY, double viewportWidth, double viewportHeight)
    {
        metrics.setViewport(viewportX, viewportY, viewportWidth, viewportHeight);
    }

    public void setPadding(GraphicGraph graph)
    {
        padding.copy(graph.getStyle().getPadding());
    }

    protected double getPaddingXgu()
    {
        if(padding.units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU && padding.size() > 0)
            return padding.get(0);
        else
            return 0.0D;
    }

    protected double getPaddingYgu()
    {
        if(padding.units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU && padding.size() > 1)
            return padding.get(1);
        else
            return getPaddingXgu();
    }

    protected double getPaddingXpx()
    {
        if(padding.units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX && padding.size() > 0)
            return padding.get(0);
        else
            return 0.0D;
    }

    protected double getPaddingYpx()
    {
        if(padding.units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX && padding.size() > 1)
            return padding.get(1);
        else
            return getPaddingXpx();
    }

    protected boolean isSpriteVisible(GraphicSprite sprite)
    {
        return isSpriteIn(sprite, metrics.viewport[0], metrics.viewport[1], metrics.viewport[0] + metrics.viewport[2], metrics.viewport[1] + metrics.viewport[3]);
    }

    protected boolean isEdgeVisible(GraphicEdge edge)
    {
        GraphicNode node0 = (GraphicNode)edge.getNode0();
        GraphicNode node1 = (GraphicNode)edge.getNode1();
        if(edge.hidden)
            return false;
        if(!node1.positionned || !node0.positionned)
        {
            return false;
        } else
        {
            boolean node0Invis = nodeInvisible.contains(node0.getId());
            boolean node1Invis = nodeInvisible.contains(node1.getId());
            return !node0Invis || !node1Invis;
        }
    }

    protected boolean isNodeIn(GraphicNode node, double X1, double Y1, double X2, 
            double Y2)
    {
        Values size = node.getStyle().getSize();
        double w2 = metrics.lengthToPx(size, 0) / 2D;
        double h2 = size.size() <= 1 ? w2 : metrics.lengthToPx(size, 1) / 2D;
        java.awt.geom.Point2D.Double src = new java.awt.geom.Point2D.Double(node.getX(), node.getY());
        boolean vis = true;
        Tx.transform(src, src);
        double x1 = src.x - w2;
        double x2 = src.x + w2;
        double y1 = src.y - h2;
        double y2 = src.y + h2;
        if(x2 < X1)
            vis = false;
        else
        if(y2 < Y1)
            vis = false;
        else
        if(x1 > X2)
            vis = false;
        else
        if(y1 > Y2)
            vis = false;
        return vis;
    }

    protected boolean isSpriteIn(GraphicSprite sprite, double X1, double Y1, double X2, 
            double Y2)
    {
        if(sprite.isAttachedToNode() && nodeInvisible.contains(sprite.getNodeAttachment().getId()))
            return false;
        if(sprite.isAttachedToEdge() && !isEdgeVisible(sprite.getEdgeAttachment()))
            return false;
        Values size = sprite.getStyle().getSize();
        double w2 = metrics.lengthToPx(size, 0) / 2D;
        double h2 = size.size() <= 1 ? w2 : metrics.lengthToPx(size, 1) / 2D;
        java.awt.geom.Point2D.Double src = spritePositionPx(sprite);
        double x1 = src.x - w2;
        double x2 = src.x + w2;
        double y1 = src.y - h2;
        double y2 = src.y + h2;
        if(x2 < X1)
            return false;
        if(y2 < Y1)
            return false;
        if(x1 > X2)
            return false;
        return y1 <= Y2;
    }

    protected java.awt.geom.Point2D.Double spritePositionPx(GraphicSprite sprite)
    {
        java.awt.geom.Point2D.Double pos = new java.awt.geom.Point2D.Double();
        return getSpritePosition(sprite, pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
    }

    protected boolean nodeContains(GraphicElement elt, double x, double y)
    {
        Values size = elt.getStyle().getSize();
        double w2 = metrics.lengthToPx(size, 0) / 2D;
        double h2 = size.size() <= 1 ? w2 : metrics.lengthToPx(size, 1) / 2D;
        java.awt.geom.Point2D.Double src = new java.awt.geom.Point2D.Double(elt.getX(), elt.getY());
        java.awt.geom.Point2D.Double dst = new java.awt.geom.Point2D.Double();
        Tx.transform(src, dst);
        dst.x -= metrics.viewport[0];
        dst.y -= metrics.viewport[1];
        double x1 = dst.x - w2;
        double x2 = dst.x + w2;
        double y1 = dst.y - h2;
        double y2 = dst.y + h2;
        if(x < x1)
            return false;
        if(y < y1)
            return false;
        if(x > x2)
            return false;
        return y <= y2;
    }

    protected boolean edgeContains(GraphicElement elt, double x, double d)
    {
        return false;
    }

    protected boolean spriteContains(GraphicElement elt, double x, double y)
    {
        Values size = elt.getStyle().getSize();
        double w2 = metrics.lengthToPx(size, 0) / 2D;
        double h2 = size.size() <= 1 ? w2 : metrics.lengthToPx(size, 1) / 2D;
        java.awt.geom.Point2D.Double dst = spritePositionPx((GraphicSprite)elt);
        dst.x -= metrics.viewport[0];
        dst.y -= metrics.viewport[1];
        double x1 = dst.x - w2;
        double x2 = dst.x + w2;
        double y1 = dst.y - h2;
        double y2 = dst.y + h2;
        if(x < x1)
            return false;
        if(y < y1)
            return false;
        if(x > x2)
            return false;
        return y <= y2;
    }

    protected java.awt.geom.Point2D.Double getSpritePositionFree(GraphicSprite sprite, java.awt.geom.Point2D.Double pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        if(pos == null)
            pos = new java.awt.geom.Point2D.Double();
        if(sprite.getUnits() == units)
        {
            pos.x = sprite.getX();
            pos.y = sprite.getY();
        } else
        if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU && sprite.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX)
        {
            pos.x = sprite.getX();
            pos.y = sprite.getY();
            xT.transform(pos, pos);
        } else
        if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX && sprite.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU)
        {
            pos.x = sprite.getX();
            pos.y = sprite.getY();
            Tx.transform(pos, pos);
        } else
        if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU && sprite.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS)
        {
            pos.x = metrics.lo.x + (sprite.getX() / 100D) * metrics.graphWidthGU();
            pos.y = metrics.lo.y + (sprite.getY() / 100D) * metrics.graphHeightGU();
        } else
        if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX && sprite.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS)
        {
            pos.x = (sprite.getX() / 100D) * metrics.viewport[2];
            pos.y = (sprite.getY() / 100D) * metrics.viewport[3];
        } else
        {
            throw new RuntimeException("Unhandled yet sprite positioning.");
        }
        return pos;
    }

    protected java.awt.geom.Point2D.Double getSpritePositionNode(GraphicSprite sprite, java.awt.geom.Point2D.Double pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        if(pos == null)
            pos = new java.awt.geom.Point2D.Double();
        GraphicNode node = sprite.getNodeAttachment();
        double radius = metrics.lengthToGu(sprite.getX(), sprite.getUnits());
        double z = sprite.getZ() * 0.017453292519943295D;
        pos.x = node.x + Math.cos(z) * radius;
        pos.y = node.y + Math.sin(z) * radius;
        if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX)
            Tx.transform(pos, pos);
        return pos;
    }

    protected java.awt.geom.Point2D.Double getSpritePositionEdge(GraphicSprite sprite, java.awt.geom.Point2D.Double pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        if(pos == null)
            pos = new java.awt.geom.Point2D.Double();
        GraphicEdge edge = sprite.getEdgeAttachment();
        if(edge.isCurve())
        {
            double ctrl[] = edge.getControlPoints();
            Point2 p0 = new Point2(edge.from.getX(), edge.from.getY());
            Point2 p1 = new Point2(ctrl[0], ctrl[1]);
            Point2 p2 = new Point2(ctrl[1], ctrl[2]);
            Point2 p3 = new Point2(edge.to.getX(), edge.to.getY());
            Vector2 perp = CubicCurve.perpendicular(p0, p1, p2, p3, sprite.getX());
            double y = metrics.lengthToGu(sprite.getY(), sprite.getUnits());
            perp.normalize();
            perp.scalarMult(y);
            pos.x = CubicCurve.eval(p0.x, p1.x, p2.x, p3.x, sprite.getX()) - perp.data[0];
            pos.y = CubicCurve.eval(p0.y, p1.y, p2.y, p3.y, sprite.getX()) - perp.data[1];
        } else
        {
            double x = ((GraphicNode)edge.getSourceNode()).x;
            double y = ((GraphicNode)edge.getSourceNode()).y;
            double dx = ((GraphicNode)edge.getTargetNode()).x - x;
            double dy = ((GraphicNode)edge.getTargetNode()).y - y;
            double d = sprite.getX();
            double o = metrics.lengthToGu(sprite.getY(), sprite.getUnits());
            d = d <= 1.0D ? d : 1.0D;
            d = d >= 0.0D ? d : 0.0D;
            x += dx * d;
            y += dy * d;
            d = Math.sqrt(dx * dx + dy * dy);
            dx /= d;
            dy /= d;
            x += -dy * o;
            y += dx * o;
            pos.x = x;
            pos.y = y;
            if(units == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX)
                Tx.transform(pos, pos);
        }
        return pos;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/swingViewer/util/DefaultCamera.getSimpleName());
    protected GraphicGraph graph;
    protected GraphMetrics metrics;
    protected boolean autoFit;
    protected Point3 center;
    protected double zoom;
    protected AffineTransform Tx;
    protected AffineTransform xT;
    protected AffineTransform oldTx;
    protected double rotation;
    protected Values padding;
    protected HashSet nodeInvisible;
    protected double gviewport[];
    protected double gviewportDiagonal;

}
