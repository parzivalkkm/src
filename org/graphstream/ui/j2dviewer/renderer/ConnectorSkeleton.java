// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Skeletons.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.ui.geom.*;
import org.graphstream.ui.util.AttributeUtils;
import org.graphstream.ui.util.EdgePoints;
import org.graphstream.ui.view.util.CubicCurve;
import scala.*;
import scala.collection.Seq;
import scala.collection.immutable.*;
import scala.collection.mutable.ArrayOps;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            Skeleton

public class ConnectorSkeleton extends Skeleton
    implements AttributeUtils
{
    public class EdgeShapeKind. extends Enumeration
    {

        public scala.Enumeration.Value LINE()
        {
            return LINE;
        }

        public scala.Enumeration.Value CURVE()
        {
            return CURVE;
        }

        public scala.Enumeration.Value POLYLINE()
        {
            return POLYLINE;
        }

        private final scala.Enumeration.Value LINE = Value();
        private final scala.Enumeration.Value CURVE = Value();
        private final scala.Enumeration.Value POLYLINE = Value();

        public EdgeShapeKind.()
        {
        }
    }


    private EdgeShapeKind. EdgeShapeKind$lzycompute()
    {
        synchronized(this)
        {
            if(EdgeShapeKind$module == null)
                EdgeShapeKind$module = new EdgeShapeKind.();
            BoxedUnit _tmp = BoxedUnit.UNIT;
        }
        Object _tmp1 = null;
        return EdgeShapeKind$module;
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

    public EdgeShapeKind. EdgeShapeKind()
    {
        return EdgeShapeKind$module != null ? EdgeShapeKind$module : EdgeShapeKind$lzycompute();
    }

    public String toString()
    {
        return (new StringOps(Predef$.MODULE$.augmentString("CtorSkel(%s, {%s})"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            kindString(), org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.toString()
        }))));
    }

    public String kindString()
    {
        scala.Enumeration.Value value;
        scala.Enumeration.Value value1;
        scala.Enumeration.Value value3;
        value = kind;
        value3 = EdgeShapeKind().POLYLINE();
        value3;
        value3;
        value1 = value;
        JVM INSTR ifnonnull 26;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_18;
_L2:
        break MISSING_BLOCK_LABEL_26;
        JVM INSTR pop ;
        if(value1 != null)
            break MISSING_BLOCK_LABEL_39;
        break MISSING_BLOCK_LABEL_33;
        value1;
        equals();
        JVM INSTR ifeq 39;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_33;
_L4:
        break MISSING_BLOCK_LABEL_39;
        String s;
        s = "polyline";
        break MISSING_BLOCK_LABEL_79;
        scala.Enumeration.Value value2;
        scala.Enumeration.Value value4 = EdgeShapeKind().CURVE();
        value4;
        value4;
        value2 = value;
        JVM INSTR ifnonnull 62;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_53;
_L6:
        break MISSING_BLOCK_LABEL_62;
        JVM INSTR pop ;
        if(value2 != null)
            break MISSING_BLOCK_LABEL_76;
        break MISSING_BLOCK_LABEL_70;
        value2;
        equals();
        JVM INSTR ifeq 76;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_70;
_L8:
        break MISSING_BLOCK_LABEL_76;
        s = "curve";
        break MISSING_BLOCK_LABEL_79;
        s = "line";
        return s;
    }

    public boolean isPoly()
    {
        kind;
        scala.Enumeration.Value value = EdgeShapeKind().POLYLINE();
        if(kind != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(value == null) goto _L4; else goto _L3
_L2:
        value;
        equals();
        JVM INSTR ifeq 35;
           goto _L4 _L3
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        return;
    }

    public boolean isCurve()
    {
        kind;
        scala.Enumeration.Value value = EdgeShapeKind().CURVE();
        if(kind != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(value == null) goto _L4; else goto _L3
_L2:
        value;
        equals();
        JVM INSTR ifeq 35;
           goto _L4 _L3
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        return;
    }

    public int multi()
    {
        return aMulti;
    }

    public boolean isLoop()
    {
        return isALoop;
    }

    public void setPoly(Object aSetOfPoints)
    {
        if(ptsRef != aSetOfPoints || kind != EdgeShapeKind().POLYLINE())
        {
            kind = EdgeShapeKind().POLYLINE();
            Point3 thePoints[] = getPoints(aSetOfPoints);
            org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = new EdgePoints(Predef$.MODULE$.refArrayOps((Object[])thePoints).size());
            org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.copy(thePoints);
            Object _tmp = null;
            org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = null;
        }
    }

    public void setPoly(Seq aSetOfPoints)
    {
        if(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points == null || org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() != aSetOfPoints.size())
            org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = new EdgePoints(aSetOfPoints.size());
        kind = EdgeShapeKind().POLYLINE();
        IntRef i = new IntRef(0);
        aSetOfPoints.foreach(new Serializable(i) {

            public final void apply(Point3 point)
            {
                $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.set(i$1.elem, point.x, point.y, point.z);
                i$1.elem = i$1.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply((Point3)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ConnectorSkeleton $outer;
            private final IntRef i$1;

            public 
            {
                if(ConnectorSkeleton.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ConnectorSkeleton.this;
                    this.i$1 = i$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public void setCurve(double x0, double y0, double z0, double x1, double y1, double z1, double x2, 
            double y2, double z2, double x3, double y3, double z3)
    {
        kind = EdgeShapeKind().CURVE();
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() == 4 ? org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points : new EdgePoints(4);
        Object _tmp = null;
        ptsRef = null;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(0, new Point3(x0, y0, z0));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(1, new Point3(x1, y1, z1));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(2, new Point3(x2, y2, z2));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(3, new Point3(x3, y3, z3));
    }

    public void setLine(double x0, double y0, double z0, double x1, double y1, double z1)
    {
        kind = EdgeShapeKind().LINE();
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() == 2 ? org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points : new EdgePoints(2);
        Object _tmp = null;
        ptsRef = null;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(0, new Point3(x0, y0, z0));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(1, new Point3(x1, y1, z1));
    }

    public void setMulti(int i)
    {
        aMulti = i;
    }

    public boolean isMulti()
    {
        return multi() > 1;
    }

    public void setLoop(double x0, double y0, double z0, double x1, double y1, double z1, double x2, 
            double y2, double z2)
    {
        kind = EdgeShapeKind().CURVE();
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() == 4 ? org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points : new EdgePoints(4);
        Object _tmp = null;
        ptsRef = null;
        isALoop = true;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(0, new Point3(x0, y0, z0));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(1, new Point3(x1, y1, z1));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(2, new Point3(x2, y2, z2));
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(3, new Point3(x0, y0, z0));
    }

    public int size()
    {
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size();
    }

    public Point3 apply(int i)
    {
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i);
    }

    public void update(int i, Point3 p)
    {
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.update(i, p);
        Object _tmp = null;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = null;
    }

    public Point3 to()
    {
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() - 1);
    }

    public Point3 from()
    {
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(0);
    }

    public double length()
    {
        Object _tmp = null;
        Object _tmp1 = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths != null ? BoxedUnit.UNIT : segmentsLengths();
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum;
    }

    public double[] segmentsLengths()
    {
        if(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths == null)
            if(isPoly())
            {
                int n = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size();
                org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum = 0.0D;
                if(n > 0)
                {
                    org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = new double[org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.size() - 1];
                    ObjectRef prev = new ObjectRef(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(0));
                    Object _tmp = null;
                    ObjectRef next = new ObjectRef(null);
                    RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(1), n).foreach$mVc$sp(new Serializable(prev, next) {

                        public final void apply(int i)
                        {
                            apply$mcVI$sp(i);
                        }

                        public void apply$mcVI$sp(int i)
                        {
                            next$1.elem = $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i);
                            $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[i - 1] = ((Point3)next$1.elem).distance((Point3)prev$1.elem);
                            $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum = $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum + $outer.org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[i - 1];
                            prev$1.elem = (Point3)next$1.elem;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(BoxesRunTime.unboxToInt(v1));
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ConnectorSkeleton $outer;
                        private final ObjectRef prev$1;
                        private final ObjectRef next$1;

            public 
            {
                if(ConnectorSkeleton.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ConnectorSkeleton.this;
                    this.prev$1 = prev$1;
                    this.next$1 = next$1;
                    super();
                    return;
                }
            }
                    }
);
                } else
                {
                    org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = new double[0];
                }
            } else
            {
                if(isCurve())
                    throw new RuntimeException("segmentsLengths for curve ....");
                org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = new double[1];
                org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[0] = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(0).distance(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(3));
                org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[0];
            }
        return org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths;
    }

    public double segmentLength(int i)
    {
        return segmentsLengths()[i];
    }

    public Point3 pointOnShape(double percent)
    {
        return pointOnShape(percent, new Point3());
    }

    public Point3 pointOnShape(double percent, Point3 target)
    {
        double at;
        at = percent <= (double)1 ? percent : 1.0D;
        at = at >= (double)0 ? at : 0.0D;
        if(!isCurve()) goto _L2; else goto _L1
_L1:
        CubicCurve.eval(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(0), org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(1), org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(2), org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(3), at, target);
          goto _L3
_L2:
        if(isPoly())
        {
            Tuple3 tuple3_1 = wichSegment(at);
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
                Vector3 dir = new Vector3(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i + 1).x - org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).x, org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i + 1).y - org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).y, 0.0D);
                dir.scalarMult(ps);
                target.set(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).x + dir.data[0], org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).y + dir.data[1], org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).z);
            } else
            {
                throw new MatchError(tuple3_1);
            }
        } else
        {
            Vector3 dir = new Vector3(to().x - from().x, to().y - from().y, 0.0D);
            dir.scalarMult(at);
            target.set(from().x + dir.data[0], from().y + dir.data[1]);
        }
        BoxedUnit.UNIT;
_L3:
        JVM INSTR pop ;
        return target;
    }

    public Point3 pointOnShapeAndPerpendicular(double percent, double perpendicular)
    {
        return pointOnShapeAndPerpendicular(percent, perpendicular, new Point3());
    }

    public Point3 pointOnShapeAndPerpendicular(double percent, double perpendicular, Point3 target)
    {
        double at = percent <= (double)1 ? percent : 1.0D;
        at = at >= (double)0 ? at : 0.0D;
        if(isCurve())
        {
            Point3 p0 = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(0);
            Point3 p1 = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(1);
            Point3 p2 = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(2);
            Point3 p3 = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(3);
            Vector2 perp = CubicCurve.perpendicular(p0, p1, p2, p3, at);
            perp.normalize();
            perp.scalarMult(perpendicular);
            target.x = CubicCurve.eval(p0.x, p1.x, p2.x, p3.x, at) - perp.data[0];
            target.y = CubicCurve.eval(p0.y, p1.y, p2.y, p3.y, at) - perp.data[1];
            target.z = 0.0D;
        } else
        if(isPoly())
        {
            Tuple3 tuple3_1 = wichSegment(at);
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
                Vector3 dir = new Vector3(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i + 1).x - org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).x, org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i + 1).y - org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).y, 0.0D);
                Vector3 perp = new Vector3(dir.data[1], -dir.data[0], 0.0D);
                perp.normalize();
                perp.scalarMult(perpendicular);
                dir.scalarMult(ps);
                target.set(org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).x + dir.data[0] + perp.data[0], org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).y + dir.data[1] + perp.data[1], org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points.apply(i).z);
            } else
            {
                throw new MatchError(tuple3_1);
            }
        } else
        {
            Vector3 dir = new Vector3(to().x - from().x, to().y - from().y, 0.0D);
            Vector3 perp = new Vector3(dir.data[1], -dir.data[0], 0.0D);
            perp.normalize();
            perp.scalarMult(perpendicular);
            dir.scalarMult(at);
            target.set(from().x + dir.data[0] + perp.data[0], from().y + dir.data[1] + perp.data[1], from().z);
        }
        return target;
    }

    public Tuple3 wichSegment(double at)
    {
        int n = size() - 1;
        double pos = length() * at;
        double sum = org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[0];
        int i = 0;
        for(; pos > sum; sum += org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[i])
            i++;

        Predef$.MODULE$.assert(i >= 0 && i < n);
        sum -= org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[i];
        return new Tuple3(BoxesRunTime.boxToInteger(i), BoxesRunTime.boxToDouble(sum), BoxesRunTime.boxToDouble((pos - sum) / org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[i]));
    }

    public ConnectorSkeleton()
    {
        org.graphstream.ui.util.AttributeUtils.class.$init$(this);
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points = new EdgePoints(2);
        Object _tmp = null;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths = null;
        org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum = -1D;
        kind = EdgeShapeKind().LINE();
        isACurve = false;
        aMulti = 1;
        isALoop = false;
        Object _tmp1 = null;
        ptsRef = null;
    }

    public EdgePoints org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$points;
    public double org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengths[];
    public double org$graphstream$ui$j2dviewer$renderer$ConnectorSkeleton$$lengthsSum;
    private scala.Enumeration.Value kind;
    private boolean isACurve;
    private int aMulti;
    private boolean isALoop;
    private Object ptsRef;
    private volatile EdgeShapeKind. EdgeShapeKind$module;
}
