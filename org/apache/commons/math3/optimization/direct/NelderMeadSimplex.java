// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NelderMeadSimplex.java

package org.apache.commons.math3.optimization.direct;

import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.optimization.PointValuePair;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            AbstractSimplex

/**
 * @deprecated Class NelderMeadSimplex is deprecated
 */

public class NelderMeadSimplex extends AbstractSimplex
{

    public NelderMeadSimplex(int n)
    {
        this(n, 1.0D);
    }

    public NelderMeadSimplex(int n, double sideLength)
    {
        this(n, sideLength, 1.0D, 2D, 0.5D, 0.5D);
    }

    public NelderMeadSimplex(int n, double sideLength, double rho, double khi, 
            double gamma, double sigma)
    {
        super(n, sideLength);
        this.rho = rho;
        this.khi = khi;
        this.gamma = gamma;
        this.sigma = sigma;
    }

    public NelderMeadSimplex(int n, double rho, double khi, double gamma, 
            double sigma)
    {
        this(n, 1.0D, rho, khi, gamma, sigma);
    }

    public NelderMeadSimplex(double steps[])
    {
        this(steps, 1.0D, 2D, 0.5D, 0.5D);
    }

    public NelderMeadSimplex(double steps[], double rho, double khi, double gamma, 
            double sigma)
    {
        super(steps);
        this.rho = rho;
        this.khi = khi;
        this.gamma = gamma;
        this.sigma = sigma;
    }

    public NelderMeadSimplex(double referenceSimplex[][])
    {
        this(referenceSimplex, 1.0D, 2D, 0.5D, 0.5D);
    }

    public NelderMeadSimplex(double referenceSimplex[][], double rho, double khi, double gamma, 
            double sigma)
    {
        super(referenceSimplex);
        this.rho = rho;
        this.khi = khi;
        this.gamma = gamma;
        this.sigma = sigma;
    }

    public void iterate(MultivariateFunction evaluationFunction, Comparator comparator)
    {
        int n = getDimension();
        PointValuePair best = getPoint(0);
        PointValuePair secondBest = getPoint(n - 1);
        PointValuePair worst = getPoint(n);
        double xWorst[] = worst.getPointRef();
        double centroid[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            double x[] = getPoint(i).getPointRef();
            for(int j = 0; j < n; j++)
                centroid[j] += x[j];

        }

        double scaling = 1.0D / (double)n;
        for(int j = 0; j < n; j++)
            centroid[j] *= scaling;

        double xR[] = new double[n];
        for(int j = 0; j < n; j++)
            xR[j] = centroid[j] + rho * (centroid[j] - xWorst[j]);

        PointValuePair reflected = new PointValuePair(xR, evaluationFunction.value(xR), false);
        if(comparator.compare(best, reflected) <= 0 && comparator.compare(reflected, secondBest) < 0)
            replaceWorstPoint(reflected, comparator);
        else
        if(comparator.compare(reflected, best) < 0)
        {
            double xE[] = new double[n];
            for(int j = 0; j < n; j++)
                xE[j] = centroid[j] + khi * (xR[j] - centroid[j]);

            PointValuePair expanded = new PointValuePair(xE, evaluationFunction.value(xE), false);
            if(comparator.compare(expanded, reflected) < 0)
                replaceWorstPoint(expanded, comparator);
            else
                replaceWorstPoint(reflected, comparator);
        } else
        {
            if(comparator.compare(reflected, worst) < 0)
            {
                double xC[] = new double[n];
                for(int j = 0; j < n; j++)
                    xC[j] = centroid[j] + gamma * (xR[j] - centroid[j]);

                PointValuePair outContracted = new PointValuePair(xC, evaluationFunction.value(xC), false);
                if(comparator.compare(outContracted, reflected) <= 0)
                {
                    replaceWorstPoint(outContracted, comparator);
                    return;
                }
            } else
            {
                double xC[] = new double[n];
                for(int j = 0; j < n; j++)
                    xC[j] = centroid[j] - gamma * (centroid[j] - xWorst[j]);

                PointValuePair inContracted = new PointValuePair(xC, evaluationFunction.value(xC), false);
                if(comparator.compare(inContracted, worst) < 0)
                {
                    replaceWorstPoint(inContracted, comparator);
                    return;
                }
            }
            double xSmallest[] = getPoint(0).getPointRef();
            for(int i = 1; i <= n; i++)
            {
                double x[] = getPoint(i).getPoint();
                for(int j = 0; j < n; j++)
                    x[j] = xSmallest[j] + sigma * (x[j] - xSmallest[j]);

                setPoint(i, new PointValuePair(x, (0.0D / 0.0D), false));
            }

            evaluate(evaluationFunction, comparator);
        }
    }

    private static final double DEFAULT_RHO = 1D;
    private static final double DEFAULT_KHI = 2D;
    private static final double DEFAULT_GAMMA = 0.5D;
    private static final double DEFAULT_SIGMA = 0.5D;
    private final double rho;
    private final double khi;
    private final double gamma;
    private final double sigma;
}
