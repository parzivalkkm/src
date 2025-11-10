// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendreGaussIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            BaseAbstractUnivariateIntegrator

/**
 * @deprecated Class LegendreGaussIntegrator is deprecated
 */

public class LegendreGaussIntegrator extends BaseAbstractUnivariateIntegrator
{

    public LegendreGaussIntegrator(int n, double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws MathIllegalArgumentException, NotStrictlyPositiveException, NumberIsTooSmallException
    {
        super(relativeAccuracy, absoluteAccuracy, minimalIterationCount, maximalIterationCount);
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
            throw new MathIllegalArgumentException(LocalizedFormats.N_POINTS_GAUSS_LEGENDRE_INTEGRATOR_NOT_SUPPORTED, new Object[] {
                Integer.valueOf(n), Integer.valueOf(2), Integer.valueOf(5)
            });
        }
    }

    public LegendreGaussIntegrator(int n, double relativeAccuracy, double absoluteAccuracy)
        throws MathIllegalArgumentException
    {
        this(n, relativeAccuracy, absoluteAccuracy, 3, 0x7fffffff);
    }

    public LegendreGaussIntegrator(int n, int minimalIterationCount, int maximalIterationCount)
        throws MathIllegalArgumentException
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
            double ratio = FastMath.min(4D, FastMath.pow(delta / limit, 0.5D / (double)abscissas.length));
            n = FastMath.max((int)(ratio * (double)n), n + 1);
            oldt = t;
            iterations.incrementCount();
        } while(true);
    }

    private double stage(int n)
        throws TooManyEvaluationsException
    {
        double step = (getMax() - getMin()) / (double)n;
        double halfStep = step / 2D;
        double midPoint = getMin() + halfStep;
        double sum = 0.0D;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < abscissas.length; j++)
                sum += weights[j] * computeObjectiveValue(midPoint + halfStep * abscissas[j]);

            midPoint += step;
        }

        return halfStep * sum;
    }

    private static final double ABSCISSAS_2[] = {
        -1D / FastMath.sqrt(3D), 1.0D / FastMath.sqrt(3D)
    };
    private static final double WEIGHTS_2[] = {
        1.0D, 1.0D
    };
    private static final double ABSCISSAS_3[] = {
        -FastMath.sqrt(0.59999999999999998D), 0.0D, FastMath.sqrt(0.59999999999999998D)
    };
    private static final double WEIGHTS_3[] = {
        0.55555555555555558D, 0.88888888888888884D, 0.55555555555555558D
    };
    private static final double ABSCISSAS_4[] = {
        -FastMath.sqrt((15D + 2D * FastMath.sqrt(30D)) / 35D), -FastMath.sqrt((15D - 2D * FastMath.sqrt(30D)) / 35D), FastMath.sqrt((15D - 2D * FastMath.sqrt(30D)) / 35D), FastMath.sqrt((15D + 2D * FastMath.sqrt(30D)) / 35D)
    };
    private static final double WEIGHTS_4[] = {
        (90D - 5D * FastMath.sqrt(30D)) / 180D, (90D + 5D * FastMath.sqrt(30D)) / 180D, (90D + 5D * FastMath.sqrt(30D)) / 180D, (90D - 5D * FastMath.sqrt(30D)) / 180D
    };
    private static final double ABSCISSAS_5[] = {
        -FastMath.sqrt((35D + 2D * FastMath.sqrt(70D)) / 63D), -FastMath.sqrt((35D - 2D * FastMath.sqrt(70D)) / 63D), 0.0D, FastMath.sqrt((35D - 2D * FastMath.sqrt(70D)) / 63D), FastMath.sqrt((35D + 2D * FastMath.sqrt(70D)) / 63D)
    };
    private static final double WEIGHTS_5[] = {
        (322D - 13D * FastMath.sqrt(70D)) / 900D, (322D + 13D * FastMath.sqrt(70D)) / 900D, 0.56888888888888889D, (322D + 13D * FastMath.sqrt(70D)) / 900D, (322D - 13D * FastMath.sqrt(70D)) / 900D
    };
    private final double abscissas[];
    private final double weights[];

}
