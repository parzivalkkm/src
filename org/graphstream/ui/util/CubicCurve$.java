// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CubicCurve.scala

package org.graphstream.ui.util;

import java.awt.Container;
import java.awt.Window;
import java.awt.geom.Point2D;
import javax.swing.JFrame;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton$;
import org.graphstream.ui.j2dviewer.renderer.shape.Connector;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import scala.Tuple2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package org.graphstream.ui.util:
//            ShapeUtil$, CubicCurve

public final class CubicCurve$
{

    public double eval(double x0, double x1, double x2, double x3, double t)
    {
        double tt = 1.0D - t;
        return x0 * (tt * tt * tt) + 3D * x1 * t * (tt * tt) + 3D * x2 * (t * t) * tt + x3 * (t * t * t);
    }

    public Point2 eval(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t)
    {
        return new Point2(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
    }

    public Point3 eval(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double t)
    {
        return new Point3(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t), eval(p0.z, p1.z, p2.z, p3.z, t));
    }

    public java.awt.geom.Point2D.Double eval(java.awt.geom.Point2D.Double p0, java.awt.geom.Point2D.Double p1, java.awt.geom.Point2D.Double p2, java.awt.geom.Point2D.Double p3, double t)
    {
        return new java.awt.geom.Point2D.Double(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
    }

    public Point2 eval(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t, Point2 result)
    {
        result.set(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
        return result;
    }

    public Point3 eval(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double t, Point3 result)
    {
        result.set(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t), eval(p0.z, p1.z, p2.z, p3.z, t));
        return result;
    }

    public double derivative(double x0, double x1, double x2, double x3, double t)
    {
        return (double)3 * (((x3 - (double)3 * x2) + (double)3 * x1) - x0) * t * t + (double)2 * (((double)3 * x2 - (double)6 * x1) + (double)3 * x0) * t + ((double)3 * x1 - (double)3 * x0);
    }

    public Point2 derivative(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t)
    {
        return new Point2(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t));
    }

    public Point3 derivative(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double t)
    {
        return new Point3(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t), derivative(p0.z, p1.z, p2.z, p3.z, t));
    }

    public Point2 derivative(Point2 p0, Point2 p1, Point2 p2, Point3 p3, double t, Point2 result)
    {
        result.set(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t));
        return result;
    }

    public Point3 derivative(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double t, Point3 result)
    {
        result.set(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t), derivative(p0.z, p1.z, p2.z, p3.z, t));
        return result;
    }

    public Vector2 perpendicular(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t)
    {
        return new Vector2(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
    }

    public Vector2 perpendicular(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t, Vector2 result)
    {
        result.set(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
        return result;
    }

    public java.awt.geom.Point2D.Double perpendicular(java.awt.geom.Point2D.Double p0, java.awt.geom.Point2D.Double p1, java.awt.geom.Point2D.Double p2, java.awt.geom.Point2D.Double p3, double t)
    {
        return new java.awt.geom.Point2D.Double(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
    }

    public double approxLengthOfCurveQuickAndDirty(Connector c)
    {
        return c.fromPos().distance(c.byPos1()) * 0.5D + c.byPos1().distance(c.byPos2()) * 0.80000001192092896D + c.byPos2().distance(c.toPos()) * 0.5D;
    }

    public double approxLengthOfCurveQuick(Connector c)
    {
        Point3 ip0 = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), 0.10000000149011612D);
        Point3 ip1 = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), 0.30000001192092896D);
        Point3 ip2 = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), 0.69999998807907104D);
        Point3 ip3 = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), 0.89999997615814209D);
        return c.fromPos().distance(ip0) + ip0.distance(ip1) + ip1.distance(ip2) + ip2.distance(ip3) + ip3.distance(c.toPos());
    }

    public double approxLengthOfCurve(Connector c)
    {
        double inc = 0.10000000000000001D;
        double i = inc;
        double len = 0.0D;
        Point3 p0;
        Point3 p;
        for(p0 = c.fromPos(); i < 1.0D; p0 = p)
        {
            p = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), i);
            i += inc;
            len += p0.distance(p);
        }

        len += p0.distance(c.toPos());
        return len;
    }

    public Tuple2 approxVectorEnteringCurve(GraphicEdge edge, Connector c, Camera camera)
    {
        GraphicNode node = edge.to;
        AreaSkeleton info = (AreaSkeleton)node.getAttribute(Skeleton$.MODULE$.attributeName());
        double w = 0.0D;
        double h = 0.0D;
        if(info == null)
        {
            w = camera.metrics().lengthToGu(node.getStyle().getSize(), 0);
            h = node.getStyle().getSize().size() <= 1 ? w : camera.metrics().lengthToGu(node.getStyle().getSize(), 1);
        } else
        {
            w = info.theSize().x;
            h = info.theSize().y;
        }
        boolean searching = true;
        Point3 p0 = c.fromPos();
        Point3 p1 = c.toPos();
        float inc = 0.1F;
        float i = inc;
        while(searching) 
        {
            p1 = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), i);
            if(ShapeUtil$.MODULE$.isPointIn(node, p1, w, h))
                searching = false;
            else
                p0 = p1;
        }
        return new Tuple2(p0, p1);
    }

    public Tuple2 approxIntersectionPointOnCurve(GraphicEdge edge, Connector c, Camera camera)
    {
        return approxIntersectionPointOnCurve(edge, c, camera, 7);
    }

    public Tuple2 approxIntersectionPointOnCurve(GraphicEdge edge, Connector c, Camera camera, int maxDepth)
    {
        GraphicNode node = edge.to;
        AreaSkeleton info = (AreaSkeleton)node.getAttribute(Skeleton$.MODULE$.attributeName());
        double w = 0.0D;
        double h = 0.0D;
        if(info == null)
        {
            w = camera.metrics().lengthToGu(node.getStyle().getSize(), 0);
            h = node.getStyle().getSize().size() <= 1 ? w : camera.metrics().lengthToGu(node.getStyle().getSize(), 1);
        } else
        {
            w = info.theSize().x;
            h = info.theSize().y;
        }
        boolean searching = true;
        Point3 p = c.toPos();
        double tbeg = 0.0D;
        double tend = 1.0D;
        double t = 0.0D;
        for(int depth = 0; depth < maxDepth; depth++)
        {
            t = tbeg + (tend - tbeg) / (double)2;
            p = eval(c.fromPos(), c.byPos1(), c.byPos2(), c.toPos(), t);
            if(ShapeUtil$.MODULE$.isPointIn(node, p, w, h))
                tend = t;
            else
                tbeg = t;
        }

        return new Tuple2(p, BoxesRunTime.boxToDouble(t));
    }

    public void main(String args[])
    {
        JFrame frame = new JFrame("Test Beziers");
        CubicCurve.MyCanvas canvas = new CubicCurve.MyCanvas();
        frame.setDefaultCloseOperation(3);
        frame.add(canvas, "Center");
        frame.setSize(400, 420);
        frame.setVisible(true);
    }

    private CubicCurve$()
    {
    }

    public static final CubicCurve$ MODULE$ = this;

    static 
    {
        new CubicCurve$();
    }
}
