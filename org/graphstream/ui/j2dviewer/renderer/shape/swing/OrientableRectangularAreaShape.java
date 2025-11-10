// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.RectangularShape;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.*;
import org.graphstream.ui.j2dviewer.renderer.shape.*;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import scala.math.package$;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            RectangularAreaShape, Shadowable, Strokable, Fillable, 
//            ShapeDecor, ShapePaint, ShapeStroke, IconAndText

public abstract class OrientableRectangularAreaShape
    implements RectangularAreaShape, Orientable
{

    public org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation orientation()
    {
        return orientation;
    }

    public void orientation_$eq(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation x$1)
    {
        orientation = x$1;
    }

    public Point3 target()
    {
        return target;
    }

    public void target_$eq(Point3 x$1)
    {
        target = x$1;
    }

    public void configureOrientableForGroup(Style style, Camera camera)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.configureOrientableForGroup(this, style, camera);
    }

    public void configureOrientableForElement(Camera camera, GraphicSprite sprite)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.configureOrientableForElement(this, camera, sprite);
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

    public ConnectorSkeleton skel()
    {
        return skel;
    }

    public void skel_$eq(ConnectorSkeleton x$1)
    {
        skel = x$1;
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

    public double w()
    {
        return w;
    }

    public void w_$eq(double x$1)
    {
        w = x$1;
    }

    public double h()
    {
        return h;
    }

    public void h_$eq(double x$1)
    {
        h = x$1;
    }

    public boolean oriented()
    {
        return oriented;
    }

    public void oriented_$eq(boolean x$1)
    {
        oriented = x$1;
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        AreaShape.class.configureForGroup(this, bck, style, camera);
        configureOrientableForGroup(style, camera);
        this;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteorientation;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteorientation1 = style.getSpriteOrientation();
        spriteorientation1;
        spriteorientation1;
        spriteorientation = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.NONE;
        JVM INSTR ifnonnull 38;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(spriteorientation == null) goto _L4; else goto _L3
_L2:
        spriteorientation;
        equals();
        JVM INSTR ifeq 50;
           goto _L4 _L3
_L4:
        false;
          goto _L5
_L3:
        true;
_L5:
        oriented_$eq();
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaShape.class.configureForElement(this, bck, element, skel, camera);
        configureOrientableForElement(camera, (GraphicSprite)element);
    }

    public void make(Backend bck, Camera camera)
    {
        make(bck, false, camera);
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        make(bck, true, camera);
    }

    public void make(Backend bck, boolean forShadow, Camera camera)
    {
        if(oriented())
        {
            Vector2 theDirection = new Vector2(target().x - theCenter().x, target().y - theCenter().y);
            theDirection.normalize();
            double x = theCenter().x;
            double y = theCenter().y;
            if(forShadow)
            {
                x += theShadowOff().x;
                y += theShadowOff().y;
            }
            p_$eq(camera.transformGuToPx(x, y, 0.0D));
            angle_$eq(package$.MODULE$.acos(theDirection.dotProduct(1.0D, 0.0D)));
            if(theDirection.y() > (double)0)
                angle_$eq(package$.MODULE$.Pi() - angle());
            w_$eq(camera.metrics().lengthToPx(theSize().x, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU));
            h_$eq(camera.metrics().lengthToPx(theSize().y, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU));
            theShape().setFrame(0.0D, 0.0D, w(), h());
        } else
        if(forShadow)
            RectangularAreaShape.class.makeShadow(this, bck, camera);
        else
            RectangularAreaShape.class.make(this, bck, camera);
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        make(bck, true, camera);
        Graphics2D g = bck.graphics2D();
        if(oriented())
        {
            AffineTransform Tx = g.getTransform();
            AffineTransform Tr = new AffineTransform();
            Tr.translate(p().x, p().y);
            Tr.rotate(angle());
            Tr.translate(-w() / (double)2, -h() / (double)2);
            g.setTransform(Tr);
            cast(g, theShape());
            g.setTransform(Tx);
        } else
        {
            RectangularAreaShape.class.renderShadow(this, bck, camera, element, skel);
        }
    }

    public void render(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        make(bck, false, camera);
        Graphics2D g = bck.graphics2D();
        if(oriented())
        {
            AffineTransform Tx = g.getTransform();
            AffineTransform Tr = new AffineTransform();
            Tr.translate(p().x, p().y);
            Tr.rotate(angle());
            Tr.translate(-w() / (double)2, -h() / (double)2);
            g.setTransform(Tr);
            stroke(g, theShape());
            fill(g, theShape(), camera);
            g.setTransform(Tx);
            theShape().setFrame(theCenter().x - w() / (double)2, theCenter().y - h() / (double)2, w(), h());
            decorArea(bck, camera, skel.iconAndText(), element, theShape());
        } else
        {
            RectangularAreaShape.class.render(this, bck, camera, element, skel);
        }
    }

    public OrientableRectangularAreaShape()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.$init$(this);
        Fillable.class.$init$(this);
        Strokable.class.$init$(this);
        Shadowable.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.HasSkel.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.$init$(this);
        AreaShape.class.$init$(this);
        RectangularAreaShape.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Orientable.class.$init$(this);
        Object _tmp = null;
        p = null;
        angle = 0.0D;
        w = 0.0D;
        h = 0.0D;
        oriented = false;
    }

    private Point3 p;
    private double angle;
    private double w;
    private double h;
    private boolean oriented;
    private org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation orientation;
    private Point3 target;
    private String text;
    private ShapeDecor theDecor;
    private ConnectorSkeleton skel;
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
    private final Point2 theCenter;
    private final Point2 theSize;
    private boolean fit;
}
