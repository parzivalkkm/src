// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFieldMatrix.java

package org.apache.commons.math3.linear;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareMatrixException, FieldMatrix, MatrixDimensionMismatchException, ArrayFieldVector, 
//            MatrixUtils, FieldVector, FieldMatrixChangingVisitor, FieldMatrixPreservingVisitor, 
//            DefaultFieldMatrixPreservingVisitor, DefaultFieldMatrixChangingVisitor

public abstract class AbstractFieldMatrix
    implements FieldMatrix
{

    protected AbstractFieldMatrix()
    {
        field = null;
    }

    protected AbstractFieldMatrix(Field field)
    {
        this.field = field;
    }

    protected AbstractFieldMatrix(Field field, int rowDimension, int columnDimension)
        throws NotStrictlyPositiveException
    {
        if(rowDimension <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.DIMENSION, Integer.valueOf(rowDimension));
        if(columnDimension <= 0)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.DIMENSION, Integer.valueOf(columnDimension));
        } else
        {
            this.field = field;
            return;
        }
    }

    protected static Field extractField(FieldElement d[][])
        throws NoDataException, NullArgumentException
    {
        if(d == null)
            throw new NullArgumentException();
        if(d.length == 0)
            throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
        if(d[0].length == 0)
            throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
        else
            return d[0][0].getField();
    }

    protected static Field extractField(FieldElement d[])
        throws NoDataException
    {
        if(d.length == 0)
            throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
        else
            return d[0].getField();
    }

    /**
     * @deprecated Method buildArray is deprecated
     */

    protected static FieldElement[][] buildArray(Field field, int rows, int columns)
    {
        return (FieldElement[][])MathArrays.buildArray(field, rows, columns);
    }

    /**
     * @deprecated Method buildArray is deprecated
     */

    protected static FieldElement[] buildArray(Field field, int length)
    {
        return (FieldElement[])MathArrays.buildArray(field, length);
    }

    public Field getField()
    {
        return field;
    }

    public abstract FieldMatrix createMatrix(int i, int j)
        throws NotStrictlyPositiveException;

    public abstract FieldMatrix copy();

    public FieldMatrix add(FieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        checkAdditionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldMatrix out = createMatrix(rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            for(int col = 0; col < columnCount; col++)
                out.setEntry(row, col, (FieldElement)getEntry(row, col).add(m.getEntry(row, col)));

        }

        return out;
    }

    public FieldMatrix subtract(FieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        checkSubtractionCompatible(m);
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldMatrix out = createMatrix(rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            for(int col = 0; col < columnCount; col++)
                out.setEntry(row, col, (FieldElement)getEntry(row, col).subtract(m.getEntry(row, col)));

        }

        return out;
    }

    public FieldMatrix scalarAdd(FieldElement d)
    {
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldMatrix out = createMatrix(rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            for(int col = 0; col < columnCount; col++)
                out.setEntry(row, col, (FieldElement)getEntry(row, col).add(d));

        }

        return out;
    }

    public FieldMatrix scalarMultiply(FieldElement d)
    {
        int rowCount = getRowDimension();
        int columnCount = getColumnDimension();
        FieldMatrix out = createMatrix(rowCount, columnCount);
        for(int row = 0; row < rowCount; row++)
        {
            for(int col = 0; col < columnCount; col++)
                out.setEntry(row, col, (FieldElement)getEntry(row, col).multiply(d));

        }

        return out;
    }

    public FieldMatrix multiply(FieldMatrix m)
        throws DimensionMismatchException
    {
        checkMultiplicationCompatible(m);
        int nRows = getRowDimension();
        int nCols = m.getColumnDimension();
        int nSum = getColumnDimension();
        FieldMatrix out = createMatrix(nRows, nCols);
        for(int row = 0; row < nRows; row++)
        {
            for(int col = 0; col < nCols; col++)
            {
                FieldElement sum = (FieldElement)field.getZero();
                for(int i = 0; i < nSum; i++)
                    sum = (FieldElement)sum.add(getEntry(row, i).multiply(m.getEntry(i, col)));

                out.setEntry(row, col, sum);
            }

        }

        return out;
    }

    public FieldMatrix preMultiply(FieldMatrix m)
        throws DimensionMismatchException
    {
        return m.multiply(this);
    }

    public FieldMatrix power(int p)
        throws NonSquareMatrixException, NotPositiveException
    {
        if(p < 0)
            throw new NotPositiveException(Integer.valueOf(p));
        if(!isSquare())
            throw new NonSquareMatrixException(getRowDimension(), getColumnDimension());
        if(p == 0)
            return MatrixUtils.createFieldIdentityMatrix(getField(), getRowDimension());
        if(p == 1)
            return copy();
        int power = p - 1;
        char binaryRepresentation[] = Integer.toBinaryString(power).toCharArray();
        ArrayList nonZeroPositions = new ArrayList();
        for(int i = 0; i < binaryRepresentation.length; i++)
            if(binaryRepresentation[i] == '1')
            {
                int pos = binaryRepresentation.length - i - 1;
                nonZeroPositions.add(Integer.valueOf(pos));
            }

        ArrayList results = new ArrayList(binaryRepresentation.length);
        results.add(0, copy());
        for(int i = 1; i < binaryRepresentation.length; i++)
        {
            FieldMatrix s = (FieldMatrix)results.get(i - 1);
            FieldMatrix r = s.multiply(s);
            results.add(i, r);
        }

        FieldMatrix result = copy();
        for(Iterator i$ = nonZeroPositions.iterator(); i$.hasNext();)
        {
            Integer i = (Integer)i$.next();
            result = result.multiply((FieldMatrix)results.get(i.intValue()));
        }

        return result;
    }

    public FieldElement[][] getData()
    {
        FieldElement data[][] = (FieldElement[][])MathArrays.buildArray(field, getRowDimension(), getColumnDimension());
        for(int i = 0; i < data.length; i++)
        {
            FieldElement dataI[] = data[i];
            for(int j = 0; j < dataI.length; j++)
                dataI[j] = getEntry(i, j);

        }

        return data;
    }

    public FieldMatrix getSubMatrix(int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        FieldMatrix subMatrix = createMatrix((endRow - startRow) + 1, (endColumn - startColumn) + 1);
        for(int i = startRow; i <= endRow; i++)
        {
            for(int j = startColumn; j <= endColumn; j++)
                subMatrix.setEntry(i - startRow, j - startColumn, getEntry(i, j));

        }

        return subMatrix;
    }

    public FieldMatrix getSubMatrix(int selectedRows[], int selectedColumns[])
        throws NoDataException, NullArgumentException, OutOfRangeException
    {
        checkSubMatrixIndex(selectedRows, selectedColumns);
        FieldMatrix subMatrix = createMatrix(selectedRows.length, selectedColumns.length);
        subMatrix.walkInOptimizedOrder(new DefaultFieldMatrixChangingVisitor(selectedColumns) {

            public FieldElement visit(int row, int column, FieldElement value)
            {
                return getEntry(selectedRows[row], selectedColumns[column]);
            }

            final int val$selectedRows[];
            final int val$selectedColumns[];
            final AbstractFieldMatrix this$0;

            
            {
                this$0 = AbstractFieldMatrix.this;
                selectedRows = ai;
                selectedColumns = ai1;
                super(x0);
            }
        }
);
        return subMatrix;
    }

    public void copySubMatrix(int startRow, int endRow, int startColumn, int endColumn, FieldElement destination[][])
        throws MatrixDimensionMismatchException, NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        int rowsCount = (endRow + 1) - startRow;
        int columnsCount = (endColumn + 1) - startColumn;
        if(destination.length < rowsCount || destination[0].length < columnsCount)
        {
            throw new MatrixDimensionMismatchException(destination.length, destination[0].length, rowsCount, columnsCount);
        } else
        {
            walkInOptimizedOrder(new DefaultFieldMatrixPreservingVisitor(destination) {

                public void start(int rows, int columns, int startRow, int endRow, int startColumn, int endColumn)
                {
                    this.startRow = startRow;
                    this.startColumn = startColumn;
                }

                public void visit(int row, int column, FieldElement value)
                {
                    destination[row - startRow][column - startColumn] = value;
                }

                private int startRow;
                private int startColumn;
                final FieldElement val$destination[][];
                final AbstractFieldMatrix this$0;

            
            {
                this$0 = AbstractFieldMatrix.this;
                destination = afieldelement;
                super(x0);
            }
            }
, startRow, endRow, startColumn, endColumn);
            return;
        }
    }

    public void copySubMatrix(int selectedRows[], int selectedColumns[], FieldElement destination[][])
        throws MatrixDimensionMismatchException, NoDataException, NullArgumentException, OutOfRangeException
    {
        checkSubMatrixIndex(selectedRows, selectedColumns);
        if(destination.length < selectedRows.length || destination[0].length < selectedColumns.length)
            throw new MatrixDimensionMismatchException(destination.length, destination[0].length, selectedRows.length, selectedColumns.length);
        for(int i = 0; i < selectedRows.length; i++)
        {
            FieldElement destinationI[] = destination[i];
            for(int j = 0; j < selectedColumns.length; j++)
                destinationI[j] = getEntry(selectedRows[i], selectedColumns[j]);

        }

    }

    public void setSubMatrix(FieldElement subMatrix[][], int row, int column)
        throws DimensionMismatchException, OutOfRangeException, NoDataException, NullArgumentException
    {
        if(subMatrix == null)
            throw new NullArgumentException();
        int nRows = subMatrix.length;
        if(nRows == 0)
            throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_ROW);
        int nCols = subMatrix[0].length;
        if(nCols == 0)
            throw new NoDataException(LocalizedFormats.AT_LEAST_ONE_COLUMN);
        for(int r = 1; r < nRows; r++)
            if(subMatrix[r].length != nCols)
                throw new DimensionMismatchException(nCols, subMatrix[r].length);

        checkRowIndex(row);
        checkColumnIndex(column);
        checkRowIndex((nRows + row) - 1);
        checkColumnIndex((nCols + column) - 1);
        for(int i = 0; i < nRows; i++)
        {
            for(int j = 0; j < nCols; j++)
                setEntry(row + i, column + j, subMatrix[i][j]);

        }

    }

    public FieldMatrix getRowMatrix(int row)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        FieldMatrix out = createMatrix(1, nCols);
        for(int i = 0; i < nCols; i++)
            out.setEntry(0, i, getEntry(row, i));

        return out;
    }

    public void setRowMatrix(int row, FieldMatrix matrix)
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(matrix.getRowDimension() != 1 || matrix.getColumnDimension() != nCols)
            throw new MatrixDimensionMismatchException(matrix.getRowDimension(), matrix.getColumnDimension(), 1, nCols);
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, matrix.getEntry(0, i));

    }

    public FieldMatrix getColumnMatrix(int column)
        throws OutOfRangeException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        FieldMatrix out = createMatrix(nRows, 1);
        for(int i = 0; i < nRows; i++)
            out.setEntry(i, 0, getEntry(i, column));

        return out;
    }

    public void setColumnMatrix(int column, FieldMatrix matrix)
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(matrix.getRowDimension() != nRows || matrix.getColumnDimension() != 1)
            throw new MatrixDimensionMismatchException(matrix.getRowDimension(), matrix.getColumnDimension(), nRows, 1);
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, matrix.getEntry(i, 0));

    }

    public FieldVector getRowVector(int row)
        throws OutOfRangeException
    {
        return new ArrayFieldVector(field, getRow(row), false);
    }

    public void setRowVector(int row, FieldVector vector)
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(vector.getDimension() != nCols)
            throw new MatrixDimensionMismatchException(1, vector.getDimension(), 1, nCols);
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, vector.getEntry(i));

    }

    public FieldVector getColumnVector(int column)
        throws OutOfRangeException
    {
        return new ArrayFieldVector(field, getColumn(column), false);
    }

    public void setColumnVector(int column, FieldVector vector)
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(vector.getDimension() != nRows)
            throw new MatrixDimensionMismatchException(vector.getDimension(), 1, nRows, 1);
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, vector.getEntry(i));

    }

    public FieldElement[] getRow(int row)
        throws OutOfRangeException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, nCols);
        for(int i = 0; i < nCols; i++)
            out[i] = getEntry(row, i);

        return out;
    }

    public void setRow(int row, FieldElement array[])
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(array.length != nCols)
            throw new MatrixDimensionMismatchException(1, array.length, 1, nCols);
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, array[i]);

    }

    public FieldElement[] getColumn(int column)
        throws OutOfRangeException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, nRows);
        for(int i = 0; i < nRows; i++)
            out[i] = getEntry(i, column);

        return out;
    }

    public void setColumn(int column, FieldElement array[])
        throws OutOfRangeException, MatrixDimensionMismatchException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(array.length != nRows)
            throw new MatrixDimensionMismatchException(array.length, 1, nRows, 1);
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, array[i]);

    }

    public abstract FieldElement getEntry(int i, int j)
        throws OutOfRangeException;

    public abstract void setEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract void addToEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract void multiplyEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public FieldMatrix transpose()
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        FieldMatrix out = createMatrix(nCols, nRows);
        walkInOptimizedOrder(new DefaultFieldMatrixPreservingVisitor(out) {

            public void visit(int row, int column, FieldElement value)
            {
                out.setEntry(column, row, value);
            }

            final FieldMatrix val$out;
            final AbstractFieldMatrix this$0;

            
            {
                this$0 = AbstractFieldMatrix.this;
                out = fieldmatrix;
                super(x0);
            }
        }
);
        return out;
    }

    public boolean isSquare()
    {
        return getColumnDimension() == getRowDimension();
    }

    public abstract int getRowDimension();

    public abstract int getColumnDimension();

    public FieldElement getTrace()
        throws NonSquareMatrixException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(nRows != nCols)
            throw new NonSquareMatrixException(nRows, nCols);
        FieldElement trace = (FieldElement)field.getZero();
        for(int i = 0; i < nRows; i++)
            trace = (FieldElement)trace.add(getEntry(i, i));

        return trace;
    }

    public FieldElement[] operate(FieldElement v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nCols)
            throw new DimensionMismatchException(v.length, nCols);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, nRows);
        for(int row = 0; row < nRows; row++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nCols; i++)
                sum = (FieldElement)sum.add(getEntry(row, i).multiply(v[i]));

            out[row] = sum;
        }

        return out;
    }

    public FieldVector operate(FieldVector v)
        throws DimensionMismatchException
    {
        int nRows;
        int nCols;
        FieldElement out[];
        int row;
        try
        {
            return new ArrayFieldVector(field, operate(((ArrayFieldVector)v).getDataRef()), false);
        }
        catch(ClassCastException cce)
        {
            nRows = getRowDimension();
            nCols = getColumnDimension();
            if(v.getDimension() != nCols)
                throw new DimensionMismatchException(v.getDimension(), nCols);
            out = (FieldElement[])MathArrays.buildArray(field, nRows);
            row = 0;
        }
        for(; row < nRows; row++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nCols; i++)
                sum = (FieldElement)sum.add(getEntry(row, i).multiply(v.getEntry(i)));

            out[row] = sum;
        }

        return new ArrayFieldVector(field, out, false);
    }

    public FieldElement[] preMultiply(FieldElement v[])
        throws DimensionMismatchException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nRows)
            throw new DimensionMismatchException(v.length, nRows);
        FieldElement out[] = (FieldElement[])MathArrays.buildArray(field, nCols);
        for(int col = 0; col < nCols; col++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nRows; i++)
                sum = (FieldElement)sum.add(getEntry(i, col).multiply(v[i]));

            out[col] = sum;
        }

        return out;
    }

    public FieldVector preMultiply(FieldVector v)
        throws DimensionMismatchException
    {
        int nRows;
        int nCols;
        FieldElement out[];
        int col;
        try
        {
            return new ArrayFieldVector(field, preMultiply(((ArrayFieldVector)v).getDataRef()), false);
        }
        catch(ClassCastException cce)
        {
            nRows = getRowDimension();
            nCols = getColumnDimension();
            if(v.getDimension() != nRows)
                throw new DimensionMismatchException(v.getDimension(), nRows);
            out = (FieldElement[])MathArrays.buildArray(field, nCols);
            col = 0;
        }
        for(; col < nCols; col++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nRows; i++)
                sum = (FieldElement)sum.add(getEntry(i, col).multiply(v.getEntry(i)));

            out[col] = sum;
        }

        return new ArrayFieldVector(field, out, false);
    }

    public FieldElement walkInRowOrder(FieldMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int row = 0; row < rows; row++)
        {
            for(int column = 0; column < columns; column++)
            {
                FieldElement oldValue = getEntry(row, column);
                FieldElement newValue = visitor.visit(row, column, oldValue);
                setEntry(row, column, newValue);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixPreservingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int row = 0; row < rows; row++)
        {
            for(int column = 0; column < columns; column++)
                visitor.visit(row, column, getEntry(row, column));

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int row = startRow; row <= endRow; row++)
        {
            for(int column = startColumn; column <= endColumn; column++)
            {
                FieldElement oldValue = getEntry(row, column);
                FieldElement newValue = visitor.visit(row, column, oldValue);
                setEntry(row, column, newValue);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInRowOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int row = startRow; row <= endRow; row++)
        {
            for(int column = startColumn; column <= endColumn; column++)
                visitor.visit(row, column, getEntry(row, column));

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixChangingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int column = 0; column < columns; column++)
        {
            for(int row = 0; row < rows; row++)
            {
                FieldElement oldValue = getEntry(row, column);
                FieldElement newValue = visitor.visit(row, column, oldValue);
                setEntry(row, column, newValue);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor visitor)
    {
        int rows = getRowDimension();
        int columns = getColumnDimension();
        visitor.start(rows, columns, 0, rows - 1, 0, columns - 1);
        for(int column = 0; column < columns; column++)
        {
            for(int row = 0; row < rows; row++)
                visitor.visit(row, column, getEntry(row, column));

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int column = startColumn; column <= endColumn; column++)
        {
            for(int row = startRow; row <= endRow; row++)
            {
                FieldElement oldValue = getEntry(row, column);
                FieldElement newValue = visitor.visit(row, column, oldValue);
                setEntry(row, column, newValue);
            }

        }

        return visitor.end();
    }

    public FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        visitor.start(getRowDimension(), getColumnDimension(), startRow, endRow, startColumn, endColumn);
        for(int column = startColumn; column <= endColumn; column++)
        {
            for(int row = startRow; row <= endRow; row++)
                visitor.visit(row, column, getEntry(row, column));

        }

        return visitor.end();
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor visitor)
    {
        return walkInRowOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor visitor)
    {
        return walkInRowOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInRowOrder(visitor, startRow, endRow, startColumn, endColumn);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        return walkInRowOrder(visitor, startRow, endRow, startColumn, endColumn);
    }

    public String toString()
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        StringBuffer res = new StringBuffer();
        String fullClassName = getClass().getName();
        String shortClassName = fullClassName.substring(fullClassName.lastIndexOf('.') + 1);
        res.append(shortClassName).append("{");
        for(int i = 0; i < nRows; i++)
        {
            if(i > 0)
                res.append(",");
            res.append("{");
            for(int j = 0; j < nCols; j++)
            {
                if(j > 0)
                    res.append(",");
                res.append(getEntry(i, j));
            }

            res.append("}");
        }

        res.append("}");
        return res.toString();
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof FieldMatrix))
            return false;
        FieldMatrix m = (FieldMatrix)object;
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(m.getColumnDimension() != nCols || m.getRowDimension() != nRows)
            return false;
        for(int row = 0; row < nRows; row++)
        {
            for(int col = 0; col < nCols; col++)
                if(!getEntry(row, col).equals(m.getEntry(row, col)))
                    return false;

        }

        return true;
    }

    public int hashCode()
    {
        int ret = 0x4ec02;
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        ret = ret * 31 + nRows;
        ret = ret * 31 + nCols;
        for(int row = 0; row < nRows; row++)
        {
            for(int col = 0; col < nCols; col++)
                ret = ret * 31 + (11 * (row + 1) + 17 * (col + 1)) * getEntry(row, col).hashCode();

        }

        return ret;
    }

    protected void checkRowIndex(int row)
        throws OutOfRangeException
    {
        if(row < 0 || row >= getRowDimension())
            throw new OutOfRangeException(LocalizedFormats.ROW_INDEX, Integer.valueOf(row), Integer.valueOf(0), Integer.valueOf(getRowDimension() - 1));
        else
            return;
    }

    protected void checkColumnIndex(int column)
        throws OutOfRangeException
    {
        if(column < 0 || column >= getColumnDimension())
            throw new OutOfRangeException(LocalizedFormats.COLUMN_INDEX, Integer.valueOf(column), Integer.valueOf(0), Integer.valueOf(getColumnDimension() - 1));
        else
            return;
    }

    protected void checkSubMatrixIndex(int startRow, int endRow, int startColumn, int endColumn)
        throws NumberIsTooSmallException, OutOfRangeException
    {
        checkRowIndex(startRow);
        checkRowIndex(endRow);
        if(endRow < startRow)
            throw new NumberIsTooSmallException(LocalizedFormats.INITIAL_ROW_AFTER_FINAL_ROW, Integer.valueOf(endRow), Integer.valueOf(startRow), true);
        checkColumnIndex(startColumn);
        checkColumnIndex(endColumn);
        if(endColumn < startColumn)
            throw new NumberIsTooSmallException(LocalizedFormats.INITIAL_COLUMN_AFTER_FINAL_COLUMN, Integer.valueOf(endColumn), Integer.valueOf(startColumn), true);
        else
            return;
    }

    protected void checkSubMatrixIndex(int selectedRows[], int selectedColumns[])
        throws NoDataException, NullArgumentException, OutOfRangeException
    {
        if(selectedRows == null || selectedColumns == null)
            throw new NullArgumentException();
        if(selectedRows.length == 0 || selectedColumns.length == 0)
            throw new NoDataException();
        int arr$[] = selectedRows;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int row = arr$[i$];
            checkRowIndex(row);
        }

        arr$ = selectedColumns;
        len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int column = arr$[i$];
            checkColumnIndex(column);
        }

    }

    protected void checkAdditionCompatible(FieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        if(getRowDimension() != m.getRowDimension() || getColumnDimension() != m.getColumnDimension())
            throw new MatrixDimensionMismatchException(m.getRowDimension(), m.getColumnDimension(), getRowDimension(), getColumnDimension());
        else
            return;
    }

    protected void checkSubtractionCompatible(FieldMatrix m)
        throws MatrixDimensionMismatchException
    {
        if(getRowDimension() != m.getRowDimension() || getColumnDimension() != m.getColumnDimension())
            throw new MatrixDimensionMismatchException(m.getRowDimension(), m.getColumnDimension(), getRowDimension(), getColumnDimension());
        else
            return;
    }

    protected void checkMultiplicationCompatible(FieldMatrix m)
        throws DimensionMismatchException
    {
        if(getColumnDimension() != m.getRowDimension())
            throw new DimensionMismatchException(m.getRowDimension(), getColumnDimension());
        else
            return;
    }

    private final Field field;
}
