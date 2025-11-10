// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hyperplane.java

package org.apache.commons.math3.geometry.partitioning;

import org.apache.commons.math3.geometry.Point;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            SubHyperplane, Region

public interface Hyperplane
{

    public abstract Hyperplane copySelf();

    public abstract double getOffset(Point point);

    public abstract Point project(Point point);

    public abstract double getTolerance();

    public abstract boolean sameOrientationAs(Hyperplane hyperplane);

    public abstract SubHyperplane wholeHyperplane();

    public abstract Region wholeSpace();
}
