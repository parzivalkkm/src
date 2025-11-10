// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLSMultipleLinearRegression.java

package org.apache.commons.math3.stat.regression;

import org.apache.commons.math3.linear.*;

// Referenced classes of package org.apache.commons.math3.stat.regression:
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
            OmegaInverse = (new LUDecomposition(Omega)).getSolver().getInverse();
        return OmegaInverse;
    }

    protected RealVector calculateBeta()
    {
        RealMatrix OI = getOmegaInverse();
        RealMatrix XT = getX().transpose();
        RealMatrix XTOIX = XT.multiply(OI).multiply(getX());
        RealMatrix inverse = (new LUDecomposition(XTOIX)).getSolver().getInverse();
        return inverse.multiply(XT).multiply(OI).operate(getY());
    }

    protected RealMatrix calculateBetaVariance()
    {
        RealMatrix OI = getOmegaInverse();
        RealMatrix XTOIX = getX().transpose().multiply(OI).multiply(getX());
        return (new LUDecomposition(XTOIX)).getSolver().getInverse();
    }

    protected double calculateErrorVariance()
    {
        RealVector residuals = calculateResiduals();
        double t = residuals.dotProduct(getOmegaInverse().operate(residuals));
        return t / (double)(getX().getRowDimension() - getX().getColumnDimension());
    }

    private RealMatrix Omega;
    private RealMatrix OmegaInverse;
}
