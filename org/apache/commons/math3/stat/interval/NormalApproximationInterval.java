// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalApproximationInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.interval:
//            ConfidenceInterval, BinomialConfidenceInterval, IntervalUtils

public class NormalApproximationInterval
    implements BinomialConfidenceInterval
{

    public NormalApproximationInterval()
    {
    }

    public ConfidenceInterval createInterval(int numberOfTrials, int numberOfSuccesses, double confidenceLevel)
    {
        IntervalUtils.checkParameters(numberOfTrials, numberOfSuccesses, confidenceLevel);
        double mean = (double)numberOfSuccesses / (double)numberOfTrials;
        double alpha = (1.0D - confidenceLevel) / 2D;
        NormalDistribution normalDistribution = new NormalDistribution();
        double difference = normalDistribution.inverseCumulativeProbability(1.0D - alpha) * FastMath.sqrt((1.0D / (double)numberOfTrials) * mean * (1.0D - mean));
        return new ConfidenceInterval(mean - difference, mean + difference, confidenceLevel);
    }
}
