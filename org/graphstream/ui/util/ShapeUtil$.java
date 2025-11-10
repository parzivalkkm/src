// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeUtil.scala

package org.graphstream.ui.util;

import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.*;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import scala.math.package$;

public final class ShapeUtil$
{

    public double evalTargetRadius2D(GraphicEdge edge, Camera camera)
    {
        ConnectorSkeleton eskel = (ConnectorSkeleton)edge.getAttribute(Skeleton$.MODULE$.attributeName());
        if(eskel != null)
            return evalTargetRadius2D(((Style) (edge.to.getStyle())), (AreaSkeleton)edge.to.getAttribute(Skeleton$.MODULE$.attributeName()), new Point3(eskel.from().x, eskel.from().y, eskel.from().z), new Point3(eskel.to().x, eskel.to().y, eskel.to().z), camera);
        else
            throw new RuntimeException("no skeleton on edge ??");
    }

    public double evalTargetRadius2D(Point3 from, Point3 to, GraphicNode node, Camera camera)
    {
        Object _tmp = null;
        Object _tmp1 = null;
        return evalTargetRadius2D(((Style) (node.getStyle())), (AreaSkeleton)node.getAttribute(Skeleton$.MODULE$.attributeName()), from, null, null, to, camera);
    }

    public double evalTargetRadius2D(Style style, AreaSkeleton skeleton, Point3 p0, Point3 p3, Camera camera)
    {
        Object _tmp = null;
        Object _tmp1 = null;
        return evalTargetRadius2D(style, skeleton, p0, null, null, p3, camera);
    }

    public double evalTargetRadius2D(GraphicEdge edge, Point3 p0, Point3 p1, Point3 p2, Point3 p3, Camera camera)
    {
        return evalTargetRadius2D(((Style) (edge.to.getStyle())), (AreaSkeleton)edge.to.getAttribute(Skeleton$.MODULE$.attributeName()), p0, p1, p2, p3, camera);
    }

    public double evalTargetRadius2D(Style style, AreaSkeleton skeleton, Point3 p0, Point3 p1, Point3 p2, Point3 p3, Camera camera)
    {
        double w;
        double h;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
        w = 0.0D;
        h = 0.0D;
        strokemode1 = style.getStrokeMode();
        strokemode1;
        strokemode1;
        strokemode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
        JVM INSTR ifnonnull 28;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_19;
_L2:
        break MISSING_BLOCK_LABEL_28;
        JVM INSTR pop ;
        if(strokemode != null)
            break MISSING_BLOCK_LABEL_40;
        break MISSING_BLOCK_LABEL_36;
        strokemode;
        equals();
        JVM INSTR ifeq 40;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_36;
_L4:
        break MISSING_BLOCK_LABEL_40;
        s = 0.0D;
        break MISSING_BLOCK_LABEL_54;
        double s = camera.metrics().lengthToGu(style.getStrokeWidth());
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape;
        if(skeleton == null)
        {
            w = camera.metrics().lengthToGu(style.getSize(), 0);
            h = style.getSize().size() <= 1 ? w : camera.metrics().lengthToGu(style.getSize(), 1);
        } else
        {
            w = skeleton.theSize().x;
            h = skeleton.theSize().y;
        }
        shape = style.getShape();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape1;
        shape1 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE != null)
            break MISSING_BLOCK_LABEL_151;
        JVM INSTR pop ;
        if(shape1 != null)
            break MISSING_BLOCK_LABEL_181;
        break MISSING_BLOCK_LABEL_159;
        shape1;
        equals();
        JVM INSTR ifeq 181;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_159;
_L6:
        break MISSING_BLOCK_LABEL_181;
        double d;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape2;
        shape2 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND != null)
            break MISSING_BLOCK_LABEL_201;
        JVM INSTR pop ;
        if(shape2 != null)
            break MISSING_BLOCK_LABEL_231;
        break MISSING_BLOCK_LABEL_209;
        shape2;
        equals();
        JVM INSTR ifeq 231;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_209;
_L8:
        break MISSING_BLOCK_LABEL_231;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape3;
        shape3 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS != null)
            break MISSING_BLOCK_LABEL_251;
        JVM INSTR pop ;
        if(shape3 != null)
            break MISSING_BLOCK_LABEL_281;
        break MISSING_BLOCK_LABEL_259;
        shape3;
        equals();
        JVM INSTR ifeq 281;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_259;
_L10:
        break MISSING_BLOCK_LABEL_281;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape4;
        shape4 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE != null)
            break MISSING_BLOCK_LABEL_301;
        JVM INSTR pop ;
        if(shape4 != null)
            break MISSING_BLOCK_LABEL_331;
        break MISSING_BLOCK_LABEL_309;
        shape4;
        equals();
        JVM INSTR ifeq 331;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_309;
_L12:
        break MISSING_BLOCK_LABEL_331;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape5;
        shape5 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE != null)
            break MISSING_BLOCK_LABEL_351;
        JVM INSTR pop ;
        if(shape5 != null)
            break MISSING_BLOCK_LABEL_381;
        break MISSING_BLOCK_LABEL_359;
        shape5;
        equals();
        JVM INSTR ifeq 381;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_359;
_L14:
        break MISSING_BLOCK_LABEL_381;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape6;
        shape6 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND != null)
            break MISSING_BLOCK_LABEL_401;
        JVM INSTR pop ;
        if(shape6 != null)
            break MISSING_BLOCK_LABEL_431;
        break MISSING_BLOCK_LABEL_409;
        shape6;
        equals();
        JVM INSTR ifeq 431;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_409;
_L16:
        break MISSING_BLOCK_LABEL_431;
        d = evalEllipseRadius2D(p0, p1, p2, p3, w, h, s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape7;
        shape7 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX != null)
            break MISSING_BLOCK_LABEL_451;
        JVM INSTR pop ;
        if(shape7 != null)
            break MISSING_BLOCK_LABEL_491;
        break MISSING_BLOCK_LABEL_459;
        shape7;
        equals();
        JVM INSTR ifeq 491;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_459;
_L18:
        break MISSING_BLOCK_LABEL_491;
        d = evalBoxRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape8;
        shape8 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX != null)
            break MISSING_BLOCK_LABEL_511;
        JVM INSTR pop ;
        if(shape8 != null)
            break MISSING_BLOCK_LABEL_551;
        break MISSING_BLOCK_LABEL_519;
        shape8;
        equals();
        JVM INSTR ifeq 551;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_519;
_L20:
        break MISSING_BLOCK_LABEL_551;
        d = evalBoxRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape9;
        shape9 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX != null)
            break MISSING_BLOCK_LABEL_571;
        JVM INSTR pop ;
        if(shape9 != null)
            break MISSING_BLOCK_LABEL_611;
        break MISSING_BLOCK_LABEL_579;
        shape9;
        equals();
        JVM INSTR ifeq 611;
           goto _L21 _L22
_L21:
        break MISSING_BLOCK_LABEL_579;
_L22:
        break MISSING_BLOCK_LABEL_611;
        d = evalBoxRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s);
        break MISSING_BLOCK_LABEL_700;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape10;
        shape10 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT != null)
            break MISSING_BLOCK_LABEL_631;
        JVM INSTR pop ;
        if(shape10 != null)
            break MISSING_BLOCK_LABEL_671;
        break MISSING_BLOCK_LABEL_639;
        shape10;
        equals();
        JVM INSTR ifeq 671;
           goto _L23 _L24
_L23:
        break MISSING_BLOCK_LABEL_639;
_L24:
        break MISSING_BLOCK_LABEL_671;
        d = evalBoxRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s);
        break MISSING_BLOCK_LABEL_700;
        d = evalBoxRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s);
        return d;
    }

    public double evalEllipseRadius2D(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double w, double h, double s)
    {
        return w != h ? evalEllipseRadius2D(p0, p1, p2, p3, w / (double)2 + s, h / (double)2 + s) : w / (double)2 + s;
    }

    public double evalEllipseRadius2D(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double w, double h)
    {
        if(w != h) goto _L2; else goto _L1
_L1:
        w / (double)2;
          goto _L3
_L2:
        double dx;
        double dy;
        dx = 0.0D;
        dy = 0.0D;
        if(p1 == null || p2 == null)
        {
            dx = p3.x - p0.x;
            dy = p3.y - p0.y;
        } else
        {
            dx = p3.x - p2.x;
            dy = p3.y - p2.y;
        }
        dy *= w / h;
        double d = package$.MODULE$.sqrt(dx * dx + dy * dy);
        double a = dx / d;
        a = package$.MODULE$.acos(a);
        dx = package$.MODULE$.cos(a) * w;
        dy = package$.MODULE$.sin(a) * h;
        package$.MODULE$.sqrt(dx * dx + dy * dy);
_L3:
        return;
    }

    public double evalBoxRadius2D(Point3 p0, Point3 p1, Point3 p2, Point3 p3, double w, double h)
    {
        double da;
        double dy;
        double d;
        double a;
        da = w / package$.MODULE$.sqrt(w * w + h * h);
        da = da >= (double)0 ? da : -da;
        double dx = 0.0D;
        dy = 0.0D;
        if(p1 == null || p2 == null)
        {
            dx = p3.x - p0.x;
            dy = p3.y - p0.y;
        } else
        {
            dx = p3.x - p2.x;
            dy = p3.y - p2.y;
        }
        d = package$.MODULE$.sqrt(dx * dx + dy * dy);
        a = dx / d;
        a = a >= (double)0 ? a : -a;
        if(da >= a) goto _L2; else goto _L1
_L1:
        w / a;
          goto _L3
_L2:
        a = dy / d;
        a = a >= (double)0 ? a : -a;
        h / a;
_L3:
        return;
    }

    public boolean isPointIn(GraphicElement elt, Point3 p, double w, double h)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind shapekind = elt.getStyle().getShape().kind;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind.RECTANGULAR;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind shapekind1;
        shapekind1 = shapekind;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind.RECTANGULAR != null)
            break MISSING_BLOCK_LABEL_32;
        JVM INSTR pop ;
        if(shapekind1 != null)
            break MISSING_BLOCK_LABEL_61;
        break MISSING_BLOCK_LABEL_40;
        shapekind1;
        equals();
        JVM INSTR ifeq 61;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_40;
_L2:
        break MISSING_BLOCK_LABEL_61;
        boolean flag;
        flag = isPointIn2DBox(p, elt.getX(), elt.getY(), w, h);
        break MISSING_BLOCK_LABEL_113;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind.ELLIPSOID;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind shapekind2;
        shapekind2 = shapekind;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShapeKind.ELLIPSOID != null)
            break MISSING_BLOCK_LABEL_81;
        JVM INSTR pop ;
        if(shapekind2 != null)
            break MISSING_BLOCK_LABEL_110;
        break MISSING_BLOCK_LABEL_89;
        shapekind2;
        equals();
        JVM INSTR ifeq 110;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_89;
_L4:
        break MISSING_BLOCK_LABEL_110;
        flag = isPointIn2DEllipse(p, elt.getX(), elt.getY(), w, h);
        break MISSING_BLOCK_LABEL_113;
        flag = false;
        return flag;
    }

    public boolean isPointIn2DBox(Point3 p, double x, double y, double w, 
            double h)
    {
        double w2 = w / (double)2;
        double h2 = h / (double)2;
        return p.x > x - w2 && p.x < x + w2 && p.y > y - h2 && p.y < y + h2;
    }

    public boolean isPointIn2DEllipse(Point3 p, double x, double y, double w, 
            double h)
    {
        double xx = p.x - x;
        double yy = p.y - y;
        double w2 = w / (double)2;
        double h2 = h / (double)2;
        return (xx * xx) / (w2 * w2) + (yy * yy) / (h2 * h2) < (double)1;
    }

    private ShapeUtil$()
    {
    }

    public static final ShapeUtil$ MODULE$ = this;

    static 
    {
        new ShapeUtil$();
    }
}
