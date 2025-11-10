// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapePaint.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Paint;
import java.awt.Shape;
import java.awt.geom.RectangularShape;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint, ShapeDecor

public abstract class ShapeAreaPaint extends ShapePaint
    implements Area
{

    public Point2 theCenter()
    {
        return theCenter;
    }

    public Point2 theSize()
    {
        return theSize;
    }

    public boolean fit()
    {
        return fit;
    }

    public void fit_$eq(boolean x$1)
    {
        fit = x$1;
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$Area$_setter_$theCenter_$eq(Point2 x$1)
    {
        theCenter = x$1;
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$Area$_setter_$theSize_$eq(Point2 x$1)
    {
        theSize = x$1;
    }

    public void configureAreaForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.configureAreaForGroup(this, style, camera);
    }

    public void configureAreaForElement(Backend backend, Camera camera, AreaSkeleton skel, GraphicElement element, ShapeDecor decor)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.configureAreaForElement(this, backend, camera, skel, element, decor);
    }

    public abstract Paint paint(double d, double d1, double d2, double d3, double d4);

    public Paint paint(Shape shape, double px2gu)
    {
        java.awt.geom.Rectangle2D s = shape.getBounds2D();
        return paint(s.getMinX(), s.getMinY(), s.getMaxX(), s.getMaxY(), px2gu);
    }

    public ShapeAreaPaint()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.$init$(this);
    }

    private final Point2 theCenter;
    private final Point2 theSize;
    private boolean fit;
}
