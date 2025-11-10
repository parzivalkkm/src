// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseFieldMatrix.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.util.OpenIntToFieldHashMap;

// Referenced classes of package org.apache.commons.math3.linear:
//            AbstractFieldMatrix, FieldMatrix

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
    {
        return new SparseFieldMatrix(getField(), rowDimension, columnDimension);
    }

    public int getColumnDimension()
    {
        return columns;
    }

    public FieldElement getEntry(int row, int column)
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

    private final OpenIntToFieldHashMap entries;
    private final int rows;
    private final int columns;
}
