// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymmetricGaussIntegrator.java

package org.apache.commons.math3.analysis.integration.gauss;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NonMonotonicSequenceException;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.analysis.integration.gauss:
//            GaussIntegrator

public class SymmetricGaussIntegrator extends GaussIntegrator
{

    public SymmetricGaussIntegrator(double points[], double weights[])
        throws NonMonotonicSequenceException, DimensionMismatchException
    {
        super(points, weights);
    }

    public SymmetricGaussIntegrator(Pair pointsAndWeights)
        throws NonMonotonicSequenceException
    {
        this((double[])pointsAndWeights.getFirst(), (double[])pointsAndWeights.getSecond());
    }

    public double integrate(UnivariateFunction f)
    {
        int ruleLength = getNumberOfPoints();
        if(ruleLength == 1)
            return getWeight(0) * f.value(0.0D);
        int iMax = ruleLength / 2;
        double s = 0.0D;
        double c = 0.0D;
        for(int i = 0; i < iMax; i++)
        {
            double p = getPoint(i);
            double w = getWeight(i);
            double f1 = f.value(p);
            double f2 = f.value(-p);
            double y = w * (f1 + f2) - c;
            double t = s + y;
            c = t - s - y;
            s = t;
        }

        if(ruleLength % 2 != 0)
        {
            double w = getWeight(iMax);
            double y = w * f.value(0.0D) - c;
            double t = s + y;
            s = t;
        }
        return s;
    }
}
