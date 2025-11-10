// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import org.graphstream.ui.geom.*;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import scala.*;
import scala.math.package$;
import scala.runtime.AbstractFunction4;
import scala.runtime.BoxesRunTime;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapeDecor$, IconAndText

public abstract class ShapeDecor
{
    public static abstract class PxShapeDecor extends ShapeDecor
    {

        public void renderGu2Px(Backend backend, Camera camera, IconAndText iconAndText, double x, double y, 
                double angle, Function4 positionPx)
        {
            Graphics2D g = backend.graphics2D();
            Point3 p = camera.transformGuToPx(x, y, 0.0D);
            AffineTransform Tx = g.getTransform();
            g.setTransform(new AffineTransform());
            p = (Point3)positionPx.apply(backend, p, iconAndText, BoxesRunTime.boxToDouble(angle));
            iconAndText.render(backend, camera, p.x, p.y);
            g.setTransform(Tx);
        }

        public PxShapeDecor()
        {
        }
    }

    public static class LeftShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0 + (x1 - x0) / (double)2;
            double cy = y0 + (y1 - y0) / (double)2;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconAreaPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final LeftShapeDecor $outer;

                public 
                {
                    if(LeftShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = LeftShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            renderGu2Px(backend, camera, iconAndText, x0, y0, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconAlongPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final LeftShapeDecor $outer;

                public 
                {
                    if(LeftShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = LeftShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconAreaPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = (p.x - (iconAndText.width() + (double)2)) + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public Point3 positionTextAndIconAlongPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = p.x + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public LeftShapeDecor()
        {
        }
    }

    public static class EmptyShapeDecor extends ShapeDecor
    {

        public void renderInside(Backend backend1, Camera camera1, IconAndText iconandtext, double d, double d1, 
                double d2, double d3)
        {
        }

        public void renderAlong(Backend backend1, Camera camera1, IconAndText iconandtext, double d, double d1, 
                double d2, double d3)
        {
        }

        public void renderAlong(Backend backend1, Camera camera1, IconAndText iconandtext, ConnectorSkeleton connectorskeleton)
        {
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public EmptyShapeDecor()
        {
        }
    }

    public static class RightShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0 + (x1 - x0) / (double)2;
            double cy = y0 + (y1 - y0) / (double)2;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconAreaPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final RightShapeDecor $outer;

                public 
                {
                    if(RightShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = RightShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            renderGu2Px(backend, camera, iconAndText, x1, y1, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconAlongPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final RightShapeDecor $outer;

                public 
                {
                    if(RightShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = RightShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconAreaPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = p.x + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public Point3 positionTextAndIconAlongPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = p.x - (iconAndText.width() + (double)2 + iconAndText.padx());
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public RightShapeDecor()
        {
        }
    }

    public static class UnderShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0 + (x1 - x0) / (double)2;
            double cy = y0;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final UnderShapeDecor $outer;

                public 
                {
                    if(UnderShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = UnderShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            Vector2 dir = new Vector2(x1 - x0, y1 - y0);
            dir.scalarMult(0.5D);
            renderGu2Px(backend, camera, iconAndText, x0 + dir.x(), y0 + dir.y(), 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final UnderShapeDecor $outer;

                public 
                {
                    if(UnderShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = UnderShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = (p.x - (iconAndText.width() / (double)2 + (double)1)) + iconAndText.padx();
            p.y = (p.y + iconAndText.height()) - iconAndText.pady();
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public UnderShapeDecor()
        {
        }
    }

    public static class AboveShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0 + (x1 - x0) / (double)2;
            double cy = y1;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AboveShapeDecor $outer;

                public 
                {
                    if(AboveShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AboveShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            Vector2 dir = new Vector2(x1 - x0, y1 - y0);
            dir.scalarMult(0.5D);
            renderGu2Px(backend, camera, iconAndText, x0 + dir.x(), y0 + dir.y(), 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AboveShapeDecor $outer;

                public 
                {
                    if(AboveShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AboveShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = (p.x - (iconAndText.width() / (double)2 + (double)1)) + iconAndText.padx();
            p.y = p.y - iconAndText.pady();
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public AboveShapeDecor()
        {
        }
    }

    public static class AlongShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend1, Camera camera1, IconAndText iconandtext, double d, double d1, 
                double d2, double d3)
        {
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            Vector2 dir = new Vector2(x1 - x0, y1 - y0);
            dir.scalarMult(0.5D);
            double cx = x0 + dir.x();
            double cy = y0 + dir.y();
            dir.normalize();
            double angle = package$.MODULE$.acos(dir.dotProduct(1.0D, 0.0D));
            if(dir.y() > (double)0)
                angle = package$.MODULE$.Pi() - angle;
            if(angle > package$.MODULE$.Pi() / (double)2)
                angle = package$.MODULE$.Pi() + angle;
            renderGu2Px(backend, camera, iconAndText, cx, cy, angle, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AlongShapeDecor $outer;

                public 
                {
                    if(AlongShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AlongShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            Graphics2D g = backend.graphics2D();
            g.translate(p.x, p.y);
            g.rotate(angle);
            g.translate(-iconAndText.width() / (double)2, iconAndText.height() / (double)2);
            return new Point3(0.0D, 0.0D, 0.0D);
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public AlongShapeDecor()
        {
        }
    }

    public static class AtLeftShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0;
            double cy = y0 + (y1 - y0) / (double)2;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AtLeftShapeDecor $outer;

                public 
                {
                    if(AtLeftShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AtLeftShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0;
            double cy = y0;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AtLeftShapeDecor $outer;

                public 
                {
                    if(AtLeftShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AtLeftShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = (p.x - (iconAndText.width() + (double)2)) + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public AtLeftShapeDecor()
        {
        }
    }

    public static class AtRightShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x1;
            double cy = y0 + (y1 - y0) / (double)2;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AtRightShapeDecor $outer;

                public 
                {
                    if(AtRightShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AtRightShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x1;
            double cy = y1;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final AtRightShapeDecor $outer;

                public 
                {
                    if(AtRightShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = AtRightShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            renderAlong(backend, camera, iconAndText, skel.from().x, skel.from().y, skel.to().x, skel.to().y);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = p.x + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady();
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(0.0D, 0.0D);
        }

        public AtRightShapeDecor()
        {
        }
    }

    public static class CenteredShapeDecor extends PxShapeDecor
    {

        public void renderInside(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            double cx = x0 + (x1 - x0) / (double)2;
            double cy = y0 + (y1 - y0) / (double)2;
            renderGu2Px(backend, camera, iconAndText, cx, cy, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final CenteredShapeDecor $outer;

                public 
                {
                    if(CenteredShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CenteredShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, double x0, double y0, 
                double x1, double y1)
        {
            Vector2 dir = new Vector2(x1 - x0, y1 - y0);
            dir.scalarMult(0.5D);
            renderGu2Px(backend, camera, iconAndText, x0 + dir.x(), y0 + dir.y(), 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final CenteredShapeDecor $outer;

                public 
                {
                    if(CenteredShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CenteredShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void renderAlong(Backend backend, Camera camera, IconAndText iconAndText, ConnectorSkeleton skel)
        {
            Point3 p = skel.pointOnShape(0.5D);
            renderGu2Px(backend, camera, iconAndText, p.x, p.y, 0.0D, new Serializable() {

                public final Point3 apply(Backend backend, Point3 p, IconAndText iconAndText, double angle)
                {
                    return $outer.positionTextAndIconPx(backend, p, iconAndText, angle);
                }

                public final volatile Object apply(Object v1, Object v2, Object v3, Object v4)
                {
                    return apply((Backend)v1, (Point3)v2, (IconAndText)v3, BoxesRunTime.unboxToDouble(v4));
                }

                public static final long serialVersionUID = 0L;
                private final CenteredShapeDecor $outer;

                public 
                {
                    if(CenteredShapeDecor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CenteredShapeDecor.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Point3 positionTextAndIconPx(Backend backend, Point3 p, IconAndText iconAndText, double angle)
        {
            p.x = (p.x - (iconAndText.width() / (double)2 + (double)1)) + iconAndText.padx();
            p.y = (p.y + iconAndText.height() / (double)2) - iconAndText.pady() * (double)2;
            return p;
        }

        public Tuple2 size(Backend backend, Camera camera, IconAndText iconAndText)
        {
            return new scala.Tuple2.mcDD.sp(camera.metrics().lengthToGu(iconAndText.width(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX), camera.metrics().lengthToGu(iconAndText.height(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX));
        }

        public CenteredShapeDecor()
        {
        }
    }


    public static ShapeDecor apply(Style style)
    {
        return ShapeDecor$.MODULE$.apply(style);
    }

    public static IconAndText iconAndText(Style style, Camera camera, GraphicElement graphicelement)
    {
        return ShapeDecor$.MODULE$.iconAndText(style, camera, graphicelement);
    }

    public abstract void renderInside(Backend backend, Camera camera, IconAndText iconandtext, double d, double d1, 
            double d2, double d3);

    public abstract void renderAlong(Backend backend, Camera camera, IconAndText iconandtext, double d, double d1, 
            double d2, double d3);

    public abstract void renderAlong(Backend backend, Camera camera, IconAndText iconandtext, ConnectorSkeleton connectorskeleton);

    public abstract Tuple2 size(Backend backend, Camera camera, IconAndText iconandtext);

    public ShapeDecor()
    {
    }
}
