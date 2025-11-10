// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AgrestiCoullInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.interval:
//            ConfidenceInterval, BinomialConfidenceInterval, IntervalUtils

public class AgrestiCoullInterval
    implements BinomialConfidenceInterval
{

    public AgrestiCoullInterval()
    {
    }

    public ConfidenceInterval createInterval(int numberOfTrials, int numberOfSuccesses, double confidenceLevel)
    {
        IntervalUtils.checkParameters(numberOfTrials, numberOfSuccesses, confidenceLevel);
        double alpha = (1.0D - confidenceLevel) / 2D;
        NormalDistribution normalDistribution = new NormalDistribution();
        double z = normalDistribution.inverseCumulativeProbability(1.0D - alpha);
        double zSquared = FastMath.pow(z, 2);
        double modifiedNumberOfTrials = (double)numberOfTrials + zSquared;
        double modifiedSuccessesRatio = (1.0D / modifiedNumberOfTrials) * ((double)numberOfSuccesses + 0.5D * zSquared);
        double difference = z * FastMath.sqrt((1.0D / modifiedNumberOfTrials) * modifiedSuccessesRatio * (1.0D - modifiedSuccessesRatio));
        return new ConfidenceInterval(modifiedSuccessesRatio - difference, modifiedSuccessesRatio + difference, confidenceLevel);
    }
}
