// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteShape.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Path2D;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector2;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton$;
import org.graphstream.ui.j2dviewer.renderer.shape.Decorable;
import org.graphstream.ui.j2dviewer.renderer.shape.Shape;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.CubicCurve$;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple3;
import scala.collection.immutable.Range;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            FillableLine, StrokableLine, ShadowableLine, Strokable, 
//            ShapeDecor, ShapeStroke, IconAndText

public class SpriteFlowShape
    implements Shape, FillableLine, StrokableLine, ShadowableLine, Decorable
{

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

    public void cast(Graphics2D g, java.awt.Shape shape)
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

    public void stroke(Graphics2D g, java.awt.Shape shape)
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

    public void fill(Graphics2D g, double width, double dynColor, java.awt.Shape shape)
    {
        FillableLine.class.fill(this, g, width, dynColor, shape);
    }

    public void fill(Graphics2D g, double width, java.awt.Shape shape)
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

    public double theSize()
    {
        return theSize;
    }

    public void theSize_$eq(double x$1)
    {
        theSize = x$1;
    }

    public double along()
    {
        return along;
    }

    public void along_$eq(double x$1)
    {
        along = x$1;
    }

    public double offset()
    {
        return offset;
    }

    public void offset_$eq(double x$1)
    {
        offset = x$1;
    }

    public ConnectorSkeleton connectorSkel()
    {
        return connectorSkel;
    }

    public void connectorSkel_$eq(ConnectorSkeleton x$1)
    {
        connectorSkel = x$1;
    }

    public GeneralPath theShape()
    {
        return theShape;
    }

    public void theShape_$eq(GeneralPath x$1)
    {
        theShape = x$1;
    }

    public boolean reverse()
    {
        return reverse;
    }

    public void reverse_$eq(boolean x$1)
    {
        reverse = x$1;
    }

    public void configureForGroup(Backend bck, Style style, Camera camera)
    {
        theSize_$eq(camera.metrics().lengthToGu(style.getSize(), 0));
        this;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteorientation;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteorientation1 = style.getSpriteOrientation();
        spriteorientation1;
        spriteorientation1;
        spriteorientation = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.FROM;
        JVM INSTR ifnonnull 39;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(spriteorientation == null) goto _L4; else goto _L3
_L2:
        spriteorientation;
        equals();
        JVM INSTR ifeq 51;
           goto _L4 _L3
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        reverse_$eq();
        configureFillableLineForGroup(bck, style, camera, theSize());
        configureStrokableForGroup(style, camera);
        configureShadowableLineForGroup(style, camera);
        configureDecorableForGroup(style, camera);
        return;
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        GraphicSprite sprite = (GraphicSprite)element;
        if(sprite.isAttachedToEdge())
        {
            GraphicEdge edge = sprite.getEdgeAttachment();
            configureFillableLineForElement(element.getStyle(), camera, element);
            configureDecorableForElement(bck, camera, element, skel);
            if(element.hasAttribute("ui.size"))
                theSize_$eq(camera.metrics().lengthToGu(StyleConstants.convertValue(element.getAttribute("ui.size"))));
            along_$eq(element.getX());
            offset_$eq(camera.metrics().lengthToGu(element.getY(), sprite.getUnits()));
            connectorSkel_$eq((ConnectorSkeleton)edge.getAttribute(Skeleton$.MODULE$.attributeName()));
        } else
        {
            Object _tmp = null;
            connectorSkel_$eq(null);
        }
    }

    public void make(Backend bck, Camera camera)
    {
        make(bck.graphics2D(), camera, 0.0D, 0.0D);
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        make(bck.graphics2D(), camera, theShadowOff().x, theShadowOff().y);
    }

    public void make(Graphics2D g, Camera camera, double shx, double shy)
    {
        if(connectorSkel() != null)
            if(connectorSkel().isCurve())
            {
                Point3 P0 = reverse() ? connectorSkel().apply(3) : connectorSkel().apply(0);
                Point3 P1 = reverse() ? connectorSkel().apply(2) : connectorSkel().apply(1);
                Point3 P2 = reverse() ? connectorSkel().apply(1) : connectorSkel().apply(2);
                Point3 P3 = reverse() ? connectorSkel().apply(0) : connectorSkel().apply(3);
                double inc = 0.01D;
                double t = 0.0D;
                Vector2 dir = new Vector2(P3.x - P0.x, P3.y - P0.y);
                Vector2 per = new Vector2(dir.y() + shx, -dir.x() + shy);
                per.normalize();
                per.scalarMult(offset());
                theShape().reset();
                theShape().moveTo(P0.x + per.x(), P0.y + per.y());
                for(; t <= along(); t += inc)
                    theShape().lineTo(CubicCurve$.MODULE$.eval(P0.x + per.x(), P1.x + per.x(), P2.x + per.x(), P3.x + per.x(), t), CubicCurve$.MODULE$.eval(P0.y + per.y(), P1.y + per.y(), P2.y + per.y(), P3.y + per.y(), t));

            } else
            if(connectorSkel().isPoly())
            {
                Point3 P0 = reverse() ? connectorSkel().to() : connectorSkel().from();
                Point3 P1 = reverse() ? connectorSkel().from() : connectorSkel().to();
                double a = reverse() ? (double)1 - along() : along();
                Tuple3 tuple3_1 = connectorSkel().wichSegment(a);
                if(tuple3_1 != null)
                {
                    int i = BoxesRunTime.unboxToInt(tuple3_1._1());
                    double sum = BoxesRunTime.unboxToDouble(tuple3_1._2());
                    double ps = BoxesRunTime.unboxToDouble(tuple3_1._3());
                    Tuple3 tuple3_2 = new Tuple3(BoxesRunTime.boxToInteger(i), BoxesRunTime.boxToDouble(sum), BoxesRunTime.boxToDouble(ps));
                    Tuple3 tuple3 = tuple3_2;
                    int i = BoxesRunTime.unboxToInt(tuple3._1());
                    double sum = BoxesRunTime.unboxToDouble(tuple3._2());
                    double ps = BoxesRunTime.unboxToDouble(tuple3._3());
                    Vector2 dir = new Vector2(P1.x - P0.x, P1.y - P0.y);
                    Vector2 per = new Vector2(dir.y() + shx, -dir.x() + shy);
                    per.normalize();
                    per.scalarMult(offset());
                    theShape().reset();
                    if(reverse())
                    {
                        int n = connectorSkel().size();
                        sum = connectorSkel().length() - sum;
                        ps = (double)1 - ps;
                        theShape().moveTo(P1.x + per.x(), P1.y + per.y());
                        RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(n - 2), i).by(-1).foreach$mVc$sp(new Serializable(per) {

                            public final void apply(int j)
                            {
                                apply$mcVI$sp(j);
                            }

                            public void apply$mcVI$sp(int j)
                            {
                                $outer.theShape().lineTo($outer.connectorSkel().apply(j).x + per$1.x(), $outer.connectorSkel().apply(j).y + per$1.y());
                            }

                            public final volatile Object apply(Object v1)
                            {
                                apply(BoxesRunTime.unboxToInt(v1));
                                return BoxedUnit.UNIT;
                            }

                            public static final long serialVersionUID = 0L;
                            private final SpriteFlowShape $outer;
                            private final Vector2 per$1;

            public 
            {
                if(SpriteFlowShape.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SpriteFlowShape.this;
                    this.per$1 = per$1;
                    super();
                    return;
                }
            }
                        }
);
                        Point3 PX = connectorSkel().pointOnShape(along());
                        theShape().lineTo(PX.x + per.x(), PX.y + per.y());
                    } else
                    {
                        theShape().moveTo(P0.x + per.x(), P0.y + per.y());
                        RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(1), i).foreach$mVc$sp(new Serializable(per) {

                            public final void apply(int j)
                            {
                                apply$mcVI$sp(j);
                            }

                            public void apply$mcVI$sp(int j)
                            {
                                $outer.theShape().lineTo($outer.connectorSkel().apply(j).x + per$1.x(), $outer.connectorSkel().apply(j).y + per$1.y());
                            }

                            public final volatile Object apply(Object v1)
                            {
                                apply(BoxesRunTime.unboxToInt(v1));
                                return BoxedUnit.UNIT;
                            }

                            public static final long serialVersionUID = 0L;
                            private final SpriteFlowShape $outer;
                            private final Vector2 per$1;

            public 
            {
                if(SpriteFlowShape.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SpriteFlowShape.this;
                    this.per$1 = per$1;
                    super();
                    return;
                }
            }
                        }
);
                        Point3 PX = connectorSkel().pointOnShape(along());
                        theShape().lineTo(PX.x + per.x(), PX.y + per.y());
                    }
                } else
                {
                    throw new MatchError(tuple3_1);
                }
            } else
            {
                Point3 P0 = reverse() ? connectorSkel().to() : connectorSkel().from();
                Point3 P1 = reverse() ? connectorSkel().from() : connectorSkel().to();
                Vector2 dir = new Vector2(P1.x - P0.x, P1.y - P0.y);
                Vector2 per = new Vector2(dir.y() + shx, -dir.x() + shy);
                per.normalize();
                per.scalarMult(offset());
                dir.scalarMult(along());
                theShape().reset();
                theShape().moveTo(P0.x + per.x(), P0.y + per.y());
                theShape().lineTo(P0.x + dir.x() + per.x(), P0.y + dir.y() + per.y());
            }
    }

    public void renderShadow(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        if(connectorSkel() != null)
        {
            makeShadow(bck, camera);
            cast(bck.graphics2D(), theShape());
        }
    }

    public void render(Backend bck, Camera camera, GraphicElement element, Skeleton skel)
    {
        if(connectorSkel() != null)
        {
            Graphics2D g = bck.graphics2D();
            make(bck, camera);
            stroke(g, theShape());
            fill(g, theSize(), theShape());
            decorConnector(bck, camera, skel.iconAndText(), element, theShape());
        }
    }

    public SpriteFlowShape()
    {
        FillableLine.class.$init$(this);
        Strokable.class.$init$(this);
        StrokableLine.class.$init$(this);
        ShadowableLine.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.HasSkel.class.$init$(this);
        org.graphstream.ui.j2dviewer.renderer.shape.Decorable.class.$init$(this);
        theSize = 0.0D;
        along = 0.0D;
        offset = 0.0D;
        Object _tmp = null;
        connectorSkel = null;
        theShape = new GeneralPath();
        reverse = false;
    }

    private double theSize;
    private double along;
    private double offset;
    private ConnectorSkeleton connectorSkel;
    private GeneralPath theShape;
    private boolean reverse;
    private String text;
    private ShapeDecor theDecor;
    private ConnectorSkeleton skel;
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
}
