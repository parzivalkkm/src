// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrowShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.Path2D;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.*;
import org.graphstream.ui.util.CubicCurve$;
import org.graphstream.ui.util.ShapeUtil$;
import scala.MatchError;
import scala.Tuple2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            AreaOnConnectorShape, Shadowable, Strokable, Fillable, 
//            ShapePaint, ShapeStroke, ShapeDecor

public class ArrowOnEdge
    implements AreaOnConnectorShape
{

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        AreaOnConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaOnConnectorShape.class.configureForElement(this, bck, element, skel, camera);
    }

    public ShapePaint shadowPaint()
    {
        return shadowPaint;
    }

    public void shadowPaint_$eq(ShapePaint x$1)
    {
        shadowPaint = x$1;
    }

    public Point2 theShadowWidth()
    {
        return theShadowWidth;
    }

    public Point2 theShadowOff()
    {
        return theShadowOff;
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$Shadowable$_setter_$theShadowWidth_$eq(Point2 x$1)
    {
        theShadowWidth = x$1;
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$Shadowable$_setter_$theShadowOff_$eq(Point2 x$1)
    {
        theShadowOff = x$1;
    }

    public void shadowWidth(double width, double height)
    {
        Shadowable.class.shadowWidth(this, width, height);
    }

    public void shadowOffset(double xoff, double yoff)
    {
        Shadowable.class.shadowOffset(this, xoff, yoff);
    }

    public void cast(Graphics2D g, Shape shape)
    {
        Shadowable.class.cast(this, g, shape);
    }

    public void configureShadowableForGroup(Style style, Camera camera)
    {
        Shadowable.class.configureShadowableForGroup(this, style, camera);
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

    public void configureStrokableForGroup(Style style, Camera camera)
    {
        Strokable.class.configureStrokableForGroup(this, style, camera);
    }

    public ShapePaint fillPaint()
    {
        return fillPaint;
    }

    public void fillPaint_$eq(ShapePaint x$1)
    {
        fillPaint = x$1;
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

    public void fill(Graphics2D g, double dynColor, Color optColor, Shape shape, Camera camera)
    {
        Fillable.class.fill(this, g, dynColor, optColor, shape, camera);
    }

    public void fill(Graphics2D g, Shape shape, Camera camera)
    {
        Fillable.class.fill(this, g, shape, camera);
    }

    public void configureFillableForGroup(Backend bck, Style style, Camera camera)
    {
        Fillable.class.configureFillableForGroup(this, bck, style, camera);
    }

    public void configureFillableForElement(Style style, Camera camera, GraphicElement element)
    {
        Fillable.class.configureFillableForElement(this, style, camera, element);
    }

    public GraphicEdge theEdge()
    {
        return theEdge;
    }

    public void theEdge_$eq(GraphicEdge x$1)
    {
        theEdge = x$1;
    }

    public void configureAreaOnConnectorForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.AreaOnConnector.class.configureAreaOnConnectorForGroup(this, style, camera);
    }

    public void configureAreaOnConnectorForElement(GraphicEdge edge, Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.AreaOnConnector.class.configureAreaOnConnectorForElement(this, edge, style, camera);
    }

    public Connector theConnector()
    {
        return theConnector;
    }

    public void theConnector_$eq(Connector x$1)
    {
        theConnector = x$1;
    }

    public void theConnectorYoureAttachedTo(Connector connector)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.OnConnector.class.theConnectorYoureAttachedTo(this, connector);
    }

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

    public java.awt.geom.Path2D.Double theShape()
    {
        return theShape;
    }

    public void make(Backend bck, Camera camera)
    {
        make(false, camera);
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        make(true, camera);
    }

    public void make(boolean forShadow, Camera camera)
    {
        if(theConnector().skel().isCurve())
            makeOnCurve(forShadow, camera);
        else
            makeOnLine(forShadow, camera);
    }

    public void makeOnLine(boolean forShadow, Camera camera)
    {
        ConnectorSkeleton skel = theConnector().skel();
        double off = 0.0D;
        Vector2 theDirection;
        if(skel.isPoly())
        {
            off = ShapeUtil$.MODULE$.evalTargetRadius2D(skel.apply(skel.size() - 2), skel.to(), theEdge().to, camera);
            theDirection = new Vector2(skel.to().x - skel.apply(skel.size() - 2).x, skel.to().y - skel.apply(skel.size() - 2).y);
        } else
        {
            off = ShapeUtil$.MODULE$.evalTargetRadius2D(skel.from(), skel.to(), theEdge().to, camera);
            theDirection = new Vector2(skel.to().x - skel.from().x, skel.to().y - skel.from().y);
        }
        theDirection.normalize();
        double x = theCenter().x - theDirection.x() * off;
        double y = theCenter().y - theDirection.y() * off;
        Vector2 perp = new Vector2(theDirection.y(), -theDirection.x());
        perp.normalize();
        theDirection.scalarMult(theSize().x);
        perp.scalarMult(theSize().y);
        if(forShadow)
        {
            x += theShadowOff().x;
            y += theShadowOff().y;
        }
        theShape().reset();
        theShape().moveTo(x, y);
        theShape().lineTo((x - theDirection.x()) + perp.x(), (y - theDirection.y()) + perp.y());
        theShape().lineTo(x - theDirection.x() - perp.x(), y - theDirection.y() - perp.y());
        theShape().closePath();
    }

    public void makeOnCurve(boolean forShadow, Camera camera)
    {
        Tuple2 tuple2_1 = CubicCurve$.MODULE$.approxIntersectionPointOnCurve(theEdge(), theConnector(), camera);
        if(tuple2_1 != null)
        {
            Point2 p1 = (Point2)tuple2_1._1();
            double t = tuple2_1._2$mcD$sp();
            Tuple2 tuple2_2 = new Tuple2(p1, BoxesRunTime.boxToDouble(t));
            Tuple2 tuple2 = tuple2_2;
            Point2 p1 = (Point2)tuple2._1();
            double t = tuple2._2$mcD$sp();
            org.graphstream.ui.graphicGraph.StyleGroup style = theEdge().getStyle();
            Point3 p2 = CubicCurve$.MODULE$.eval(theConnector().fromPos(), theConnector().byPos1(), theConnector().byPos2(), theConnector().toPos(), t - 0.05000000074505806D);
            Vector2 dir = new Vector2(p1.x - p2.x, p1.y - p2.y);
            dir.normalize();
            dir.scalarMult(theSize().x);
            Vector2 per = new Vector2(dir.y(), -dir.x());
            per.normalize();
            per.scalarMult(theSize().y);
            theShape().reset();
            theShape().moveTo(p1.x, p1.y);
            theShape().lineTo((p1.x - dir.x()) + per.x(), (p1.y - dir.y()) + per.y());
            theShape().lineTo(p1.x - dir.x() - per.x(), p1.y - dir.y() - per.y());
            theShape().closePath();
            return;
        } else
        {
            throw new MatchError(tuple2_1);
        }
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        make(true, camera);
        cast(bck.graphics2D(), theShape());
    }

    public void render(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        Graphics2D g = bck.graphics2D();
        make(false, camera);
        stroke(g, theShape());
        fill(g, theShape(), camera);
    }

    public ArrowOnEdge()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.OnConnector.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.AreaOnConnector.class.$init$(this);
        Fillable.class.$init$(this);
        Strokable.class.$init$(this);
        Shadowable.class.$init$(this);
        AreaOnConnectorShape.class.$init$(this);
    }

    private final java.awt.geom.Path2D.Double theShape = new java.awt.geom.Path2D.Double();
    private ShapePaint shadowPaint;
    private final Point2 theShadowWidth;
    private final Point2 theShadowOff;
    private Color strokeColor;
    private ShapeStroke theStroke;
    private double theStrokeWidth;
    private ShapePaint fillPaint;
    private double theFillPercent;
    private Color theFillColor;
    private boolean plainFast;
    private GraphicEdge theEdge;
    private Connector theConnector;
    private final Point2 theCenter;
    private final Point2 theSize;
    private boolean fit;
}
