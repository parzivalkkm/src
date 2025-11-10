// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array2DRowFieldMatrix.java

package org.apache.commons.math3.linear;

import java.io.Serializable;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            AbstractFieldMatrix, MatrixDimensionMismatchException, FieldMatrixChangingVisitor, FieldMatrixPreservingVisitor, 
//            FieldMatrix

public class Array2DRowFieldMatrix extends AbstractFieldMatrix
    implements Serializable
{

    public Array2DRowFieldMatrix(Field field)
    {
        super(field);
    }

    public Array2DRowFieldMatrix(Field field, int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException
    {
        super(field, rowDimension, columnDimension);
        data = (FieldElement[][])MathArrays.buildArray(field, rowDimension, columnDimension);
    }

    public Array2DRowFieldMatrix(FieldElement d[][])
        throws DimensionMismatchException, NullArgumentException, NoDataException
    {
        this(extractField(d), d);
    }

    public Array2DRowFieldMatrix(Field field, FieldElement d[][])
        throws DimensionMismatchException, NullArgumentException, NoDataException
    {
        super(field);
        copyIn(d);
    }

    public Array2DRowFieldMatrix(FieldElement d[][], boolean copyArray)
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        this(extractField(d), d, copyArray);
    }

    public Array2DRowFieldMatrix(Field field, FieldElement d[][], boolean copyArray)
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        super(field);
        if(copyArray)
        {
            copyIn(d);
        } else
        {
            MathUtils.checkNotNull(d);
            int nRows = d.length;
            if(nRows == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
            int nCols = d[0].length;
            if(nCols == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
            for(int r = 1; r < nRows; r++)
                if(d[r].length != nCols)
                    throw new DimensionMismatchException(nCols, d[r].length);

            data = d;
        }
    }

    public Array2DRowFieldMatrix(FieldElement v[])
        throws NoDataException
    {
        this(extractField(v), v);
    }

    public Array2DRowFieldMatrix(Field field, FieldElement v[])
    {
        super(field);
        int nRows = v.length;
        data = (FieldElement[][])MathArrays.buildArray(getField(), nRows, 1);
        for(int row = 0; row < nRows; row++)
            data[row][0] = v[row];

    }

    public FieldMatrix createMatrix(int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException
    {
        return new Array2DRowFieldMatrix(getField(), rowDimension, columnDimension);
    }

    public FieldMatrix copy()
    {
        return new Array2DRowFieldMatrix(getField(), copyOut(), false);
    }

    public Array2DRowFieldMatrix add(Array2DRowFieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        checkAdditionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldElement outData[][] = (FieldElement[][])MathArrays.buildArray(getField(), rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement mRow[] = m.data[row];
            FieldElement outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = (FieldElement)dataRow[col].add(mRow[col]);

        }

        return new Array2DRowFieldMatrix(getField(), outData, false);
    }

    public Array2DRowFieldMatrix subtract(Array2DRowFieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        checkSubtractionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldElement outData[][] = (FieldElement[][])MathArrays.buildArray(getField(), rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement mRow[] = m.data[row];
            FieldElement outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = (FieldElement)dataRow[col].subtract(mRow[col]);

        }

        return new Array2DRowFieldMatrix(getField(), outData, false);
    }

    public Array2DRowFieldMatrix multiply(Array2DRowFieldMatrix m)
        throws DimensionMismatchException
    {
        checkMultiplicationCompatible(m);
        int nRows = getRowDimension();
        int nCols = m.getColumnDimension();
        int nSum = getColumnDimension();
        FieldElement outData[][] = (FieldElement[][])MathArrays.buildArray(getField(), nRows, nCols);
        for(int row = 0; row < nRows; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement outDataRow[] = outData[row];
            for(int col = 0; col < nCols; col++)
            {
                FieldElement sum = (FieldElement)getField().getZero();
                for(int i = 0; i < nSum; i++)
                    sum = (FieldElement)sum.add(dataRow[i].multiply(m.data[i][col]));

                outDataRow[col] = sum;
            }

        }

        return new Array2DRowFieldMatrix(getField(), outData, false);
    }

    public FieldElement[][] getData()
    {
        return copyOut();
    }

    public FieldElement[][] getDataRef()
    {
        return data;
    }

    public void setSubMatrix(FieldElement subMatrix[][], int row, int column)
        throws OutOfRangeException, NullArgumentException, NoDataException, DimensionMismatchException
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
            int nRows = subMatrix.length;
            if(nRows == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
            int nCols = subMatrix[0].length;
            if(nCols == 0)
                throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
            data = (FieldElement[][])MathArrays.buildArray(getField(), subMatrix.length, nCols);
            for(int i = 0; i < data.length; i++)
            {
                if(subMatrix[i].length != nCols)
                    throw new DimensionMismatchException(nCols, subMatrix[i].length);
                System.arraycopy(subMatrix[i], 0, data[i + row], column, nCols);
            }

        } else
        {
            super.setSubMatrix(subMatrix, row, column);
        }
    }

    public FieldElement getEntry(int row, int column)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        return data[row][column];
    }

    public void setEntry(int row, int column, FieldElement value)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        data[row][column] = value;
    }

    public void addToEntry(int row, int column, FieldElement increment)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        data[row][column] = (FieldElement)data[row][column].add(increment);
    }

    public void multiplyEntry(int row, int column, FieldElement factor)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        data[row][column] = (FieldElement)data[row][column].multiply(factor);
    }

    public int getRowDimension()
    {
        return data != null ? data.length : 0;
    }

    public int getColumnDimension()
    {
        return data != null && data[0] != null ? data[0].length : 0;
    }

    public FieldElement[] operate(FieldElement v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nCols)
            throw new DimensionMismatchException(v.length, nCols);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(getField(), nRows);
        for(int row = 0; row < nRows; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement sum = (FieldElement)getField().getZero();
            for(int i = 0; i < nCols; i++)
                sum = (FieldElement)sum.add(dataRow[i].multiply(v[i]));

            out[row] = sum;
        }

        return out;
    }

    public FieldElement[] preMultiply(FieldElement v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nRows)
            throw new DimensionMismatchException(v.length, nRows);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(getField(), nCols);
        for(int col = 0; col < nCols; col++)
        {
            FieldElement sum = (FieldElement)getField().getZero();
            for(int i = 0; i < nRows; i++)
                sum = (FieldElement)sum.add(data[i][col].multiply(v[i]));

            out[col] = sum;
        }

        return out;
    }

    public FieldElement walkInRowOrder(FieldMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int i = 0; i < rows; i++)
        {
            FieldElement rowI[] = data[i];
            for(int j = 0; j < columns; j++)
                rowI[j] = visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixPreservingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int i = 0; i < rows; i++)
        {
            FieldElement rowI[] = data[i];
            for(int j = 0; j < columns; j++)
                visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int i = startRow; i <= endRow; i++)
        {
            FieldElement rowI[] = data[i];
            for(int j = startColumn; j <= endColumn; j++)
                rowI[j] = visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int i = startRow; i <= endRow; i++)
        {
            FieldElement rowI[] = data[i];
            for(int j = startColumn; j <= endColumn; j++)
                visitor.visit(i, j, rowI[j]);

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int j = 0; j < columns; j++)
        {
            for(int i = 0; i < rows; i++)
            {
                FieldElement rowI[] = data[i];
                rowI[j] = visitor.visit(i, j, rowI[j]);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor visitor)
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

    public FieldElement walkInColumnOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int j = startColumn; j <= endColumn; j++)
        {
            for(int i = startRow; i <= endRow; i++)
            {
                FieldElement rowI[] = data[i];
                rowI[j] = visitor.visit(i, j, rowI[j]);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int j = startColumn; j <= endColumn; j++)
        {
            for(int i = startRow; i <= endRow; i++)
                visitor.visit(i, j, data[i][j]);

        }

        return visitor.end();
    }

    private FieldElement[][] copyOut()
    {
        int nRows = getRowDimension();
        FieldElement out[][] = (FieldElement[][])MathArrays.buildArray(getField(), nRows, getColumnDimension());
        for(int i = 0; i < nRows; i++)
            System.arraycopy(data[i], 0, out[i], 0, data[i].length);

        return out;
    }

    private void copyIn(FieldElement in[][])
        throws NullArgumentException, NoDataException, DimensionMismatchException
    {
        setSubMatrix(in, 0, 0);
    }

    private static final long serialVersionUID = 0x64c363b95c05d22aL;
    private FieldElement data[][];
}
