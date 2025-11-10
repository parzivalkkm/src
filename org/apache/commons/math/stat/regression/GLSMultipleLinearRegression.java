// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLSMultipleLinearRegression.java

package org.apache.commons.math.stat.regression;

import org.apache.commons.math.linear.*;

// Referenced classes of package org.apache.commons.math.stat.regression:
//            AbstractMultipleLinearRegression

public class GLSMultipleLinearRegression extends AbstractMultipleLinearRegression
{

    public GLSMultipleLinearRegression()
    {
    }

    public void newSampleData(double y[], double x[][], double covariance[][])
    {
        validateSampleData(x, y);
        newYSampleData(y);
        newXSampleData(x);
        validateCovarianceData(x, covariance);
        newCovarianceData(covariance);
    }

    protected void newCovarianceData(double omega[][])
    {
        Omega = new Array2DRowRealMatrix(omega);
        OmegaInverse = null;
    }

    protected RealMatrix getOmegaInverse()
    {
        if(OmegaInverse == null)
            OmegaInverse = (new LUDecompositionImpl(Omega)).getSolver().getInverse();
        return OmegaInverse;
    }

    protected RealVector calculateBeta()
    {
        RealMatrix OI = getOmegaInverse();
        RealMatrix XT = X.transpose();
        RealMatrix XTOIX = XT.multiply(OI).multiply(X);
        RealMatrix inverse = (new LUDecompositionImpl(XTOIX)).getSolver().getInverse();
        return inverse.multiply(XT).multiply(OI).operate(Y);
    }

    protected RealMatrix calculateBetaVariance()
    {
        RealMatrix OI = getOmegaInverse();
        RealMatrix XTOIX = X.transpose().multiply(OI).multiply(X);
        return (new LUDecompositionImpl(XTOIX)).getSolver().getInverse();
    }

    protected double calculateYVariance()
    {
        RealVector residuals = calculateResiduals();
        double t = residuals.dotProduct(getOmegaInverse().operate(residuals));
        return t / (double)(X.getRowDimension() - X.getColumnDimension());
    }

    private RealMatrix Omega;
    private RealMatrix OmegaInverse;
}
