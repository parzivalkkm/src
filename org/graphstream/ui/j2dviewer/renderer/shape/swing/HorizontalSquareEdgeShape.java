// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdvancedShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.Path2D;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.*;
import scala.LowPriorityImplicits;
import scala.Predef$;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            LineConnectorShape, ShadowableLine, Strokable, FillableLine, 
//            ShapeStroke, ShapeDecor, IconAndText

public class HorizontalSquareEdgeShape
    implements LineConnectorShape
{

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$LineConnectorShape$$super$configureForGroup(Backend bck, Style style, Camera camera)
    {
        ConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$LineConnectorShape$$super$configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        ConnectorShape.class.configureForElement(this, bck, element, skel, camera);
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        LineConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        LineConnectorShape.class.configureForElement(this, bck, element, skel, camera);
    }

    public ShapeStroke shadowStroke()
    {
        return shadowStroke;
    }

    public void shadowStroke_$eq(ShapeStroke x$1)
    {
        shadowStroke = x$1;
    }

    public double theShadowWidth()
    {
        return theShadowWidth;
    }

    public void theShadowWidth_$eq(double x$1)
    {
        theShadowWidth = x$1;
    }

    public Point2 theShadowOff()
    {
        return theShadowOff;
    }

    public Color theShadowColor()
    {
        return theShadowColor;
    }

    public void theShadowColor_$eq(Color x$1)
    {
        theShadowColor = x$1;
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$ShadowableLine$_setter_$theShadowOff_$eq(Point2 x$1)
    {
        theShadowOff = x$1;
    }

    public void shadowWidth(double width)
    {
        ShadowableLine.class.shadowWidth(this, width);
    }

    public void shadowOffset(double xoff, double yoff)
    {
        ShadowableLine.class.shadowOffset(this, xoff, yoff);
    }

    public void cast(Graphics2D g, Shape shape)
    {
        ShadowableLine.class.cast(this, g, shape);
    }

    public void configureShadowableLineForGroup(Style style, Camera camera)
    {
        ShadowableLine.class.configureShadowableLineForGroup(this, style, camera);
    }

    public void configureStrokableForGroup(Style style, Camera camera)
    {
        StrokableLine.class.configureStrokableForGroup(this, style, camera);
    }

    public void configureStrokableLineForGroup(Style style, Camera camera)
    {
        StrokableLine.class.configureStrokableLineForGroup(this, style, camera);
    }

    public Color strokeColor()
    {
        return strokeColor;
    }

    public void strokeColor_$eq(Color x$1)
    {
        strokeColor = x$1;
    }

    public ShapeStroke theStroke()
    {
        return theStroke;
    }

    public void theStroke_$eq(ShapeStroke x$1)
    {
        theStroke = x$1;
    }

    public double theStrokeWidth()
    {
        return theStrokeWidth;
    }

    public void theStrokeWidth_$eq(double x$1)
    {
        theStrokeWidth = x$1;
    }

    public void stroke(Graphics2D g, Shape shape)
    {
        Strokable.class.stroke(this, g, shape);
    }

    public ShapeStroke fillStroke()
    {
        return fillStroke;
    }

    public void fillStroke_$eq(ShapeStroke x$1)
    {
        fillStroke = x$1;
    }

    public double theFillPercent()
    {
        return theFillPercent;
    }

    public void theFillPercent_$eq(double x$1)
    {
        theFillPercent = x$1;
    }

    public Color theFillColor()
    {
        return theFillColor;
    }

    public void theFillColor_$eq(Color x$1)
    {
        theFillColor = x$1;
    }

    public boolean plainFast()
    {
        return plainFast;
    }

    public void plainFast_$eq(boolean x$1)
    {
        plainFast = x$1;
    }

    public void fill(Graphics2D g, double width, double dynColor, Shape shape)
    {
        FillableLine.class.fill(this, g, width, dynColor, shape);
    }

    public void fill(Graphics2D g, double width, Shape shape)
    {
        FillableLine.class.fill(this, g, width, shape);
    }

    public void configureFillableLineForGroup(Backend bck, Style style, Camera camera, double theSize)
    {
        FillableLine.class.configureFillableLineForGroup(this, bck, style, camera, theSize);
    }

    public void configureFillableLineForElement(Style style, Camera camera, GraphicElement element)
    {
        FillableLine.class.configureFillableLineForElement(this, style, camera, element);
    }

    public String text()
    {
        return text;
    }

    public void text_$eq(String x$1)
    {
        text = x$1;
    }

    public ShapeDecor theDecor()
    {
        return theDecor;
    }

    public void theDecor_$eq(ShapeDecor x$1)
    {
        theDecor = x$1;
    }

    public void decorArea(Backend backend, Camera camera, IconAndText iconAndText, GraphicElement element, Shape shape)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.decorArea(this, backend, camera, iconAndText, element, shape);
    }

    public void decorConnector(Backend backend, Camera camera, IconAndText iconAndText, GraphicElement element, Shape shape)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.decorConnector(this, backend, camera, iconAndText, element, shape);
    }

    public void configureDecorableForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.configureDecorableForGroup(this, style, camera);
    }

    public void configureDecorableForElement(Backend backend, Camera camera, GraphicElement element, Skeleton skel)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.configureDecorableForElement(this, backend, camera, element, skel);
    }

    public GraphicEdge theEdge()
    {
        return theEdge;
    }

    public void theEdge_$eq(GraphicEdge x$1)
    {
        theEdge = x$1;
    }

    public double theSize()
    {
        return theSize;
    }

    public void theSize_$eq(double x$1)
    {
        theSize = x$1;
    }

    public Point2 theTargetSize()
    {
        return theTargetSize;
    }

    public void theTargetSize_$eq(Point2 x$1)
    {
        theTargetSize = x$1;
    }

    public Point2 theSourceSize()
    {
        return theSourceSize;
    }

    public void theSourceSize_$eq(Point2 x$1)
    {
        theSourceSize = x$1;
    }

    public boolean isDirected()
    {
        return isDirected;
    }

    public void isDirected_$eq(boolean x$1)
    {
        isDirected = x$1;
    }

    public Point3 fromPos()
    {
        return org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.fromPos(this);
    }

    public Point3 byPos1()
    {
        return org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.byPos1(this);
    }

    public Point3 byPos2()
    {
        return org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.byPos2(this);
    }

    public Point3 toPos()
    {
        return org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.toPos(this);
    }

    public void configureConnectorForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.configureConnectorForGroup(this, style, camera);
    }

    public void configureConnectorForElement(Camera camera, GraphicEdge element, ConnectorSkeleton skel)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.configureConnectorForElement(this, camera, element, skel);
    }

    public ConnectorSkeleton skel()
    {
        return skel;
    }

    public void skel_$eq(ConnectorSkeleton x$1)
    {
        skel = x$1;
    }

    public java.awt.geom.Path2D.Double theShape()
    {
        return theShape;
    }

    public void theShape_$eq(java.awt.geom.Path2D.Double x$1)
    {
        theShape = x$1;
    }

    public void make(Backend bck, Camera camera)
    {
        make(camera, 0.0D, 0.0D, 0.0D, 0.0D);
    }

    public void make(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        if(skel().multi() > 1 || skel().isLoop())
            makeMultiOrLoop(camera, sox, soy, swx, swy);
        else
            makeSingle(camera, sox, soy, swx, swy);
    }

    public void makeSingle(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        Point3 from = new Point3(skel().from().x + sox, skel().from().y + soy, 0.0D);
        Point3 to = new Point3(skel().to().x + sox, skel().to().y + soy, 0.0D);
        double size = theSourceSize().x + theTargetSize().x;
        Object _tmp = null;
        Point3 inter1 = null;
        Object _tmp1 = null;
        Point3 inter2 = null;
        Object _tmp2 = null;
        Point3 inter3 = null;
        Object _tmp3 = null;
        Point3 inter4 = null;
        if(to.x > from.x)
        {
            double len = to.x - from.x;
            if(len < size)
            {
                inter1 = new Point3(from.x + theSourceSize().x, from.y, 0.0D);
                inter2 = new Point3(to.x - theTargetSize().x, to.y, 0.0D);
                inter3 = new Point3(inter1.x, inter1.y + (to.y - from.y) / (double)2, 0.0D);
                inter4 = new Point3(inter2.x, inter3.y, 0.0D);
                if(sox == (double)0 && soy == (double)0)
                    skel().setPoly(Predef$.MODULE$.wrapRefArray((Object[])(new Point3[] {
                        from, inter1, inter3, inter4, inter2, to
                    })));
            } else
            {
                double middle = (to.x - from.x) / (double)2;
                inter1 = new Point3(from.x + middle, from.y, 0.0D);
                inter2 = new Point3(to.x - middle, to.y, 0.0D);
                if(sox == (double)0 && soy == (double)0)
                    skel().setPoly(Predef$.MODULE$.wrapRefArray((Object[])(new Point3[] {
                        from, inter1, inter2, to
                    })));
            }
        } else
        {
            double len = from.x - to.x;
            if(len < size)
            {
                inter1 = new Point3(from.x - theSourceSize().x, from.y, 0.0D);
                inter2 = new Point3(to.x + theTargetSize().x, to.y, 0.0D);
                inter3 = new Point3(inter1.x, inter1.y + (to.y - from.y) / (double)2, 0.0D);
                inter4 = new Point3(inter2.x, inter3.y, 0.0D);
                if(sox == (double)0 && soy == (double)0)
                    skel().setPoly(Predef$.MODULE$.wrapRefArray((Object[])(new Point3[] {
                        from, inter1, inter3, inter4, inter2, to
                    })));
            } else
            {
                double middle = (to.x - from.x) / (double)2;
                inter1 = new Point3(from.x + middle, from.y, 0.0D);
                inter2 = new Point3(to.x - middle, to.y, 0.0D);
                if(sox == (double)0 && soy == (double)0)
                    skel().setPoly(Predef$.MODULE$.wrapRefArray((Object[])(new Point3[] {
                        from, inter1, inter2, to
                    })));
            }
        }
        theShape().reset();
        theShape().moveTo(from.x, from.y);
        theShape().lineTo(inter1.x, inter1.y);
        if(inter3 != null && inter4 != null)
        {
            theShape().lineTo(inter3.x, inter3.y);
            theShape().lineTo(inter4.x, inter4.y);
        }
        theShape().lineTo(inter2.x, inter2.y);
        theShape().lineTo(to.x, to.y);
    }

    public void makeMultiOrLoop(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        if(skel().isLoop())
            makeLoop(camera, sox, soy, swx, swy);
        else
            makeMulti(camera, sox, soy, swx, swy);
    }

    public void makeMulti(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        double fromx = skel().apply(0).x + sox;
        double fromy = skel().apply(0).y + soy;
        double tox = skel().apply(3).x + sox;
        double toy = skel().apply(3).y + soy;
        double c1x = skel().apply(1).x + sox;
        double c1y = skel().apply(1).y + soy;
        double c2x = skel().apply(2).x + sox;
        double c2y = skel().apply(2).y + soy;
        theShape().reset();
        theShape().moveTo(fromx, fromy);
        theShape().curveTo(c1x, c1y, c2x, c2y, tox, toy);
    }

    public void makeLoop(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        double fromx = skel().apply(0).x + sox;
        double fromy = skel().apply(0).y + soy;
        double tox = skel().apply(3).x + sox;
        double toy = skel().apply(3).y + soy;
        double c1x = skel().apply(1).x + sox;
        double c1y = skel().apply(1).y + soy;
        double c2x = skel().apply(2).x + sox;
        double c2y = skel().apply(2).y + soy;
        theShape().reset();
        theShape().moveTo(fromx, fromy);
        theShape().curveTo(c1x, c1y, c2x, c2y, tox, toy);
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        if(skel().isCurve())
            makeMultiOrLoop(camera, theShadowOff().x, theShadowOff().y, theShadowWidth(), theShadowWidth());
        else
            makeSingle(camera, theShadowOff().x, theShadowOff().y, theShadowWidth(), theShadowWidth());
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        makeShadow(bck, camera);
        cast(bck.graphics2D(), theShape());
    }

    public void render(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        Graphics2D g = bck.graphics2D();
        make(bck, camera);
        stroke(g, theShape());
        fill(g, theSize(), theShape());
        decorConnector(bck, camera, skel.iconAndText(), element, theShape());
    }

    public HorizontalSquareEdgeShape()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.HasSkel.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.$init$(this);
        ConnectorShape.class.$init$(this);
        FillableLine.class.$init$(this);
        Strokable.class.$init$(this);
        StrokableLine.class.$init$(this);
        ShadowableLine.class.$init$(this);
        LineConnectorShape.class.$init$(this);
        theShape = new java.awt.geom.Path2D.Double();
    }

    private java.awt.geom.Path2D.Double theShape;
    private ShapeStroke shadowStroke;
    private double theShadowWidth;
    private final Point2 theShadowOff;
    private Color theShadowColor;
    private Color strokeColor;
    private ShapeStroke theStroke;
    private double theStrokeWidth;
    private ShapeStroke fillStroke;
    private double theFillPercent;
    private Color theFillColor;
    private boolean plainFast;
    private String text;
    private ShapeDecor theDecor;
    private GraphicEdge theEdge;
    private double theSize;
    private Point2 theTargetSize;
    private Point2 theSourceSize;
    private boolean isDirected;
    private ConnectorSkeleton skel;
}
