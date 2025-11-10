// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Region.java

package org.apache.commons.math3.geometry.partitioning;

import org.apache.commons.math3.geometry.Point;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree, BoundaryProjection, Hyperplane, Side, 
//            SubHyperplane

public interface Region
{
    public static final class Location extends Enum
    {

        public static Location[] values()
        {
            return (Location[])$VALUES.clone();
        }

        public static Location valueOf(String name)
        {
            return (Location)Enum.valueOf(org/apache/commons/math3/geometry/partitioning/Region$Location, name);
        }

        public static final Location INSIDE;
        public static final Location OUTSIDE;
        public static final Location BOUNDARY;
        private static final Location $VALUES[];

        static 
        {
            INSIDE = new Location("INSIDE", 0);
            OUTSIDE = new Location("OUTSIDE", 1);
            BOUNDARY = new Location("BOUNDARY", 2);
            $VALUES = (new Location[] {
                INSIDE, OUTSIDE, BOUNDARY
            });
        }

        private Location(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract Region buildNew(BSPTree bsptree);

    public abstract Region copySelf();

    public abstract boolean isEmpty();

    public abstract boolean isEmpty(BSPTree bsptree);

    public abstract boolean isFull();

    public abstract boolean isFull(BSPTree bsptree);

    public abstract boolean contains(Region region);

    public abstract Location checkPoint(Point point);

    public abstract BoundaryProjection projectToBoundary(Point point);

    public abstract BSPTree getTree(boolean flag);

    public abstract double getBoundarySize();

    public abstract double getSize();

    public abstract Point getBarycenter();

    public abstract Side side(Hyperplane hyperplane);

    public abstract SubHyperplane intersection(SubHyperplane subhyperplane);
}
