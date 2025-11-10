// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiagonalMatrix.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            AbstractRealMatrix, Array2DRowRealMatrix, ArrayRealVector, SingularMatrixException, 
//            MatrixDimensionMismatchException, MatrixUtils, RealMatrix, RealVector

public class DiagonalMatrix extends AbstractRealMatrix
    implements Serializable
{

    public DiagonalMatrix(int dimension)
        throws NotStrictlyPositiveException
    {
        super(dimension, dimension);
        data = new double[dimension];
    }

    public DiagonalMatrix(double d[])
    {
        this(d, true);
    }

    public DiagonalMatrix(double d[], boolean copyArray)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(d);
        data = copyArray ? (double[])d.clone() : d;
    }

    public RealMatrix createMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException, DimensionMismatchException
    {
        if(rowDimension != columnDimension)
            throw new DimensionMismatchException(rowDimension, columnDimension);
        else
            return new DiagonalMatrix(rowDimension);
    }

    public RealMatrix copy()
    {
        return new DiagonalMatrix(data);
    }

    public DiagonalMatrix add(DiagonalMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkAdditionCompatible(this, m);
        int dim = getRowDimension();
        double outData[] = new double[dim];
        for(int i = 0; i < dim; i++)
            outData[i] = data[i] + m.data[i];

        return new DiagonalMatrix(outData, false);
    }

    public DiagonalMatrix subtract(DiagonalMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkSubtractionCompatible(this, m);
        int dim = getRowDimension();
        double outData[] = new double[dim];
        for(int i = 0; i < dim; i++)
            outData[i] = data[i] - m.data[i];

        return new DiagonalMatrix(outData, false);
    }

    public DiagonalMatrix multiply(DiagonalMatrix m)
        throws DimensionMismatchException
    {
        MatrixUtils.checkMultiplicationCompatible(this, m);
        int dim = getRowDimension();
        double outData[] = new double[dim];
        for(int i = 0; i < dim; i++)
            outData[i] = data[i] * m.data[i];

        return new DiagonalMatrix(outData, false);
    }

    public RealMatrix multiply(RealMatrix m)
        throws DimensionMismatchException
    {
        if(m instanceof DiagonalMatrix)
            return multiply((DiagonalMatrix)m);
        MatrixUtils.checkMultiplicationCompatible(this, m);
        int nRows = m.getRowDimension();
        int nCols = m.getColumnDimension();
        double product[][] = new double[nRows][nCols];
        for(int r = 0; r < nRows; r++)
        {
            for(int c = 0; c < nCols; c++)
                product[r][c] = data[r] * m.getEntry(r, c);

        }

        return new Array2DRowRealMatrix(product, false);
    }

    public double[][] getData()
    {
        int dim = getRowDimension();
        double out[][] = new double[dim][dim];
        for(int i = 0; i < dim; i++)
            out[i][i] = data[i];

        return out;
    }

    public double[] getDataRef()
    {
        return data;
    }

    public double getEntry(int row, int column)
        throws OutOfRangeException
    {
        MatrixUtils.checkMatrixIndex(this, row, column);
        return row != column ? 0.0D : data[row];
    }

    public void setEntry(int row, int column, double value)
        throws OutOfRangeException, NumberIsTooLargeException
    {
        if(row == column)
        {
            MatrixUtils.checkRowIndex(this, row);
            data[row] = value;
        } else
        {
            ensureZero(value);
        }
    }

    public void addToEntry(int row, int column, double increment)
        throws OutOfRangeException, NumberIsTooLargeException
    {
        if(row == column)
        {
            MatrixUtils.checkRowIndex(this, row);
            data[row] += increment;
        } else
        {
            ensureZero(increment);
        }
    }

    public void multiplyEntry(int row, int column, double factor)
        throws OutOfRangeException
    {
        if(row == column)
        {
            MatrixUtils.checkRowIndex(this, row);
            data[row] *= factor;
        }
    }

    public int getRowDimension()
    {
        return data.length;
    }

    public int getColumnDimension()
    {
        return data.length;
    }

    public double[] operate(double v[])
        throws DimensionMismatchException
    {
        return multiply(new DiagonalMatrix(v, false)).getDataRef();
    }

    public double[] preMultiply(double v[])
        throws DimensionMismatchException
    {
        return operate(v);
    }

    public RealVector preMultiply(RealVector v)
        throws DimensionMismatchException
    {
        double vectorData[];
        if(v instanceof ArrayRealVector)
            vectorData = ((ArrayRealVector)v).getDataRef();
        else
            vectorData = v.toArray();
        return MatrixUtils.createRealVector(preMultiply(vectorData));
    }

    private void ensureZero(double value)
        throws NumberIsTooLargeException
    {
        if(!Precision.equals(0.0D, value, 1))
            throw new NumberIsTooLargeException(Double.valueOf(FastMath.abs(value)), Integer.valueOf(0), true);
        else
            return;
    }

    public DiagonalMatrix inverse()
        throws SingularMatrixException
    {
        return inverse(0.0D);
    }

    public DiagonalMatrix inverse(double threshold)
        throws SingularMatrixException
    {
        if(isSingular(threshold))
            throw new SingularMatrixException();
        double result[] = new double[data.length];
        for(int i = 0; i < data.length; i++)
            result[i] = 1.0D / data[i];

        return new DiagonalMatrix(result, false);
    }

    public boolean isSingular(double threshold)
    {
        for(int i = 0; i < data.length; i++)
            if(Precision.equals(data[i], 0.0D, threshold))
                return true;

        return false;
    }

    private static final long serialVersionUID = 0x133068dL;
    private final double data[];
}
