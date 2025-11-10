// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatrixDimensionMismatchException.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MultiDimensionMismatchException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class MatrixDimensionMismatchException extends MultiDimensionMismatchException
{

    public MatrixDimensionMismatchException(int wrongRowDim, int wrongColDim, int expectedRowDim, int expectedColDim)
    {
        super(LocalizedFormats.DIMENSIONS_MISMATCH_2x2, new Integer[] {
            Integer.valueOf(wrongRowDim), Integer.valueOf(wrongColDim)
        }, new Integer[] {
            Integer.valueOf(expectedRowDim), Integer.valueOf(expectedColDim)
        });
    }

    public int getWrongRowDimension()
    {
        return getWrongDimension(0);
    }

    public int getExpectedRowDimension()
    {
        return getExpectedDimension(0);
    }

    public int getWrongColumnDimension()
    {
        return getWrongDimension(1);
    }

    public int getExpectedColumnDimension()
    {
        return getExpectedDimension(1);
    }

    private static final long serialVersionUID = 0x8b36813c9c3efe81L;
}
