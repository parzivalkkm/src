// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CubicCurve.scala

package org.graphstream.ui.util;

import java.awt.*;
import java.awt.geom.*;
import javax.swing.JPanel;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.shape.Connector;
import scala.Tuple2;

// Referenced classes of package org.graphstream.ui.util:
//            CubicCurve$

public final class CubicCurve
{
    public static class MyCanvas extends JPanel
    {

        public void paint(Graphics gg)
        {
            Graphics2D g = (Graphics2D)gg;
            java.awt.geom.Point2D.Double P0 = new java.awt.geom.Point2D.Double(10D, 390D);
            java.awt.geom.Point2D.Double P1 = new java.awt.geom.Point2D.Double(50D, 10D);
            java.awt.geom.Point2D.Double P2 = new java.awt.geom.Point2D.Double(350D, 390D);
            java.awt.geom.Point2D.Double P3 = new java.awt.geom.Point2D.Double(390D, 10D);
            java.awt.geom.CubicCurve2D.Double curve = new java.awt.geom.CubicCurve2D.Double();
            java.awt.geom.Line2D.Double line = new java.awt.geom.Line2D.Double();
            curve.setCurve(P0, P1, P2, P3);
            g.setColor(Color.BLUE);
            g.draw(curve);
            g.setColor(Color.RED);
            line.setLine(P0, P1);
            g.draw(line);
            line.setLine(P1, P2);
            g.draw(line);
            line.setLine(P2, P3);
            g.draw(line);
            double t = 0.0D;
            g.setColor(Color.GREEN);
            for(; t < (double)1; t += 0.01D)
            {
                java.awt.geom.Point2D.Double P = CubicCurve$.MODULE$.eval(P0, P1, P2, P3, t);
                java.awt.geom.Point2D.Double V = CubicCurve$.MODULE$.perpendicular(P0, P1, P2, P3, t);
                java.awt.geom.Point2D.Double T = new java.awt.geom.Point2D.Double(P.x + V.x, P.y + V.y);
                line.setLine(P, T);
                g.draw(line);
            }

        }

        public MyCanvas()
        {
        }
    }


    public static void main(String args[])
    {
        CubicCurve$.MODULE$.main(args);
    }

    public static Tuple2 approxIntersectionPointOnCurve(GraphicEdge graphicedge, Connector connector, Camera camera, int i)
    {
        return CubicCurve$.MODULE$.approxIntersectionPointOnCurve(graphicedge, connector, camera, i);
    }

    public static Tuple2 approxIntersectionPointOnCurve(GraphicEdge graphicedge, Connector connector, Camera camera)
    {
        return CubicCurve$.MODULE$.approxIntersectionPointOnCurve(graphicedge, connector, camera);
    }

    public static Tuple2 approxVectorEnteringCurve(GraphicEdge graphicedge, Connector connector, Camera camera)
    {
        return CubicCurve$.MODULE$.approxVectorEnteringCurve(graphicedge, connector, camera);
    }

    public static double approxLengthOfCurve(Connector connector)
    {
        return CubicCurve$.MODULE$.approxLengthOfCurve(connector);
    }

    public static double approxLengthOfCurveQuick(Connector connector)
    {
        return CubicCurve$.MODULE$.approxLengthOfCurveQuick(connector);
    }

    public static double approxLengthOfCurveQuickAndDirty(Connector connector)
    {
        return CubicCurve$.MODULE$.approxLengthOfCurveQuickAndDirty(connector);
    }

    public static java.awt.geom.Point2D.Double perpendicular(java.awt.geom.Point2D.Double double1, java.awt.geom.Point2D.Double double2, java.awt.geom.Point2D.Double double3, java.awt.geom.Point2D.Double double4, double d)
    {
        return CubicCurve$.MODULE$.perpendicular(double1, double2, double3, double4, d);
    }

    public static Vector2 perpendicular(Point2 point2, Point2 point2_1, Point2 point2_2, Point2 point2_3, double d, Vector2 vector2)
    {
        return CubicCurve$.MODULE$.perpendicular(point2, point2_1, point2_2, point2_3, d, vector2);
    }

    public static Vector2 perpendicular(Point2 point2, Point2 point2_1, Point2 point2_2, Point2 point2_3, double d)
    {
        return CubicCurve$.MODULE$.perpendicular(point2, point2_1, point2_2, point2_3, d);
    }

    public static Point3 derivative(Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, double d, Point3 point3_4)
    {
        return CubicCurve$.MODULE$.derivative(point3, point3_1, point3_2, point3_3, d, point3_4);
    }

    public static Point2 derivative(Point2 point2, Point2 point2_1, Point2 point2_2, Point3 point3, double d, Point2 point2_3)
    {
        return CubicCurve$.MODULE$.derivative(point2, point2_1, point2_2, point3, d, point2_3);
    }

    public static Point3 derivative(Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, double d)
    {
        return CubicCurve$.MODULE$.derivative(point3, point3_1, point3_2, point3_3, d);
    }

    public static Point2 derivative(Point2 point2, Point2 point2_1, Point2 point2_2, Point2 point2_3, double d)
    {
        return CubicCurve$.MODULE$.derivative(point2, point2_1, point2_2, point2_3, d);
    }

    public static double derivative(double d, double d1, double d2, double d3, 
            double d4)
    {
        return CubicCurve$.MODULE$.derivative(d, d1, d2, d3, d4);
    }

    public static Point3 eval(Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, double d, Point3 point3_4)
    {
        return CubicCurve$.MODULE$.eval(point3, point3_1, point3_2, point3_3, d, point3_4);
    }

    public static Point2 eval(Point2 point2, Point2 point2_1, Point2 point2_2, Point2 point2_3, double d, Point2 point2_4)
    {
        return CubicCurve$.MODULE$.eval(point2, point2_1, point2_2, point2_3, d, point2_4);
    }

    public static java.awt.geom.Point2D.Double eval(java.awt.geom.Point2D.Double double1, java.awt.geom.Point2D.Double double2, java.awt.geom.Point2D.Double double3, java.awt.geom.Point2D.Double double4, double d)
    {
        return CubicCurve$.MODULE$.eval(double1, double2, double3, double4, d);
    }

    public static Point3 eval(Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, double d)
    {
        return CubicCurve$.MODULE$.eval(point3, point3_1, point3_2, point3_3, d);
    }

    public static Point2 eval(Point2 point2, Point2 point2_1, Point2 point2_2, Point2 point2_3, double d)
    {
        return CubicCurve$.MODULE$.eval(point2, point2_1, point2_2, point2_3, d);
    }

    public static double eval(double d, double d1, double d2, double d3, 
            double d4)
    {
        return CubicCurve$.MODULE$.eval(d, d1, d2, d3, d4);
    }
}
