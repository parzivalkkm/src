// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array2DRowFieldMatrix.java

package org.apache.commons.math.linear;

import java.io.Serializable;
import org.apache.commons.math.*;

// Referenced classes of package org.apache.commons.math.linear:
//            AbstractFieldMatrix, MatrixIndexException, MatrixVisitorException, FieldMatrixChangingVisitor, 
//            FieldMatrixPreservingVisitor, FieldMatrix

public class Array2DRowFieldMatrix extends AbstractFieldMatrix
    implements Serializable
{

    public Array2DRowFieldMatrix(Field field)
    {
        super(field);
    }

    public Array2DRowFieldMatrix(Field field, int rowDimension, int columnDimension)
        throws IllegalArgumentException
    {
        super(field, rowDimension, columnDimension);
        data = buildArray(field, rowDimension, columnDimension);
    }

    public Array2DRowFieldMatrix(FieldElement d[][])
        throws IllegalArgumentException, NullPointerException
    {
        super(extractField(d));
        copyIn(d);
    }

    public Array2DRowFieldMatrix(FieldElement d[][], boolean copyArray)
        throws IllegalArgumentException, NullPointerException
    {
        super(extractField(d));
        if(copyArray)
        {
            copyIn(d);
        } else
        {
            if(d == null)
                throw new NullPointerException();
            int nRows = d.length;
            if(nRows == 0)
                throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one row", new Object[0]);
            int nCols = d[0].length;
            if(nCols == 0)
                throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one column", new Object[0]);
            for(int r = 1; r < nRows; r++)
                if(d[r].length != nCols)
                    throw MathRuntimeException.createIllegalArgumentException("some rows have length {0} while others have length {1}", new Object[] {
                        Integer.valueOf(nCols), Integer.valueOf(d[r].length)
                    });

            data = d;
        }
    }

    public Array2DRowFieldMatrix(FieldElement v[])
    {
        super(extractField(v));
        int nRows = v.length;
        data = buildArray(getField(), nRows, 1);
        for(int row = 0; row < nRows; row++)
            data[row][0] = v[row];

    }

    public FieldMatrix createMatrix(int rowDimension, int columnDimension)
        throws IllegalArgumentException
    {
        return new Array2DRowFieldMatrix(getField(), rowDimension, columnDimension);
    }

    public FieldMatrix copy()
    {
        return new Array2DRowFieldMatrix(copyOut(), false);
    }

    public FieldMatrix add(FieldMatrix m)
        throws IllegalArgumentException
    {
        try
        {
            return add((Array2DRowFieldMatrix)m);
        }
        catch(ClassCastException cce)
        {
            return super.add(m);
        }
    }

    public Array2DRowFieldMatrix add(Array2DRowFieldMatrix m)
        throws IllegalArgumentException
    {
        checkAdditionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldElement outData[][] = buildArray(getField(), rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement mRow[] = m.data[row];
            FieldElement outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = (FieldElement)dataRow[col].add(mRow[col]);

        }

        return new Array2DRowFieldMatrix(outData, false);
    }

    public FieldMatrix subtract(FieldMatrix m)
        throws IllegalArgumentException
    {
        try
        {
            return subtract((Array2DRowFieldMatrix)m);
        }
        catch(ClassCastException cce)
        {
            return super.subtract(m);
        }
    }

    public Array2DRowFieldMatrix subtract(Array2DRowFieldMatrix m)
        throws IllegalArgumentException
    {
        checkSubtractionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldElement outData[][] = buildArray(getField(), rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            FieldElement dataRow[] = data[row];
            FieldElement mRow[] = m.data[row];
            FieldElement outDataRow[] = outData[row];
            for(int col = 0; col < columnCount; col++)
                outDataRow[col] = (FieldElement)dataRow[col].subtract(mRow[col]);

        }

        return new Array2DRowFieldMatrix(outData, false);
    }

    public FieldMatrix multiply(FieldMatrix m)
        throws IllegalArgumentException
    {
        try
        {
            return multiply((Array2DRowFieldMatrix)m);
        }
        catch(ClassCastException cce)
        {
            return super.multiply(m);
        }
    }

    public Array2DRowFieldMatrix multiply(Array2DRowFieldMatrix m)
        throws IllegalArgumentException
    {
        checkMultiplicationCompatible(m);
        int nRows = getRowDimension();
        int nCols = m.getColumnDimension();
        int nSum = getColumnDimension();
        FieldElement outData[][] = buildArray(getField(), nRows, nCols);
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

        return new Array2DRowFieldMatrix(outData, false);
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
        throws MatrixIndexException
    {
        if(data == null)
        {
            if(row > 0)
                throw MathRuntimeException.createIllegalStateException("first {0} rows are not initialized yet", new Object[] {
                    Integer.valueOf(row)
                });
            if(column > 0)
                throw MathRuntimeException.createIllegalStateException("first {0} columns are not initialized yet", new Object[] {
                    Integer.valueOf(column)
                });
            int nRows = subMatrix.length;
            if(nRows == 0)
                throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one row", new Object[0]);
            int nCols = subMatrix[0].length;
            if(nCols == 0)
                throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one column", new Object[0]);
            data = buildArray(getField(), subMatrix.length, nCols);
            for(int i = 0; i < data.length; i++)
            {
                if(subMatrix[i].length != nCols)
                    throw MathRuntimeException.createIllegalArgumentException("some rows have length {0} while others have length {1}", new Object[] {
                        Integer.valueOf(nCols), Integer.valueOf(subMatrix[i].length)
                    });
                System.arraycopy(subMatrix[i], 0, data[i + row], column, nCols);
            }

        } else
        {
            super.setSubMatrix(subMatrix, row, column);
        }
    }

    public FieldElement getEntry(int row, int column)
        throws MatrixIndexException
    {
        try
        {
            return data[row][column];
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw new MatrixIndexException("no entry at indices ({0}, {1}) in a {2}x{3} matrix", new Object[] {
                Integer.valueOf(row), Integer.valueOf(column), Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension())
            });
        }
    }

    public void setEntry(int row, int column, FieldElement value)
        throws MatrixIndexException
    {
        try
        {
            data[row][column] = value;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw new MatrixIndexException("no entry at indices ({0}, {1}) in a {2}x{3} matrix", new Object[] {
                Integer.valueOf(row), Integer.valueOf(column), Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension())
            });
        }
    }

    public void addToEntry(int row, int column, FieldElement increment)
        throws MatrixIndexException
    {
        try
        {
            data[row][column] = (FieldElement)data[row][column].add(increment);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw new MatrixIndexException("no entry at indices ({0}, {1}) in a {2}x{3} matrix", new Object[] {
                Integer.valueOf(row), Integer.valueOf(column), Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension())
            });
        }
    }

    public void multiplyEntry(int row, int column, FieldElement factor)
        throws MatrixIndexException
    {
        try
        {
            data[row][column] = (FieldElement)data[row][column].multiply(factor);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            throw new MatrixIndexException("no entry at indices ({0}, {1}) in a {2}x{3} matrix", new Object[] {
                Integer.valueOf(row), Integer.valueOf(column), Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension())
            });
        }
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
        throws IllegalArgumentException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nCols)
            throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                Integer.valueOf(v.length), Integer.valueOf(nCols)
            });
        FieldElement out[] = buildArray(getField(), nRows);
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
        throws IllegalArgumentException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nRows)
            throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                Integer.valueOf(v.length), Integer.valueOf(nRows)
            });
        FieldElement out[] = buildArray(getField(), nCols);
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
        throws MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        FieldElement out[][] = buildArray(getField(), nRows, getColumnDimension());
        for(int i = 0; i < nRows; i++)
            System.arraycopy(data[i], 0, out[i], 0, data[i].length);

        return out;
    }

    private void copyIn(FieldElement in[][])
    {
        setSubMatrix(in, 0, 0);
    }

    private static final long serialVersionUID = 0x64c363b95c05d22aL;
    private static final String AT_LEAST_ONE_ROW_MESSAGE = "matrix must have at least one row";
    private static final String AT_LEAST_ONE_COLUMN_MESSAGE = "matrix must have at least one column";
    private static final String DIFFERENT_ROWS_LENGTHS_MESSAGE = "some rows have length {0} while others have length {1}";
    private static final String NO_ENTRY_MESSAGE = "no entry at indices ({0}, {1}) in a {2}x{3} matrix";
    private static final String VECTOR_LENGTHS_MISMATCH = "vector length mismatch: got {0} but expected {1}";
    protected FieldElement data[][];
}
