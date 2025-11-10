// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateSummaryStatistics.java

package org.apache.commons.math3.stat.descriptive;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.descriptive.moment.GeometricMean;
import org.apache.commons.math3.stat.descriptive.moment.Mean;
import org.apache.commons.math3.stat.descriptive.moment.VectorialCovariance;
import org.apache.commons.math3.stat.descriptive.rank.Max;
import org.apache.commons.math3.stat.descriptive.rank.Min;
import org.apache.commons.math3.stat.descriptive.summary.Sum;
import org.apache.commons.math3.stat.descriptive.summary.SumOfLogs;
import org.apache.commons.math3.stat.descriptive.summary.SumOfSquares;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.stat.descriptive:
//            StorelessUnivariateStatistic, StatisticalMultivariateSummary

public class MultivariateSummaryStatistics
    implements StatisticalMultivariateSummary, Serializable
{

    public MultivariateSummaryStatistics(int k, boolean isCovarianceBiasCorrected)
    {
        n = 0L;
        this.k = k;
        sumImpl = new StorelessUnivariateStatistic[k];
        sumSqImpl = new StorelessUnivariateStatistic[k];
        minImpl = new StorelessUnivariateStatistic[k];
        maxImpl = new StorelessUnivariateStatistic[k];
        sumLogImpl = new StorelessUnivariateStatistic[k];
        geoMeanImpl = new StorelessUnivariateStatistic[k];
        meanImpl = new StorelessUnivariateStatistic[k];
        for(int i = 0; i < k; i++)
        {
            sumImpl[i] = new Sum();
            sumSqImpl[i] = new SumOfSquares();
            minImpl[i] = new Min();
            maxImpl[i] = new Max();
            sumLogImpl[i] = new SumOfLogs();
            geoMeanImpl[i] = new GeometricMean();
            meanImpl[i] = new Mean();
        }

        covarianceImpl = new VectorialCovariance(k, isCovarianceBiasCorrected);
    }

    public void addValue(double value[])
        throws DimensionMismatchException
    {
        checkDimension(value.length);
        for(int i = 0; i < k; i++)
        {
            double v = value[i];
            sumImpl[i].increment(v);
            sumSqImpl[i].increment(v);
            minImpl[i].increment(v);
            maxImpl[i].increment(v);
            sumLogImpl[i].increment(v);
            geoMeanImpl[i].increment(v);
            meanImpl[i].increment(v);
        }

        covarianceImpl.increment(value);
        n++;
    }

    public int getDimension()
    {
        return k;
    }

    public long getN()
    {
        return n;
    }

    private double[] getResults(StorelessUnivariateStatistic stats[])
    {
        double results[] = new double[stats.length];
        for(int i = 0; i < results.length; i++)
            results[i] = stats[i].getResult();

        return results;
    }

    public double[] getSum()
    {
        return getResults(sumImpl);
    }

    public double[] getSumSq()
    {
        return getResults(sumSqImpl);
    }

    public double[] getSumLog()
    {
        return getResults(sumLogImpl);
    }

    public double[] getMean()
    {
        return getResults(meanImpl);
    }

    public double[] getStandardDeviation()
    {
        double stdDev[] = new double[k];
        if(getN() < 1L)
            Arrays.fill(stdDev, (0.0D / 0.0D));
        else
        if(getN() < 2L)
        {
            Arrays.fill(stdDev, 0.0D);
        } else
        {
            RealMatrix matrix = covarianceImpl.getResult();
            for(int i = 0; i < k; i++)
                stdDev[i] = FastMath.sqrt(matrix.getEntry(i, i));

        }
        return stdDev;
    }

    public RealMatrix getCovariance()
    {
        return covarianceImpl.getResult();
    }

    public double[] getMax()
    {
        return getResults(maxImpl);
    }

    public double[] getMin()
    {
        return getResults(minImpl);
    }

    public double[] getGeometricMean()
    {
        return getResults(geoMeanImpl);
    }

    public String toString()
    {
        String separator = ", ";
        String suffix = System.getProperty("line.separator");
        StringBuilder outBuffer = new StringBuilder();
        outBuffer.append((new StringBuilder()).append("MultivariateSummaryStatistics:").append(suffix).toString());
        outBuffer.append((new StringBuilder()).append("n: ").append(getN()).append(suffix).toString());
        append(outBuffer, getMin(), "min: ", ", ", suffix);
        append(outBuffer, getMax(), "max: ", ", ", suffix);
        append(outBuffer, getMean(), "mean: ", ", ", suffix);
        append(outBuffer, getGeometricMean(), "geometric mean: ", ", ", suffix);
        append(outBuffer, getSumSq(), "sum of squares: ", ", ", suffix);
        append(outBuffer, getSumLog(), "sum of logarithms: ", ", ", suffix);
        append(outBuffer, getStandardDeviation(), "standard deviation: ", ", ", suffix);
        outBuffer.append((new StringBuilder()).append("covariance: ").append(getCovariance().toString()).append(suffix).toString());
        return outBuffer.toString();
    }

    private void append(StringBuilder buffer, double data[], String prefix, String separator, String suffix)
    {
        buffer.append(prefix);
        for(int i = 0; i < data.length; i++)
        {
            if(i > 0)
                buffer.append(separator);
            buffer.append(data[i]);
        }

        buffer.append(suffix);
    }

    public void clear()
    {
        n = 0L;
        for(int i = 0; i < k; i++)
        {
            minImpl[i].clear();
            maxImpl[i].clear();
            sumImpl[i].clear();
            sumLogImpl[i].clear();
            sumSqImpl[i].clear();
            geoMeanImpl[i].clear();
            meanImpl[i].clear();
        }

        covarianceImpl.clear();
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof MultivariateSummaryStatistics))
        {
            return false;
        } else
        {
            MultivariateSummaryStatistics stat = (MultivariateSummaryStatistics)object;
            return MathArrays.equalsIncludingNaN(stat.getGeometricMean(), getGeometricMean()) && MathArrays.equalsIncludingNaN(stat.getMax(), getMax()) && MathArrays.equalsIncludingNaN(stat.getMean(), getMean()) && MathArrays.equalsIncludingNaN(stat.getMin(), getMin()) && Precision.equalsIncludingNaN(stat.getN(), getN()) && MathArrays.equalsIncludingNaN(stat.getSum(), getSum()) && MathArrays.equalsIncludingNaN(stat.getSumSq(), getSumSq()) && MathArrays.equalsIncludingNaN(stat.getSumLog(), getSumLog()) && stat.getCovariance().equals(getCovariance());
        }
    }

    public int hashCode()
    {
        int result = 31 + MathUtils.hash(getGeometricMean());
        result = result * 31 + MathUtils.hash(getGeometricMean());
        result = result * 31 + MathUtils.hash(getMax());
        result = result * 31 + MathUtils.hash(getMean());
        result = result * 31 + MathUtils.hash(getMin());
        result = result * 31 + MathUtils.hash(getN());
        result = result * 31 + MathUtils.hash(getSum());
        result = result * 31 + MathUtils.hash(getSumSq());
        result = result * 31 + MathUtils.hash(getSumLog());
        result = result * 31 + getCovariance().hashCode();
        return result;
    }

    private void setImpl(StorelessUnivariateStatistic newImpl[], StorelessUnivariateStatistic oldImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        checkEmpty();
        checkDimension(newImpl.length);
        System.arraycopy(newImpl, 0, oldImpl, 0, newImpl.length);
    }

    public StorelessUnivariateStatistic[] getSumImpl()
    {
        return (StorelessUnivariateStatistic[])sumImpl.clone();
    }

    public void setSumImpl(StorelessUnivariateStatistic sumImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(sumImpl, this.sumImpl);
    }

    public StorelessUnivariateStatistic[] getSumsqImpl()
    {
        return (StorelessUnivariateStatistic[])sumSqImpl.clone();
    }

    public void setSumsqImpl(StorelessUnivariateStatistic sumsqImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(sumsqImpl, sumSqImpl);
    }

    public StorelessUnivariateStatistic[] getMinImpl()
    {
        return (StorelessUnivariateStatistic[])minImpl.clone();
    }

    public void setMinImpl(StorelessUnivariateStatistic minImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(minImpl, this.minImpl);
    }

    public StorelessUnivariateStatistic[] getMaxImpl()
    {
        return (StorelessUnivariateStatistic[])maxImpl.clone();
    }

    public void setMaxImpl(StorelessUnivariateStatistic maxImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(maxImpl, this.maxImpl);
    }

    public StorelessUnivariateStatistic[] getSumLogImpl()
    {
        return (StorelessUnivariateStatistic[])sumLogImpl.clone();
    }

    public void setSumLogImpl(StorelessUnivariateStatistic sumLogImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(sumLogImpl, this.sumLogImpl);
    }

    public StorelessUnivariateStatistic[] getGeoMeanImpl()
    {
        return (StorelessUnivariateStatistic[])geoMeanImpl.clone();
    }

    public void setGeoMeanImpl(StorelessUnivariateStatistic geoMeanImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(geoMeanImpl, this.geoMeanImpl);
    }

    public StorelessUnivariateStatistic[] getMeanImpl()
    {
        return (StorelessUnivariateStatistic[])meanImpl.clone();
    }

    public void setMeanImpl(StorelessUnivariateStatistic meanImpl[])
        throws MathIllegalStateException, DimensionMismatchException
    {
        setImpl(meanImpl, this.meanImpl);
    }

    private void checkEmpty()
        throws MathIllegalStateException
    {
        if(n > 0L)
            throw new MathIllegalStateException(LocalizedFormats.VALUES_ADDED_BEFORE_CONFIGURING_STATISTIC, new Object[] {
                Long.valueOf(n)
            });
        else
            return;
    }

    private void checkDimension(int dimension)
        throws DimensionMismatchException
    {
        if(dimension != k)
            throw new DimensionMismatchException(dimension, k);
        else
            return;
    }

    private static final long serialVersionUID = 0x1f8769bfad0f29deL;
    private int k;
    private long n;
    private StorelessUnivariateStatistic sumImpl[];
    private StorelessUnivariateStatistic sumSqImpl[];
    private StorelessUnivariateStatistic minImpl[];
    private StorelessUnivariateStatistic maxImpl[];
    private StorelessUnivariateStatistic sumLogImpl[];
    private StorelessUnivariateStatistic geoMeanImpl[];
    private StorelessUnivariateStatistic meanImpl[];
    private VectorialCovariance covarianceImpl;
}
