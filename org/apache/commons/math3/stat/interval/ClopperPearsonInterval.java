// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClopperPearsonInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.distribution.FDistribution;

// Referenced classes of package org.apache.commons.math3.stat.interval:
//            ConfidenceInterval, BinomialConfidenceInterval, IntervalUtils

public class ClopperPearsonInterval
    implements BinomialConfidenceInterval
{

    public ClopperPearsonInterval()
    {
    }

    public ConfidenceInterval createInterval(int numberOfTrials, int numberOfSuccesses, double confidenceLevel)
    {
        IntervalUtils.checkParameters(numberOfTrials, numberOfSuccesses, confidenceLevel);
        double lowerBound = 0.0D;
        double upperBound = 0.0D;
        double alpha = (1.0D - confidenceLevel) / 2D;
        FDistribution distributionLowerBound = new FDistribution(2 * ((numberOfTrials - numberOfSuccesses) + 1), 2 * numberOfSuccesses);
        double fValueLowerBound = distributionLowerBound.inverseCumulativeProbability(1.0D - alpha);
        if(numberOfSuccesses > 0)
            lowerBound = (double)numberOfSuccesses / ((double)numberOfSuccesses + (double)((numberOfTrials - numberOfSuccesses) + 1) * fValueLowerBound);
        FDistribution distributionUpperBound = new FDistribution(2 * (numberOfSuccesses + 1), 2 * (numberOfTrials - numberOfSuccesses));
        double fValueUpperBound = distributionUpperBound.inverseCumulativeProbability(1.0D - alpha);
        if(numberOfSuccesses > 0)
            upperBound = ((double)(numberOfSuccesses + 1) * fValueUpperBound) / ((double)(numberOfTrials - numberOfSuccesses) + (double)(numberOfSuccesses + 1) * fValueUpperBound);
        return new ConfidenceInterval(lowerBound, upperBound, confidenceLevel);
    }
}
