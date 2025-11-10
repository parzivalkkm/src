// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PearsonsCorrelation.java

package org.apache.commons.math3.stat.correlation;

import org.apache.commons.math3.distribution.TDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.BlockRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.regression.SimpleRegression;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.correlation:
//            Covariance

public class PearsonsCorrelation
{

    public PearsonsCorrelation()
    {
        correlationMatrix = null;
        nObs = 0;
    }

    public PearsonsCorrelation(double data[][])
    {
        this(((RealMatrix) (new BlockRealMatrix(data))));
    }

    public PearsonsCorrelation(RealMatrix matrix)
    {
        nObs = matrix.getRowDimension();
        correlationMatrix = computeCorrelationMatrix(matrix);
    }

    public PearsonsCorrelation(Covariance covariance)
    {
        RealMatrix covarianceMatrix = covariance.getCovarianceMatrix();
        if(covarianceMatrix == null)
        {
            throw new NullArgumentException(LocalizedFormats.COVARIANCE_MATRIX, new Object[0]);
        } else
        {
            nObs = covariance.getN();
            correlationMatrix = covarianceToCorrelation(covarianceMatrix);
            return;
        }
    }

    public PearsonsCorrelation(RealMatrix covarianceMatrix, int numberOfObservations)
    {
        nObs = numberOfObservations;
        correlationMatrix = covarianceToCorrelation(covarianceMatrix);
    }

    public RealMatrix getCorrelationMatrix()
    {
        return correlationMatrix;
    }

    public RealMatrix getCorrelationStandardErrors()
    {
        int nVars = correlationMatrix.getColumnDimension();
        double out[][] = new double[nVars][nVars];
        for(int i = 0; i < nVars; i++)
        {
            for(int j = 0; j < nVars; j++)
            {
                double r = correlationMatrix.getEntry(i, j);
                out[i][j] = FastMath.sqrt((1.0D - r * r) / (double)(nObs - 2));
            }

        }

        return new BlockRealMatrix(out);
    }

    public RealMatrix getCorrelationPValues()
    {
        TDistribution tDistribution = new TDistribution(nObs - 2);
        int nVars = correlationMatrix.getColumnDimension();
        double out[][] = new double[nVars][nVars];
        for(int i = 0; i < nVars; i++)
        {
            for(int j = 0; j < nVars; j++)
                if(i == j)
                {
                    out[i][j] = 0.0D;
                } else
                {
                    double r = correlationMatrix.getEntry(i, j);
                    double t = FastMath.abs(r * FastMath.sqrt((double)(nObs - 2) / (1.0D - r * r)));
                    out[i][j] = 2D * tDistribution.cumulativeProbability(-t);
                }

        }

        return new BlockRealMatrix(out);
    }

    public RealMatrix computeCorrelationMatrix(RealMatrix matrix)
    {
        checkSufficientData(matrix);
        int nVars = matrix.getColumnDimension();
        RealMatrix outMatrix = new BlockRealMatrix(nVars, nVars);
        for(int i = 0; i < nVars; i++)
        {
            for(int j = 0; j < i; j++)
            {
                double corr = correlation(matrix.getColumn(i), matrix.getColumn(j));
                outMatrix.setEntry(i, j, corr);
                outMatrix.setEntry(j, i, corr);
            }

            outMatrix.setEntry(i, i, 1.0D);
        }

        return outMatrix;
    }

    public RealMatrix computeCorrelationMatrix(double data[][])
    {
        return computeCorrelationMatrix(((RealMatrix) (new BlockRealMatrix(data))));
    }

    public double correlation(double xArray[], double yArray[])
    {
        SimpleRegression regression = new SimpleRegression();
        if(xArray.length != yArray.length)
            throw new DimensionMismatchException(xArray.length, yArray.length);
        if(xArray.length < 2)
            throw new MathIllegalArgumentException(LocalizedFormats.INSUFFICIENT_DIMENSION, new Object[] {
                Integer.valueOf(xArray.length), Integer.valueOf(2)
            });
        for(int i = 0; i < xArray.length; i++)
            regression.addData(xArray[i], yArray[i]);

        return regression.getR();
    }

    public RealMatrix covarianceToCorrelation(RealMatrix covarianceMatrix)
    {
        int nVars = covarianceMatrix.getColumnDimension();
        RealMatrix outMatrix = new BlockRealMatrix(nVars, nVars);
        for(int i = 0; i < nVars; i++)
        {
            double sigma = FastMath.sqrt(covarianceMatrix.getEntry(i, i));
            outMatrix.setEntry(i, i, 1.0D);
            for(int j = 0; j < i; j++)
            {
                double entry = covarianceMatrix.getEntry(i, j) / (sigma * FastMath.sqrt(covarianceMatrix.getEntry(j, j)));
                outMatrix.setEntry(i, j, entry);
                outMatrix.setEntry(j, i, entry);
            }

        }

        return outMatrix;
    }

    private void checkSufficientData(RealMatrix matrix)
    {
        int nRows = matrix.getRowDimension();
        int nCols = matrix.getColumnDimension();
        if(nRows < 2 || nCols < 2)
            throw new MathIllegalArgumentException(LocalizedFormats.INSUFFICIENT_ROWS_AND_COLUMNS, new Object[] {
                Integer.valueOf(nRows), Integer.valueOf(nCols)
            });
        else
            return;
    }

    private final RealMatrix correlationMatrix;
    private final int nObs;
}
