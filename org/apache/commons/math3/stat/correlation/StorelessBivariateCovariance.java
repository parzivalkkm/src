// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StorelessBivariateCovariance.java

package org.apache.commons.math3.stat.correlation;

import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

class StorelessBivariateCovariance
{

    public StorelessBivariateCovariance()
    {
        this(true);
    }

    public StorelessBivariateCovariance(boolean biasCorrection)
    {
        meanX = meanY = 0.0D;
        n = 0.0D;
        covarianceNumerator = 0.0D;
        biasCorrected = biasCorrection;
    }

    public void increment(double x, double y)
    {
        n++;
        double deltaX = x - meanX;
        double deltaY = y - meanY;
        meanX += deltaX / n;
        meanY += deltaY / n;
        covarianceNumerator += ((n - 1.0D) / n) * deltaX * deltaY;
    }

    public void append(StorelessBivariateCovariance cov)
    {
        double oldN = n;
        n += cov.n;
        double deltaX = cov.meanX - meanX;
        double deltaY = cov.meanY - meanY;
        meanX += (deltaX * cov.n) / n;
        meanY += (deltaY * cov.n) / n;
        covarianceNumerator += cov.covarianceNumerator + ((oldN * cov.n) / n) * deltaX * deltaY;
    }

    public double getN()
    {
        return n;
    }

    public double getResult()
        throws NumberIsTooSmallException
    {
        if(n < 2D)
            throw new NumberIsTooSmallException(LocalizedFormats.INSUFFICIENT_DIMENSION, Double.valueOf(n), Integer.valueOf(2), true);
        if(biasCorrected)
            return covarianceNumerator / (n - 1.0D);
        else
            return covarianceNumerator / n;
    }

    private double meanX;
    private double meanY;
    private double n;
    private double covarianceNumerator;
    private boolean biasCorrected;
}
