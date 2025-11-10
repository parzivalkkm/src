// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiDirectionalSimplex.java

package org.apache.commons.math3.optimization.direct;

import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.optimization.PointValuePair;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            AbstractSimplex

/**
 * @deprecated Class MultiDirectionalSimplex is deprecated
 */

public class MultiDirectionalSimplex extends AbstractSimplex
{

    public MultiDirectionalSimplex(int n)
    {
        this(n, 1.0D);
    }

    public MultiDirectionalSimplex(int n, double sideLength)
    {
        this(n, sideLength, 2D, 0.5D);
    }

    public MultiDirectionalSimplex(int n, double khi, double gamma)
    {
        this(n, 1.0D, khi, gamma);
    }

    public MultiDirectionalSimplex(int n, double sideLength, double khi, double gamma)
    {
        super(n, sideLength);
        this.khi = khi;
        this.gamma = gamma;
    }

    public MultiDirectionalSimplex(double steps[])
    {
        this(steps, 2D, 0.5D);
    }

    public MultiDirectionalSimplex(double steps[], double khi, double gamma)
    {
        super(steps);
        this.khi = khi;
        this.gamma = gamma;
    }

    public MultiDirectionalSimplex(double referenceSimplex[][])
    {
        this(referenceSimplex, 2D, 0.5D);
    }

    public MultiDirectionalSimplex(double referenceSimplex[][], double khi, double gamma)
    {
        super(referenceSimplex);
        this.khi = khi;
        this.gamma = gamma;
    }

    public void iterate(MultivariateFunction evaluationFunction, Comparator comparator)
    {
        PointValuePair original[] = getPoints();
        PointValuePair best = original[0];
        PointValuePair reflected = evaluateNewSimplex(evaluationFunction, original, 1.0D, comparator);
        if(comparator.compare(reflected, best) < 0)
        {
            PointValuePair reflectedSimplex[] = getPoints();
            PointValuePair expanded = evaluateNewSimplex(evaluationFunction, original, khi, comparator);
            if(comparator.compare(reflected, expanded) <= 0)
                setPoints(reflectedSimplex);
            return;
        } else
        {
            evaluateNewSimplex(evaluationFunction, original, gamma, comparator);
            return;
        }
    }

    private PointValuePair evaluateNewSimplex(MultivariateFunction evaluationFunction, PointValuePair original[], double coeff, Comparator comparator)
    {
        double xSmallest[] = original[0].getPointRef();
        setPoint(0, original[0]);
        int dim = getDimension();
        for(int i = 1; i < getSize(); i++)
        {
            double xOriginal[] = original[i].getPointRef();
            double xTransformed[] = new double[dim];
            for(int j = 0; j < dim; j++)
                xTransformed[j] = xSmallest[j] + coeff * (xSmallest[j] - xOriginal[j]);

            setPoint(i, new PointValuePair(xTransformed, (0.0D / 0.0D), false));
        }

        evaluate(evaluationFunction, comparator);
        return getPoint(0);
    }

    private static final double DEFAULT_KHI = 2D;
    private static final double DEFAULT_GAMMA = 0.5D;
    private final double khi;
    private final double gamma;
}
