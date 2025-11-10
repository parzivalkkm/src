// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealMatrix.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            AnyMatrix, MatrixDimensionMismatchException, NonSquareMatrixException, RealVector, 
//            RealMatrixChangingVisitor, RealMatrixPreservingVisitor

public interface RealMatrix
    extends AnyMatrix
{

    public abstract RealMatrix createMatrix(int i, int j)
        throws NotStrictlyPositiveException;

    public abstract RealMatrix copy();

    public abstract RealMatrix add(RealMatrix realmatrix)
        throws MatrixDimensionMismatchException;

    public abstract RealMatrix subtract(RealMatrix realmatrix)
        throws MatrixDimensionMismatchException;

    public abstract RealMatrix scalarAdd(double d);

    public abstract RealMatrix scalarMultiply(double d);

    public abstract RealMatrix multiply(RealMatrix realmatrix)
        throws DimensionMismatchException;

    public abstract RealMatrix preMultiply(RealMatrix realmatrix)
        throws DimensionMismatchException;

    public abstract RealMatrix power(int i)
        throws NotPositiveException, NonSquareMatrixException;

    public abstract double[][] getData();

    public abstract double getNorm();

    public abstract double getFrobeniusNorm();

    public abstract RealMatrix getSubMatrix(int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract RealMatrix getSubMatrix(int ai[], int ai1[])
        throws NullArgumentException, NoDataException, OutOfRangeException;

    public abstract void copySubMatrix(int i, int j, int k, int l, double ad[][])
        throws OutOfRangeException, NumberIsTooSmallException, MatrixDimensionMismatchException;

    public abstract void copySubMatrix(int ai[], int ai1[], double ad[][])
        throws OutOfRangeException, NullArgumentException, NoDataException, MatrixDimensionMismatchException;

    public abstract void setSubMatrix(double ad[][], int i, int j)
        throws NoDataException, OutOfRangeException, DimensionMismatchException, NullArgumentException;

    public abstract RealMatrix getRowMatrix(int i)
        throws OutOfRangeException;

    public abstract void setRowMatrix(int i, RealMatrix realmatrix)
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract RealMatrix getColumnMatrix(int i)
        throws OutOfRangeException;

    public abstract void setColumnMatrix(int i, RealMatrix realmatrix)
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract RealVector getRowVector(int i)
        throws OutOfRangeException;

    public abstract void setRowVector(int i, RealVector realvector)
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract RealVector getColumnVector(int i)
        throws OutOfRangeException;

    public abstract void setColumnVector(int i, RealVector realvector)
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract double[] getRow(int i)
        throws OutOfRangeException;

    public abstract void setRow(int i, double ad[])
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract double[] getColumn(int i)
        throws OutOfRangeException;

    public abstract void setColumn(int i, double ad[])
        throws OutOfRangeException, MatrixDimensionMismatchException;

    public abstract double getEntry(int i, int j)
        throws OutOfRangeException;

    public abstract void setEntry(int i, int j, double d)
        throws OutOfRangeException;

    public abstract void addToEntry(int i, int j, double d)
        throws OutOfRangeException;

    public abstract void multiplyEntry(int i, int j, double d)
        throws OutOfRangeException;

    public abstract RealMatrix transpose();

    public abstract double getTrace()
        throws NonSquareMatrixException;

    public abstract double[] operate(double ad[])
        throws DimensionMismatchException;

    public abstract RealVector operate(RealVector realvector)
        throws DimensionMismatchException;

    public abstract double[] preMultiply(double ad[])
        throws DimensionMismatchException;

    public abstract RealVector preMultiply(RealVector realvector)
        throws DimensionMismatchException;

    public abstract double walkInRowOrder(RealMatrixChangingVisitor realmatrixchangingvisitor);

    public abstract double walkInRowOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor);

    public abstract double walkInRowOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract double walkInRowOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract double walkInColumnOrder(RealMatrixChangingVisitor realmatrixchangingvisitor);

    public abstract double walkInColumnOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor);

    public abstract double walkInColumnOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract double walkInColumnOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract double walkInOptimizedOrder(RealMatrixChangingVisitor realmatrixchangingvisitor);

    public abstract double walkInOptimizedOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor);

    public abstract double walkInOptimizedOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract double walkInOptimizedOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;
}
