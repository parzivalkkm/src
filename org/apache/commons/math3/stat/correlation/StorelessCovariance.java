// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StorelessCovariance.java

package org.apache.commons.math3.stat.correlation;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.RealMatrix;

// Referenced classes of package org.apache.commons.math3.stat.correlation:
//            Covariance, StorelessBivariateCovariance

public class StorelessCovariance extends Covariance
{

    public StorelessCovariance(int dim)
    {
        this(dim, true);
    }

    public StorelessCovariance(int dim, boolean biasCorrected)
    {
        dimension = dim;
        covMatrix = new StorelessBivariateCovariance[(dimension * (dimension + 1)) / 2];
        initializeMatrix(biasCorrected);
    }

    private void initializeMatrix(boolean biasCorrected)
    {
        for(int i = 0; i < dimension; i++)
        {
            for(int j = 0; j < dimension; j++)
                setElement(i, j, new StorelessBivariateCovariance(biasCorrected));

        }

    }

    private int indexOf(int i, int j)
    {
        return j >= i ? (j * (j + 1)) / 2 + i : (i * (i + 1)) / 2 + j;
    }

    private StorelessBivariateCovariance getElement(int i, int j)
    {
        return covMatrix[indexOf(i, j)];
    }

    private void setElement(int i, int j, StorelessBivariateCovariance cov)
    {
        covMatrix[indexOf(i, j)] = cov;
    }

    public double getCovariance(int xIndex, int yIndex)
        throws NumberIsTooSmallException
    {
        return getElement(xIndex, yIndex).getResult();
    }

    public void increment(double data[])
        throws DimensionMismatchException
    {
        int length = data.length;
        if(length != dimension)
            throw new DimensionMismatchException(length, dimension);
        for(int i = 0; i < length; i++)
        {
            for(int j = i; j < length; j++)
                getElement(i, j).increment(data[i], data[j]);

        }

    }

    public void append(StorelessCovariance sc)
        throws DimensionMismatchException
    {
        if(sc.dimension != dimension)
            throw new DimensionMismatchException(sc.dimension, dimension);
        for(int i = 0; i < dimension; i++)
        {
            for(int j = i; j < dimension; j++)
                getElement(i, j).append(sc.getElement(i, j));

        }

    }

    public RealMatrix getCovarianceMatrix()
        throws NumberIsTooSmallException
    {
        return MatrixUtils.createRealMatrix(getData());
    }

    public double[][] getData()
        throws NumberIsTooSmallException
    {
        double data[][] = new double[dimension][dimension];
        for(int i = 0; i < dimension; i++)
        {
            for(int j = 0; j < dimension; j++)
                data[i][j] = getElement(i, j).getResult();

        }

        return data;
    }

    public int getN()
        throws MathUnsupportedOperationException
    {
        throw new MathUnsupportedOperationException();
    }

    private StorelessBivariateCovariance covMatrix[];
    private int dimension;
}
