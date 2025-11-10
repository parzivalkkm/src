// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultipleLinearRegression.java

package org.apache.commons.math3.stat.regression;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.stat.descriptive.moment.Variance;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.regression:
//            MultipleLinearRegression

public abstract class AbstractMultipleLinearRegression
    implements MultipleLinearRegression
{

    public AbstractMultipleLinearRegression()
    {
        noIntercept = false;
    }

    protected RealMatrix getX()
    {
        return xMatrix;
    }

    protected RealVector getY()
    {
        return yVector;
    }

    public boolean isNoIntercept()
    {
        return noIntercept;
    }

    public void setNoIntercept(boolean noIntercept)
    {
        this.noIntercept = noIntercept;
    }

    public void newSampleData(double data[], int nobs, int nvars)
    {
        if(data == null)
            throw new NullArgumentException();
        if(data.length != nobs * (nvars + 1))
            throw new DimensionMismatchException(data.length, nobs * (nvars + 1));
        if(nobs <= nvars)
            throw new InsufficientDataException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, new Object[] {
                Integer.valueOf(nobs), Integer.valueOf(nvars + 1)
            });
        double y[] = new double[nobs];
        int cols = noIntercept ? nvars : nvars + 1;
        double x[][] = new double[nobs][cols];
        int pointer = 0;
        for(int i = 0; i < nobs; i++)
        {
            y[i] = data[pointer++];
            if(!noIntercept)
                x[i][0] = 1.0D;
            for(int j = noIntercept ? 0 : 1; j < cols; j++)
                x[i][j] = data[pointer++];

        }

        xMatrix = new Array2DRowRealMatrix(x);
        yVector = new ArrayRealVector(y);
    }

    protected void newYSampleData(double y[])
    {
        if(y == null)
            throw new NullArgumentException();
        if(y.length == 0)
        {
            throw new NoDataException();
        } else
        {
            yVector = new ArrayRealVector(y);
            return;
        }
    }

    protected void newXSampleData(double x[][])
    {
        if(x == null)
            throw new NullArgumentException();
        if(x.length == 0)
            throw new NoDataException();
        if(noIntercept)
        {
            xMatrix = new Array2DRowRealMatrix(x, true);
        } else
        {
            int nVars = x[0].length;
            double xAug[][] = new double[x.length][nVars + 1];
            for(int i = 0; i < x.length; i++)
            {
                if(x[i].length != nVars)
                    throw new DimensionMismatchException(x[i].length, nVars);
                xAug[i][0] = 1.0D;
                System.arraycopy(x[i], 0, xAug[i], 1, nVars);
            }

            xMatrix = new Array2DRowRealMatrix(xAug, false);
        }
    }

    protected void validateSampleData(double x[][], double y[])
        throws MathIllegalArgumentException
    {
        if(x == null || y == null)
            throw new NullArgumentException();
        if(x.length != y.length)
            throw new DimensionMismatchException(y.length, x.length);
        if(x.length == 0)
            throw new NoDataException();
        if(x[0].length + 1 > x.length)
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, new Object[] {
                Integer.valueOf(x.length), Integer.valueOf(x[0].length)
            });
        else
            return;
    }

    protected void validateCovarianceData(double x[][], double covariance[][])
    {
        if(x.length != covariance.length)
            throw new DimensionMismatchException(x.length, covariance.length);
        if(covariance.length > 0 && covariance.length != covariance[0].length)
            throw new NonSquareMatrixException(covariance.length, covariance[0].length);
        else
            return;
    }

    public double[] estimateRegressionParameters()
    {
        RealVector b = calculateBeta();
        return b.toArray();
    }

    public double[] estimateResiduals()
    {
        RealVector b = calculateBeta();
        RealVector e = yVector.subtract(xMatrix.operate(b));
        return e.toArray();
    }

    public double[][] estimateRegressionParametersVariance()
    {
        return calculateBetaVariance().getData();
    }

    public double[] estimateRegressionParametersStandardErrors()
    {
        double betaVariance[][] = estimateRegressionParametersVariance();
        double sigma = calculateErrorVariance();
        int length = betaVariance[0].length;
        double result[] = new double[length];
        for(int i = 0; i < length; i++)
            result[i] = FastMath.sqrt(sigma * betaVariance[i][i]);

        return result;
    }

    public double estimateRegressandVariance()
    {
        return calculateYVariance();
    }

    public double estimateErrorVariance()
    {
        return calculateErrorVariance();
    }

    public double estimateRegressionStandardError()
    {
        return FastMath.sqrt(estimateErrorVariance());
    }

    protected abstract RealVector calculateBeta();

    protected abstract RealMatrix calculateBetaVariance();

    protected double calculateYVariance()
    {
        return (new Variance()).evaluate(yVector.toArray());
    }

    protected double calculateErrorVariance()
    {
        RealVector residuals = calculateResiduals();
        return residuals.dotProduct(residuals) / (double)(xMatrix.getRowDimension() - xMatrix.getColumnDimension());
    }

    protected RealVector calculateResiduals()
    {
        RealVector b = calculateBeta();
        return yVector.subtract(xMatrix.operate(b));
    }

    private RealMatrix xMatrix;
    private RealVector yVector;
    private boolean noIntercept;
}
