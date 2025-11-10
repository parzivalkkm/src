// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OLSMultipleLinearRegression.java

package org.apache.commons.math.stat.regression;

import org.apache.commons.math.linear.*;

// Referenced classes of package org.apache.commons.math.stat.regression:
//            AbstractMultipleLinearRegression

public class OLSMultipleLinearRegression extends AbstractMultipleLinearRegression
{

    public OLSMultipleLinearRegression()
    {
        qr = null;
    }

    public void newSampleData(double y[], double x[][])
    {
        validateSampleData(x, y);
        newYSampleData(y);
        newXSampleData(x);
    }

    public void newSampleData(double data[], int nobs, int nvars)
    {
        super.newSampleData(data, nobs, nvars);
        qr = new QRDecompositionImpl(X);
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

    protected void newXSampleData(double x[][])
    {
        X = new Array2DRowRealMatrix(x);
        qr = new QRDecompositionImpl(X);
    }

    protected RealVector calculateBeta()
    {
        return qr.getSolver().solve(Y);
    }

    protected RealMatrix calculateBetaVariance()
    {
        int p = X.getColumnDimension();
        RealMatrix Raug = qr.getR().getSubMatrix(0, p - 1, 0, p - 1);
        RealMatrix Rinv = (new LUDecompositionImpl(Raug)).getSolver().getInverse();
        return Rinv.multiply(Rinv.transpose());
    }

    protected double calculateYVariance()
    {
        RealVector residuals = calculateResiduals();
        return residuals.dotProduct(residuals) / (double)(X.getRowDimension() - X.getColumnDimension());
    }

    private QRDecomposition qr;
}
