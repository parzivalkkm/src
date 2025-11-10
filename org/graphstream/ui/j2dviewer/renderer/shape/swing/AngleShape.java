// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdvancedShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.Path2D;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            AreaConnectorShape, Shadowable, Strokable, Fillable, 
//            ShapePaint, ShapeStroke, ShapeDecor, IconAndText

public class AngleShape
    implements AreaConnectorShape
{

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$AreaConnectorShape$$super$configureForGroup(Backend bck, Style style, Camera camera)
    {
        ConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void org$graphstream$ui$j2dviewer$renderer$shape$swing$AreaConnectorShape$$super$configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        ConnectorShape.class.configureForElement(this, bck, element, skel, camera);
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        AreaConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaConnectorShape.class.configureForElement(this, bck, element, skel, camera);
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
        if(skel().isCurve())
            makeOnCurve(camera, sox, soy, swx, swy);
        else
        if(skel().isPoly())
            makeOnPolyline(camera, sox, soy, swx, swy);
        else
            makeOnLine(camera, sox, soy, swx, swy);
    }

    public void makeOnLine(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        double fromx = skel().from().x + sox;
        double fromy = skel().from().y + soy;
        double tox = skel().to().x + sox;
        double toy = skel().to().y + soy;
        Vector2 dir = new Vector2(tox - fromx, toy - fromy);
        Vector2 perp = new Vector2(dir.y(), -dir.x());
        perp.normalize();
        perp.scalarMult((theSize() + swx) / 2D);
        theShape().reset();
        theShape().moveTo(fromx + perp.x(), fromy + perp.y());
        if(isDirected())
        {
            theShape().lineTo(tox, toy);
        } else
        {
            theShape().lineTo(tox + perp.x(), toy + perp.y());
            theShape().lineTo(tox - perp.x(), toy - perp.y());
        }
        theShape().lineTo(fromx - perp.x(), fromy - perp.y());
        theShape().closePath();
    }

    public void makeOnPolyline(Camera camera, double sox, double soy, double swx, 
            double swy)
    {
        makeOnLine(camera, sox, soy, swx, swy);
    }

    public void makeOnCurve(Camera camera, double sox, double soy, double swx, 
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
        Vector2 maindir = new Vector2(c2x - c1x, c2y - c1y);
        Vector2 perp = new Vector2(maindir.y(), -maindir.x());
        perp.normalize();
        Vector2 perp1 = new Vector2(perp.x(), perp.y());
        Vector2 perp2 = new Vector2(perp.x(), perp.y());
        perp.scalarMult((theSize() + swx) * 0.5D);
        if(isDirected())
        {
            perp1.scalarMult((theSize() + swx) * 0.40000000596046448D);
            perp2.scalarMult((theSize() + swx) * 0.20000000298023224D);
        } else
        {
            perp1.scalarMult((theSize() + swx) * 0.5D);
            perp2.scalarMult((theSize() + swx) * 0.5D);
        }
        theShape().reset();
        theShape().moveTo(fromx + perp.x(), fromy + perp.y());
        if(isDirected())
        {
            theShape().curveTo(c1x + perp1.x(), c1y + perp1.y(), c2x + perp2.x(), c2y + perp2.y(), tox, toy);
            theShape().curveTo(c2x - perp2.x(), c2y - perp2.y(), c1x - perp1.x(), c1y - perp1.y(), fromx - perp.x(), fromy - perp.y());
        } else
        {
            theShape().curveTo(c1x + perp.x(), c1y + perp.y(), c2x + perp.x(), c2y + perp.y(), tox + perp.x(), toy + perp.y());
            theShape().lineTo(tox - perp.x(), toy - perp.y());
            theShape().curveTo(c2x - perp.x(), c2y - perp.y(), c1x - perp.x(), c1y - perp.y(), fromx - perp.x(), fromy - perp.y());
        }
        theShape().closePath();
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
        Vector2 dirFrom = new Vector2(c1x - fromx, c1y - fromy);
        Vector2 dirTo = new Vector2(tox - c2x, toy - c2y);
        Vector2 mainDir = new Vector2(c2x - c1x, c2y - c1y);
        Vector2 perpFrom = new Vector2(dirFrom.y(), -dirFrom.x());
        perpFrom.normalize();
        Vector2 mid1 = new Vector2(dirFrom);
        mid1.sub(mainDir);
        mid1.normalize();
        Vector2 mid2 = new Vector2(mainDir);
        mid2.sub(dirTo);
        mid2.normalize();
        perpFrom.scalarMult(theSize() * 0.5D);
        if(isDirected())
        {
            mid1.scalarMult(theSize() * 0.80000001192092896D);
            mid2.scalarMult(theSize() * 0.60000002384185791D);
        } else
        {
            mid1.scalarMult(theSize() * 0.99000000953674316D);
            mid2.scalarMult(theSize() * 0.99000000953674316D);
        }
        theShape().reset();
        theShape().moveTo(fromx + perpFrom.x(), fromy + perpFrom.y());
        if(isDirected())
        {
            theShape().curveTo(c1x + mid1.x(), c1y + mid1.y(), c2x + mid2.x(), c2y + mid2.y(), tox, toy);
            theShape().curveTo(c2x - mid2.x(), c2y - mid2.y(), c1x - mid1.x(), c1y - mid1.y(), fromx - perpFrom.x(), fromy - perpFrom.y());
        } else
        {
            Vector2 perpTo = new Vector2(dirTo.y(), -dirTo.x());
            perpTo.normalize();
            perpTo.scalarMult(theSize() * 0.5D);
            theShape().curveTo(c1x + mid1.x(), c1y + mid1.y(), c2x + mid2.x(), c2y + mid2.y(), tox + perpTo.x(), toy + perpTo.y());
            theShape().lineTo(tox - perpTo.x(), toy - perpTo.y());
            theShape().curveTo(c2x - mid2.x(), c2y - mid2.y(), c1x - mid1.x(), c1y - mid1.y(), fromx - perpFrom.x(), fromy - perpFrom.y());
        }
        theShape().closePath();
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        if(skel().isCurve())
            makeOnCurve(camera, theShadowOff().x, theShadowOff().y, theShadowWidth().x, theShadowWidth().y);
        else
            makeOnLine(camera, theShadowOff().x, theShadowOff().y, theShadowWidth().x, theShadowWidth().y);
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
        fill(g, theShape(), camera);
        decorConnector(bck, camera, skel.iconAndText(), element, theShape());
    }

    public AngleShape()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.HasSkel.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Connector.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.$init$(this);
        ConnectorShape.class.$init$(this);
        Fillable.class.$init$(this);
        Strokable.class.$init$(this);
        Shadowable.class.$init$(this);
        AreaConnectorShape.class.$init$(this);
        theShape = new java.awt.geom.Path2D.Double();
    }

    private java.awt.geom.Path2D.Double theShape;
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
    private String text;
    private ShapeDecor theDecor;
    private GraphicEdge theEdge;
    private double theSize;
    private Point2 theTargetSize;
    private Point2 theSourceSize;
    private boolean isDirected;
    private ConnectorSkeleton skel;
}
