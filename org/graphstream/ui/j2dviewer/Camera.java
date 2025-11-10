// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Camera.scala

package org.graphstream.ui.j2dviewer;

import java.util.ArrayList;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.graphicGraph.GraphicEdge;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.graphicGraph.GraphicNode;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.j2dviewer.renderer.AreaSkeleton;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.j2dviewer.renderer.Skeleton$;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Predef$;
import scala.Serializable;
import scala.collection.Iterable;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.StringBuilder;
import scala.math.package$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.ObjectRef;

// Referenced classes of package org.graphstream.ui.j2dviewer:
//            Backend

public class Camera
    implements org.graphstream.ui.view.Camera
{

    public GraphicGraph graph()
    {
        return graph;
    }

    public GraphMetrics metrics()
    {
        return metrics;
    }

    public boolean autoFit()
    {
        return autoFit;
    }

    public void autoFit_$eq(boolean x$1)
    {
        autoFit = x$1;
    }

    public Point3 center()
    {
        return center;
    }

    public double zoom()
    {
        return zoom;
    }

    public void zoom_$eq(double x$1)
    {
        zoom = x$1;
    }

    public double rotation()
    {
        return rotation;
    }

    public void rotation_$eq(double x$1)
    {
        rotation = x$1;
    }

    public Values padding()
    {
        return padding;
    }

    public void padding_$eq(Values x$1)
    {
        padding = x$1;
    }

    public Backend bck()
    {
        return bck;
    }

    public void bck_$eq(Backend x$1)
    {
        bck = x$1;
    }

    public HashSet nodeInvisible()
    {
        return nodeInvisible;
    }

    public double[] gviewport()
    {
        return gviewport;
    }

    public void gviewport_$eq(double x$1[])
    {
        gviewport = x$1;
    }

    public GraphMetrics getMetrics()
    {
        return metrics();
    }

    public Point3 viewCenter()
    {
        return center();
    }

    public Point3 getViewCenter()
    {
        return viewCenter();
    }

    public double viewPercent()
    {
        return zoom();
    }

    public double getViewPercent()
    {
        return viewPercent();
    }

    public double viewRotation()
    {
        return rotation();
    }

    public double getViewRotation()
    {
        return viewRotation();
    }

    public double getGraphDimension()
    {
        return metrics().getDiagonal();
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder((new StringOps(Predef$.MODULE$.augmentString("Camera :%n"))).format(Nil$.MODULE$));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    autoFit  = %b%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToBoolean(autoFit())
        })))));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    center   = %s%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            center()
        })))));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    rotation = %f%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToDouble(rotation())
        })))));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    zoom     = %f%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToDouble(zoom())
        })))));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    padding  = %s%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            padding()
        })))));
        builder.append((new StringOps(Predef$.MODULE$.augmentString("    metrics  = %s%n"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            metrics()
        })))));
        return builder.toString();
    }

    public boolean isVisible(GraphicElement element)
    {
        if(!autoFit()) goto _L2; else goto _L1
_L1:
        if(element.hidden) goto _L4; else goto _L3
_L3:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode1 = element.style.getVisibilityMode();
        visibilitymode1;
        visibilitymode1;
        visibilitymode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.HIDDEN;
        JVM INSTR ifnonnull 37;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(visibilitymode == null) goto _L4; else goto _L7
_L6:
        visibilitymode;
        equals();
        JVM INSTR ifeq 48;
           goto _L4 _L7
_L4:
        false;
          goto _L8
_L7:
        true;
          goto _L8
_L2:
        if(!styleVisible(element)) goto _L10; else goto _L9
_L9:
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type = element.getSelectorType();
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type1;
        type1 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE != null)
            break MISSING_BLOCK_LABEL_84;
        JVM INSTR pop ;
        if(type1 != null)
            break MISSING_BLOCK_LABEL_116;
        break MISSING_BLOCK_LABEL_92;
        type1;
        equals();
        JVM INSTR ifeq 116;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_92;
_L12:
        break MISSING_BLOCK_LABEL_116;
        boolean flag;
        flag = !nodeInvisible().contains(element.getId());
        break MISSING_BLOCK_LABEL_199;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type2;
        type2 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE != null)
            break MISSING_BLOCK_LABEL_135;
        JVM INSTR pop ;
        if(type2 != null)
            break MISSING_BLOCK_LABEL_156;
        break MISSING_BLOCK_LABEL_143;
        type2;
        equals();
        JVM INSTR ifeq 156;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_143;
_L14:
        break MISSING_BLOCK_LABEL_156;
        flag = isEdgeVisible((GraphicEdge)element);
        break MISSING_BLOCK_LABEL_199;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE;
        org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type3;
        type3 = type;
        if(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE != null)
            break MISSING_BLOCK_LABEL_175;
        JVM INSTR pop ;
        if(type3 != null)
            break MISSING_BLOCK_LABEL_196;
        break MISSING_BLOCK_LABEL_183;
        type3;
        equals();
        JVM INSTR ifeq 196;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_183;
_L16:
        break MISSING_BLOCK_LABEL_196;
        flag = isSpriteVisible((GraphicSprite)element);
        break MISSING_BLOCK_LABEL_199;
        flag = false;
        flag;
          goto _L8
_L10:
        false;
_L8:
        return;
    }

    public Point3 transformPxToGu(double x, double y)
    {
        return bck().inverseTransform(x, y, 0.0D);
    }

    public Point3 transformGuToPx(double x, double y, double z)
    {
        return bck().transform(x, y, 0.0D);
    }

    public GraphicElement findNodeOrSpriteAt(GraphicGraph graph, double x, double y)
    {
        Object _tmp = null;
        ObjectRef ge = new ObjectRef(null);
        JavaConversions$.MODULE$.iterableAsScalaIterable(graph.getEachNode()).foreach(new Serializable(x, y, ge) {

            public final void apply(Node n)
            {
                GraphicNode node = (GraphicNode)n;
                if($outer.nodeContains(node, x$1, y$1))
                    ge$1.elem = node;
            }

            public final volatile Object apply(Object v1)
            {
                apply((Node)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Camera $outer;
            private final double x$1;
            private final double y$1;
            private final ObjectRef ge$1;

            public 
            {
                if(Camera.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Camera.this;
                    this.x$1 = x$1;
                    this.y$1 = y$1;
                    this.ge$1 = ge$1;
                    super();
                    return;
                }
            }
        }
);
        JavaConversions$.MODULE$.iterableAsScalaIterable(graph.spriteSet()).foreach(new Serializable(x, y, ge) {

            public final void apply(GraphicSprite sprite)
            {
                if($outer.spriteContains(sprite, x$1, y$1))
                    ge$1.elem = sprite;
            }

            public final volatile Object apply(Object v1)
            {
                apply((GraphicSprite)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Camera $outer;
            private final double x$1;
            private final double y$1;
            private final ObjectRef ge$1;

            public 
            {
                if(Camera.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Camera.this;
                    this.x$1 = x$1;
                    this.y$1 = y$1;
                    this.ge$1 = ge$1;
                    super();
                    return;
                }
            }
        }
);
        return (GraphicElement)ge.elem;
    }

    public ArrayList allNodesOrSpritesIn(GraphicGraph graph, double x1, double y1, double x2, 
            double y2)
    {
        ArrayList elts = new ArrayList();
        JavaConversions$.MODULE$.iterableAsScalaIterable(graph.getEachNode()).foreach(new Serializable(x1, y1, x2, y2, elts) {

            public final Object apply(Node node)
            {
                return $outer.isNodeIn((GraphicNode)node, x1$1, y1$1, x2$1, y2$1) ? BoxesRunTime.boxToBoolean(elts$1.add((GraphicNode)node)) : BoxedUnit.UNIT;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Camera $outer;
            private final double x1$1;
            private final double y1$1;
            private final double x2$1;
            private final double y2$1;
            private final ArrayList elts$1;

            public 
            {
                if(Camera.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Camera.this;
                    this.x1$1 = x1$1;
                    this.y1$1 = y1$1;
                    this.x2$1 = x2$1;
                    this.y2$1 = y2$1;
                    this.elts$1 = elts$1;
                    super();
                    return;
                }
            }
        }
);
        JavaConversions$.MODULE$.iterableAsScalaIterable(graph.spriteSet()).foreach(new Serializable(x1, y1, x2, y2, elts) {

            public final Object apply(GraphicSprite sprite)
            {
                return $outer.isSpriteIn(sprite, x1$1, y1$1, x2$1, y2$1) ? BoxesRunTime.boxToBoolean(elts$1.add(sprite)) : BoxedUnit.UNIT;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((GraphicSprite)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Camera $outer;
            private final double x1$1;
            private final double y1$1;
            private final double x2$1;
            private final double y2$1;
            private final ArrayList elts$1;

            public 
            {
                if(Camera.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Camera.this;
                    this.x1$1 = x1$1;
                    this.y1$1 = y1$1;
                    this.x2$1 = x2$1;
                    this.y2$1 = y2$1;
                    this.elts$1 = elts$1;
                    super();
                    return;
                }
            }
        }
);
        return elts;
    }

    public Point3 getSpritePosition(GraphicSprite sprite, Point3 pos, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        return sprite.isAttachedToNode() ? getSpritePositionNode(sprite, pos, units) : sprite.isAttachedToEdge() ? getSpritePositionEdge(sprite, pos, units) : getSpritePositionFree(sprite, pos, units);
    }

    public double[] graphViewport()
    {
        return gviewport();
    }

    public void setBackend(Backend backend)
    {
        bck_$eq(backend);
    }

    public void setGraphViewport(double minx, double miny, double maxx, double maxy)
    {
        gviewport_$eq(new double[] {
            minx, miny, maxx, maxy
        });
    }

    public void removeGraphViewport()
    {
        Object _tmp = null;
        gviewport_$eq(null);
    }

    public void resetView()
    {
        setAutoFitView(true);
        setViewRotation(0.0D);
    }

    public void pushView(GraphicGraph graph)
    {
        bck().pushTransform();
        setPadding(graph);
        if(autoFit())
            autoFitView();
        else
            userView();
        checkVisibility(graph);
    }

    public void popView()
    {
        bck().popTransform();
    }

    public void autoFitView()
    {
        double sx = 0.0D;
        double sy = 0.0D;
        double tx = 0.0D;
        double ty = 0.0D;
        double padXgu = paddingXgu() * (double)2;
        double padYgu = paddingYgu() * (double)2;
        double padXpx = paddingXpx() * (double)2;
        double padYpx = paddingYpx() * (double)2;
        if(padXpx > metrics().viewport[2])
            padXpx = metrics().viewport[2] / 10D;
        if(padYpx > metrics().viewport[3])
            padYpx = metrics().viewport[3] / 10D;
        sx = (metrics().viewport[2] - padXpx) / (metrics().size.data[0] + padXgu);
        sy = (metrics().viewport[3] - padYpx) / (metrics().size.data[1] + padYgu);
        tx = metrics().lo.x + metrics().size.data[0] / (double)2;
        ty = metrics().lo.y + metrics().size.data[1] / (double)2;
        if(sx > sy)
            sx = sy;
        else
            sy = sx;
        bck().beginTransform();
        bck().setIdentity();
        bck().translate(metrics().viewport[2] / (double)2, metrics().viewport[3] / (double)2, 0.0D);
        if(rotation() != (double)0)
            bck().rotate(rotation() / (180D / package$.MODULE$.Pi()), 0.0D, 0.0D, 1.0D);
        bck().scale(sx, -sy, 0.0D);
        bck().translate(-tx, -ty, 0.0D);
        bck().endTransform();
        zoom_$eq(1.0D);
        center().set(tx, ty, 0.0D);
        metrics().ratioPx2Gu = sx;
        metrics().loVisible.copy(metrics().lo);
        metrics().hiVisible.copy(metrics().hi);
    }

    public void userView()
    {
        double sx = 0.0D;
        double sy = 0.0D;
        double tx = 0.0D;
        double ty = 0.0D;
        double padXgu = paddingXgu() * (double)2;
        double padYgu = paddingYgu() * (double)2;
        double padXpx = paddingXpx() * (double)2;
        double padYpx = paddingYpx() * (double)2;
        double gw = gviewport() == null ? metrics().size.data[0] : gviewport()[2] - gviewport()[0];
        double gh = gviewport() == null ? metrics().size.data[1] : gviewport()[3] - gviewport()[1];
        if(padXpx > metrics().viewport[2])
            padXpx = metrics().viewport[2] / 10D;
        if(padYpx > metrics().viewport[3])
            padYpx = metrics().viewport[3] / 10D;
        sx = (metrics().viewport[2] - padXpx) / ((gw + padXgu) * zoom());
        sy = (metrics().viewport[3] - padYpx) / ((gh + padYgu) * zoom());
        tx = center().x;
        ty = center().y;
        if(sx > sy)
            sx = sy;
        else
            sy = sx;
        bck().beginTransform();
        bck().setIdentity();
        bck().translate(metrics().viewport[2] / (double)2, metrics().viewport[3] / (double)2, 0.0D);
        if(rotation() != (double)0)
            bck().rotate(rotation() / (180D / package$.MODULE$.Pi()), 0.0D, 0.0D, 1.0D);
        bck().scale(sx, -sy, 0.0D);
        bck().translate(-tx, -ty, 0.0D);
        bck().endTransform();
        metrics().ratioPx2Gu = sx;
        double w2 = metrics().viewport[2] / sx / 2D;
        double h2 = metrics().viewport[3] / sx / 2D;
        metrics().loVisible.set(center().x - w2, center().y - h2);
        metrics().hiVisible.set(center().x + w2, center().y + h2);
    }

    public void setAutoFitView(boolean on)
    {
        if(autoFit() && !on)
        {
            zoom_$eq(1.0D);
            center().set(metrics().lo.x + metrics().size.data[0] / (double)2, metrics().lo.y + metrics().size.data[1] / (double)2, 0.0D);
        }
        autoFit_$eq(on);
    }

    public void setViewCenter(double x, double y, double z)
    {
        setAutoFitView(false);
        center().set(x, y, z);
        graph().graphChanged = true;
    }

    public void viewPercent_$eq(double z)
    {
        zoom_$eq(z);
        graph().graphChanged = true;
    }

    public void setViewPercent(double z)
    {
        setAutoFitView(false);
        zoom_$eq(z);
        graph().graphChanged = true;
    }

    public void viewRotation_$eq(double angle)
    {
        rotation_$eq(angle);
        graph().graphChanged = true;
    }

    public void setViewRotation(double angle)
    {
        rotation_$eq(angle);
        graph().graphChanged = true;
    }

    public void setViewport(double x, double y, double viewportWidth, double viewportHeight)
    {
        metrics().setViewport(x, y, viewportWidth, viewportHeight);
    }

    public void setBounds(double minx, double miny, double minz, double maxx, double maxy, double maxz)
    {
        metrics().setBounds(minx, miny, minz, maxx, maxy, maxz);
    }

    public void setBounds(GraphicGraph graph)
    {
        setBounds(graph.getMinPos().x, graph.getMinPos().y, 0.0D, graph.getMaxPos().x, graph.getMaxPos().y, 0.0D);
    }

    public void setPadding(GraphicGraph graph)
    {
        padding().copy(graph.getStyle().getPadding());
    }

    public void checkVisibility(GraphicGraph graph)
    {
        nodeInvisible().clear();
        if(!autoFit())
        {
            double X = metrics().viewport[0];
            double Y = metrics().viewport[1];
            double W = metrics().viewport[2];
            double H = metrics().viewport[3];
            JavaConversions$.MODULE$.iterableAsScalaIterable(graph.getEachNode()).foreach(new Serializable(X, Y, W, H) {

                public final Object apply(Node node)
                {
                    GraphicNode n = (GraphicNode)node;
                    boolean visible = $outer.isNodeIn(n, X$1, Y$1, X$1 + W$1, Y$1 + H$1) && !n.hidden && n.positionned;
                    return visible ? BoxedUnit.UNIT : $outer.nodeInvisible().$plus$eq(node.getId());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Camera $outer;
                private final double X$1;
                private final double Y$1;
                private final double W$1;
                private final double H$1;

            public 
            {
                if(Camera.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Camera.this;
                    this.X$1 = X$1;
                    this.Y$1 = Y$1;
                    this.W$1 = W$1;
                    this.H$1 = H$1;
                    super();
                    return;
                }
            }
            }
);
        }
    }

    public double paddingXgu()
    {
        padding().units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
        if(padding().units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units == null) goto _L4; else goto _L3
_L2:
        units;
        equals();
        JVM INSTR ifeq 52;
           goto _L4 _L3
_L4:
        if(padding().size() <= 0) goto _L3; else goto _L5
_L5:
        padding().get(0);
          goto _L6
_L3:
        0.0D;
_L6:
        return;
    }

    public double paddingYgu()
    {
        padding().units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
        if(padding().units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units == null) goto _L4; else goto _L3
_L2:
        units;
        equals();
        JVM INSTR ifeq 52;
           goto _L4 _L3
_L4:
        if(padding().size() <= 1) goto _L3; else goto _L5
_L5:
        padding().get(1);
          goto _L6
_L3:
        paddingXgu();
_L6:
        return;
    }

    public double paddingXpx()
    {
        padding().units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(padding().units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units == null) goto _L4; else goto _L3
_L2:
        units;
        equals();
        JVM INSTR ifeq 52;
           goto _L4 _L3
_L4:
        if(padding().size() <= 0) goto _L3; else goto _L5
_L5:
        padding().get(0);
          goto _L6
_L3:
        0.0D;
_L6:
        return;
    }

    public double paddingYpx()
    {
        padding().units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(padding().units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units == null) goto _L4; else goto _L3
_L2:
        units;
        equals();
        JVM INSTR ifeq 52;
           goto _L4 _L3
_L4:
        if(padding().size() <= 1) goto _L3; else goto _L5
_L5:
        padding().get(1);
          goto _L6
_L3:
        paddingXpx();
_L6:
        return;
    }

    public boolean isSpriteVisible(GraphicSprite sprite)
    {
        return isSpriteIn(sprite, 0.0D, 0.0D, metrics().viewport[2], metrics().viewport[3]);
    }

    public boolean isEdgeVisible(GraphicEdge edge)
    {
        if(!((GraphicNode)edge.getNode0()).positionned || !((GraphicNode)edge.getNode1()).positionned) goto _L2; else goto _L1
_L1:
        if(!edge.hidden) goto _L4; else goto _L3
_L3:
        false;
          goto _L5
_L4:
        boolean node0Invis;
        boolean node1Invis;
        node0Invis = nodeInvisible().contains(edge.getNode0().getId());
        node1Invis = nodeInvisible().contains(edge.getNode1().getId());
        !node0Invis || !node1Invis;
          goto _L5
_L2:
        false;
_L5:
        return;
    }

    public boolean isNodeIn(GraphicNode node, double X1, double Y1, double X2, 
            double Y2)
    {
        Values size = getNodeOrSpriteSize(node);
        double w2 = metrics().lengthToPx(size, 0) / (double)2;
        double h2 = size.size() <= 1 ? w2 : metrics().lengthToPx(size, 1) / (double)2;
        Point3 src = new Point3(node.getX(), node.getY(), 0.0D);
        bck().transform(src);
        double x1 = src.x - w2;
        double x2 = src.x + w2;
        double y1 = src.y - h2;
        double y2 = src.y + h2;
        return x2 >= X1 ? y2 >= Y1 ? x1 <= X2 ? y1 <= Y2 : false : false : false;
    }

    public boolean isSpriteIn(GraphicSprite sprite, double X1, double Y1, double X2, 
            double Y2)
    {
        if(!sprite.isAttachedToNode() || !nodeInvisible().contains(sprite.getNodeAttachment().getId())) goto _L2; else goto _L1
_L1:
        false;
          goto _L3
_L2:
        if(!sprite.isAttachedToEdge() || isEdgeVisible(sprite.getEdgeAttachment())) goto _L5; else goto _L4
_L4:
        false;
          goto _L3
_L5:
        double x1;
        double x2;
        double y1;
        double y2;
        Values size = sprite.getStyle().getSize();
        double w2 = metrics().lengthToPx(size, 0) / (double)2;
        double h2 = size.size() <= 1 ? w2 : metrics().lengthToPx(size, 1) / (double)2;
        Point3 src = spritePositionPx(sprite);
        x1 = src.x - w2;
        x2 = src.x + w2;
        y1 = src.y - h2;
        y2 = src.y + h2;
        x2 >= X1 ? y2 >= Y1 ? x1 <= X2 ? y1 <= Y2 : false : false : false;
_L3:
        return;
    }

    public Point3 spritePositionPx(GraphicSprite sprite)
    {
        return getSpritePosition(sprite, new Point3(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
    }

    public boolean nodeContains(GraphicElement elt, double x, double y)
    {
        Values size = getNodeOrSpriteSize(elt);
        double w2 = metrics().lengthToPx(size, 0) / (double)2;
        double h2 = size.size() <= 1 ? w2 : metrics().lengthToPx(size, 1) / (double)2;
        Point3 dst = bck().transform(elt.getX(), elt.getY(), 0.0D);
        double x1 = dst.x - w2;
        double x2 = dst.x + w2;
        double y1 = dst.y - h2;
        double y2 = dst.y + h2;
        return x >= x1 ? y >= y1 ? x <= x2 ? y <= y2 : false : false : false;
    }

    public boolean spriteContains(GraphicElement elt, double x, double y)
    {
        GraphicSprite sprite = (GraphicSprite)elt;
        Values size = getNodeOrSpriteSize(elt);
        double w2 = metrics().lengthToPx(size, 0) / (double)2;
        double h2 = size.size() <= 1 ? w2 : metrics().lengthToPx(size, 1) / (double)2;
        Point3 dst = spritePositionPx(sprite);
        double x1 = dst.x - w2;
        double x2 = dst.x + w2;
        double y1 = dst.y - h2;
        double y2 = dst.y + h2;
        return x >= x1 ? y >= y1 ? x <= x2 ? y <= y2 : false : false : false;
    }

    public Values getNodeOrSpriteSize(GraphicElement elt)
    {
        AreaSkeleton info = (AreaSkeleton)elt.getAttribute(Skeleton$.MODULE$.attributeName());
        return info == null ? elt.getStyle().getSize() : new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
            info.theSize().x, info.theSize().y
        });
    }

    public boolean styleVisible(GraphicElement element)
    {
        Values visibility;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode;
        visibility = element.getStyle().getVisibility();
        visibilitymode = element.getStyle().getVisibilityMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.HIDDEN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode1;
        visibilitymode1 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.HIDDEN != null)
            break MISSING_BLOCK_LABEL_35;
        JVM INSTR pop ;
        if(visibilitymode1 != null)
            break MISSING_BLOCK_LABEL_49;
        break MISSING_BLOCK_LABEL_43;
        visibilitymode1;
        equals();
        JVM INSTR ifeq 49;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_43;
_L2:
        break MISSING_BLOCK_LABEL_49;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.AT_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode2;
        visibilitymode2 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.AT_ZOOM != null)
            break MISSING_BLOCK_LABEL_68;
        JVM INSTR pop ;
        if(visibilitymode2 != null)
            break MISSING_BLOCK_LABEL_99;
        break MISSING_BLOCK_LABEL_76;
        visibilitymode2;
        equals();
        JVM INSTR ifeq 99;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_76;
_L4:
        break MISSING_BLOCK_LABEL_99;
        flag = zoom() == visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.UNDER_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode3;
        visibilitymode3 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.UNDER_ZOOM != null)
            break MISSING_BLOCK_LABEL_118;
        JVM INSTR pop ;
        if(visibilitymode3 != null)
            break MISSING_BLOCK_LABEL_149;
        break MISSING_BLOCK_LABEL_126;
        visibilitymode3;
        equals();
        JVM INSTR ifeq 149;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_126;
_L6:
        break MISSING_BLOCK_LABEL_149;
        flag = zoom() <= visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.OVER_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode4;
        visibilitymode4 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.OVER_ZOOM != null)
            break MISSING_BLOCK_LABEL_168;
        JVM INSTR pop ;
        if(visibilitymode4 != null)
            break MISSING_BLOCK_LABEL_199;
        break MISSING_BLOCK_LABEL_176;
        visibilitymode4;
        equals();
        JVM INSTR ifeq 199;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_176;
_L8:
        break MISSING_BLOCK_LABEL_199;
        flag = zoom() >= visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOM_RANGE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode5;
        visibilitymode5 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOM_RANGE != null)
            break MISSING_BLOCK_LABEL_218;
        JVM INSTR pop ;
        if(visibilitymode5 != null)
            break MISSING_BLOCK_LABEL_274;
        break MISSING_BLOCK_LABEL_226;
        visibilitymode5;
        equals();
        JVM INSTR ifeq 274;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_226;
_L10:
        break MISSING_BLOCK_LABEL_274;
        flag = visibility.size() <= 1 ? true : zoom() >= visibility.get(0) && zoom() <= visibility.get(1);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOMS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visibilitymode6;
        visibilitymode6 = visibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOMS != null)
            break MISSING_BLOCK_LABEL_293;
        JVM INSTR pop ;
        if(visibilitymode6 != null)
            break MISSING_BLOCK_LABEL_331;
        break MISSING_BLOCK_LABEL_301;
        visibilitymode6;
        equals();
        JVM INSTR ifeq 331;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_301;
_L12:
        break MISSING_BLOCK_LABEL_331;
        flag = Predef$.MODULE$.refArrayOps((Object[])org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values()).contains(BoxesRunTime.boxToDouble(visibility.get(0)));
        break MISSING_BLOCK_LABEL_334;
        flag = true;
        return flag;
    }

    public boolean isTextVisible(GraphicElement element)
    {
        Values visibility;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode;
        visibility = element.getStyle().getTextVisibility();
        textvisibilitymode = element.getStyle().getTextVisibilityMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.HIDDEN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode1;
        textvisibilitymode1 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.HIDDEN != null)
            break MISSING_BLOCK_LABEL_35;
        JVM INSTR pop ;
        if(textvisibilitymode1 != null)
            break MISSING_BLOCK_LABEL_49;
        break MISSING_BLOCK_LABEL_43;
        textvisibilitymode1;
        equals();
        JVM INSTR ifeq 49;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_43;
_L2:
        break MISSING_BLOCK_LABEL_49;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.AT_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode2;
        textvisibilitymode2 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.AT_ZOOM != null)
            break MISSING_BLOCK_LABEL_68;
        JVM INSTR pop ;
        if(textvisibilitymode2 != null)
            break MISSING_BLOCK_LABEL_99;
        break MISSING_BLOCK_LABEL_76;
        textvisibilitymode2;
        equals();
        JVM INSTR ifeq 99;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_76;
_L4:
        break MISSING_BLOCK_LABEL_99;
        flag = zoom() == visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.UNDER_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode3;
        textvisibilitymode3 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.UNDER_ZOOM != null)
            break MISSING_BLOCK_LABEL_118;
        JVM INSTR pop ;
        if(textvisibilitymode3 != null)
            break MISSING_BLOCK_LABEL_149;
        break MISSING_BLOCK_LABEL_126;
        textvisibilitymode3;
        equals();
        JVM INSTR ifeq 149;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_126;
_L6:
        break MISSING_BLOCK_LABEL_149;
        flag = zoom() <= visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.OVER_ZOOM;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode4;
        textvisibilitymode4 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.OVER_ZOOM != null)
            break MISSING_BLOCK_LABEL_168;
        JVM INSTR pop ;
        if(textvisibilitymode4 != null)
            break MISSING_BLOCK_LABEL_199;
        break MISSING_BLOCK_LABEL_176;
        textvisibilitymode4;
        equals();
        JVM INSTR ifeq 199;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_176;
_L8:
        break MISSING_BLOCK_LABEL_199;
        flag = zoom() >= visibility.get(0);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOM_RANGE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode5;
        textvisibilitymode5 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOM_RANGE != null)
            break MISSING_BLOCK_LABEL_218;
        JVM INSTR pop ;
        if(textvisibilitymode5 != null)
            break MISSING_BLOCK_LABEL_274;
        break MISSING_BLOCK_LABEL_226;
        textvisibilitymode5;
        equals();
        JVM INSTR ifeq 274;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_226;
_L10:
        break MISSING_BLOCK_LABEL_274;
        flag = visibility.size() <= 1 ? true : zoom() >= visibility.get(0) && zoom() <= visibility.get(1);
        break MISSING_BLOCK_LABEL_334;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOMS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textvisibilitymode6;
        textvisibilitymode6 = textvisibilitymode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOMS != null)
            break MISSING_BLOCK_LABEL_293;
        JVM INSTR pop ;
        if(textvisibilitymode6 != null)
            break MISSING_BLOCK_LABEL_331;
        break MISSING_BLOCK_LABEL_301;
        textvisibilitymode6;
        equals();
        JVM INSTR ifeq 331;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_301;
_L12:
        break MISSING_BLOCK_LABEL_331;
        flag = Predef$.MODULE$.refArrayOps((Object[])org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values()).contains(BoxesRunTime.boxToDouble(visibility.get(0)));
        break MISSING_BLOCK_LABEL_334;
        flag = true;
        return flag;
    }

    public Point3 getNodeOrSpritePositionGU(GraphicElement elt, Point3 pos)
    {
        GraphicElement graphicelement;
label0:
        {
            Point3 p = pos;
            if(p == null)
                p = new Point3();
            graphicelement = elt;
            Point3 point3;
            if(graphicelement instanceof GraphicNode)
            {
                GraphicNode graphicnode = (GraphicNode)graphicelement;
                p.x = graphicnode.getX();
                p.y = graphicnode.getY();
                point3 = p;
            } else
            {
                if(!(graphicelement instanceof GraphicSprite))
                    break label0;
                GraphicSprite graphicsprite = (GraphicSprite)graphicelement;
                point3 = getSpritePosition(graphicsprite, p, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU);
            }
            return point3;
        }
        throw new MatchError(graphicelement);
    }

    public Point3 getSpritePositionFree(GraphicSprite sprite, Point3 position, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        Point3 pos;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units10;
        pos = position;
        if(pos == null)
            pos = new Point3();
        units10 = sprite.getUnits();
        units10;
        units10;
        units1 = units;
        JVM INSTR ifnonnull 37;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(units1 == null) goto _L4; else goto _L3
_L2:
        units1;
        equals();
        JVM INSTR ifeq 69;
           goto _L4 _L3
_L4:
        pos.x = sprite.getX();
        pos.y = sprite.getY();
        BoxedUnit.UNIT;
          goto _L5
_L3:
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units2 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
        if(units != null) goto _L7; else goto _L6
_L6:
        JVM INSTR pop ;
        if(units2 == null) goto _L9; else goto _L8
_L7:
        units2;
        equals();
        JVM INSTR ifeq 156;
           goto _L9 _L8
_L9:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units3;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units11 = sprite.getUnits();
        units11;
        units11;
        units3 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        JVM INSTR ifnonnull 118;
           goto _L10 _L11
_L10:
        JVM INSTR pop ;
        if(units3 == null) goto _L12; else goto _L8
_L11:
        units3;
        equals();
        JVM INSTR ifeq 156;
           goto _L12 _L8
_L12:
        pos.x = sprite.getX();
        pos.y = sprite.getY();
        bck().inverseTransform(pos);
          goto _L5
_L8:
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units4 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(units != null) goto _L14; else goto _L13
_L13:
        JVM INSTR pop ;
        if(units4 == null) goto _L16; else goto _L15
_L14:
        units4;
        equals();
        JVM INSTR ifeq 243;
           goto _L16 _L15
_L16:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units5;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units12 = sprite.getUnits();
        units12;
        units12;
        units5 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
        JVM INSTR ifnonnull 205;
           goto _L17 _L18
_L17:
        JVM INSTR pop ;
        if(units5 == null) goto _L19; else goto _L15
_L18:
        units5;
        equals();
        JVM INSTR ifeq 243;
           goto _L19 _L15
_L19:
        pos.x = sprite.getX();
        pos.y = sprite.getY();
        bck().transform(pos);
          goto _L5
_L15:
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units6;
        units6 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
        if(units != null)
            break MISSING_BLOCK_LABEL_262;
        JVM INSTR pop ;
        if(units6 != null)
            break MISSING_BLOCK_LABEL_367;
        break MISSING_BLOCK_LABEL_270;
        units6;
        equals();
        JVM INSTR ifeq 367;
           goto _L20 _L21
_L20:
        break MISSING_BLOCK_LABEL_270;
_L21:
        break MISSING_BLOCK_LABEL_367;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units7;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units13 = sprite.getUnits();
        units13;
        units13;
        units7 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS;
        JVM INSTR ifnonnull 292;
           goto _L22 _L23
_L22:
        break MISSING_BLOCK_LABEL_283;
_L23:
        break MISSING_BLOCK_LABEL_292;
        JVM INSTR pop ;
        if(units7 != null)
            break MISSING_BLOCK_LABEL_367;
        break MISSING_BLOCK_LABEL_300;
        units7;
        equals();
        JVM INSTR ifeq 367;
           goto _L24 _L25
_L24:
        break MISSING_BLOCK_LABEL_300;
_L25:
        break MISSING_BLOCK_LABEL_367;
        pos.x = metrics().lo.x + (sprite.getX() / 100D) * metrics().graphWidthGU();
        pos.y = metrics().lo.y + (sprite.getY() / 100D) * metrics().graphHeightGU();
        break MISSING_BLOCK_LABEL_470;
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units8;
        units8 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(units != null)
            break MISSING_BLOCK_LABEL_386;
        JVM INSTR pop ;
        if(units8 != null)
            break MISSING_BLOCK_LABEL_477;
        break MISSING_BLOCK_LABEL_394;
        units8;
        equals();
        JVM INSTR ifeq 477;
           goto _L26 _L27
_L26:
        break MISSING_BLOCK_LABEL_394;
_L27:
        break MISSING_BLOCK_LABEL_477;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units9;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units14 = sprite.getUnits();
        units14;
        units14;
        units9 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS;
        JVM INSTR ifnonnull 416;
           goto _L28 _L29
_L28:
        break MISSING_BLOCK_LABEL_407;
_L29:
        break MISSING_BLOCK_LABEL_416;
        JVM INSTR pop ;
        if(units9 != null)
            break MISSING_BLOCK_LABEL_477;
        break MISSING_BLOCK_LABEL_424;
        units9;
        equals();
        JVM INSTR ifeq 477;
           goto _L30 _L31
_L30:
        break MISSING_BLOCK_LABEL_424;
_L31:
        break MISSING_BLOCK_LABEL_477;
        pos.x = (sprite.getX() / 100D) * metrics().viewport[2];
        pos.y = (sprite.getY() / 100D) * metrics().viewport[3];
        BoxedUnit.UNIT;
_L5:
        JVM INSTR pop ;
        return pos;
        throw new RuntimeException((new StringOps(Predef$.MODULE$.augmentString("Unhandled yet sprite positioning convertion %s to %s."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            sprite.getUnits(), units
        })))));
    }

    public Point3 getSpritePositionNode(GraphicSprite sprite, Point3 position, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        Point3 pos;
        pos = position;
        if(pos == null)
            pos = new Point3();
        GraphicNode node = sprite.getNodeAttachment();
        double radius = metrics().lengthToGu(sprite.getX(), sprite.getUnits());
        double z = sprite.getZ() * (package$.MODULE$.Pi() / 180D);
        pos.x = node.x + package$.MODULE$.cos(z) * radius;
        pos.y = node.y + package$.MODULE$.sin(z) * radius;
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units1 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units1 == null) goto _L4; else goto _L3
_L2:
        units1;
        equals();
        JVM INSTR ifeq 140;
           goto _L4 _L3
_L4:
        bck().transform(pos);
          goto _L5
_L3:
        BoxedUnit.UNIT;
_L5:
        JVM INSTR pop ;
        return pos;
    }

    public Point3 getSpritePositionEdge(GraphicSprite sprite, Point3 position, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        Point3 pos;
        pos = position;
        if(pos == null)
            pos = new Point3();
        GraphicEdge edge = sprite.getEdgeAttachment();
        ConnectorSkeleton info = (ConnectorSkeleton)edge.getAttribute(Skeleton$.MODULE$.attributeName());
        if(info != null)
        {
            double o = metrics().lengthToGu(sprite.getY(), sprite.getUnits());
            if(o == (double)0)
            {
                Point3 p = info.pointOnShape(sprite.getX());
                pos.x = p.x;
                pos.y = p.y;
            } else
            {
                Point3 p = info.pointOnShapeAndPerpendicular(sprite.getX(), o);
                pos.x = p.x;
                pos.y = p.y;
            }
        } else
        {
            double x = 0.0D;
            double y = 0.0D;
            double dx = 0.0D;
            double dy = 0.0D;
            double d = sprite.getX();
            double o = metrics().lengthToGu(sprite.getY(), sprite.getUnits());
            x = edge.from.x;
            y = edge.from.y;
            dx = edge.to.x - x;
            dy = edge.to.y - y;
            d = d <= (double)1 ? d : 1.0D;
            d = d >= (double)0 ? d : 0.0D;
            x += dx * d;
            y += dy * d;
            if(o != (double)0)
            {
                d = package$.MODULE$.sqrt(dx * dx + dy * dy);
                dx /= d;
                dy /= d;
                x += -dy * o;
                y += dx * o;
            }
            pos.x = x;
            pos.y = y;
        }
        units;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units1 = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        if(units != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(units1 == null) goto _L4; else goto _L3
_L2:
        units1;
        equals();
        JVM INSTR ifeq 387;
           goto _L4 _L3
_L4:
        bck().transform(pos);
          goto _L5
_L3:
        BoxedUnit.UNIT;
_L5:
        JVM INSTR pop ;
        return pos;
    }

    public Camera(GraphicGraph graph)
    {
        this.graph = graph;
        super();
        autoFit = true;
        zoom = 1.0D;
        rotation = 0.0D;
        padding = new Values(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU, new double[] {
            0.0D, 0.0D, 0.0D
        });
        Object _tmp = null;
        bck = null;
        Object _tmp1 = null;
        gviewport = null;
    }

    private final GraphicGraph graph;
    private final GraphMetrics metrics = new GraphMetrics();
    private boolean autoFit;
    private final Point3 center = new Point3();
    private double zoom;
    private double rotation;
    private Values padding;
    private Backend bck;
    private final HashSet nodeInvisible = new HashSet();
    private double gviewport[];
}
