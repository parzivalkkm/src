// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegressionResults.java

package org.apache.commons.math3.stat.regression;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

public class RegressionResults
    implements Serializable
{

    private RegressionResults()
    {
        parameters = null;
        varCovData = (double[][])null;
        rank = -1;
        nobs = -1L;
        containsConstant = false;
        isSymmetricVCD = false;
        globalFitInfo = null;
    }

    public RegressionResults(double parameters[], double varcov[][], boolean isSymmetricCompressed, long nobs, int rank, double sumy, double sumysq, double sse, boolean containsConstant, boolean copyData)
    {
        if(copyData)
        {
            this.parameters = MathArrays.copyOf(parameters);
            varCovData = new double[varcov.length][];
            for(int i = 0; i < varcov.length; i++)
                varCovData[i] = MathArrays.copyOf(varcov[i]);

        } else
        {
            this.parameters = parameters;
            varCovData = varcov;
        }
        isSymmetricVCD = isSymmetricCompressed;
        this.nobs = nobs;
        this.rank = rank;
        this.containsConstant = containsConstant;
        globalFitInfo = new double[5];
        Arrays.fill(globalFitInfo, (0.0D / 0.0D));
        if(rank > 0)
            globalFitInfo[1] = containsConstant ? sumysq - (sumy * sumy) / (double)nobs : sumysq;
        globalFitInfo[0] = sse;
        globalFitInfo[3] = globalFitInfo[0] / (double)(nobs - (long)rank);
        globalFitInfo[2] = 1.0D - globalFitInfo[0] / globalFitInfo[1];
        if(!containsConstant)
            globalFitInfo[4] = 1.0D - (1.0D - globalFitInfo[2]) * ((double)nobs / (double)(nobs - (long)rank));
        else
            globalFitInfo[4] = 1.0D - (sse * ((double)nobs - 1.0D)) / (globalFitInfo[1] * (double)(nobs - (long)rank));
    }

    public double getParameterEstimate(int index)
        throws OutOfRangeException
    {
        if(parameters == null)
            return (0.0D / 0.0D);
        if(index < 0 || index >= parameters.length)
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(parameters.length - 1));
        else
            return parameters[index];
    }

    public double[] getParameterEstimates()
    {
        if(parameters == null)
            return null;
        else
            return MathArrays.copyOf(parameters);
    }

    public double getStdErrorOfEstimate(int index)
        throws OutOfRangeException
    {
        if(parameters == null)
            return (0.0D / 0.0D);
        if(index < 0 || index >= parameters.length)
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(parameters.length - 1));
        double var = getVcvElement(index, index);
        if(!Double.isNaN(var) && var > 4.9406564584124654E-324D)
            return FastMath.sqrt(var);
        else
            return (0.0D / 0.0D);
    }

    public double[] getStdErrorOfEstimates()
    {
        if(parameters == null)
            return null;
        double se[] = new double[parameters.length];
        for(int i = 0; i < parameters.length; i++)
        {
            double var = getVcvElement(i, i);
            if(!Double.isNaN(var) && var > 4.9406564584124654E-324D)
                se[i] = FastMath.sqrt(var);
            else
                se[i] = (0.0D / 0.0D);
        }

        return se;
    }

    public double getCovarianceOfParameters(int i, int j)
        throws OutOfRangeException
    {
        if(parameters == null)
            return (0.0D / 0.0D);
        if(i < 0 || i >= parameters.length)
            throw new OutOfRangeException(Integer.valueOf(i), Integer.valueOf(0), Integer.valueOf(parameters.length - 1));
        if(j < 0 || j >= parameters.length)
            throw new OutOfRangeException(Integer.valueOf(j), Integer.valueOf(0), Integer.valueOf(parameters.length - 1));
        else
            return getVcvElement(i, j);
    }

    public int getNumberOfParameters()
    {
        if(parameters == null)
            return -1;
        else
            return parameters.length;
    }

    public long getN()
    {
        return nobs;
    }

    public double getTotalSumSquares()
    {
        return globalFitInfo[1];
    }

    public double getRegressionSumSquares()
    {
        return globalFitInfo[1] - globalFitInfo[0];
    }

    public double getErrorSumSquares()
    {
        return globalFitInfo[0];
    }

    public double getMeanSquareError()
    {
        return globalFitInfo[3];
    }

    public double getRSquared()
    {
        return globalFitInfo[2];
    }

    public double getAdjustedRSquared()
    {
        return globalFitInfo[4];
    }

    public boolean hasIntercept()
    {
        return containsConstant;
    }

    private double getVcvElement(int i, int j)
    {
        if(isSymmetricVCD)
        {
            if(varCovData.length > 1)
            {
                if(i == j)
                    return varCovData[i][i];
                if(i >= varCovData[j].length)
                    return varCovData[i][j];
                else
                    return varCovData[j][i];
            }
            if(i > j)
                return varCovData[0][((i + 1) * i) / 2 + j];
            else
                return varCovData[0][((j + 1) * j) / 2 + i];
        } else
        {
            return varCovData[i][j];
        }
    }

    private static final int SSE_IDX = 0;
    private static final int SST_IDX = 1;
    private static final int RSQ_IDX = 2;
    private static final int MSE_IDX = 3;
    private static final int ADJRSQ_IDX = 4;
    private static final long serialVersionUID = 1L;
    private final double parameters[];
    private final double varCovData[][];
    private final boolean isSymmetricVCD;
    private final int rank;
    private final long nobs;
    private final boolean containsConstant;
    private final double globalFitInfo[];
}
