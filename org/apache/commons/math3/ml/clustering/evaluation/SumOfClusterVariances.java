// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SumOfClusterVariances.java

package org.apache.commons.math3.ml.clustering.evaluation;

import java.util.Iterator;
import java.util.List;
import org.apache.commons.math3.ml.clustering.Cluster;
import org.apache.commons.math3.ml.clustering.Clusterable;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.stat.descriptive.moment.Variance;

// Referenced classes of package org.apache.commons.math3.ml.clustering.evaluation:
//            ClusterEvaluator

public class SumOfClusterVariances extends ClusterEvaluator
{

    public SumOfClusterVariances(DistanceMeasure measure)
    {
        super(measure);
    }

    public double score(List clusters)
    {
        double varianceSum = 0.0D;
        Iterator i$ = clusters.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Cluster cluster = (Cluster)i$.next();
            if(!cluster.getPoints().isEmpty())
            {
                Clusterable center = centroidOf(cluster);
                Variance stat = new Variance();
                Clusterable point;
                for(Iterator i$ = cluster.getPoints().iterator(); i$.hasNext(); stat.increment(distance(point, center)))
                    point = (Clusterable)i$.next();

                varianceSum += stat.getResult();
            }
        } while(true);
        return varianceSum;
    }
}
