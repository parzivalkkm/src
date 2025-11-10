// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TTest.java

package org.apache.commons.math3.stat.inference;

import org.apache.commons.math3.distribution.TDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.StatUtils;
import org.apache.commons.math3.stat.descriptive.StatisticalSummary;
import org.apache.commons.math3.util.FastMath;

public class TTest
{

    public TTest()
    {
    }

    public double pairedT(double sample1[], double sample2[])
        throws NullArgumentException, NoDataException, DimensionMismatchException, NumberIsTooSmallException
    {
        checkSampleData(sample1);
        checkSampleData(sample2);
        double meanDifference = StatUtils.meanDifference(sample1, sample2);
        return t(meanDifference, 0.0D, StatUtils.varianceDifference(sample1, sample2, meanDifference), sample1.length);
    }

    public double pairedTTest(double sample1[], double sample2[])
        throws NullArgumentException, NoDataException, DimensionMismatchException, NumberIsTooSmallException, MaxCountExceededException
    {
        double meanDifference = StatUtils.meanDifference(sample1, sample2);
        return tTest(meanDifference, 0.0D, StatUtils.varianceDifference(sample1, sample2, meanDifference), sample1.length);
    }

    public boolean pairedTTest(double sample1[], double sample2[], double alpha)
        throws NullArgumentException, NoDataException, DimensionMismatchException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return pairedTTest(sample1, sample2) < alpha;
    }

    public double t(double mu, double observed[])
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(observed);
        return t(StatUtils.mean(observed), mu, StatUtils.variance(observed), observed.length);
    }

    public double t(double mu, StatisticalSummary sampleStats)
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(sampleStats);
        return t(sampleStats.getMean(), mu, sampleStats.getVariance(), sampleStats.getN());
    }

    public double homoscedasticT(double sample1[], double sample2[])
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(sample1);
        checkSampleData(sample2);
        return homoscedasticT(StatUtils.mean(sample1), StatUtils.mean(sample2), StatUtils.variance(sample1), StatUtils.variance(sample2), sample1.length, sample2.length);
    }

    public double t(double sample1[], double sample2[])
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(sample1);
        checkSampleData(sample2);
        return t(StatUtils.mean(sample1), StatUtils.mean(sample2), StatUtils.variance(sample1), StatUtils.variance(sample2), sample1.length, sample2.length);
    }

    public double t(StatisticalSummary sampleStats1, StatisticalSummary sampleStats2)
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(sampleStats1);
        checkSampleData(sampleStats2);
        return t(sampleStats1.getMean(), sampleStats2.getMean(), sampleStats1.getVariance(), sampleStats2.getVariance(), sampleStats1.getN(), sampleStats2.getN());
    }

    public double homoscedasticT(StatisticalSummary sampleStats1, StatisticalSummary sampleStats2)
        throws NullArgumentException, NumberIsTooSmallException
    {
        checkSampleData(sampleStats1);
        checkSampleData(sampleStats2);
        return homoscedasticT(sampleStats1.getMean(), sampleStats2.getMean(), sampleStats1.getVariance(), sampleStats2.getVariance(), sampleStats1.getN(), sampleStats2.getN());
    }

    public double tTest(double mu, double sample[])
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sample);
        return tTest(StatUtils.mean(sample), mu, StatUtils.variance(sample), sample.length);
    }

    public boolean tTest(double mu, double sample[], double alpha)
        throws NullArgumentException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return tTest(mu, sample) < alpha;
    }

    public double tTest(double mu, StatisticalSummary sampleStats)
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sampleStats);
        return tTest(sampleStats.getMean(), mu, sampleStats.getVariance(), sampleStats.getN());
    }

    public boolean tTest(double mu, StatisticalSummary sampleStats, double alpha)
        throws NullArgumentException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return tTest(mu, sampleStats) < alpha;
    }

    public double tTest(double sample1[], double sample2[])
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sample1);
        checkSampleData(sample2);
        return tTest(StatUtils.mean(sample1), StatUtils.mean(sample2), StatUtils.variance(sample1), StatUtils.variance(sample2), sample1.length, sample2.length);
    }

    public double homoscedasticTTest(double sample1[], double sample2[])
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sample1);
        checkSampleData(sample2);
        return homoscedasticTTest(StatUtils.mean(sample1), StatUtils.mean(sample2), StatUtils.variance(sample1), StatUtils.variance(sample2), sample1.length, sample2.length);
    }

    public boolean tTest(double sample1[], double sample2[], double alpha)
        throws NullArgumentException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return tTest(sample1, sample2) < alpha;
    }

    public boolean homoscedasticTTest(double sample1[], double sample2[], double alpha)
        throws NullArgumentException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return homoscedasticTTest(sample1, sample2) < alpha;
    }

    public double tTest(StatisticalSummary sampleStats1, StatisticalSummary sampleStats2)
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sampleStats1);
        checkSampleData(sampleStats2);
        return tTest(sampleStats1.getMean(), sampleStats2.getMean(), sampleStats1.getVariance(), sampleStats2.getVariance(), sampleStats1.getN(), sampleStats2.getN());
    }

    public double homoscedasticTTest(StatisticalSummary sampleStats1, StatisticalSummary sampleStats2)
        throws NullArgumentException, NumberIsTooSmallException, MaxCountExceededException
    {
        checkSampleData(sampleStats1);
        checkSampleData(sampleStats2);
        return homoscedasticTTest(sampleStats1.getMean(), sampleStats2.getMean(), sampleStats1.getVariance(), sampleStats2.getVariance(), sampleStats1.getN(), sampleStats2.getN());
    }

    public boolean tTest(StatisticalSummary sampleStats1, StatisticalSummary sampleStats2, double alpha)
        throws NullArgumentException, NumberIsTooSmallException, OutOfRangeException, MaxCountExceededException
    {
        checkSignificanceLevel(alpha);
        return tTest(sampleStats1, sampleStats2) < alpha;
    }

    protected double df(double v1, double v2, double n1, double n2)
    {
        return ((v1 / n1 + v2 / n2) * (v1 / n1 + v2 / n2)) / ((v1 * v1) / (n1 * n1 * (n1 - 1.0D)) + (v2 * v2) / (n2 * n2 * (n2 - 1.0D)));
    }

    protected double t(double m, double mu, double v, double n)
    {
        return (m - mu) / FastMath.sqrt(v / n);
    }

    protected double t(double m1, double m2, double v1, double v2, double n1, double n2)
    {
        return (m1 - m2) / FastMath.sqrt(v1 / n1 + v2 / n2);
    }

    protected double homoscedasticT(double m1, double m2, double v1, double v2, double n1, double n2)
    {
        double pooledVariance = ((n1 - 1.0D) * v1 + (n2 - 1.0D) * v2) / ((n1 + n2) - 2D);
        return (m1 - m2) / FastMath.sqrt(pooledVariance * (1.0D / n1 + 1.0D / n2));
    }

    protected double tTest(double m, double mu, double v, double n)
        throws MaxCountExceededException, MathIllegalArgumentException
    {
        double t = FastMath.abs(t(m, mu, v, n));
        TDistribution distribution = new TDistribution(null, n - 1.0D);
        return 2D * distribution.cumulativeProbability(-t);
    }

    protected double tTest(double m1, double m2, double v1, double v2, double n1, double n2)
        throws MaxCountExceededException, NotStrictlyPositiveException
    {
        double t = FastMath.abs(t(m1, m2, v1, v2, n1, n2));
        double degreesOfFreedom = df(v1, v2, n1, n2);
        TDistribution distribution = new TDistribution(null, degreesOfFreedom);
        return 2D * distribution.cumulativeProbability(-t);
    }

    protected double homoscedasticTTest(double m1, double m2, double v1, double v2, double n1, double n2)
        throws MaxCountExceededException, NotStrictlyPositiveException
    {
        double t = FastMath.abs(homoscedasticT(m1, m2, v1, v2, n1, n2));
        double degreesOfFreedom = (n1 + n2) - 2D;
        TDistribution distribution = new TDistribution(null, degreesOfFreedom);
        return 2D * distribution.cumulativeProbability(-t);
    }

    private void checkSignificanceLevel(double alpha)
        throws OutOfRangeException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Double.valueOf(0.0D), Double.valueOf(0.5D));
        else
            return;
    }

    private void checkSampleData(double data[])
        throws NullArgumentException, NumberIsTooSmallException
    {
        if(data == null)
            throw new NullArgumentException();
        if(data.length < 2)
            throw new NumberIsTooSmallException(LocalizedFormats.INSUFFICIENT_DATA_FOR_T_STATISTIC, Integer.valueOf(data.length), Integer.valueOf(2), true);
        else
            return;
    }

    private void checkSampleData(StatisticalSummary stat)
        throws NullArgumentException, NumberIsTooSmallException
    {
        if(stat == null)
            throw new NullArgumentException();
        if(stat.getN() < 2L)
            throw new NumberIsTooSmallException(LocalizedFormats.INSUFFICIENT_DATA_FOR_T_STATISTIC, Long.valueOf(stat.getN()), Integer.valueOf(2), true);
        else
            return;
    }
}
