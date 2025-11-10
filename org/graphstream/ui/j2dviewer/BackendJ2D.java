// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Backend.scala

package org.graphstream.ui.j2dviewer;

import java.awt.*;
import java.awt.geom.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.renderer.GraphBackgroundRenderer;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.AngleShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.ArrowOnEdge;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.BlobShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.CircleOnEdge;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.CircleShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.CrossShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.CubicCurveShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.DiamondOnEdge;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.DiamondShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.FreePlaneEdgeShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.FreePlaneNodeShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.HorizontalSquareEdgeShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.ImageOnEdge;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.LSquareEdgeShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.LineShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.OrientableSquareShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.PieChartShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.PolygonShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.PolylineEdgeShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.RoundedSquareShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.SpriteArrowShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.SpriteFlowShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.SquareShape;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.TriangleShape;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayStack;

// Referenced classes of package org.graphstream.ui.j2dviewer:
//            Backend

public class BackendJ2D extends Backend
{

    public Container surface()
    {
        return surface;
    }

    public void surface_$eq(Container x$1)
    {
        surface = x$1;
    }

    public Graphics2D g2()
    {
        return g2;
    }

    public void g2_$eq(Graphics2D x$1)
    {
        g2 = x$1;
    }

    public ArrayStack matrixStack()
    {
        return matrixStack;
    }

    public AffineTransform Tx()
    {
        return Tx;
    }

    public void Tx_$eq(AffineTransform x$1)
    {
        Tx = x$1;
    }

    public AffineTransform xT()
    {
        return xT;
    }

    public void xT_$eq(AffineTransform x$1)
    {
        xT = x$1;
    }

    public java.awt.geom.Point2D.Double dummyPoint()
    {
        return dummyPoint;
    }

    public Graphics2D graphics2D()
    {
        return g2();
    }

    public void open(Container drawingSurface)
    {
        surface_$eq(drawingSurface);
    }

    public void close()
    {
        Object _tmp = null;
        surface_$eq(null);
    }

    public void prepareNewFrame(Graphics2D g2)
    {
        g2_$eq(g2);
        Tx_$eq(g2.getTransform());
        matrixStack().clear();
    }

    public void beginTransform()
    {
    }

    public void endTransform()
    {
        Tx_$eq(g2().getTransform());
        computeInverse();
    }

    public void computeInverse()
    {
        try
        {
            xT_$eq(new AffineTransform(Tx()));
            xT().invert();
        }
        catch(NoninvertibleTransformException noninvertibletransformexception)
        {
            Logger.getLogger(getClass().getSimpleName()).log(Level.WARNING, "Cannot inverse matrix.", noninvertibletransformexception);
        }
    }

    public Point3 transform(double x, double y, double z)
    {
        dummyPoint().setLocation(x, y);
        Tx().transform(dummyPoint(), dummyPoint());
        return new Point3(dummyPoint().x, dummyPoint().y, 0.0D);
    }

    public Point3 inverseTransform(double x, double y, double z)
    {
        dummyPoint().setLocation(x, y);
        xT().transform(dummyPoint(), dummyPoint());
        return new Point3(dummyPoint().x, dummyPoint().y, 0.0D);
    }

    public Point3 transform(Point3 p)
    {
        dummyPoint().setLocation(p.x, p.y);
        Tx().transform(dummyPoint(), dummyPoint());
        p.set(dummyPoint().x, dummyPoint().y, 0.0D);
        return p;
    }

    public Point3 inverseTransform(Point3 p)
    {
        dummyPoint().setLocation(p.x, p.y);
        xT().transform(dummyPoint(), dummyPoint());
        p.set(dummyPoint().x, dummyPoint().y, 0.0D);
        return p;
    }

    public void pushTransform()
    {
        matrixStack().push(g2().getTransform());
    }

    public void popTransform()
    {
        Predef$.MODULE$.assert(!matrixStack().isEmpty());
        g2().setTransform((AffineTransform)matrixStack().top());
        matrixStack().pop();
    }

    public void setIdentity()
    {
        Tx().setToIdentity();
    }

    public void translate(double tx, double ty, double tz)
    {
        g2().translate(tx, ty);
    }

    public void rotate(double angle, double ax, double ay, double az)
    {
        g2().rotate(angle);
    }

    public void scale(double sx, double sy, double sz)
    {
        g2().scale(sx, sy);
    }

    public void setAntialias(boolean on)
    {
        if(on)
        {
            g2().setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g2().setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2().setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        } else
        {
            g2().setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_DEFAULT);
            g2().setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
            g2().setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        }
    }

    public void setQuality(boolean on)
    {
        if(on)
        {
            g2().setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2().setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2().setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
            g2().setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        } else
        {
            g2().setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
            g2().setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g2().setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_SPEED);
            g2().setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED);
        }
    }

    public Shape chooseNodeShape(Shape oldShape, StyleGroup group)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape = group.getShape();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape1;
        shape1 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE != null)
            break MISSING_BLOCK_LABEL_24;
        JVM INSTR pop ;
        if(shape1 != null)
            break MISSING_BLOCK_LABEL_55;
        break MISSING_BLOCK_LABEL_32;
        shape1;
        equals();
        JVM INSTR ifeq 55;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_55;
        Object obj;
        obj = (oldShape instanceof CircleShape) ? ((Object) (oldShape)) : ((Object) (new CircleShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape2;
        shape2 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX != null)
            break MISSING_BLOCK_LABEL_74;
        JVM INSTR pop ;
        if(shape2 != null)
            break MISSING_BLOCK_LABEL_105;
        break MISSING_BLOCK_LABEL_82;
        shape2;
        equals();
        JVM INSTR ifeq 105;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_82;
_L4:
        break MISSING_BLOCK_LABEL_105;
        obj = (oldShape instanceof SquareShape) ? ((Object) (oldShape)) : ((Object) (new SquareShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape3;
        shape3 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX != null)
            break MISSING_BLOCK_LABEL_124;
        JVM INSTR pop ;
        if(shape3 != null)
            break MISSING_BLOCK_LABEL_155;
        break MISSING_BLOCK_LABEL_132;
        shape3;
        equals();
        JVM INSTR ifeq 155;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_132;
_L6:
        break MISSING_BLOCK_LABEL_155;
        obj = (oldShape instanceof RoundedSquareShape) ? ((Object) (oldShape)) : ((Object) (new RoundedSquareShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape4;
        shape4 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND != null)
            break MISSING_BLOCK_LABEL_174;
        JVM INSTR pop ;
        if(shape4 != null)
            break MISSING_BLOCK_LABEL_205;
        break MISSING_BLOCK_LABEL_182;
        shape4;
        equals();
        JVM INSTR ifeq 205;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_182;
_L8:
        break MISSING_BLOCK_LABEL_205;
        obj = (oldShape instanceof DiamondShape) ? ((Object) (oldShape)) : ((Object) (new DiamondShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape5;
        shape5 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE != null)
            break MISSING_BLOCK_LABEL_224;
        JVM INSTR pop ;
        if(shape5 != null)
            break MISSING_BLOCK_LABEL_255;
        break MISSING_BLOCK_LABEL_232;
        shape5;
        equals();
        JVM INSTR ifeq 255;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_232;
_L10:
        break MISSING_BLOCK_LABEL_255;
        obj = (oldShape instanceof TriangleShape) ? ((Object) (oldShape)) : ((Object) (new TriangleShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape6;
        shape6 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS != null)
            break MISSING_BLOCK_LABEL_274;
        JVM INSTR pop ;
        if(shape6 != null)
            break MISSING_BLOCK_LABEL_305;
        break MISSING_BLOCK_LABEL_282;
        shape6;
        equals();
        JVM INSTR ifeq 305;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_282;
_L12:
        break MISSING_BLOCK_LABEL_305;
        obj = (oldShape instanceof CrossShape) ? ((Object) (oldShape)) : ((Object) (new CrossShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FREEPLANE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape7;
        shape7 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FREEPLANE != null)
            break MISSING_BLOCK_LABEL_324;
        JVM INSTR pop ;
        if(shape7 != null)
            break MISSING_BLOCK_LABEL_355;
        break MISSING_BLOCK_LABEL_332;
        shape7;
        equals();
        JVM INSTR ifeq 355;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_332;
_L14:
        break MISSING_BLOCK_LABEL_355;
        obj = (oldShape instanceof FreePlaneNodeShape) ? ((Object) (oldShape)) : ((Object) (new FreePlaneNodeShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.PIE_CHART;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape8;
        shape8 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.PIE_CHART != null)
            break MISSING_BLOCK_LABEL_374;
        JVM INSTR pop ;
        if(shape8 != null)
            break MISSING_BLOCK_LABEL_405;
        break MISSING_BLOCK_LABEL_382;
        shape8;
        equals();
        JVM INSTR ifeq 405;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_382;
_L16:
        break MISSING_BLOCK_LABEL_405;
        obj = (oldShape instanceof PieChartShape) ? ((Object) (oldShape)) : ((Object) (new PieChartShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYGON;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape9;
        shape9 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYGON != null)
            break MISSING_BLOCK_LABEL_424;
        JVM INSTR pop ;
        if(shape9 != null)
            break MISSING_BLOCK_LABEL_455;
        break MISSING_BLOCK_LABEL_432;
        shape9;
        equals();
        JVM INSTR ifeq 455;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_432;
_L18:
        break MISSING_BLOCK_LABEL_455;
        obj = (oldShape instanceof PolygonShape) ? ((Object) (oldShape)) : ((Object) (new PolygonShape()));
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape10;
        shape10 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX != null)
            break MISSING_BLOCK_LABEL_474;
        JVM INSTR pop ;
        if(shape10 != null)
            break MISSING_BLOCK_LABEL_510;
        break MISSING_BLOCK_LABEL_482;
        shape10;
        equals();
        JVM INSTR ifeq 510;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_482;
_L20:
        break MISSING_BLOCK_LABEL_510;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-box shape not yet implemented **");
        obj = new SquareShape();
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_PARAGRAPH;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape11;
        shape11 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_PARAGRAPH != null)
            break MISSING_BLOCK_LABEL_529;
        JVM INSTR pop ;
        if(shape11 != null)
            break MISSING_BLOCK_LABEL_565;
        break MISSING_BLOCK_LABEL_537;
        shape11;
        equals();
        JVM INSTR ifeq 565;
           goto _L21 _L22
_L21:
        break MISSING_BLOCK_LABEL_537;
_L22:
        break MISSING_BLOCK_LABEL_565;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-para shape not yet implemented **");
        obj = new SquareShape();
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape12;
        shape12 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE != null)
            break MISSING_BLOCK_LABEL_584;
        JVM INSTR pop ;
        if(shape12 != null)
            break MISSING_BLOCK_LABEL_620;
        break MISSING_BLOCK_LABEL_592;
        shape12;
        equals();
        JVM INSTR ifeq 620;
           goto _L23 _L24
_L23:
        break MISSING_BLOCK_LABEL_592;
_L24:
        break MISSING_BLOCK_LABEL_620;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-circle shape not yet implemented **");
        obj = new CircleShape();
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape13;
        shape13 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND != null)
            break MISSING_BLOCK_LABEL_639;
        JVM INSTR pop ;
        if(shape13 != null)
            break MISSING_BLOCK_LABEL_675;
        break MISSING_BLOCK_LABEL_647;
        shape13;
        equals();
        JVM INSTR ifeq 675;
           goto _L25 _L26
_L25:
        break MISSING_BLOCK_LABEL_647;
_L26:
        break MISSING_BLOCK_LABEL_675;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-diamond shape not yet implemented **");
        obj = new CircleShape();
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ARROW;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape14;
        shape14 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ARROW != null)
            break MISSING_BLOCK_LABEL_694;
        JVM INSTR pop ;
        if(shape14 != null)
            break MISSING_BLOCK_LABEL_730;
        break MISSING_BLOCK_LABEL_702;
        shape14;
        equals();
        JVM INSTR ifeq 730;
           goto _L27 _L28
_L27:
        break MISSING_BLOCK_LABEL_702;
_L28:
        break MISSING_BLOCK_LABEL_730;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY arrow shape not yet implemented **");
        obj = new CircleShape();
        break MISSING_BLOCK_LABEL_782;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.IMAGES;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape15;
        shape15 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.IMAGES != null)
            break MISSING_BLOCK_LABEL_749;
        JVM INSTR pop ;
        if(shape15 != null)
            break MISSING_BLOCK_LABEL_785;
        break MISSING_BLOCK_LABEL_757;
        shape15;
        equals();
        JVM INSTR ifeq 785;
           goto _L29 _L30
_L29:
        break MISSING_BLOCK_LABEL_757;
_L30:
        break MISSING_BLOCK_LABEL_785;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY images shape not yet implemented **");
        obj = new SquareShape();
        return ((Shape) (obj));
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape16;
        shape16 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT != null)
            break MISSING_BLOCK_LABEL_804;
        JVM INSTR pop ;
        if(shape16 != null)
            break MISSING_BLOCK_LABEL_823;
        break MISSING_BLOCK_LABEL_812;
        shape16;
        equals();
        JVM INSTR ifeq 823;
           goto _L31 _L32
_L31:
        break MISSING_BLOCK_LABEL_812;
_L32:
        break MISSING_BLOCK_LABEL_823;
        throw new RuntimeException("WTF, jcomponent should have its own renderer");
        throw new RuntimeException((new StringOps(Predef$.MODULE$.augmentString("%s shape cannot be set for nodes"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            shape.toString()
        })))));
    }

    public Shape chooseEdgeShape(Shape oldShape, StyleGroup group)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape = group.getShape();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape1;
        shape1 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LINE != null)
            break MISSING_BLOCK_LABEL_24;
        JVM INSTR pop ;
        if(shape1 != null)
            break MISSING_BLOCK_LABEL_55;
        break MISSING_BLOCK_LABEL_32;
        shape1;
        equals();
        JVM INSTR ifeq 55;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_55;
        Object obj;
        obj = (oldShape instanceof LineShape) ? ((Object) (oldShape)) : ((Object) (new LineShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ANGLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape2;
        shape2 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ANGLE != null)
            break MISSING_BLOCK_LABEL_74;
        JVM INSTR pop ;
        if(shape2 != null)
            break MISSING_BLOCK_LABEL_105;
        break MISSING_BLOCK_LABEL_82;
        shape2;
        equals();
        JVM INSTR ifeq 105;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_82;
_L4:
        break MISSING_BLOCK_LABEL_105;
        obj = (oldShape instanceof AngleShape) ? ((Object) (oldShape)) : ((Object) (new AngleShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BLOB;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape3;
        shape3 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BLOB != null)
            break MISSING_BLOCK_LABEL_124;
        JVM INSTR pop ;
        if(shape3 != null)
            break MISSING_BLOCK_LABEL_155;
        break MISSING_BLOCK_LABEL_132;
        shape3;
        equals();
        JVM INSTR ifeq 155;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_132;
_L6:
        break MISSING_BLOCK_LABEL_155;
        obj = (oldShape instanceof BlobShape) ? ((Object) (oldShape)) : ((Object) (new BlobShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CUBIC_CURVE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape4;
        shape4 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CUBIC_CURVE != null)
            break MISSING_BLOCK_LABEL_174;
        JVM INSTR pop ;
        if(shape4 != null)
            break MISSING_BLOCK_LABEL_205;
        break MISSING_BLOCK_LABEL_182;
        shape4;
        equals();
        JVM INSTR ifeq 205;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_182;
_L8:
        break MISSING_BLOCK_LABEL_205;
        obj = (oldShape instanceof CubicCurveShape) ? ((Object) (oldShape)) : ((Object) (new CubicCurveShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FREEPLANE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape5;
        shape5 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FREEPLANE != null)
            break MISSING_BLOCK_LABEL_224;
        JVM INSTR pop ;
        if(shape5 != null)
            break MISSING_BLOCK_LABEL_255;
        break MISSING_BLOCK_LABEL_232;
        shape5;
        equals();
        JVM INSTR ifeq 255;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_232;
_L10:
        break MISSING_BLOCK_LABEL_255;
        obj = (oldShape instanceof FreePlaneEdgeShape) ? ((Object) (oldShape)) : ((Object) (new FreePlaneEdgeShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYLINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape6;
        shape6 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYLINE != null)
            break MISSING_BLOCK_LABEL_274;
        JVM INSTR pop ;
        if(shape6 != null)
            break MISSING_BLOCK_LABEL_305;
        break MISSING_BLOCK_LABEL_282;
        shape6;
        equals();
        JVM INSTR ifeq 305;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_282;
_L12:
        break MISSING_BLOCK_LABEL_305;
        obj = (oldShape instanceof PolylineEdgeShape) ? ((Object) (oldShape)) : ((Object) (new PolylineEdgeShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.SQUARELINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape7;
        shape7 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.SQUARELINE != null)
            break MISSING_BLOCK_LABEL_324;
        JVM INSTR pop ;
        if(shape7 != null)
            break MISSING_BLOCK_LABEL_360;
        break MISSING_BLOCK_LABEL_332;
        shape7;
        equals();
        JVM INSTR ifeq 360;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_332;
_L14:
        break MISSING_BLOCK_LABEL_360;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY square-line shape not yet implemented **");
        obj = new HorizontalSquareEdgeShape();
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LSQUARELINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape8;
        shape8 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LSQUARELINE != null)
            break MISSING_BLOCK_LABEL_379;
        JVM INSTR pop ;
        if(shape8 != null)
            break MISSING_BLOCK_LABEL_410;
        break MISSING_BLOCK_LABEL_387;
        shape8;
        equals();
        JVM INSTR ifeq 410;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_387;
_L16:
        break MISSING_BLOCK_LABEL_410;
        obj = (oldShape instanceof HorizontalSquareEdgeShape) ? ((Object) (oldShape)) : ((Object) (new LSquareEdgeShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.HSQUARELINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape9;
        shape9 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.HSQUARELINE != null)
            break MISSING_BLOCK_LABEL_429;
        JVM INSTR pop ;
        if(shape9 != null)
            break MISSING_BLOCK_LABEL_460;
        break MISSING_BLOCK_LABEL_437;
        shape9;
        equals();
        JVM INSTR ifeq 460;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_437;
_L18:
        break MISSING_BLOCK_LABEL_460;
        obj = (oldShape instanceof HorizontalSquareEdgeShape) ? ((Object) (oldShape)) : ((Object) (new HorizontalSquareEdgeShape()));
        break MISSING_BLOCK_LABEL_512;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.VSQUARELINE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape10;
        shape10 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.VSQUARELINE != null)
            break MISSING_BLOCK_LABEL_479;
        JVM INSTR pop ;
        if(shape10 != null)
            break MISSING_BLOCK_LABEL_515;
        break MISSING_BLOCK_LABEL_487;
        shape10;
        equals();
        JVM INSTR ifeq 515;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_487;
_L20:
        break MISSING_BLOCK_LABEL_515;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY square-line shape not yet implemented **");
        obj = new HorizontalSquareEdgeShape();
        return ((Shape) (obj));
        throw new RuntimeException((new StringOps(Predef$.MODULE$.augmentString("%s shape cannot be set for edges"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            shape.toString()
        })))));
    }

    public Shape chooseEdgeArrowShape(Shape oldShape, StyleGroup group)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape = group.getArrowShape();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape1;
        arrowshape1 = arrowshape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.NONE != null)
            break MISSING_BLOCK_LABEL_24;
        JVM INSTR pop ;
        if(arrowshape1 != null)
            break MISSING_BLOCK_LABEL_40;
        break MISSING_BLOCK_LABEL_32;
        arrowshape1;
        equals();
        JVM INSTR ifeq 40;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_40;
        Object obj;
        null;
        obj = null;
        break MISSING_BLOCK_LABEL_237;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.ARROW;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape2;
        arrowshape2 = arrowshape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.ARROW != null)
            break MISSING_BLOCK_LABEL_59;
        JVM INSTR pop ;
        if(arrowshape2 != null)
            break MISSING_BLOCK_LABEL_90;
        break MISSING_BLOCK_LABEL_67;
        arrowshape2;
        equals();
        JVM INSTR ifeq 90;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_67;
_L4:
        break MISSING_BLOCK_LABEL_90;
        obj = (oldShape instanceof ArrowOnEdge) ? ((Object) (oldShape)) : ((Object) (new ArrowOnEdge()));
        break MISSING_BLOCK_LABEL_237;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape3;
        arrowshape3 = arrowshape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.CIRCLE != null)
            break MISSING_BLOCK_LABEL_109;
        JVM INSTR pop ;
        if(arrowshape3 != null)
            break MISSING_BLOCK_LABEL_140;
        break MISSING_BLOCK_LABEL_117;
        arrowshape3;
        equals();
        JVM INSTR ifeq 140;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_117;
_L6:
        break MISSING_BLOCK_LABEL_140;
        obj = (oldShape instanceof CircleOnEdge) ? ((Object) (oldShape)) : ((Object) (new CircleOnEdge()));
        break MISSING_BLOCK_LABEL_237;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape4;
        arrowshape4 = arrowshape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.DIAMOND != null)
            break MISSING_BLOCK_LABEL_159;
        JVM INSTR pop ;
        if(arrowshape4 != null)
            break MISSING_BLOCK_LABEL_190;
        break MISSING_BLOCK_LABEL_167;
        arrowshape4;
        equals();
        JVM INSTR ifeq 190;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_167;
_L8:
        break MISSING_BLOCK_LABEL_190;
        obj = (oldShape instanceof DiamondOnEdge) ? ((Object) (oldShape)) : ((Object) (new DiamondOnEdge()));
        break MISSING_BLOCK_LABEL_237;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.IMAGE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowshape5;
        arrowshape5 = arrowshape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.IMAGE != null)
            break MISSING_BLOCK_LABEL_209;
        JVM INSTR pop ;
        if(arrowshape5 != null)
            break MISSING_BLOCK_LABEL_240;
        break MISSING_BLOCK_LABEL_217;
        arrowshape5;
        equals();
        JVM INSTR ifeq 240;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_217;
_L10:
        break MISSING_BLOCK_LABEL_240;
        obj = (oldShape instanceof ImageOnEdge) ? ((Object) (oldShape)) : ((Object) (new ImageOnEdge()));
        return ((Shape) (obj));
        throw new RuntimeException((new StringOps(Predef$.MODULE$.augmentString("%s shape cannot be set for edge arrows"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            arrowshape.toString()
        })))));
    }

    public Shape chooseSpriteShape(Shape oldShape, StyleGroup group)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape = group.getShape();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape1;
        shape1 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE != null)
            break MISSING_BLOCK_LABEL_24;
        JVM INSTR pop ;
        if(shape1 != null)
            break MISSING_BLOCK_LABEL_55;
        break MISSING_BLOCK_LABEL_32;
        shape1;
        equals();
        JVM INSTR ifeq 55;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_32;
_L2:
        break MISSING_BLOCK_LABEL_55;
        Object obj;
        obj = (oldShape instanceof CircleShape) ? ((Object) (oldShape)) : ((Object) (new CircleShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape2;
        shape2 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX != null)
            break MISSING_BLOCK_LABEL_74;
        JVM INSTR pop ;
        if(shape2 != null)
            break MISSING_BLOCK_LABEL_105;
        break MISSING_BLOCK_LABEL_82;
        shape2;
        equals();
        JVM INSTR ifeq 105;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_82;
_L4:
        break MISSING_BLOCK_LABEL_105;
        obj = (oldShape instanceof OrientableSquareShape) ? ((Object) (oldShape)) : ((Object) (new OrientableSquareShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape3;
        shape3 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX != null)
            break MISSING_BLOCK_LABEL_124;
        JVM INSTR pop ;
        if(shape3 != null)
            break MISSING_BLOCK_LABEL_155;
        break MISSING_BLOCK_LABEL_132;
        shape3;
        equals();
        JVM INSTR ifeq 155;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_132;
_L6:
        break MISSING_BLOCK_LABEL_155;
        obj = (oldShape instanceof RoundedSquareShape) ? ((Object) (oldShape)) : ((Object) (new RoundedSquareShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape4;
        shape4 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND != null)
            break MISSING_BLOCK_LABEL_174;
        JVM INSTR pop ;
        if(shape4 != null)
            break MISSING_BLOCK_LABEL_205;
        break MISSING_BLOCK_LABEL_182;
        shape4;
        equals();
        JVM INSTR ifeq 205;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_182;
_L8:
        break MISSING_BLOCK_LABEL_205;
        obj = (oldShape instanceof DiamondShape) ? ((Object) (oldShape)) : ((Object) (new DiamondShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape5;
        shape5 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE != null)
            break MISSING_BLOCK_LABEL_224;
        JVM INSTR pop ;
        if(shape5 != null)
            break MISSING_BLOCK_LABEL_255;
        break MISSING_BLOCK_LABEL_232;
        shape5;
        equals();
        JVM INSTR ifeq 255;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_232;
_L10:
        break MISSING_BLOCK_LABEL_255;
        obj = (oldShape instanceof TriangleShape) ? ((Object) (oldShape)) : ((Object) (new TriangleShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape6;
        shape6 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS != null)
            break MISSING_BLOCK_LABEL_274;
        JVM INSTR pop ;
        if(shape6 != null)
            break MISSING_BLOCK_LABEL_305;
        break MISSING_BLOCK_LABEL_282;
        shape6;
        equals();
        JVM INSTR ifeq 305;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_282;
_L12:
        break MISSING_BLOCK_LABEL_305;
        obj = (oldShape instanceof CrossShape) ? ((Object) (oldShape)) : ((Object) (new CrossShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ARROW;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape7;
        shape7 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ARROW != null)
            break MISSING_BLOCK_LABEL_324;
        JVM INSTR pop ;
        if(shape7 != null)
            break MISSING_BLOCK_LABEL_355;
        break MISSING_BLOCK_LABEL_332;
        shape7;
        equals();
        JVM INSTR ifeq 355;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_332;
_L14:
        break MISSING_BLOCK_LABEL_355;
        obj = (oldShape instanceof SpriteArrowShape) ? ((Object) (oldShape)) : ((Object) (new SpriteArrowShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FLOW;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape8;
        shape8 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FLOW != null)
            break MISSING_BLOCK_LABEL_374;
        JVM INSTR pop ;
        if(shape8 != null)
            break MISSING_BLOCK_LABEL_405;
        break MISSING_BLOCK_LABEL_382;
        shape8;
        equals();
        JVM INSTR ifeq 405;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_382;
_L16:
        break MISSING_BLOCK_LABEL_405;
        obj = (oldShape instanceof SpriteFlowShape) ? ((Object) (oldShape)) : ((Object) (new SpriteFlowShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.PIE_CHART;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape9;
        shape9 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.PIE_CHART != null)
            break MISSING_BLOCK_LABEL_424;
        JVM INSTR pop ;
        if(shape9 != null)
            break MISSING_BLOCK_LABEL_455;
        break MISSING_BLOCK_LABEL_432;
        shape9;
        equals();
        JVM INSTR ifeq 455;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_432;
_L18:
        break MISSING_BLOCK_LABEL_455;
        obj = (oldShape instanceof PieChartShape) ? ((Object) (oldShape)) : ((Object) (new PieChartShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYGON;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape10;
        shape10 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYGON != null)
            break MISSING_BLOCK_LABEL_474;
        JVM INSTR pop ;
        if(shape10 != null)
            break MISSING_BLOCK_LABEL_505;
        break MISSING_BLOCK_LABEL_482;
        shape10;
        equals();
        JVM INSTR ifeq 505;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_482;
_L20:
        break MISSING_BLOCK_LABEL_505;
        obj = (oldShape instanceof PolygonShape) ? ((Object) (oldShape)) : ((Object) (new PolygonShape()));
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape11;
        shape11 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX != null)
            break MISSING_BLOCK_LABEL_524;
        JVM INSTR pop ;
        if(shape11 != null)
            break MISSING_BLOCK_LABEL_560;
        break MISSING_BLOCK_LABEL_532;
        shape11;
        equals();
        JVM INSTR ifeq 560;
           goto _L21 _L22
_L21:
        break MISSING_BLOCK_LABEL_532;
_L22:
        break MISSING_BLOCK_LABEL_560;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-box shape not yet implemented **");
        obj = new SquareShape();
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_PARAGRAPH;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape12;
        shape12 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_PARAGRAPH != null)
            break MISSING_BLOCK_LABEL_579;
        JVM INSTR pop ;
        if(shape12 != null)
            break MISSING_BLOCK_LABEL_615;
        break MISSING_BLOCK_LABEL_587;
        shape12;
        equals();
        JVM INSTR ifeq 615;
           goto _L23 _L24
_L23:
        break MISSING_BLOCK_LABEL_587;
_L24:
        break MISSING_BLOCK_LABEL_615;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-para shape not yet implemented **");
        obj = new SquareShape();
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape13;
        shape13 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE != null)
            break MISSING_BLOCK_LABEL_634;
        JVM INSTR pop ;
        if(shape13 != null)
            break MISSING_BLOCK_LABEL_670;
        break MISSING_BLOCK_LABEL_642;
        shape13;
        equals();
        JVM INSTR ifeq 670;
           goto _L25 _L26
_L25:
        break MISSING_BLOCK_LABEL_642;
_L26:
        break MISSING_BLOCK_LABEL_670;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-circle shape not yet implemented **");
        obj = new CircleShape();
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape14;
        shape14 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND != null)
            break MISSING_BLOCK_LABEL_689;
        JVM INSTR pop ;
        if(shape14 != null)
            break MISSING_BLOCK_LABEL_725;
        break MISSING_BLOCK_LABEL_697;
        shape14;
        equals();
        JVM INSTR ifeq 725;
           goto _L27 _L28
_L27:
        break MISSING_BLOCK_LABEL_697;
_L28:
        break MISSING_BLOCK_LABEL_725;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY text-diamond shape not yet implemented **");
        obj = new CircleShape();
        break MISSING_BLOCK_LABEL_777;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.IMAGES;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape15;
        shape15 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.IMAGES != null)
            break MISSING_BLOCK_LABEL_744;
        JVM INSTR pop ;
        if(shape15 != null)
            break MISSING_BLOCK_LABEL_780;
        break MISSING_BLOCK_LABEL_752;
        shape15;
        equals();
        JVM INSTR ifeq 780;
           goto _L29 _L30
_L29:
        break MISSING_BLOCK_LABEL_752;
_L30:
        break MISSING_BLOCK_LABEL_780;
        Logger.getLogger(getClass().getSimpleName()).warning("** SORRY images shape not yet implemented **");
        obj = new SquareShape();
        return ((Shape) (obj));
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape16;
        shape16 = shape;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT != null)
            break MISSING_BLOCK_LABEL_799;
        JVM INSTR pop ;
        if(shape16 != null)
            break MISSING_BLOCK_LABEL_818;
        break MISSING_BLOCK_LABEL_807;
        shape16;
        equals();
        JVM INSTR ifeq 818;
           goto _L31 _L32
_L31:
        break MISSING_BLOCK_LABEL_807;
_L32:
        break MISSING_BLOCK_LABEL_818;
        throw new RuntimeException("WTF, jcomponent should have its own renderer");
        throw new RuntimeException((new StringOps(Predef$.MODULE$.augmentString("%s shape cannot be set for sprites"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            shape.toString()
        })))));
    }

    public GraphBackgroundRenderer chooseGraphBackgroundRenderer()
    {
        Object _tmp = null;
        return null;
    }

    public Container drawingSurface()
    {
        return surface();
    }

    public BackendJ2D()
    {
        Object _tmp = null;
        surface = null;
        Object _tmp1 = null;
        g2 = null;
        Object _tmp2 = null;
        Tx = null;
        Object _tmp3 = null;
        xT = null;
    }

    private Container surface;
    private Graphics2D g2;
    private final ArrayStack matrixStack = new ArrayStack();
    private AffineTransform Tx;
    private AffineTransform xT;
    private final java.awt.geom.Point2D.Double dummyPoint = new java.awt.geom.Point2D.Double();
}
