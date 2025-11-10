// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenMapRealMatrix.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.OpenIntToDoubleHashMap;

// Referenced classes of package org.apache.commons.math3.linear:
//            AbstractRealMatrix, BlockRealMatrix, SparseRealMatrix, MatrixDimensionMismatchException, 
//            MatrixUtils, RealMatrix

public class OpenMapRealMatrix extends AbstractRealMatrix
    implements SparseRealMatrix, Serializable
{

    public OpenMapRealMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException, NumberIsTooLargeException
    {
        super(rowDimension, columnDimension);
        long lRow = rowDimension;
        long lCol = columnDimension;
        if(lRow * lCol >= 0x7fffffffL)
        {
            throw new NumberIsTooLargeException(Long.valueOf(lRow * lCol), Integer.valueOf(0x7fffffff), false);
        } else
        {
            rows = rowDimension;
            columns = columnDimension;
            entries = new OpenIntToDoubleHashMap(0.0D);
            return;
        }
    }

    public OpenMapRealMatrix(OpenMapRealMatrix matrix)
    {
        rows = matrix.rows;
        columns = matrix.columns;
        entries = new OpenIntToDoubleHashMap(matrix.entries);
    }

    public OpenMapRealMatrix copy()
    {
        return new OpenMapRealMatrix(this);
    }

    public OpenMapRealMatrix createMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException, NumberIsTooLargeException
    {
        return new OpenMapRealMatrix(rowDimension, columnDimension);
    }

    public int getColumnDimension()
    {
        return columns;
    }

    public OpenMapRealMatrix add(OpenMapRealMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkAdditionCompatible(this, m);
        OpenMapRealMatrix out = new OpenMapRealMatrix(this);
        int row;
        int col;
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iterator = m.entries.iterator(); iterator.hasNext(); out.setEntry(row, col, getEntry(row, col) + iterator.value()))
        {
            iterator.advance();
            row = iterator.key() / columns;
            col = iterator.key() - row * columns;
        }

        return out;
    }

    public OpenMapRealMatrix subtract(RealMatrix m)
        throws MatrixDimensionMismatchException
    {
        try
        {
            return subtract((OpenMapRealMatrix)m);
        }
        catch(ClassCastException cce)
        {
            return (OpenMapRealMatrix)super.subtract(m);
        }
    }

    public OpenMapRealMatrix subtract(OpenMapRealMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkAdditionCompatible(this, m);
        OpenMapRealMatrix out = new OpenMapRealMatrix(this);
        int row;
        int col;
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iterator = m.entries.iterator(); iterator.hasNext(); out.setEntry(row, col, getEntry(row, col) - iterator.value()))
        {
            iterator.advance();
            row = iterator.key() / columns;
            col = iterator.key() - row * columns;
        }

        return out;
    }

    public RealMatrix multiply(RealMatrix m)
        throws DimensionMismatchException, NumberIsTooLargeException
    {
        try
        {
            return multiply((OpenMapRealMatrix)m);
        }
        catch(ClassCastException cce)
        {
            MatrixUtils.checkMultiplicationCompatible(this, m);
        }
        int outCols = m.getColumnDimension();
        BlockRealMatrix out = new BlockRealMatrix(rows, outCols);
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iterator = entries.iterator(); iterator.hasNext();)
        {
            iterator.advance();
            double value = iterator.value();
            int key = iterator.key();
            int i = key / columns;
            int k = key % columns;
            int j = 0;
            while(j < outCols) 
            {
                out.addToEntry(i, j, value * m.getEntry(k, j));
                j++;
            }
        }

        return out;
    }

    public OpenMapRealMatrix multiply(OpenMapRealMatrix m)
        throws DimensionMismatchException, NumberIsTooLargeException
    {
        MatrixUtils.checkMultiplicationCompatible(this, m);
        int outCols = m.getColumnDimension();
        OpenMapRealMatrix out = new OpenMapRealMatrix(rows, outCols);
        for(org.apache.commons.math3.util.OpenIntToDoubleHashMap.Iterator iterator = entries.iterator(); iterator.hasNext();)
        {
            iterator.advance();
            double value = iterator.value();
            int key = iterator.key();
            int i = key / columns;
            int k = key % columns;
            int j = 0;
            while(j < outCols) 
            {
                int rightKey = m.computeKey(k, j);
                if(m.entries.containsKey(rightKey))
                {
                    int outKey = out.computeKey(i, j);
                    double outValue = out.entries.get(outKey) + value * m.entries.get(rightKey);
                    if(outValue == 0.0D)
                        out.entries.remove(outKey);
                    else
                        out.entries.put(outKey, outValue);
                }
                j++;
            }
        }

        return out;
    }

    public double getEntry(int row, int column)
        throws OutOfRangeException
    {
        MatrixUtils.checkRowIndex(this, row);
        MatrixUtils.checkColumnIndex(this, column);
        return entries.get(computeKey(row, column));
    }

    public int getRowDimension()
    {
        return rows;
    }

    public void setEntry(int row, int column, double value)
        throws OutOfRangeException
    {
        MatrixUtils.checkRowIndex(this, row);
        MatrixUtils.checkColumnIndex(this, column);
        if(value == 0.0D)
            entries.remove(computeKey(row, column));
        else
            entries.put(computeKey(row, column), value);
    }

    public void addToEntry(int row, int column, double increment)
        throws OutOfRangeException
    {
        MatrixUtils.checkRowIndex(this, row);
        MatrixUtils.checkColumnIndex(this, column);
        int key = computeKey(row, column);
        double value = entries.get(key) + increment;
        if(value == 0.0D)
            entries.remove(key);
        else
            entries.put(key, value);
    }

    public void multiplyEntry(int row, int column, double factor)
        throws OutOfRangeException
    {
        MatrixUtils.checkRowIndex(this, row);
        MatrixUtils.checkColumnIndex(this, column);
        int key = computeKey(row, column);
        double value = entries.get(key) * factor;
        if(value == 0.0D)
            entries.remove(key);
        else
            entries.put(key, value);
    }

    private int computeKey(int row, int column)
    {
        return row * columns + column;
    }

    public volatile RealMatrix copy()
    {
        return copy();
    }

    public volatile RealMatrix createMatrix(int x0, int x1)
        throws NotStrictlyPositiveException
    {
        return createMatrix(x0, x1);
    }

    public volatile RealMatrix subtract(RealMatrix x0)
        throws MatrixDimensionMismatchException
    {
        return subtract(x0);
    }

    private static final long serialVersionUID = 0xad4114a8cbb4c373L;
    private final int rows;
    private final int columns;
    private final OpenIntToDoubleHashMap entries;
}
