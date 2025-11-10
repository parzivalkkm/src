// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array2DRowRealMatrix.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            AbstractRealMatrix, MatrixDimensionMismatchException, MatrixUtils, RealMatrixChangingVisitor, 
//            RealMatrixPreservingVisitor, RealMatrix

public class Array2DRowRealMatrix extends AbstractRealMatrix
    implements Serializable
{

    public Array2DRowRealMatrix()
    {
    }

    public Array2DRowRealMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException
    {
        super(rowDimension, columnDimension);
        data = new double[rowDimension][columnDimension];
    }

    public Array2DRowRealMatrix(double d[][])
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        copyIn(d);
    }

    public Array2DRowRealMatrix(double d[][], boolean copyArray)
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        if(copyArray)
        {
            copyIn(d);
        } else
        {
            if(d == null)
                throw new NullArgumentException();
            int nRows = d.length;
            if(nRows == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
            int nCols = d[0].length;
            if(nCols == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
            for(int r = 1; r < nRows; r++)
                if(d[r].length != nCols)
                    throw new DimensionMismatchException(d[r].length, nCols);

            data = d;
        }
    }

    public Array2DRowRealMatrix(double v[])
    {
        int nRows = v.length;
        data = new double[nRows][1];
        for(int row = 0; row < nRows; row++)
            data[row][0] = v[row];

    }

    public RealMatrix createMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException
    {
        return new Array2DRowRealMatrix(rowDimension, columnDimension);
    }

    public RealMatrix copy()
    {
        return new Array2DRowRealMatrix(copyOut(), false);
    }

    public Array2DRowRealMatrix add(Array2DRowRealMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkAdditionCompatible(this, m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        double outData[][] = new double[rowCount][columnCount];
        for(int row = 0; row < rowCount; row++)
        {
            double dataRow[] = data[row];
            double mRow[] = m.data[row];
            double outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = dataRow[col] + mRow[col];

        }

        return new Array2DRowRealMatrix(outData, false);
    }

    public Array2DRowRealMatrix subtract(Array2DRowRealMatrix m)
        throws MatrixDimensionMismatchException
    {
        MatrixUtils.checkSubtractionCompatible(this, m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        double outData[][] = new double[rowCount][columnCount];
        for(int row = 0; row < rowCount; row++)
        {
            double dataRow[] = data[row];
            double mRow[] = m.data[row];
            double outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = dataRow[col] - mRow[col];

        }

        return new Array2DRowRealMatrix(outData, false);
    }

    public Array2DRowRealMatrix multiply(Array2DRowRealMatrix m)
        throws DimensionMismatchException
    {
        MatrixUtils.checkMultiplicationCompatible(this, m);
        int nRows = getRowDimension();
        int nCols = m.getColumnDimension();
        int nSum = getColumnDimension();
        double outData[][] = new double[nRows][nCols];
        double mCol[] = new double[nSum];
        double mData[][] = m.data;
        for(int col = 0; col < nCols; col++)
        {
            for(int mRow = 0; mRow < nSum; mRow++)
                mCol[mRow] = mData[mRow][col];

            for(int row = 0; row < nRows; row++)
            {
                double dataRow[] = data[row];
                double sum = 0.0D;
                for(int i = 0; i < nSum; i++)
                    sum += dataRow[i] * mCol[i];

                outData[row][col] = sum;
            }

        }

        return new Array2DRowRealMatrix(outData, false);
    }

    public double[][] getData()
    {
        return copyOut();
    }

    public double[][] getDataRef()
    {
        return data;
    }

    public void setSubMatrix(double subMatrix[][], int row, int column)
        throws NoDataException, OutOfRangeException, DimensionMismatchException, NullArgumentException
    {
        if(data == null)
        {
            if(row > 0)
                throw new MathIllegalStateException(LocalizedFormats.FIRST_ROWS_NOT_INITIALIZED_YET, new Object[] {
                    Integer.valueOf(row)
                });
            if(column > 0)
                throw new MathIllegalStateException(LocalizedFormats.FIRST_COLUMNS_NOT_INITIALIZED_YET, new Object[] {
                    Integer.valueOf(column)
                });
            MathUtils.checkNotNull(subMatrix);
            int nRows = subMatrix.length;
            if(nRows == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
            int nCols = subMatrix[0].length;
            if(nCols == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
            data = new double[subMatrix.length][nCols];
            for(int i = 0; i < data.length; i++)
            {
                if(subMatrix[i].length != nCols)
                    throw new DimensionMismatchException(subMatrix[i].length, nCols);
                System.arraycopy(subMatrix[i], 0, data[i + row], column, nCols);
            }

        } else
        {
            super.setSubMatrix(subMatrix, row, column);
        }
    }

    public double getEntry(int row, int column)
        throws OutOfRangeException
    {
        MatrixUtils.checkMatrixIndex(this, row, column);
        return data[row][column];
    }

    public void setEntry(int row, int column, double value)
        throws OutOfRangeException
    {
        MatrixUtils.checkMatrixIndex(this, row, column);
        data[row][column] = value;
    }

    public void addToEntry(int row, int column, double increment)
        throws OutOfRangeException
    {
        MatrixUtils.checkMatrixIndex(this, row, column);
        data[row][column] += increment;
    }

    public void multiplyEntry(int row, int column, double factor)
        throws OutOfRangeException
    {
        MatrixUtils.checkMatrixIndex(this, row, column);
        data[row][column] *= factor;
    }

    public int getRowDimension()
    {
        return data != null ? data.length : 0;
    }

    public int getColumnDimension()
    {
        return data != null && data[0] != null ? data[0].length : 0;
    }

    public double[] operate(double v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nCols)
            throw new DimensionMismatchException(v.length, nCols);
        double out[] = new double[nRows];
        for(int row = 0; row < nRows; row++)
        {
            double dataRow[] = data[row];
            double sum = 0.0D;
            for(int i = 0; i < nCols; i++)
                sum += dataRow[i] * v[i];

            out[row] = sum;
        }

        return out;
    }

    public double[] preMultiply(double v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nRows)
            throw new DimensionMismatchException(v.length, nRows);
        double out[] = new double[nCols];
        for(int col = 0; col < nCols; col++)
        {
            double sum = 0.0D;
            for(int i = 0; i < nRows; i++)
                sum += data[i][col] * v[i];

            out[col] = sum;
        }

        return out;
    }

    public double walkInRowOrder(RealMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int i = 0; i < rows; i++)
        {
            double rowI[] = data[i];
            for(int j = 0; j < columns; j++)
                rowI[j] = visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public double walkInRowOrder(RealMatrixPreservingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int i = 0; i < rows; i++)
        {
            double rowI[] = data[i];
            for(int j = 0; j < columns; j++)
                visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public double walkInRowOrder(RealMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        MatrixUtils.checkSubMatrixIndex(this, startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int i = startRow; i <= endRow; i++)
        {
            double rowI[] = data[i];
            for(int j = startColumn; j <= endColumn; j++)
                rowI[j] = visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public double walkInRowOrder(RealMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        MatrixUtils.checkSubMatrixIndex(this, startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int i = startRow; i <= endRow; i++)
        {
            double rowI[] = data[i];
            for(int j = startColumn; j <= endColumn; j++)
                visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public double walkInColumnOrder(RealMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int j = 0; j < columns; j++)
        {
            for(int i = 0; i < rows; i++)
            {
                double rowI[] = data[i];
                rowI[j] = visitor.visit(i, j, rowI[j]);
            }

        }

        return visitor.end();
    }

    public double walkInColumnOrder(RealMatrixPreservingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int j = 0; j < columns; j++)
        {
            for(int i = 0; i < rows; i++)
                visitor.visit(i, j, data[i][j]);

        }

        return visitor.end();
    }

    public double walkInColumnOrder(RealMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        MatrixUtils.checkSubMatrixIndex(this, startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int j = startColumn; j <= endColumn; j++)
        {
            for(int i = startRow; i <= endRow; i++)
            {
                double rowI[] = data[i];
                rowI[j] = visitor.visit(i, j, rowI[j]);
            }

        }

        return visitor.end();
    }

    public double walkInColumnOrder(RealMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        MatrixUtils.checkSubMatrixIndex(this, startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int j = startColumn; j <= endColumn; j++)
        {
            for(int i = startRow; i <= endRow; i++)
                visitor.visit(i, j, data[i][j]);

        }

        return visitor.end();
    }

    private double[][] copyOut()
    {
        int nRows = getRowDimension();
        double out[][] = new double[nRows][getColumnDimension()];
        for(int i = 0; i < nRows; i++)
            System.arraycopy(data[i], 0, out[i], 0, data[i].length);

        return out;
    }

    private void copyIn(double in[][])
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        setSubMatrix(in, 0, 0);
    }

    private static final long serialVersionUID = 0xf130359b9fa176a8L;
    private double data[][];
}
