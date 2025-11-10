// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cluster.java

package org.apache.commons.math3.stat.clustering;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package org.apache.commons.math3.stat.clustering:
//            Clusterable

/**
 * @deprecated Class Cluster is deprecated
 */

public class Cluster
    implements Serializable
{

    public Cluster(Clusterable center)
    {
        this.center = center;
    }

    public void addPoint(Clusterable point)
    {
        points.add(point);
    }

    public List getPoints()
    {
        return points;
    }

    public Clusterable getCenter()
    {
        return center;
    }

    private static final long serialVersionUID = 0xd03a810adce1cff0L;
    private final List points = new ArrayList();
    private final Clusterable center;
}
