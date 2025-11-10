// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.geom.Path2D;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.Area;
import org.graphstream.ui.util.AttributeUtils;
import scala.*;
import scala.collection.immutable.Range;
import scala.collection.mutable.ArrayOps;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            PolygonalShape, Shadowable

public class PolygonShape extends PolygonalShape
    implements AttributeUtils
{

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

    public Point3[] theValues()
    {
        return theValues;
    }

    public void theValues_$eq(Point3 x$1[])
    {
        theValues = x$1;
    }

    public Point3 minPoint()
    {
        return minPoint;
    }

    public void minPoint_$eq(Point3 x$1)
    {
        minPoint = x$1;
    }

    public Point3 maxPoint()
    {
        return maxPoint;
    }

    public void maxPoint_$eq(Point3 x$1)
    {
        maxPoint = x$1;
    }

    public Object valuesRef()
    {
        return valuesRef;
    }

    public void valuesRef_$eq(Object x$1)
    {
        valuesRef = x$1;
    }

    public void configureForElement(Backend bck, GraphicElement element, Skeleton skel, Camera camera)
    {
        AreaShape.class.configureForElement(this, bck, element, skel, camera);
        if(element.hasAttribute("ui.points"))
        {
            Object oldRef = valuesRef();
            valuesRef_$eq(element.getAttribute("ui.points"));
            Object _tmp = null;
            if(theValues() == null || oldRef != valuesRef())
            {
                theValues_$eq(getPoints(valuesRef()));
                if(skel instanceof AreaSkeleton)
                {
                    Tuple2 tuple2_1 = boundingBoxOfPoints(theValues());
                    if(tuple2_1 != null)
                    {
                        Point3 min = (Point3)tuple2_1._1();
                        Point3 max = (Point3)tuple2_1._2();
                        Tuple2 tuple2_2 = new Tuple2(min, max);
                        Tuple2 tuple2 = tuple2_2;
                        Point3 min = (Point3)tuple2._1();
                        Point3 max = (Point3)tuple2._2();
                        minPoint_$eq(min);
                        maxPoint_$eq(max);
                    } else
                    {
                        throw new MatchError(tuple2_1);
                    }
                }
            }
            AreaSkeleton ninfo = (AreaSkeleton)skel;
            ninfo.theSize().set(maxPoint().x - minPoint().x, maxPoint().y - minPoint().y);
            theSize().copy(ninfo.theSize());
        }
    }

    public void make(Backend bck, Camera camera)
    {
        double x = theCenter().x;
        double y = theCenter().y;
        int n = Predef$.MODULE$.refArrayOps((Object[])theValues()).size();
        theShape().reset();
        if(n > 0)
        {
            theShape().moveTo(x + theValues()[0].x, y + theValues()[0].y);
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(1), n).foreach$mVc$sp(new Serializable(x, y) {

                public final void apply(int i)
                {
                    apply$mcVI$sp(i);
                }

                public void apply$mcVI$sp(int i)
                {
                    $outer.theShape().lineTo(x$2 + $outer.theValues()[i].x, y$1 + $outer.theValues()[i].y);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PolygonShape $outer;
                private final double x$2;
                private final double y$1;

            public 
            {
                if(PolygonShape.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PolygonShape.this;
                    this.x$2 = x$2;
                    this.y$1 = y$1;
                    super();
                    return;
                }
            }
            }
);
            theShape().closePath();
        }
    }

    public void makeShadow(Backend bck, Camera camera)
    {
        int n = Predef$.MODULE$.refArrayOps((Object[])theValues()).size();
        double x = theCenter().x + theShadowOff().x;
        double y = theCenter().y + theShadowOff().y;
        theShape().reset();
        if(n > 0)
        {
            theShape().moveTo(x + theValues()[0].x, y + theValues()[0].y);
            RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(1), n).foreach$mVc$sp(new Serializable(x, y) {

                public final void apply(int i)
                {
                    apply$mcVI$sp(i);
                }

                public void apply$mcVI$sp(int i)
                {
                    $outer.theShape().lineTo(x$3 + $outer.theValues()[i].x, y$2 + $outer.theValues()[i].y);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final PolygonShape $outer;
                private final double x$3;
                private final double y$2;

            public 
            {
                if(PolygonShape.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PolygonShape.this;
                    this.x$3 = x$3;
                    this.y$2 = y$2;
                    super();
                    return;
                }
            }
            }
);
            theShape().closePath();
        }
    }

    public PolygonShape()
    {
        org.graphstream.ui.util.AttributeUtils.class.$init$(this);
        Object _tmp = null;
        theValues = null;
        Object _tmp1 = null;
        minPoint = null;
        Object _tmp2 = null;
        maxPoint = null;
        Object _tmp3 = null;
        valuesRef = null;
    }

    private Point3 theValues[];
    private Point3 minPoint;
    private Point3 maxPoint;
    private Object valuesRef;
}
