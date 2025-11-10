// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSimplex.java

package org.apache.commons.math3.optimization.direct;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optimization.OptimizationData;
import org.apache.commons.math3.optimization.PointValuePair;

/**
 * @deprecated Class AbstractSimplex is deprecated
 */

public abstract class AbstractSimplex
    implements OptimizationData
{

    protected AbstractSimplex(int n)
    {
        this(n, 1.0D);
    }

    protected AbstractSimplex(int n, double sideLength)
    {
        this(createHypercubeSteps(n, sideLength));
    }

    protected AbstractSimplex(double steps[])
    {
        if(steps == null)
            throw new NullArgumentException();
        if(steps.length == 0)
            throw new ZeroException();
        dimension = steps.length;
        startConfiguration = new double[dimension][dimension];
        for(int i = 0; i < dimension; i++)
        {
            double vertexI[] = startConfiguration[i];
            for(int j = 0; j < i + 1; j++)
            {
                if(steps[j] == 0.0D)
                    throw new ZeroException(LocalizedFormats.EQUAL_VERTICES_IN_SIMPLEX, new Object[0]);
                System.arraycopy(steps, 0, vertexI, 0, j + 1);
            }

        }

    }

    protected AbstractSimplex(double referenceSimplex[][])
    {
        if(referenceSimplex.length <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.SIMPLEX_NEED_ONE_POINT, Integer.valueOf(referenceSimplex.length));
        dimension = referenceSimplex.length - 1;
        startConfiguration = new double[dimension][dimension];
        double ref0[] = referenceSimplex[0];
        for(int i = 0; i < referenceSimplex.length; i++)
        {
            double refI[] = referenceSimplex[i];
            if(refI.length != dimension)
                throw new DimensionMismatchException(refI.length, dimension);
            for(int j = 0; j < i; j++)
            {
                double refJ[] = referenceSimplex[j];
                boolean allEquals = true;
                int k = 0;
                do
                {
                    if(k >= dimension)
                        break;
                    if(refI[k] != refJ[k])
                    {
                        allEquals = false;
                        break;
                    }
                    k++;
                } while(true);
                if(allEquals)
                    throw new MathIllegalArgumentException(LocalizedFormats.EQUAL_VERTICES_IN_SIMPLEX, new Object[] {
                        Integer.valueOf(i), Integer.valueOf(j)
                    });
            }

            if(i <= 0)
                continue;
            double confI[] = startConfiguration[i - 1];
            for(int k = 0; k < dimension; k++)
                confI[k] = refI[k] - ref0[k];

        }

    }

    public int getDimension()
    {
        return dimension;
    }

    public int getSize()
    {
        return simplex.length;
    }

    public abstract void iterate(MultivariateFunction multivariatefunction, Comparator comparator);

    public void build(double startPoint[])
    {
        if(dimension != startPoint.length)
            throw new DimensionMismatchException(dimension, startPoint.length);
        simplex = new PointValuePair[dimension + 1];
        simplex[0] = new PointValuePair(startPoint, (0.0D / 0.0D));
        for(int i = 0; i < dimension; i++)
        {
            double confI[] = startConfiguration[i];
            double vertexI[] = new double[dimension];
            for(int k = 0; k < dimension; k++)
                vertexI[k] = startPoint[k] + confI[k];

            simplex[i + 1] = new PointValuePair(vertexI, (0.0D / 0.0D));
        }

    }

    public void evaluate(MultivariateFunction evaluationFunction, Comparator comparator)
    {
        for(int i = 0; i < simplex.length; i++)
        {
            PointValuePair vertex = simplex[i];
            double point[] = vertex.getPointRef();
            if(Double.isNaN(((Double)vertex.getValue()).doubleValue()))
                simplex[i] = new PointValuePair(point, evaluationFunction.value(point), false);
        }

        Arrays.sort(simplex, comparator);
    }

    protected void replaceWorstPoint(PointValuePair pointValuePair, Comparator comparator)
    {
        for(int i = 0; i < dimension; i++)
            if(comparator.compare(simplex[i], pointValuePair) > 0)
            {
                PointValuePair tmp = simplex[i];
                simplex[i] = pointValuePair;
                pointValuePair = tmp;
            }

        simplex[dimension] = pointValuePair;
    }

    public PointValuePair[] getPoints()
    {
        PointValuePair copy[] = new PointValuePair[simplex.length];
        System.arraycopy(simplex, 0, copy, 0, simplex.length);
        return copy;
    }

    public PointValuePair getPoint(int index)
    {
        if(index < 0 || index >= simplex.length)
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(simplex.length - 1));
        else
            return simplex[index];
    }

    protected void setPoint(int index, PointValuePair point)
    {
        if(index < 0 || index >= simplex.length)
        {
            throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(0), Integer.valueOf(simplex.length - 1));
        } else
        {
            simplex[index] = point;
            return;
        }
    }

    protected void setPoints(PointValuePair points[])
    {
        if(points.length != simplex.length)
        {
            throw new DimensionMismatchException(points.length, simplex.length);
        } else
        {
            simplex = points;
            return;
        }
    }

    private static double[] createHypercubeSteps(int n, double sideLength)
    {
        double steps[] = new double[n];
        for(int i = 0; i < n; i++)
            steps[i] = sideLength;

        return steps;
    }

    private PointValuePair simplex[];
    private double startConfiguration[][];
    private final int dimension;
}
