// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrowShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.*;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.CubicCurve$;
import org.graphstream.ui.util.ShapeUtil$;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.*;
import scala.math.package$;
import scala.runtime.BoxesRunTime;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            AreaOnConnectorShape, Shadowable, ShapePaint, ShapeStroke, 
//            ShapeDecor

public class ImageOnEdge
    implements AreaOnConnectorShape
{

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

    public BufferedImage image()
    {
        return image;
    }

    public void image_$eq(BufferedImage x$1)
    {
        image = x$1;
    }

    public Point3 p()
    {
        return p;
    }

    public void p_$eq(Point3 x$1)
    {
        p = x$1;
    }

    public double angle()
    {
        return angle;
    }

    public void angle_$eq(double x$1)
    {
        angle = x$1;
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        AreaOnConnectorShape.class.configureForGroup(this, bck, style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaOnConnectorShape.class.configureForElement(this, bck, element, skel, camera);
        String url = element.getStyle().getArrowImage();
        if(url.equals("dynamic"))
            if(element.hasLabel("ui.arrow-image"))
            {
                url = element.getLabel("ui.arrow-image").toString();
            } else
            {
                Object _tmp = null;
                url = null;
            }
        if(url != null)
        {
            Option option = ImageCache$.MODULE$.loadImage(url);
            BufferedImage bufferedimage;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                bufferedimage = (BufferedImage)some.get();
            } else
            {
                bufferedimage = ImageCache$.MODULE$.dummyImage();
            }
            image_$eq(bufferedimage);
        }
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
        double off = ShapeUtil$.MODULE$.evalTargetRadius2D(theEdge(), camera);
        Vector2 theDirection = new Vector2(theConnector().toPos().x - theConnector().fromPos().x, theConnector().toPos().y - theConnector().fromPos().y);
        theDirection.normalize();
        double iw = camera.metrics().lengthToGu(image().getWidth(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX) / (double)2;
        double x = theCenter().x - theDirection.x() * (off + iw);
        double y = theCenter().y - theDirection.y() * (off + iw);
        if(forShadow)
        {
            x += theShadowOff().x;
            y += theShadowOff().y;
        }
        p_$eq(camera.transformGuToPx(x, y, 0.0D));
        angle_$eq(package$.MODULE$.acos(theDirection.dotProduct(1.0D, 0.0D)));
        if(theDirection.y() > (double)0)
            angle_$eq(package$.MODULE$.Pi() - angle());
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
            StyleGroup style = theEdge().getStyle();
            Point3 p2 = CubicCurve$.MODULE$.eval(theConnector().fromPos(), theConnector().byPos1(), theConnector().byPos2(), theConnector().toPos(), t - 0.10000000149011612D);
            Vector2 dir = new Vector2(p1.x - p2.x, p1.y - p2.y);
            dir.normalize();
            double iw = camera.metrics().lengthToGu(image().getWidth(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX) / (double)2;
            double x = p1.x - dir.x() * iw;
            double y = p1.y - dir.y() * iw;
            if(forShadow)
            {
                x += theShadowOff().x;
                y += theShadowOff().y;
            }
            p_$eq(camera.transformGuToPx(x, y, 0.0D));
            angle_$eq(package$.MODULE$.acos(dir.dotProduct(1.0D, 0.0D)));
            if(dir.y() > (double)0)
                angle_$eq(package$.MODULE$.Pi() - angle());
            return;
        } else
        {
            throw new MatchError(tuple2_1);
        }
    }

    public void renderShadow(Backend backend, Camera camera1, GraphicElement graphicelement, Skeleton skeleton)
    {
    }

    public void render(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        Graphics2D g = bck.graphics2D();
        make(false, camera);
        if(image() != null)
        {
            AffineTransform Tx = g.getTransform();
            AffineTransform Tr = new AffineTransform();
            g.setTransform(Tr);
            Tr.translate(p().x, p().y);
            Tr.rotate(angle());
            Tr.translate(-image().getWidth() / 2, -image().getHeight() / 2);
            Object _tmp = null;
            g.drawImage(image(), Tr, null);
            g.setTransform(Tx);
        }
    }

    public ImageOnEdge()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.OnConnector.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.AreaOnConnector.class.$init$(this);
        Fillable.class.$init$(this);
        Strokable.class.$init$(this);
        Shadowable.class.$init$(this);
        AreaOnConnectorShape.class.$init$(this);
        Object _tmp = null;
        image = null;
        Object _tmp1 = null;
        p = null;
        angle = 0.0D;
    }

    private BufferedImage image;
    private Point3 p;
    private double angle;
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
