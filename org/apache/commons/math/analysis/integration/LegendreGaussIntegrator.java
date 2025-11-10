// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendreGaussIntegrator.java

package org.apache.commons.math.analysis.integration;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.integration:
//            UnivariateRealIntegratorImpl

public class LegendreGaussIntegrator extends UnivariateRealIntegratorImpl
{

    public LegendreGaussIntegrator(int n, int defaultMaximalIterationCount)
        throws IllegalArgumentException
    {
        super(defaultMaximalIterationCount);
        switch(n)
        {
        case 2: // '\002'
            abscissas = ABSCISSAS_2;
            weights = WEIGHTS_2;
            break;

        case 3: // '\003'
            abscissas = ABSCISSAS_3;
            weights = WEIGHTS_3;
            break;

        case 4: // '\004'
            abscissas = ABSCISSAS_4;
            weights = WEIGHTS_4;
            break;

        case 5: // '\005'
            abscissas = ABSCISSAS_5;
            weights = WEIGHTS_5;
            break;

        default:
            throw MathRuntimeException.createIllegalArgumentException("{0} points Legendre-Gauss integrator not supported, number of points must be in the {1}-{2} range", new Object[] {
                Integer.valueOf(n), Integer.valueOf(2), Integer.valueOf(5)
            });
        }
    }

    /**
     * @deprecated Method integrate is deprecated
     */

    public double integrate(double min, double max)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException
    {
        return integrate(f, min, max);
    }

    public double integrate(UnivariateRealFunction f, double min, double max)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException
    {
        clearResult();
        verifyInterval(min, max);
        verifyIterationCount();
        double oldt = stage(f, min, max, 1);
        int n = 2;
        for(int i = 0; i < maximalIterationCount; i++)
        {
            double t = stage(f, min, max, n);
            double delta = Math.abs(t - oldt);
            double limit = Math.max(absoluteAccuracy, relativeAccuracy * (Math.abs(oldt) + Math.abs(t)) * 0.5D);
            if(i + 1 >= minimalIterationCount && delta <= limit)
            {
                setResult(t, i);
                return result;
            }
            double ratio = Math.min(4D, Math.pow(delta / limit, 0.5D / (double)abscissas.length));
            n = Math.max((int)(ratio * (double)n), n + 1);
            oldt = t;
        }

        throw new MaxIterationsExceededException(maximalIterationCount);
    }

    private double stage(UnivariateRealFunction f, double min, double max, int n)
        throws FunctionEvaluationException
    {
        double step = (max - min) / (double)n;
        double halfStep = step / 2D;
        double midPoint = min + halfStep;
        double sum = 0.0D;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < abscissas.length; j++)
                sum += weights[j] * f.value(midPoint + halfStep * abscissas[j]);

            midPoint += step;
        }

        return halfStep * sum;
    }

    private static final double ABSCISSAS_2[] = {
        -1D / Math.sqrt(3D), 1.0D / Math.sqrt(3D)
    };
    private static final double WEIGHTS_2[] = {
        1.0D, 1.0D
    };
    private static final double ABSCISSAS_3[] = {
        -Math.sqrt(0.59999999999999998D), 0.0D, Math.sqrt(0.59999999999999998D)
    };
    private static final double WEIGHTS_3[] = {
        0.55555555555555558D, 0.88888888888888884D, 0.55555555555555558D
    };
    private static final double ABSCISSAS_4[] = {
        -Math.sqrt((15D + 2D * Math.sqrt(30D)) / 35D), -Math.sqrt((15D - 2D * Math.sqrt(30D)) / 35D), Math.sqrt((15D - 2D * Math.sqrt(30D)) / 35D), Math.sqrt((15D + 2D * Math.sqrt(30D)) / 35D)
    };
    private static final double WEIGHTS_4[] = {
        (90D - 5D * Math.sqrt(30D)) / 180D, (90D + 5D * Math.sqrt(30D)) / 180D, (90D + 5D * Math.sqrt(30D)) / 180D, (90D - 5D * Math.sqrt(30D)) / 180D
    };
    private static final double ABSCISSAS_5[] = {
        -Math.sqrt((35D + 2D * Math.sqrt(70D)) / 63D), -Math.sqrt((35D - 2D * Math.sqrt(70D)) / 63D), 0.0D, Math.sqrt((35D - 2D * Math.sqrt(70D)) / 63D), Math.sqrt((35D + 2D * Math.sqrt(70D)) / 63D)
    };
    private static final double WEIGHTS_5[] = {
        (322D - 13D * Math.sqrt(70D)) / 900D, (322D + 13D * Math.sqrt(70D)) / 900D, 0.56888888888888889D, (322D + 13D * Math.sqrt(70D)) / 900D, (322D - 13D * Math.sqrt(70D)) / 900D
    };
    private final double abscissas[];
    private final double weights[];

}
