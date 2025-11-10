// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChiSquareTest.java

package org.apache.commons.math3.stat.inference;

import org.apache.commons.math3.distribution.ChiSquaredDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

public class ChiSquareTest
{

    public ChiSquareTest()
    {
    }

    public double chiSquare(double expected[], long observed[])
        throws NotPositiveException, NotStrictlyPositiveException, DimensionMismatchException
    {
        if(expected.length < 2)
            throw new DimensionMismatchException(expected.length, 2);
        if(expected.length != observed.length)
            throw new DimensionMismatchException(expected.length, observed.length);
        MathArrays.checkPositive(expected);
        MathArrays.checkNonNegative(observed);
        double sumExpected = 0.0D;
        double sumObserved = 0.0D;
        for(int i = 0; i < observed.length; i++)
        {
            sumExpected += expected[i];
            sumObserved += observed[i];
        }

        double ratio = 1.0D;
        boolean rescale = false;
        if(FastMath.abs(sumExpected - sumObserved) > 1.0000000000000001E-005D)
        {
            ratio = sumObserved / sumExpected;
            rescale = true;
        }
        double sumSq = 0.0D;
        for(int i = 0; i < observed.length; i++)
            if(rescale)
            {
                double dev = (double)observed[i] - ratio * expected[i];
                sumSq += (dev * dev) / (ratio * expected[i]);
            } else
            {
                double dev = (double)observed[i] - expected[i];
                sumSq += (dev * dev) / expected[i];
            }

        return sumSq;
    }

    public double chiSquareTest(double expected[], long observed[])
        throws NotPositiveException, NotStrictlyPositiveException, DimensionMismatchException, MaxCountExceededException
    {
        ChiSquaredDistribution distribution = new ChiSquaredDistribution(null, (double)expected.length - 1.0D);
        return 1.0D - distribution.cumulativeProbability(chiSquare(expected, observed));
    }

    public boolean chiSquareTest(double expected[], long observed[], double alpha)
        throws NotPositiveException, NotStrictlyPositiveException, DimensionMismatchException, OutOfRangeException, MaxCountExceededException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUND_SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D));
        else
            return chiSquareTest(expected, observed) < alpha;
    }

    public double chiSquare(long counts[][])
        throws NullArgumentException, NotPositiveException, DimensionMismatchException
    {
        checkArray(counts);
        int nRows = counts.length;
        int nCols = counts[0].length;
        double rowSum[] = new double[nRows];
        double colSum[] = new double[nCols];
        double total = 0.0D;
        for(int row = 0; row < nRows; row++)
        {
            for(int col = 0; col < nCols; col++)
            {
                rowSum[row] += counts[row][col];
                colSum[col] += counts[row][col];
                total += counts[row][col];
            }

        }

        double sumSq = 0.0D;
        double expected = 0.0D;
        for(int row = 0; row < nRows; row++)
        {
            for(int col = 0; col < nCols; col++)
            {
                expected = (rowSum[row] * colSum[col]) / total;
                sumSq += (((double)counts[row][col] - expected) * ((double)counts[row][col] - expected)) / expected;
            }

        }

        return sumSq;
    }

    public double chiSquareTest(long counts[][])
        throws NullArgumentException, DimensionMismatchException, NotPositiveException, MaxCountExceededException
    {
        checkArray(counts);
        double df = ((double)counts.length - 1.0D) * ((double)counts[0].length - 1.0D);
        ChiSquaredDistribution distribution = new ChiSquaredDistribution(df);
        return 1.0D - distribution.cumulativeProbability(chiSquare(counts));
    }

    public boolean chiSquareTest(long counts[][], double alpha)
        throws NullArgumentException, DimensionMismatchException, NotPositiveException, OutOfRangeException, MaxCountExceededException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUND_SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D));
        else
            return chiSquareTest(counts) < alpha;
    }

    public double chiSquareDataSetsComparison(long observed1[], long observed2[])
        throws DimensionMismatchException, NotPositiveException, ZeroException
    {
        if(observed1.length < 2)
            throw new DimensionMismatchException(observed1.length, 2);
        if(observed1.length != observed2.length)
            throw new DimensionMismatchException(observed1.length, observed2.length);
        MathArrays.checkNonNegative(observed1);
        MathArrays.checkNonNegative(observed2);
        long countSum1 = 0L;
        long countSum2 = 0L;
        boolean unequalCounts = false;
        double weight = 0.0D;
        for(int i = 0; i < observed1.length; i++)
        {
            countSum1 += observed1[i];
            countSum2 += observed2[i];
        }

        if(countSum1 == 0L || countSum2 == 0L)
            throw new ZeroException();
        unequalCounts = countSum1 != countSum2;
        if(unequalCounts)
            weight = FastMath.sqrt((double)countSum1 / (double)countSum2);
        double sumSq = 0.0D;
        double dev = 0.0D;
        double obs1 = 0.0D;
        double obs2 = 0.0D;
        for(int i = 0; i < observed1.length; i++)
        {
            if(observed1[i] == 0L && observed2[i] == 0L)
                throw new ZeroException(LocalizedFormats.OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY, new Object[] {
                    Integer.valueOf(i)
                });
            obs1 = observed1[i];
            obs2 = observed2[i];
            if(unequalCounts)
                dev = obs1 / weight - obs2 * weight;
            else
                dev = obs1 - obs2;
            sumSq += (dev * dev) / (obs1 + obs2);
        }

        return sumSq;
    }

    public double chiSquareTestDataSetsComparison(long observed1[], long observed2[])
        throws DimensionMismatchException, NotPositiveException, ZeroException, MaxCountExceededException
    {
        ChiSquaredDistribution distribution = new ChiSquaredDistribution(null, (double)observed1.length - 1.0D);
        return 1.0D - distribution.cumulativeProbability(chiSquareDataSetsComparison(observed1, observed2));
    }

    public boolean chiSquareTestDataSetsComparison(long observed1[], long observed2[], double alpha)
        throws DimensionMismatchException, NotPositiveException, ZeroException, OutOfRangeException, MaxCountExceededException
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUND_SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D));
        else
            return chiSquareTestDataSetsComparison(observed1, observed2) < alpha;
    }

    private void checkArray(long in[][])
        throws NullArgumentException, DimensionMismatchException, NotPositiveException
    {
        if(in.length < 2)
            throw new DimensionMismatchException(in.length, 2);
        if(in[0].length < 2)
        {
            throw new DimensionMismatchException(in[0].length, 2);
        } else
        {
            MathArrays.checkRectangular(in);
            MathArrays.checkNonNegative(in);
            return;
        }
    }
}
