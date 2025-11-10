// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseFieldMatrix.java

package org.apache.commons.math.linear;

import org.apache.commons.math.Field;
import org.apache.commons.math.FieldElement;
import org.apache.commons.math.util.OpenIntToFieldHashMap;

// Referenced classes of package org.apache.commons.math.linear:
//            AbstractFieldMatrix, MatrixIndexException, FieldMatrix

public class SparseFieldMatrix extends AbstractFieldMatrix
{

    public SparseFieldMatrix(Field field)
    {
        super(field);
        rows = 0;
        columns = 0;
        entries = new OpenIntToFieldHashMap(field);
    }

    public SparseFieldMatrix(Field field, int rowDimension, int columnDimension)
        throws IllegalArgumentException
    {
        super(field, rowDimension, columnDimension);
        rows = rowDimension;
        columns = columnDimension;
        entries = new OpenIntToFieldHashMap(field);
    }

    public SparseFieldMatrix(SparseFieldMatrix other)
    {
        super(other.getField(), other.getRowDimension(), other.getColumnDimension());
        rows = other.getRowDimension();
        columns = other.getColumnDimension();
        entries = new OpenIntToFieldHashMap(other.entries);
    }

    public SparseFieldMatrix(FieldMatrix other)
    {
        super(other.getField(), other.getRowDimension(), other.getColumnDimension());
        rows = other.getRowDimension();
        columns = other.getColumnDimension();
        entries = new OpenIntToFieldHashMap(getField());
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < columns; j++)
                setEntry(i, j, other.getEntry(i, j));

        }

    }

    public void addToEntry(int row, int column, FieldElement increment)
        throws MatrixIndexException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        int key = computeKey(row, column);
        FieldElement value = (FieldElement)entries.get(key).add(increment);
        if(((FieldElement)getField().getZero()).equals(value))
            entries.remove(key);
        else
            entries.put(key, value);
    }

    public FieldMatrix copy()
    {
        return new SparseFieldMatrix(this);
    }

    public FieldMatrix createMatrix(int rowDimension, int columnDimension)
        throws IllegalArgumentException
    {
        return new SparseFieldMatrix(getField(), rowDimension, columnDimension);
    }

    public int getColumnDimension()
    {
        return columns;
    }

    public FieldElement getEntry(int row, int column)
        throws MatrixIndexException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        return entries.get(computeKey(row, column));
    }

    public int getRowDimension()
    {
        return rows;
    }

    public void multiplyEntry(int row, int column, FieldElement factor)
        throws MatrixIndexException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        int key = computeKey(row, column);
        FieldElement value = (FieldElement)entries.get(key).multiply(factor);
        if(((FieldElement)getField().getZero()).equals(value))
            entries.remove(key);
        else
            entries.put(key, value);
    }

    public void setEntry(int row, int column, FieldElement value)
        throws MatrixIndexException
    {
        checkRowIndex(row);
        checkColumnIndex(column);
        if(((FieldElement)getField().getZero()).equals(value))
            entries.remove(computeKey(row, column));
        else
            entries.put(computeKey(row, column), value);
    }

    private int computeKey(int row, int column)
    {
        return row * columns + column;
    }

    private static final long serialVersionUID = 0x7dfbc6db598a909eL;
    private final OpenIntToFieldHashMap entries;
    private final int rows;
    private final int columns;
}
