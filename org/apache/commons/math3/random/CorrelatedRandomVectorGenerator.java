// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CorrelatedRandomVectorGenerator.java

package org.apache.commons.math3.random;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RectangularCholeskyDecomposition;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomVectorGenerator, NormalizedRandomGenerator

public class CorrelatedRandomVectorGenerator
    implements RandomVectorGenerator
{

    public CorrelatedRandomVectorGenerator(double mean[], RealMatrix covariance, double small, NormalizedRandomGenerator generator)
    {
        int order = covariance.getRowDimension();
        if(mean.length != order)
        {
            throw new DimensionMismatchException(mean.length, order);
        } else
        {
            this.mean = (double[])mean.clone();
            RectangularCholeskyDecomposition decomposition = new RectangularCholeskyDecomposition(covariance, small);
            root = decomposition.getRootMatrix();
            this.generator = generator;
            normalized = new double[decomposition.getRank()];
            return;
        }
    }

    public CorrelatedRandomVectorGenerator(RealMatrix covariance, double small, NormalizedRandomGenerator generator)
    {
        int order = covariance.getRowDimension();
        mean = new double[order];
        for(int i = 0; i < order; i++)
            mean[i] = 0.0D;

        RectangularCholeskyDecomposition decomposition = new RectangularCholeskyDecomposition(covariance, small);
        root = decomposition.getRootMatrix();
        this.generator = generator;
        normalized = new double[decomposition.getRank()];
    }

    public NormalizedRandomGenerator getGenerator()
    {
        return generator;
    }

    public int getRank()
    {
        return normalized.length;
    }

    public RealMatrix getRootMatrix()
    {
        return root;
    }

    public double[] nextVector()
    {
        for(int i = 0; i < normalized.length; i++)
            normalized[i] = generator.nextNormalizedDouble();

        double correlated[] = new double[mean.length];
        for(int i = 0; i < correlated.length; i++)
        {
            correlated[i] = mean[i];
            for(int j = 0; j < root.getColumnDimension(); j++)
                correlated[i] += root.getEntry(i, j) * normalized[j];

        }

        return correlated;
    }

    private final double mean[];
    private final NormalizedRandomGenerator generator;
    private final double normalized[];
    private final RealMatrix root;
}
