// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgePoints.scala

package org.graphstream.ui.util;

import org.graphstream.ui.geom.Point3;
import scala.*;
import scala.collection.immutable.*;
import scala.collection.mutable.ArrayOps;
import scala.reflect.ClassTag$;
import scala.runtime.*;

public class EdgePoints
{

    public Point3[] points()
    {
        return points;
    }

    public void points_$eq(Point3 x$1[])
    {
        points = x$1;
    }

    public int size()
    {
        return Predef$.MODULE$.refArrayOps((Object[])points()).size();
    }

    public void copy(Point3 newPoints[])
    {
        points_$eq((Point3[])Predef$.MODULE$.refArrayOps((Object[])newPoints).map(new Serializable() {

            public final Point3 apply(Point3 p)
            {
                return new Point3(p);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Point3)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(org/graphstream/ui/geom/Point3))));
    }

    public void set(int i, double x, double y, double z)
    {
        points()[i].set(x, y, z);
    }

    public Point3 get(int i)
    {
        return points()[i];
    }

    public Point3 apply(int i)
    {
        return points()[i];
    }

    public void update(int i, Point3 coos)
    {
        points()[i] = new Point3(coos.x, coos.y, coos.z);
    }

    public String toString()
    {
        return (new StringOps(Predef$.MODULE$.augmentString("pts(%s):%d"))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            Predef$.MODULE$.refArrayOps((Object[])points()).mkString(","), BoxesRunTime.boxToInteger(Predef$.MODULE$.refArrayOps((Object[])points()).size())
        }))));
    }

    public EdgePoints(int n)
    {
        points = new Point3[n];
        RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), size()).foreach$mVc$sp(new Serializable() {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                $outer.points()[i] = new Point3();
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final EdgePoints $outer;

            public 
            {
                if(EdgePoints.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = EdgePoints.this;
                    super();
                    return;
                }
            }
        }
);
    }

    private Point3 points[];
}
