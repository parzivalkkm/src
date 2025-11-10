// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OLSMultipleLinearRegression.java

package org.apache.commons.math3.stat.regression;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.stat.StatUtils;
import org.apache.commons.math3.stat.descriptive.moment.SecondMoment;

// Referenced classes of package org.apache.commons.math3.stat.regression:
//            AbstractMultipleLinearRegression

public class OLSMultipleLinearRegression extends AbstractMultipleLinearRegression
{

    public OLSMultipleLinearRegression()
    {
        this(0.0D);
    }

    public OLSMultipleLinearRegression(double threshold)
    {
        qr = null;
        this.threshold = threshold;
    }

    public void newSampleData(double y[], double x[][])
        throws MathIllegalArgumentException
    {
        validateSampleData(x, y);
        newYSampleData(y);
        newXSampleData(x);
    }

    public void newSampleData(double data[], int nobs, int nvars)
    {
        super.newSampleData(data, nobs, nvars);
        qr = new QRDecomposition(getX(), threshold);
    }

    public RealMatrix calculateHat()
    {
        RealMatrix Q = qr.getQ();
        int p = qr.getR().getColumnDimension();
        int n = Q.getColumnDimension();
        Array2DRowRealMatrix augI = new Array2DRowRealMatrix(n, n);
        double augIData[][] = augI.getDataRef();
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
                if(i == j && i < p)
                    augIData[i][j] = 1.0D;
                else
                    augIData[i][j] = 0.0D;

        }

        return Q.multiply(augI).multiply(Q.transpose());
    }

    public double calculateTotalSumOfSquares()
        throws MathIllegalArgumentException
    {
        if(isNoIntercept())
            return StatUtils.sumSq(getY().toArray());
        else
            return (new SecondMoment()).evaluate(getY().toArray());
    }

    public double calculateResidualSumOfSquares()
    {
        RealVector residuals = calculateResiduals();
        return residuals.dotProduct(residuals);
    }

    public double calculateRSquared()
        throws MathIllegalArgumentException
    {
        return 1.0D - calculateResidualSumOfSquares() / calculateTotalSumOfSquares();
    }

    public double calculateAdjustedRSquared()
        throws MathIllegalArgumentException
    {
        double n = getX().getRowDimension();
        if(isNoIntercept())
            return 1.0D - (1.0D - calculateRSquared()) * (n / (n - (double)getX().getColumnDimension()));
        else
            return 1.0D - (calculateResidualSumOfSquares() * (n - 1.0D)) / (calculateTotalSumOfSquares() * (n - (double)getX().getColumnDimension()));
    }

    protected void newXSampleData(double x[][])
    {
        super.newXSampleData(x);
        qr = new QRDecomposition(getX(), threshold);
    }

    protected RealVector calculateBeta()
    {
        return qr.getSolver().solve(getY());
    }

    protected RealMatrix calculateBetaVariance()
    {
        int p = getX().getColumnDimension();
        RealMatrix Raug = qr.getR().getSubMatrix(0, p - 1, 0, p - 1);
        RealMatrix Rinv = (new LUDecomposition(Raug)).getSolver().getInverse();
        return Rinv.multiply(Rinv.transpose());
    }

    private QRDecomposition qr;
    private final double threshold;
}
