// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterativeLegendreGaussIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.integration.gauss.GaussIntegrator;
import org.apache.commons.math3.analysis.integration.gauss.GaussIntegratorFactory;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator

public class IterativeLegendreGaussIntegrator extends BaseAbstractUnivariateIntegrator
{

    public IterativeLegendreGaussIntegrator(int n, double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
        if(n <= 0)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_POINTS, Integer.valueOf(n));
        } else
        {
            numberOfPoints = n;
            return;
        }
    }

    public IterativeLegendreGaussIntegrator(int n, double relativeAccuracy, double absoluteAccuracy)
        throws NotStrictlyPositiveException
    {
        this(n, relativeAccuracy, absoluteAccuracy, 3, 0x7fffffff);
    }

    public IterativeLegendreGaussIntegrator(int n, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException
    {
        this(n, 9.9999999999999995E-007D, 1.0000000000000001E-015D, minimalIterationCount, maximalIterationCount);
    }

    protected double doIntegrate()
        throws MathIllegalArgumentException, TooManyEvaluationsException, MaxCountExceededException
    {
        double oldt = stage(1);
        int n = 2;
        do
        {
            double t = stage(n);
            double delta = FastMath.abs(t - oldt);
            double limit = FastMath.max(getAbsoluteAccuracy(), getRelativeAccuracy() * (FastMath.abs(oldt) + FastMath.abs(t)) * 0.5D);
            if(iterations.getCount() + 1 >= getMinimalIterationCount() && delta <= limit)
                return t;
            double ratio = FastMath.min(4D, FastMath.pow(delta / limit, 0.5D / (double)numberOfPoints));
            n = FastMath.max((int)(ratio * (double)n), n + 1);
            oldt = t;
            iterations.incrementCount();
        } while(true);
    }

    private double stage(int n)
        throws TooManyEvaluationsException
    {
        UnivariateFunction f = new UnivariateFunction() {

            public double value(double x)
                throws MathIllegalArgumentException, TooManyEvaluationsException
            {
                return computeObjectiveValue(x);
            }

            final IterativeLegendreGaussIntegrator this$0;

            
            {
                this$0 = IterativeLegendreGaussIntegrator.this;
                super();
            }
        }
;
        double min = getMin();
        double max = getMax();
        double step = (max - min) / (double)n;
        double sum = 0.0D;
        for(int i = 0; i < n; i++)
        {
            double a = min + (double)i * step;
            double b = a + step;
            GaussIntegrator g = FACTORY.legendreHighPrecision(numberOfPoints, a, b);
            sum += g.integrate(f);
        }

        return sum;
    }

    private static final GaussIntegratorFactory FACTORY = new GaussIntegratorFactory();
    private final int numberOfPoints;

}
