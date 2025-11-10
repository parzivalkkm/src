// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Covariance.java

package org.apache.commons.math3.stat.correlation;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.BlockRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.descriptive.moment.Mean;
import org.apache.commons.math3.stat.descriptive.moment.Variance;

public class Covariance
{

    public Covariance()
    {
        covarianceMatrix = null;
        n = 0;
    }

    public Covariance(double data[][], boolean biasCorrected)
        throws MathIllegalArgumentException, NotStrictlyPositiveException
    {
        this(((RealMatrix) (new BlockRealMatrix(data))), biasCorrected);
    }

    public Covariance(double data[][])
        throws MathIllegalArgumentException, NotStrictlyPositiveException
    {
        this(data, true);
    }

    public Covariance(RealMatrix matrix, boolean biasCorrected)
        throws MathIllegalArgumentException
    {
        checkSufficientData(matrix);
        n = matrix.getRowDimension();
        covarianceMatrix = computeCovarianceMatrix(matrix, biasCorrected);
    }

    public Covariance(RealMatrix matrix)
        throws MathIllegalArgumentException
    {
        this(matrix, true);
    }

    public RealMatrix getCovarianceMatrix()
    {
        return covarianceMatrix;
    }

    public int getN()
    {
        return n;
    }

    protected RealMatrix computeCovarianceMatrix(RealMatrix matrix, boolean biasCorrected)
        throws MathIllegalArgumentException
    {
        int dimension = matrix.getColumnDimension();
        Variance variance = new Variance(biasCorrected);
        RealMatrix outMatrix = new BlockRealMatrix(dimension, dimension);
        for(int i = 0; i < dimension; i++)
        {
            for(int j = 0; j < i; j++)
            {
                double cov = covariance(matrix.getColumn(i), matrix.getColumn(j), biasCorrected);
                outMatrix.setEntry(i, j, cov);
                outMatrix.setEntry(j, i, cov);
            }

            outMatrix.setEntry(i, i, variance.evaluate(matrix.getColumn(i)));
        }

        return outMatrix;
    }

    protected RealMatrix computeCovarianceMatrix(RealMatrix matrix)
        throws MathIllegalArgumentException
    {
        return computeCovarianceMatrix(matrix, true);
    }

    protected RealMatrix computeCovarianceMatrix(double data[][], boolean biasCorrected)
        throws MathIllegalArgumentException, NotStrictlyPositiveException
    {
        return computeCovarianceMatrix(((RealMatrix) (new BlockRealMatrix(data))), biasCorrected);
    }

    protected RealMatrix computeCovarianceMatrix(double data[][])
        throws MathIllegalArgumentException, NotStrictlyPositiveException
    {
        return computeCovarianceMatrix(data, true);
    }

    public double covariance(double xArray[], double yArray[], boolean biasCorrected)
        throws MathIllegalArgumentException
    {
        Mean mean = new Mean();
        double result = 0.0D;
        int length = xArray.length;
        if(length != yArray.length)
            throw new MathIllegalArgumentException(LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE, new Object[] {
                Integer.valueOf(length), Integer.valueOf(yArray.length)
            });
        if(length < 2)
            throw new MathIllegalArgumentException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, new Object[] {
                Integer.valueOf(length), Integer.valueOf(2)
            });
        double xMean = mean.evaluate(xArray);
        double yMean = mean.evaluate(yArray);
        for(int i = 0; i < length; i++)
        {
            double xDev = xArray[i] - xMean;
            double yDev = yArray[i] - yMean;
            result += (xDev * yDev - result) / (double)(i + 1);
        }

        return biasCorrected ? result * ((double)length / (double)(length - 1)) : result;
    }

    public double covariance(double xArray[], double yArray[])
        throws MathIllegalArgumentException
    {
        return covariance(xArray, yArray, true);
    }

    private void checkSufficientData(RealMatrix matrix)
        throws MathIllegalArgumentException
    {
        int nRows = matrix.getRowDimension();
        int nCols = matrix.getColumnDimension();
        if(nRows < 2 || nCols < 1)
            throw new MathIllegalArgumentException(LocalizedFormats.INSUFFICIENT_ROWS_AND_COLUMNS, new Object[] {
                Integer.valueOf(nRows), Integer.valueOf(nCols)
            });
        else
            return;
    }

    private final RealMatrix covarianceMatrix;
    private final int n;
}
