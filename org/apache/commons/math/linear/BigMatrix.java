// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigMatrix.java

package org.apache.commons.math.linear;

import java.math.BigDecimal;

// Referenced classes of package org.apache.commons.math.linear:
//            AnyMatrix, MatrixIndexException, InvalidMatrixException

/**
 * @deprecated Interface BigMatrix is deprecated
 */

public interface BigMatrix
    extends AnyMatrix
{

    public abstract BigMatrix copy();

    public abstract BigMatrix add(BigMatrix bigmatrix)
        throws IllegalArgumentException;

    public abstract BigMatrix subtract(BigMatrix bigmatrix)
        throws IllegalArgumentException;

    public abstract BigMatrix scalarAdd(BigDecimal bigdecimal);

    public abstract BigMatrix scalarMultiply(BigDecimal bigdecimal);

    public abstract BigMatrix multiply(BigMatrix bigmatrix)
        throws IllegalArgumentException;

    public abstract BigMatrix preMultiply(BigMatrix bigmatrix)
        throws IllegalArgumentException;

    public abstract BigDecimal[][] getData();

    public abstract double[][] getDataAsDoubleArray();

    public abstract int getRoundingMode();

    public abstract BigDecimal getNorm();

    public abstract BigMatrix getSubMatrix(int i, int j, int k, int l)
        throws MatrixIndexException;

    public abstract BigMatrix getSubMatrix(int ai[], int ai1[])
        throws MatrixIndexException;

    public abstract BigMatrix getRowMatrix(int i)
        throws MatrixIndexException;

    public abstract BigMatrix getColumnMatrix(int i)
        throws MatrixIndexException;

    public abstract BigDecimal[] getRow(int i)
        throws MatrixIndexException;

    public abstract double[] getRowAsDoubleArray(int i)
        throws MatrixIndexException;

    public abstract BigDecimal[] getColumn(int i)
        throws MatrixIndexException;

    public abstract double[] getColumnAsDoubleArray(int i)
        throws MatrixIndexException;

    public abstract BigDecimal getEntry(int i, int j)
        throws MatrixIndexException;

    public abstract double getEntryAsDouble(int i, int j)
        throws MatrixIndexException;

    public abstract BigMatrix transpose();

    public abstract BigMatrix inverse()
        throws InvalidMatrixException;

    public abstract BigDecimal getDeterminant()
        throws InvalidMatrixException;

    public abstract BigDecimal getTrace();

    public abstract BigDecimal[] operate(BigDecimal abigdecimal[])
        throws IllegalArgumentException;

    public abstract BigDecimal[] preMultiply(BigDecimal abigdecimal[])
        throws IllegalArgumentException;

    public abstract BigDecimal[] solve(BigDecimal abigdecimal[])
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract BigMatrix solve(BigMatrix bigmatrix)
        throws IllegalArgumentException, InvalidMatrixException;
}
