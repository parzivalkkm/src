// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClusterEvaluator.java

package org.apache.commons.math3.ml.clustering.evaluation;

import java.util.Iterator;
import java.util.List;
import org.apache.commons.math3.ml.clustering.*;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.distance.EuclideanDistance;

public abstract class ClusterEvaluator
{

    public ClusterEvaluator()
    {
        this(((DistanceMeasure) (new EuclideanDistance())));
    }

    public ClusterEvaluator(DistanceMeasure measure)
    {
        this.measure = measure;
    }

    public abstract double score(List list);

    public boolean isBetterScore(double score1, double score2)
    {
        return score1 < score2;
    }

    protected double distance(Clusterable p1, Clusterable p2)
    {
        return measure.compute(p1.getPoint(), p2.getPoint());
    }

    protected Clusterable centroidOf(Cluster cluster)
    {
        List points = cluster.getPoints();
        if(points.isEmpty())
            return null;
        if(cluster instanceof CentroidCluster)
            return ((CentroidCluster)cluster).getCenter();
        int dimension = ((Clusterable)points.get(0)).getPoint().length;
        double centroid[] = new double[dimension];
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            Clusterable p = (Clusterable)i$.next();
            double point[] = p.getPoint();
            int i = 0;
            while(i < centroid.length) 
            {
                centroid[i] += point[i];
                i++;
            }
        }

        for(int i = 0; i < centroid.length; i++)
            centroid[i] /= points.size();

        return new DoublePoint(centroid);
    }

    private final DistanceMeasure measure;
}
