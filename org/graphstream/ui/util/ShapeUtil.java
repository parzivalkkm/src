// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeUtil.scala

package org.graphstream.ui.util;

import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;

// Referenced classes of package org.graphstream.ui.util:
//            ShapeUtil$

public final class ShapeUtil
{

    public static boolean isPointIn2DEllipse(Point3 point3, double d, double d1, double d2, double d3)
    {
        return ShapeUtil$.MODULE$.isPointIn2DEllipse(point3, d, d1, d2, d3);
    }

    public static boolean isPointIn2DBox(Point3 point3, double d, double d1, double d2, double d3)
    {
        return ShapeUtil$.MODULE$.isPointIn2DBox(point3, d, d1, d2, d3);
    }

    public static boolean isPointIn(GraphicElement graphicelement, Point3 point3, double d, double d1)
    {
        return ShapeUtil$.MODULE$.isPointIn(graphicelement, point3, d, d1);
    }

    public static double evalBoxRadius2D(Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, double d, double d1)
    {
        return ShapeUtil$.MODULE$.evalBoxRadius2D(point3, point3_1, point3_2, point3_3, d, d1);
    }

    public static double evalTargetRadius2D(Style style, AreaSkeleton areaskeleton, Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, Camera camera)
    {
        return ShapeUtil$.MODULE$.evalTargetRadius2D(style, areaskeleton, point3, point3_1, point3_2, point3_3, camera);
    }

    public static double evalTargetRadius2D(GraphicEdge graphicedge, Point3 point3, Point3 point3_1, Point3 point3_2, Point3 point3_3, Camera camera)
    {
        return ShapeUtil$.MODULE$.evalTargetRadius2D(graphicedge, point3, point3_1, point3_2, point3_3, camera);
    }

    public static double evalTargetRadius2D(Style style, AreaSkeleton areaskeleton, Point3 point3, Point3 point3_1, Camera camera)
    {
        return ShapeUtil$.MODULE$.evalTargetRadius2D(style, areaskeleton, point3, point3_1, camera);
    }

    public static double evalTargetRadius2D(Point3 point3, Point3 point3_1, GraphicNode graphicnode, Camera camera)
    {
        return ShapeUtil$.MODULE$.evalTargetRadius2D(point3, point3_1, graphicnode, camera);
    }

    public static double evalTargetRadius2D(GraphicEdge graphicedge, Camera camera)
    {
        return ShapeUtil$.MODULE$.evalTargetRadius2D(graphicedge, camera);
    }
}
