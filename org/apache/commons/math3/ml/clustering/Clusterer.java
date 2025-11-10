// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Clusterer.java

package org.apache.commons.math3.ml.clustering;

import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.ml.distance.DistanceMeasure;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterable

public abstract class Clusterer
{

    protected Clusterer(DistanceMeasure measure)
    {
        this.measure = measure;
    }

    public abstract List cluster(Collection collection)
        throws MathIllegalArgumentException, ConvergenceException;

    public DistanceMeasure getDistanceMeasure()
    {
        return measure;
    }

    protected double distance(Clusterable p1, Clusterable p2)
    {
        return measure.compute(p1.getPoint(), p2.getPoint());
    }

    private DistanceMeasure measure;
}
