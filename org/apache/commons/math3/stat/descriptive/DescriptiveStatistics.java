// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescriptiveStatistics.java

package org.apache.commons.math3.stat.descriptive;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.moment.GeometricMean;
import org.apache.commons.math3.stat.descriptive.moment.Kurtosis;
import org.apache.commons.math3.stat.descriptive.moment.Mean;
import org.apache.commons.math3.stat.descriptive.moment.Skewness;
import org.apache.commons.math3.stat.descriptive.moment.Variance;
import org.apache.commons.math3.stat.descriptive.rank.Max;
import org.apache.commons.math3.stat.descriptive.rank.Min;
import org.apache.commons.math3.stat.descriptive.rank.Percentile;
import org.apache.commons.math3.stat.descriptive.summary.Sum;
import org.apache.commons.math3.stat.descriptive.summary.SumOfSquares;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            StatisticalSummary, UnivariateStatistic

public class DescriptiveStatistics
    implements StatisticalSummary, Serializable
{

    public DescriptiveStatistics()
    {
        windowSize = -1;
        eDA = new ResizableDoubleArray();
        meanImpl = new Mean();
        geometricMeanImpl = new GeometricMean();
        kurtosisImpl = new Kurtosis();
        maxImpl = new Max();
        minImpl = new Min();
        percentileImpl = new Percentile();
        skewnessImpl = new Skewness();
        varianceImpl = new Variance();
        sumsqImpl = new SumOfSquares();
        sumImpl = new Sum();
    }

    public DescriptiveStatistics(int window)
        throws MathIllegalArgumentException
    {
        windowSize = -1;
        eDA = new ResizableDoubleArray();
        meanImpl = new Mean();
        geometricMeanImpl = new GeometricMean();
        kurtosisImpl = new Kurtosis();
        maxImpl = new Max();
        minImpl = new Min();
        percentileImpl = new Percentile();
        skewnessImpl = new Skewness();
        varianceImpl = new Variance();
        sumsqImpl = new SumOfSquares();
        sumImpl = new Sum();
        setWindowSize(window);
    }

    public DescriptiveStatistics(double initialDoubleArray[])
    {
        windowSize = -1;
        eDA = new ResizableDoubleArray();
        meanImpl = new Mean();
        geometricMeanImpl = new GeometricMean();
        kurtosisImpl = new Kurtosis();
        maxImpl = new Max();
        minImpl = new Min();
        percentileImpl = new Percentile();
        skewnessImpl = new Skewness();
        varianceImpl = new Variance();
        sumsqImpl = new SumOfSquares();
        sumImpl = new Sum();
        if(initialDoubleArray != null)
            eDA = new ResizableDoubleArray(initialDoubleArray);
    }

    public DescriptiveStatistics(DescriptiveStatistics original)
        throws NullArgumentException
    {
        windowSize = -1;
        eDA = new ResizableDoubleArray();
        meanImpl = new Mean();
        geometricMeanImpl = new GeometricMean();
        kurtosisImpl = new Kurtosis();
        maxImpl = new Max();
        minImpl = new Min();
        percentileImpl = new Percentile();
        skewnessImpl = new Skewness();
        varianceImpl = new Variance();
        sumsqImpl = new SumOfSquares();
        sumImpl = new Sum();
        copy(original, this);
    }

    public void addValue(double v)
    {
        if(windowSize != -1)
        {
            if(getN() == (long)windowSize)
                eDA.addElementRolling(v);
            else
            if(getN() < (long)windowSize)
                eDA.addElement(v);
        } else
        {
            eDA.addElement(v);
        }
    }

    public void removeMostRecentValue()
        throws MathIllegalStateException
    {
        try
        {
            eDA.discardMostRecentElements(1);
        }
        catch(MathIllegalArgumentException ex)
        {
            throw new MathIllegalStateException(LocalizedFormats.NO_DATA, new Object[0]);
        }
    }

    public double replaceMostRecentValue(double v)
        throws MathIllegalStateException
    {
        return eDA.substituteMostRecentElement(v);
    }

    public double getMean()
    {
        return apply(meanImpl);
    }

    public double getGeometricMean()
    {
        return apply(geometricMeanImpl);
    }

    public double getVariance()
    {
        return apply(varianceImpl);
    }

    public double getPopulationVariance()
    {
        return apply(new Variance(false));
    }

    public double getStandardDeviation()
    {
        double stdDev = (0.0D / 0.0D);
        if(getN() > 0L)
            if(getN() > 1L)
                stdDev = FastMath.sqrt(getVariance());
            else
                stdDev = 0.0D;
        return stdDev;
    }

    public double getSkewness()
    {
        return apply(skewnessImpl);
    }

    public double getKurtosis()
    {
        return apply(kurtosisImpl);
    }

    public double getMax()
    {
        return apply(maxImpl);
    }

    public double getMin()
    {
        return apply(minImpl);
    }

    public long getN()
    {
        return (long)eDA.getNumElements();
    }

    public double getSum()
    {
        return apply(sumImpl);
    }

    public double getSumsq()
    {
        return apply(sumsqImpl);
    }

    public void clear()
    {
        eDA.clear();
    }

    public int getWindowSize()
    {
        return windowSize;
    }

    public void setWindowSize(int windowSize)
        throws MathIllegalArgumentException
    {
        if(windowSize < 1 && windowSize != -1)
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_POSITIVE_WINDOW_SIZE, new Object[] {
                Integer.valueOf(windowSize)
            });
        this.windowSize = windowSize;
        if(windowSize != -1 && windowSize < eDA.getNumElements())
            eDA.discardFrontElements(eDA.getNumElements() - windowSize);
    }

    public double[] getValues()
    {
        return eDA.getElements();
    }

    public double[] getSortedValues()
    {
        double sort[] = getValues();
        Arrays.sort(sort);
        return sort;
    }

    public double getElement(int index)
    {
        return eDA.getElement(index);
    }

    public double getPercentile(double p)
        throws MathIllegalStateException, MathIllegalArgumentException
    {
        if(percentileImpl instanceof Percentile)
            ((Percentile)percentileImpl).setQuantile(p);
        else
            try
            {
                percentileImpl.getClass().getMethod("setQuantile", new Class[] {
                    Double.TYPE
                }).invoke(percentileImpl, new Object[] {
                    Double.valueOf(p)
                });
            }
            catch(NoSuchMethodException e1)
            {
                throw new MathIllegalStateException(LocalizedFormats.PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD, new Object[] {
                    percentileImpl.getClass().getName(), "setQuantile"
                });
            }
            catch(IllegalAccessException e2)
            {
                throw new MathIllegalStateException(LocalizedFormats.PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD, new Object[] {
                    "setQuantile", percentileImpl.getClass().getName()
                });
            }
            catch(InvocationTargetException e3)
            {
                throw new IllegalStateException(e3.getCause());
            }
        return apply(percentileImpl);
    }

    public String toString()
    {
        StringBuilder outBuffer = new StringBuilder();
        String endl = "\n";
        outBuffer.append("DescriptiveStatistics:").append(endl);
        outBuffer.append("n: ").append(getN()).append(endl);
        outBuffer.append("min: ").append(getMin()).append(endl);
        outBuffer.append("max: ").append(getMax()).append(endl);
        outBuffer.append("mean: ").append(getMean()).append(endl);
        outBuffer.append("std dev: ").append(getStandardDeviation()).append(endl);
        try
        {
            outBuffer.append("median: ").append(getPercentile(50D)).append(endl);
        }
        catch(MathIllegalStateException ex)
        {
            outBuffer.append("median: unavailable").append(endl);
        }
        outBuffer.append("skewness: ").append(getSkewness()).append(endl);
        outBuffer.append("kurtosis: ").append(getKurtosis()).append(endl);
        return outBuffer.toString();
    }

    public double apply(UnivariateStatistic stat)
    {
        return eDA.compute(stat);
    }

    public synchronized UnivariateStatistic getMeanImpl()
    {
        return meanImpl;
    }

    public synchronized void setMeanImpl(UnivariateStatistic meanImpl)
    {
        this.meanImpl = meanImpl;
    }

    public synchronized UnivariateStatistic getGeometricMeanImpl()
    {
        return geometricMeanImpl;
    }

    public synchronized void setGeometricMeanImpl(UnivariateStatistic geometricMeanImpl)
    {
        this.geometricMeanImpl = geometricMeanImpl;
    }

    public synchronized UnivariateStatistic getKurtosisImpl()
    {
        return kurtosisImpl;
    }

    public synchronized void setKurtosisImpl(UnivariateStatistic kurtosisImpl)
    {
        this.kurtosisImpl = kurtosisImpl;
    }

    public synchronized UnivariateStatistic getMaxImpl()
    {
        return maxImpl;
    }

    public synchronized void setMaxImpl(UnivariateStatistic maxImpl)
    {
        this.maxImpl = maxImpl;
    }

    public synchronized UnivariateStatistic getMinImpl()
    {
        return minImpl;
    }

    public synchronized void setMinImpl(UnivariateStatistic minImpl)
    {
        this.minImpl = minImpl;
    }

    public synchronized UnivariateStatistic getPercentileImpl()
    {
        return percentileImpl;
    }

    public synchronized void setPercentileImpl(UnivariateStatistic percentileImpl)
        throws MathIllegalArgumentException
    {
        try
        {
            percentileImpl.getClass().getMethod("setQuantile", new Class[] {
                Double.TYPE
            }).invoke(percentileImpl, new Object[] {
                Double.valueOf(50D)
            });
        }
        catch(NoSuchMethodException e1)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.PERCENTILE_IMPLEMENTATION_UNSUPPORTED_METHOD, new Object[] {
                percentileImpl.getClass().getName(), "setQuantile"
            });
        }
        catch(IllegalAccessException e2)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.PERCENTILE_IMPLEMENTATION_CANNOT_ACCESS_METHOD, new Object[] {
                "setQuantile", percentileImpl.getClass().getName()
            });
        }
        catch(InvocationTargetException e3)
        {
            throw new IllegalArgumentException(e3.getCause());
        }
        this.percentileImpl = percentileImpl;
    }

    public synchronized UnivariateStatistic getSkewnessImpl()
    {
        return skewnessImpl;
    }

    public synchronized void setSkewnessImpl(UnivariateStatistic skewnessImpl)
    {
        this.skewnessImpl = skewnessImpl;
    }

    public synchronized UnivariateStatistic getVarianceImpl()
    {
        return varianceImpl;
    }

    public synchronized void setVarianceImpl(UnivariateStatistic varianceImpl)
    {
        this.varianceImpl = varianceImpl;
    }

    public synchronized UnivariateStatistic getSumsqImpl()
    {
        return sumsqImpl;
    }

    public synchronized void setSumsqImpl(UnivariateStatistic sumsqImpl)
    {
        this.sumsqImpl = sumsqImpl;
    }

    public synchronized UnivariateStatistic getSumImpl()
    {
        return sumImpl;
    }

    public synchronized void setSumImpl(UnivariateStatistic sumImpl)
    {
        this.sumImpl = sumImpl;
    }

    public DescriptiveStatistics copy()
    {
        DescriptiveStatistics result = new DescriptiveStatistics();
        copy(this, result);
        return result;
    }

    public static void copy(DescriptiveStatistics source, DescriptiveStatistics dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.eDA = source.eDA.copy();
        dest.windowSize = source.windowSize;
        dest.maxImpl = source.maxImpl.copy();
        dest.meanImpl = source.meanImpl.copy();
        dest.minImpl = source.minImpl.copy();
        dest.sumImpl = source.sumImpl.copy();
        dest.varianceImpl = source.varianceImpl.copy();
        dest.sumsqImpl = source.sumsqImpl.copy();
        dest.geometricMeanImpl = source.geometricMeanImpl.copy();
        dest.kurtosisImpl = source.kurtosisImpl;
        dest.skewnessImpl = source.skewnessImpl;
        dest.percentileImpl = source.percentileImpl;
    }

    public static final int INFINITE_WINDOW = -1;
    private static final long serialVersionUID = 0x395b9ac8227c57e8L;
    private static final String SET_QUANTILE_METHOD_NAME = "setQuantile";
    protected int windowSize;
    private ResizableDoubleArray eDA;
    private UnivariateStatistic meanImpl;
    private UnivariateStatistic geometricMeanImpl;
    private UnivariateStatistic kurtosisImpl;
    private UnivariateStatistic maxImpl;
    private UnivariateStatistic minImpl;
    private UnivariateStatistic percentileImpl;
    private UnivariateStatistic skewnessImpl;
    private UnivariateStatistic varianceImpl;
    private UnivariateStatistic sumsqImpl;
    private UnivariateStatistic sumImpl;
}
