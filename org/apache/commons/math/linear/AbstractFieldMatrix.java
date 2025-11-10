// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFieldMatrix.java

package org.apache.commons.math.linear;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.apache.commons.math.*;

// Referenced classes of package org.apache.commons.math.linear:
//            InvalidMatrixException, ArrayFieldVector, NonSquareMatrixException, FieldMatrix, 
//            MatrixIndexException, MatrixVisitorException, FieldVector, FieldMatrixChangingVisitor, 
//            FieldMatrixPreservingVisitor, DefaultFieldMatrixChangingVisitor, DefaultFieldMatrixPreservingVisitor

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
        throws IllegalArgumentException
    {
        if(rowDimension <= 0)
            throw MathRuntimeException.createIllegalArgumentException("invalid row dimension {0} (must be positive)", new Object[] {
                Integer.valueOf(rowDimension)
            });
        if(columnDimension <= 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("invalid column dimension {0} (must be positive)", new Object[] {
                Integer.valueOf(columnDimension)
            });
        } else
        {
            this.field = field;
            return;
        }
    }

    protected static Field extractField(FieldElement d[][])
        throws IllegalArgumentException
    {
        if(d.length == 0)
            throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one row", new Object[0]);
        if(d[0].length == 0)
            throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one column", new Object[0]);
        else
            return d[0][0].getField();
    }

    protected static Field extractField(FieldElement d[])
        throws IllegalArgumentException
    {
        if(d.length == 0)
            throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one row", new Object[0]);
        else
            return d[0].getField();
    }

    protected static FieldElement[][] buildArray(Field field, int rows, int columns)
    {
        if(columns < 0)
        {
            FieldElement dummyRow[] = (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), 0);
            return (FieldElement[][])(FieldElement[][])Array.newInstance(dummyRow.getClass(), rows);
        }
        FieldElement array[][] = (FieldElement[][])(FieldElement[][])Array.newInstance(((FieldElement)field.getZero()).getClass(), new int[] {
            rows, columns
        });
        for(int i = 0; i < array.length; i++)
            Arrays.fill(array[i], field.getZero());

        return array;
    }

    protected static FieldElement[] buildArray(Field field, int length)
    {
        FieldElement array[] = (FieldElement[])(FieldElement[])Array.newInstance(((FieldElement)field.getZero()).getClass(), length);
        Arrays.fill(array, field.getZero());
        return array;
    }

    public Field getField()
    {
        return field;
    }

    public abstract FieldMatrix createMatrix(int i, int j)
        throws IllegalArgumentException;

    public abstract FieldMatrix copy();

    public FieldMatrix add(FieldMatrix m)
        throws IllegalArgumentException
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
        throws IllegalArgumentException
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
        throws IllegalArgumentException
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
        throws IllegalArgumentException
    {
        return m.multiply(this);
    }

    public FieldElement[][] getData()
    {
        FieldElement data[][] = buildArray(field, getRowDimension(), getColumnDimension());
        for(int i = 0; i < data.length; i++)
        {
            FieldElement dataI[] = data[i];
            for(int j = 0; j < dataI.length; j++)
                dataI[j] = getEntry(i, j);

        }

        return data;
    }

    public FieldMatrix getSubMatrix(int startRow, int endRow, int startColumn, int endColumn)
        throws MatrixIndexException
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
        throws MatrixIndexException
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
        throws MatrixIndexException, IllegalArgumentException
    {
        checkSubMatrixIndex(startRow, endRow, startColumn, endColumn);
        int rowsCount = (endRow + 1) - startRow;
        int columnsCount = (endColumn + 1) - startColumn;
        if(destination.length < rowsCount || destination[0].length < columnsCount)
        {
            throw MathRuntimeException.createIllegalArgumentException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(destination.length), Integer.valueOf(destination[0].length), Integer.valueOf(rowsCount), Integer.valueOf(columnsCount)
            });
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
        throws MatrixIndexException, IllegalArgumentException
    {
        checkSubMatrixIndex(selectedRows, selectedColumns);
        if(destination.length < selectedRows.length || destination[0].length < selectedColumns.length)
            throw MathRuntimeException.createIllegalArgumentException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(destination.length), Integer.valueOf(destination[0].length), Integer.valueOf(selectedRows.length), Integer.valueOf(selectedColumns.length)
            });
        for(int i = 0; i < selectedRows.length; i++)
        {
            FieldElement destinationI[] = destination[i];
            for(int j = 0; j < selectedColumns.length; j++)
                destinationI[j] = getEntry(selectedRows[i], selectedColumns[j]);

        }

    }

    public void setSubMatrix(FieldElement subMatrix[][], int row, int column)
        throws MatrixIndexException
    {
        int nRows = subMatrix.length;
        if(nRows == 0)
            throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one row", new Object[0]);
        int nCols = subMatrix[0].length;
        if(nCols == 0)
            throw MathRuntimeException.createIllegalArgumentException("matrix must have at least one column", new Object[0]);
        for(int r = 1; r < nRows; r++)
            if(subMatrix[r].length != nCols)
                throw MathRuntimeException.createIllegalArgumentException("some rows have length {0} while others have length {1}", new Object[] {
                    Integer.valueOf(nCols), Integer.valueOf(subMatrix[r].length)
                });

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
        throws MatrixIndexException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        FieldMatrix out = createMatrix(1, nCols);
        for(int i = 0; i < nCols; i++)
            out.setEntry(0, i, getEntry(row, i));

        return out;
    }

    public void setRowMatrix(int row, FieldMatrix matrix)
        throws MatrixIndexException, InvalidMatrixException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(matrix.getRowDimension() != 1 || matrix.getColumnDimension() != nCols)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(matrix.getRowDimension()), Integer.valueOf(matrix.getColumnDimension()), Integer.valueOf(1), Integer.valueOf(nCols)
            });
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, matrix.getEntry(0, i));

    }

    public FieldMatrix getColumnMatrix(int column)
        throws MatrixIndexException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        FieldMatrix out = createMatrix(nRows, 1);
        for(int i = 0; i < nRows; i++)
            out.setEntry(i, 0, getEntry(i, column));

        return out;
    }

    public void setColumnMatrix(int column, FieldMatrix matrix)
        throws MatrixIndexException, InvalidMatrixException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(matrix.getRowDimension() != nRows || matrix.getColumnDimension() != 1)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(matrix.getRowDimension()), Integer.valueOf(matrix.getColumnDimension()), Integer.valueOf(nRows), Integer.valueOf(1)
            });
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, matrix.getEntry(i, 0));

    }

    public FieldVector getRowVector(int row)
        throws MatrixIndexException
    {
        return new ArrayFieldVector(getRow(row), false);
    }

    public void setRowVector(int row, FieldVector vector)
        throws MatrixIndexException, InvalidMatrixException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(vector.getDimension() != nCols)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(1), Integer.valueOf(vector.getDimension()), Integer.valueOf(1), Integer.valueOf(nCols)
            });
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, vector.getEntry(i));

    }

    public FieldVector getColumnVector(int column)
        throws MatrixIndexException
    {
        return new ArrayFieldVector(getColumn(column), false);
    }

    public void setColumnVector(int column, FieldVector vector)
        throws MatrixIndexException, InvalidMatrixException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(vector.getDimension() != nRows)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(vector.getDimension()), Integer.valueOf(1), Integer.valueOf(nRows), Integer.valueOf(1)
            });
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, vector.getEntry(i));

    }

    public FieldElement[] getRow(int row)
        throws MatrixIndexException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        FieldElement out[] = buildArray(field, nCols);
        for(int i = 0; i < nCols; i++)
            out[i] = getEntry(row, i);

        return out;
    }

    public void setRow(int row, FieldElement array[])
        throws MatrixIndexException, InvalidMatrixException
    {
        checkRowIndex(row);
        int nCols = getColumnDimension();
        if(array.length != nCols)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(1), Integer.valueOf(array.length), Integer.valueOf(1), Integer.valueOf(nCols)
            });
        for(int i = 0; i < nCols; i++)
            setEntry(row, i, array[i]);

    }

    public FieldElement[] getColumn(int column)
        throws MatrixIndexException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        FieldElement out[] = buildArray(field, nRows);
        for(int i = 0; i < nRows; i++)
            out[i] = getEntry(i, column);

        return out;
    }

    public void setColumn(int column, FieldElement array[])
        throws MatrixIndexException, InvalidMatrixException
    {
        checkColumnIndex(column);
        int nRows = getRowDimension();
        if(array.length != nRows)
            throw new InvalidMatrixException("dimensions mismatch: got {0}x{1} but expected {2}x{3}", new Object[] {
                Integer.valueOf(array.length), Integer.valueOf(1), Integer.valueOf(nRows), Integer.valueOf(1)
            });
        for(int i = 0; i < nRows; i++)
            setEntry(i, column, array[i]);

    }

    public abstract FieldElement getEntry(int i, int j)
        throws MatrixIndexException;

    public abstract void setEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract void addToEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract void multiplyEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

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
        throws IllegalArgumentException
    {
        int nRows = getRowDimension();
        int nCols = getColumnDimension();
        if(v.length != nCols)
            throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                Integer.valueOf(v.length), Integer.valueOf(nCols)
            });
        FieldElement out[] = buildArray(field, nRows);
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
        throws IllegalArgumentException
    {
        int nRows;
        int nCols;
        FieldElement out[];
        int row;
        try
        {
            return new ArrayFieldVector(operate(((ArrayFieldVector)v).getDataRef()), false);
        }
        catch(ClassCastException cce)
        {
            nRows = getRowDimension();
            nCols = getColumnDimension();
            if(v.getDimension() != nCols)
                throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                    Integer.valueOf(v.getDimension()), Integer.valueOf(nCols)
                });
            out = buildArray(field, nRows);
            row = 0;
        }
        for(; row < nRows; row++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nCols; i++)
                sum = (FieldElement)sum.add(getEntry(row, i).multiply(v.getEntry(i)));

            out[row] = sum;
        }

        return new ArrayFieldVector(out, false);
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
        FieldElement out[] = buildArray(field, nCols);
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
        throws IllegalArgumentException
    {
        int nRows;
        int nCols;
        FieldElement out[];
        int col;
        try
        {
            return new ArrayFieldVector(preMultiply(((ArrayFieldVector)v).getDataRef()), false);
        }
        catch(ClassCastException cce)
        {
            nRows = getRowDimension();
            nCols = getColumnDimension();
            if(v.getDimension() != nRows)
                throw MathRuntimeException.createIllegalArgumentException("vector length mismatch: got {0} but expected {1}", new Object[] {
                    Integer.valueOf(v.getDimension()), Integer.valueOf(nRows)
                });
            out = buildArray(field, nCols);
            col = 0;
        }
        for(; col < nCols; col++)
        {
            FieldElement sum = (FieldElement)field.getZero();
            for(int i = 0; i < nRows; i++)
                sum = (FieldElement)sum.add(getEntry(i, col).multiply(v.getEntry(i)));

            out[col] = sum;
        }

        return new ArrayFieldVector(out);
    }

    public FieldElement walkInRowOrder(FieldMatrixChangingVisitor visitor)
        throws MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixIndexException, MatrixVisitorException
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
        throws MatrixVisitorException
    {
        return walkInRowOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor visitor)
        throws MatrixVisitorException
    {
        return walkInRowOrder(visitor);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws MatrixIndexException, MatrixVisitorException
    {
        return walkInRowOrder(visitor, startRow, endRow, startColumn, endColumn);
    }

    public FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor visitor, int startRow, int endRow, int startColumn, int endColumn)
        throws MatrixIndexException, MatrixVisitorException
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
    {
        if(row < 0 || row >= getRowDimension())
            throw new MatrixIndexException("row index {0} out of allowed range [{1}, {2}]", new Object[] {
                Integer.valueOf(row), Integer.valueOf(0), Integer.valueOf(getRowDimension() - 1)
            });
        else
            return;
    }

    protected void checkColumnIndex(int column)
        throws MatrixIndexException
    {
        if(column < 0 || column >= getColumnDimension())
            throw new MatrixIndexException("column index {0} out of allowed range [{1}, {2}]", new Object[] {
                Integer.valueOf(column), Integer.valueOf(0), Integer.valueOf(getColumnDimension() - 1)
            });
        else
            return;
    }

    protected void checkSubMatrixIndex(int startRow, int endRow, int startColumn, int endColumn)
    {
        checkRowIndex(startRow);
        checkRowIndex(endRow);
        if(startRow > endRow)
            throw new MatrixIndexException("initial row {0} after final row {1}", new Object[] {
                Integer.valueOf(startRow), Integer.valueOf(endRow)
            });
        checkColumnIndex(startColumn);
        checkColumnIndex(endColumn);
        if(startColumn > endColumn)
            throw new MatrixIndexException("initial column {0} after final column {1}", new Object[] {
                Integer.valueOf(startColumn), Integer.valueOf(endColumn)
            });
        else
            return;
    }

    protected void checkSubMatrixIndex(int selectedRows[], int selectedColumns[])
    {
        if(selectedRows.length * selectedColumns.length == 0)
            if(selectedRows.length == 0)
                throw new MatrixIndexException("empty selected row index array", new Object[0]);
            else
                throw new MatrixIndexException("empty selected column index array", new Object[0]);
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
    {
        if(getRowDimension() != m.getRowDimension() || getColumnDimension() != m.getColumnDimension())
            throw MathRuntimeException.createIllegalArgumentException("{0}x{1} and {2}x{3} matrices are not addition compatible", new Object[] {
                Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension()), Integer.valueOf(m.getRowDimension()), Integer.valueOf(m.getColumnDimension())
            });
        else
            return;
    }

    protected void checkSubtractionCompatible(FieldMatrix m)
    {
        if(getRowDimension() != m.getRowDimension() || getColumnDimension() != m.getColumnDimension())
            throw MathRuntimeException.createIllegalArgumentException("{0}x{1} and {2}x{3} matrices are not subtraction compatible", new Object[] {
                Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension()), Integer.valueOf(m.getRowDimension()), Integer.valueOf(m.getColumnDimension())
            });
        else
            return;
    }

    protected void checkMultiplicationCompatible(FieldMatrix m)
    {
        if(getColumnDimension() != m.getRowDimension())
            throw MathRuntimeException.createIllegalArgumentException("{0}x{1} and {2}x{3} matrices are not multiplication compatible", new Object[] {
                Integer.valueOf(getRowDimension()), Integer.valueOf(getColumnDimension()), Integer.valueOf(m.getRowDimension()), Integer.valueOf(m.getColumnDimension())
            });
        else
            return;
    }

    private final Field field;
}
