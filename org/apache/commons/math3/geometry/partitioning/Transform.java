// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transform.java

package org.apache.commons.math3.geometry.partitioning;

import org.apache.commons.math3.geometry.Point;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            Hyperplane, SubHyperplane

public interface Transform
{

    public abstract Point apply(Point point);

    public abstract Hyperplane apply(Hyperplane hyperplane);

    public abstract SubHyperplane apply(SubHyperplane subhyperplane, Hyperplane hyperplane, Hyperplane hyperplane1);
}
