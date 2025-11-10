// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdvancedShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RectangularShape;
import java.util.logging.Logger;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;
import org.graphstream.ui.j2dviewer.renderer.shape.Decorable;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;
import org.graphstream.ui.util.AttributeUtils;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.DoubleRef;
import scala.runtime.IntRef;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            FillableMulticolored, Strokable, Shadowable, PieChartShape$, 
//            ShapeDecor, ShapePaint, ShapeStroke, IconAndText

public class PieChartShape
    implements Shape, Area, FillableMulticolored, Strokable, Shadowable, Decorable, AttributeUtils
{

    public static Color[] colors()
    {
        return PieChartShape$.MODULE$.colors();
    }

    public Point3[] getPoints(Object values)
    {
        return org.graphstream.ui.util.AttributeUtils.class.getPoints(this, values);
    }

    public double[] getDoubles(Object values)
    {
        return org.graphstream.ui.util.AttributeUtils.class.getDoubles(this, values);
    }

    public Tuple2 boundingBoxOfPoints(Point3 points[])
    {
        return org.graphstream.ui.util.AttributeUtils.class.boundingBoxOfPoints(this, points);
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

    public void decorArea(Backend backend, Camera camera, IconAndText iconAndText, GraphicElement element, java.awt.Shape shape)
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.decorArea(this, backend, camera, iconAndText, element, shape);
    }

    public void decorConnector(Backend backend, Camera camera, IconAndText iconAndText, GraphicElement element, java.awt.Shape shape)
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

    public void cast(Graphics2D g, java.awt.Shape shape)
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

    public void stroke(Graphics2D g, java.awt.Shape shape)
    {
        Strokable.class.stroke(this, g, shape);
    }

    public void configureStrokableForGroup(Style style, Camera camera)
    {
        Strokable.class.configureStrokableForGroup(this, style, camera);
    }

    public Color[] fillColors()
    {
        return fillColors;
    }

    public void fillColors_$eq(Color x$1[])
    {
        fillColors = x$1;
    }

    public void configureFillableMultiColoredForGroup(Style style, Camera camera)
    {
        FillableMulticolored.class.configureFillableMultiColoredForGroup(this, style, camera);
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

    public java.awt.geom.Ellipse2D.Double theShape()
    {
        return theShape;
    }

    public double[] theValues()
    {
        return theValues;
    }

    public void theValues_$eq(double x$1[])
    {
        theValues = x$1;
    }

    public Object valuesRef()
    {
        return valuesRef;
    }

    public void valuesRef_$eq(Object x$1)
    {
        valuesRef = x$1;
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        configureAreaForGroup(style, camera);
        configureFillableMultiColoredForGroup(style, camera);
        configureStrokableForGroup(style, camera);
        configureShadowableForGroup(style, camera);
        configureDecorableForGroup(style, camera);
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        Graphics2D g = bck.graphics2D();
        configureDecorableForElement(bck, camera, element, skel);
        configureAreaForElement(bck, camera, (AreaSkeleton)skel, element, theDecor());
    }

    public void make(Backend bck, Camera camera)
    {
        theShape().setFrameFromCenter(theCenter().x, theCenter().y, theCenter().x + theSize().x / (double)2, theCenter().y + theSize().y / (double)2);
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        theShape().setFrameFromCenter(theCenter().x + theShadowOff().x, theCenter().y + theShadowOff().y, theCenter().x + (theSize().x + theShadowWidth().x) / (double)2, theCenter().y + (theSize().y + theShadowWidth().y) / (double)2);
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
        checkValues(element);
        fillPies(g, element);
        stroke(g, theShape());
        decorArea(bck, camera, skel.iconAndText(), element, theShape());
    }

    public void checkValues(GraphicElement element)
    {
        Object pieValues = element.getAttribute("ui.pie-values");
        if(pieValues != null)
        {
            Object oldRef = valuesRef();
            valuesRef_$eq(pieValues);
            theValues_$eq(getDoubles(valuesRef()));
        }
    }

    public void fillPies(Graphics2D g, GraphicElement element)
    {
        Object _tmp = null;
        if(theValues() != null)
        {
            java.awt.geom.Arc2D.Double arc = new java.awt.geom.Arc2D.Double();
            DoubleRef beg = new DoubleRef(0.0D);
            DoubleRef end = new DoubleRef(0.0D);
            IntRef col = new IntRef(0);
            DoubleRef sum = new DoubleRef(0.0D);
            Predef$.MODULE$.doubleArrayOps(theValues()).foreach(new Serializable(g, arc, beg, end, col, sum) {

                public final void apply(double value)
                {
                    apply$mcVD$sp(value);
                }

                public void apply$mcVD$sp(double value)
                {
                    end$1.elem = beg$1.elem + value;
                    arc$1.setArcByCenter($outer.theCenter().x, $outer.theCenter().y, $outer.theSize().x / (double)2, beg$1.elem * (double)360, value * (double)360, 2);
                    g$1.setColor($outer.fillColors()[col$1.elem % $outer.fillColors().length]);
                    g$1.fill(arc$1);
                    beg$1.elem = end$1.elem;
                    sum$1.elem = sum$1.elem + value;
                    col$1.elem = col$1.elem + 1;
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToDouble(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PieChartShape $outer;
                private final Graphics2D g$1;
                private final java.awt.geom.Arc2D.Double arc$1;
                private final DoubleRef beg$1;
                private final DoubleRef end$1;
                private final IntRef col$1;
                private final DoubleRef sum$1;

            public 
            {
                if(PieChartShape.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PieChartShape.this;
                    this.g$1 = g$1;
                    this.arc$1 = arc$1;
                    this.beg$1 = beg$1;
                    this.end$1 = end$1;
                    this.col$1 = col$1;
                    this.sum$1 = sum$1;
                    super();
                    return;
                }
            }
            }
);
            if(sum.elem > 1.0099999904632568D)
                Logger.getLogger(getClass().getSimpleName()).warning((new StringOps(Predef$.MODULE$.augmentString("[Sprite %s] The sum of values for ui.pie-value should eval to 1 at max (actually %f)."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                    element.getId(), BoxesRunTime.boxToDouble(sum.elem)
                })))));
        } else
        {
            g.setColor(Color.red);
            g.draw(theShape());
        }
    }

    public PieChartShape()
    {
        org.graphstream.ui.j2dviewer.renderer.shape.Area.class.$init$(this);
        FillableMulticolored.class.$init$(this);
        Strokable.class.$init$(this);
        Shadowable.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.HasSkel.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.$init$(this);
        org.graphstream.ui.util.AttributeUtils.class.$init$(this);
        Object _tmp = null;
        theValues = null;
        Object _tmp1 = null;
        valuesRef = null;
    }

    private final java.awt.geom.Ellipse2D.Double theShape = new java.awt.geom.Ellipse2D.Double();
    private double theValues[];
    private Object valuesRef;
    private String text;
    private ShapeDecor theDecor;
    private ConnectorSkeleton skel;
    private ShapePaint shadowPaint;
    private final Point2 theShadowWidth;
    private final Point2 theShadowOff;
    private Color strokeColor;
    private ShapeStroke theStroke;
    private double theStrokeWidth;
    private Color fillColors[];
    private final Point2 theCenter;
    private final Point2 theSize;
    private boolean fit;
}
