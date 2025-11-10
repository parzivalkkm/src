// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeUtils.scala

package org.graphstream.ui.util;

import org.graphstream.ui.geom.Point3;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.*;

public interface AttributeUtils
{

    public abstract Point3[] getPoints(Object obj);

    public abstract double[] getDoubles(Object obj);

    public abstract Tuple2 boundingBoxOfPoints(Point3 apoint3[]);

    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getPoints$1

/* anonymous class */
    public class .anonfun.getPoints._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            res$1[i] = (Point3)x4$1[i];
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Point3 res$1[];
        private final Object x4$1[];

            public 
            {
                this.res$1 = res$1;
                this.x4$1 = x4$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getPoints$2

/* anonymous class */
    public class .anonfun.getPoints._cls2 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            res$2[i] = new Point3(((Number)x4$1[i * 3]).doubleValue(), ((Number)x4$1[i * 3 + 1]).doubleValue(), ((Number)x4$1[i * 3 + 2]).doubleValue());
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Point3 res$2[];
        private final Object x4$1[];

            public 
            {
                this.res$2 = res$2;
                this.x4$1 = x4$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getPoints$3

/* anonymous class */
    public class .anonfun.getPoints._cls3 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            res$3[i] = new Point3(x5$1[i * 3], x5$1[i * 3 + 1], x5$1[i * 3 + 2]);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Point3 res$3[];
        private final double x5$1[];

            public 
            {
                this.res$3 = res$3;
                this.x5$1 = x5$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getPoints$4

/* anonymous class */
    public class .anonfun.getPoints._cls4 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            res$4[i] = new Point3(x6$1[i * 3], x6$1[i * 3 + 1], x6$1[i * 3 + 2]);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Point3 res$4[];
        private final float x6$1[];

            public 
            {
                this.res$4 = res$4;
                this.x6$1 = x6$1;
                super();
            }
    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getDoubles$3

/* anonymous class */
    public class .anonfun.getDoubles._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final double apply(Object x$1)
        {
            Object obj = x$1;
            double d;
            if(obj instanceof Number)
            {
                Number number = (Number)obj;
                d = number.doubleValue();
            } else
            if(obj instanceof String)
            {
                String s = (String)obj;
                d = (new StringOps(Predef$.MODULE$.augmentString(s))).toDouble();
            } else
            {
                d = 0.0D;
            }
            return d;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToDouble(apply(v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getDoubles$1

/* anonymous class */
    public class .anonfun.getDoubles._cls1 extends scala.runtime.AbstractFunction1.mcDF.sp
        implements Serializable
    {

        public final double apply(float x$2)
        {
            return apply$mcDF$sp(x$2);
        }

        public double apply$mcDF$sp(float x$2)
        {
            return (double)x$2;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToDouble(apply(BoxesRunTime.unboxToFloat(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getDoubles$2

/* anonymous class */
    public class .anonfun.getDoubles._cls2 extends scala.runtime.AbstractFunction1.mcDI.sp
        implements Serializable
    {

        public final double apply(int x$3)
        {
            return apply$mcDI$sp(x$3);
        }

        public double apply$mcDI$sp(int x$3)
        {
            return (double)x$3;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToDouble(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$getDoubles$4

/* anonymous class */
    public class .anonfun.getDoubles._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final double apply(String x$4)
        {
            return (new StringOps(Predef$.MODULE$.augmentString(x$4))).toDouble();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToDouble(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class org/graphstream/ui/util/AttributeUtils$$anonfun$boundingBoxOfPoints$1

/* anonymous class */
    public class .anonfun.boundingBoxOfPoints._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Point3 p)
        {
            minx$1.elem = p.x >= minx$1.elem ? minx$1.elem : p.x;
            miny$1.elem = p.y >= miny$1.elem ? miny$1.elem : p.y;
            minz$1.elem = p.z >= minz$1.elem ? minz$1.elem : p.z;
            maxx$1.elem = p.x <= maxx$1.elem ? maxx$1.elem : p.x;
            maxy$1.elem = p.y <= maxy$1.elem ? maxy$1.elem : p.y;
            maxz$1.elem = p.z <= maxz$1.elem ? maxz$1.elem : p.z;
        }

        public final volatile Object apply(Object v1)
        {
            apply((Point3)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final DoubleRef minx$1;
        private final DoubleRef miny$1;
        private final DoubleRef minz$1;
        private final DoubleRef maxx$1;
        private final DoubleRef maxy$1;
        private final DoubleRef maxz$1;

            public 
            {
                this.minx$1 = minx$1;
                this.miny$1 = miny$1;
                this.minz$1 = minz$1;
                this.maxx$1 = maxx$1;
                this.maxy$1 = maxy$1;
                this.maxz$1 = maxz$1;
                super();
            }
    }

}
