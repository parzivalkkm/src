// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatrixSeries.java

package org.jfree.data.xy;

import java.io.Serializable;
import org.jfree.data.general.Series;

public class MatrixSeries extends Series
    implements Serializable
{

    public MatrixSeries(String name, int rows, int columns)
    {
        super(name);
        data = new double[rows][columns];
        zeroAll();
    }

    public int getColumnsCount()
    {
        return data[0].length;
    }

    public Number getItem(int itemIndex)
    {
        int i = getItemRow(itemIndex);
        int j = getItemColumn(itemIndex);
        Number n = new Double(get(i, j));
        return n;
    }

    public int getItemColumn(int itemIndex)
    {
        return itemIndex % getColumnsCount();
    }

    public int getItemCount()
    {
        return getRowCount() * getColumnsCount();
    }

    public int getItemRow(int itemIndex)
    {
        return itemIndex / getColumnsCount();
    }

    public int getRowCount()
    {
        return data.length;
    }

    public double get(int i, int j)
    {
        return data[i][j];
    }

    public void update(int i, int j, double mij)
    {
        data[i][j] = mij;
        fireSeriesChanged();
    }

    public void zeroAll()
    {
        int rows = getRowCount();
        int columns = getColumnsCount();
        for(int row = 0; row < rows; row++)
        {
            for(int column = 0; column < columns; column++)
                data[row][column] = 0.0D;

        }

        fireSeriesChanged();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MatrixSeries))
            return false;
        MatrixSeries that = (MatrixSeries)obj;
        if(getRowCount() != that.getRowCount())
            return false;
        if(getColumnsCount() != that.getColumnsCount())
            return false;
        for(int r = 0; r < getRowCount(); r++)
        {
            for(int c = 0; c < getColumnsCount(); c++)
                if(get(r, c) != that.get(r, c))
                    return false;

        }

        return super.equals(obj);
    }

    private static final long serialVersionUID = 0x6e1be66daf311c38L;
    protected double data[][];
}
