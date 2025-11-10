// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiKMeansPlusPlusClusterer.java

package org.apache.commons.math3.ml.clustering;

import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.ml.clustering.evaluation.ClusterEvaluator;
import org.apache.commons.math3.ml.clustering.evaluation.SumOfClusterVariances;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterer, KMeansPlusPlusClusterer

public class MultiKMeansPlusPlusClusterer extends Clusterer
{

    public MultiKMeansPlusPlusClusterer(KMeansPlusPlusClusterer clusterer, int numTrials)
    {
        this(clusterer, numTrials, ((ClusterEvaluator) (new SumOfClusterVariances(clusterer.getDistanceMeasure()))));
    }

    public MultiKMeansPlusPlusClusterer(KMeansPlusPlusClusterer clusterer, int numTrials, ClusterEvaluator evaluator)
    {
        super(clusterer.getDistanceMeasure());
        this.clusterer = clusterer;
        this.numTrials = numTrials;
        this.evaluator = evaluator;
    }

    public KMeansPlusPlusClusterer getClusterer()
    {
        return clusterer;
    }

    public int getNumTrials()
    {
        return numTrials;
    }

    public ClusterEvaluator getClusterEvaluator()
    {
        return evaluator;
    }

    public List cluster(Collection points)
        throws MathIllegalArgumentException, ConvergenceException
    {
        List best = null;
        double bestVarianceSum = (1.0D / 0.0D);
        for(int i = 0; i < numTrials; i++)
        {
            List clusters = clusterer.cluster(points);
            double varianceSum = evaluator.score(clusters);
            if(evaluator.isBetterScore(varianceSum, bestVarianceSum))
            {
                best = clusters;
                bestVarianceSum = varianceSum;
            }
        }

        return best;
    }

    private final KMeansPlusPlusClusterer clusterer;
    private final int numTrials;
    private final ClusterEvaluator evaluator;
}
