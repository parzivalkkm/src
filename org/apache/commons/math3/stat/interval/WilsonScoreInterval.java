// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WilsonScoreInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.interval:
//            ConfidenceInterval, BinomialConfidenceInterval, IntervalUtils

public class WilsonScoreInterval
    implements BinomialConfidenceInterval
{

    public WilsonScoreInterval()
    {
    }

    public ConfidenceInterval createInterval(int numberOfTrials, int numberOfSuccesses, double confidenceLevel)
    {
        IntervalUtils.checkParameters(numberOfTrials, numberOfSuccesses, confidenceLevel);
        double alpha = (1.0D - confidenceLevel) / 2D;
        NormalDistribution normalDistribution = new NormalDistribution();
        double z = normalDistribution.inverseCumulativeProbability(1.0D - alpha);
        double zSquared = FastMath.pow(z, 2);
        double mean = (double)numberOfSuccesses / (double)numberOfTrials;
        double factor = 1.0D / (1.0D + (1.0D / (double)numberOfTrials) * zSquared);
        double modifiedSuccessRatio = mean + (1.0D / (double)(2 * numberOfTrials)) * zSquared;
        double difference = z * FastMath.sqrt((1.0D / (double)numberOfTrials) * mean * (1.0D - mean) + (1.0D / (4D * FastMath.pow(numberOfTrials, 2))) * zSquared);
        double lowerBound = factor * (modifiedSuccessRatio - difference);
        double upperBound = factor * (modifiedSuccessRatio + difference);
        return new ConfidenceInterval(lowerBound, upperBound, confidenceLevel);
    }
}
