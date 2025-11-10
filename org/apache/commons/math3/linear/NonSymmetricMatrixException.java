// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonSymmetricMatrixException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class NonSymmetricMatrixException extends MathIllegalArgumentException
{

    public NonSymmetricMatrixException(int row, int column, double threshold)
    {
        super(LocalizedFormats.NON_SYMMETRIC_MATRIX, new Object[] {
            Integer.valueOf(row), Integer.valueOf(column), Double.valueOf(threshold)
        });
        this.row = row;
        this.column = column;
        this.threshold = threshold;
    }

    public int getRow()
    {
        return row;
    }

    public int getColumn()
    {
        return column;
    }

    public double getThreshold()
    {
        return threshold;
    }

    private static final long serialVersionUID = 0x97a8f01b4e71a246L;
    private final int row;
    private final int column;
    private final double threshold;
}
