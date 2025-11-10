// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealMatrix.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            AnyMatrix, MatrixIndexException, InvalidMatrixException, NonSquareMatrixException, 
//            MatrixVisitorException, RealVector, RealMatrixChangingVisitor, RealMatrixPreservingVisitor

public interface RealMatrix
    extends AnyMatrix
{

    public abstract RealMatrix createMatrix(int i, int j);

    public abstract RealMatrix copy();

    public abstract RealMatrix add(RealMatrix realmatrix)
        throws IllegalArgumentException;

    public abstract RealMatrix subtract(RealMatrix realmatrix)
        throws IllegalArgumentException;

    public abstract RealMatrix scalarAdd(double d);

    public abstract RealMatrix scalarMultiply(double d);

    public abstract RealMatrix multiply(RealMatrix realmatrix)
        throws IllegalArgumentException;

    public abstract RealMatrix preMultiply(RealMatrix realmatrix)
        throws IllegalArgumentException;

    public abstract double[][] getData();

    public abstract double getNorm();

    public abstract double getFrobeniusNorm();

    public abstract RealMatrix getSubMatrix(int i, int j, int k, int l)
        throws MatrixIndexException;

    public abstract RealMatrix getSubMatrix(int ai[], int ai1[])
        throws MatrixIndexException;

    public abstract void copySubMatrix(int i, int j, int k, int l, double ad[][])
        throws MatrixIndexException, IllegalArgumentException;

    public abstract void copySubMatrix(int ai[], int ai1[], double ad[][])
        throws MatrixIndexException, IllegalArgumentException;

    public abstract void setSubMatrix(double ad[][], int i, int j)
        throws MatrixIndexException;

    public abstract RealMatrix getRowMatrix(int i)
        throws MatrixIndexException;

    public abstract void setRowMatrix(int i, RealMatrix realmatrix)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract RealMatrix getColumnMatrix(int i)
        throws MatrixIndexException;

    public abstract void setColumnMatrix(int i, RealMatrix realmatrix)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract RealVector getRowVector(int i)
        throws MatrixIndexException;

    public abstract void setRowVector(int i, RealVector realvector)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract RealVector getColumnVector(int i)
        throws MatrixIndexException;

    public abstract void setColumnVector(int i, RealVector realvector)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract double[] getRow(int i)
        throws MatrixIndexException;

    public abstract void setRow(int i, double ad[])
        throws MatrixIndexException, InvalidMatrixException;

    public abstract double[] getColumn(int i)
        throws MatrixIndexException;

    public abstract void setColumn(int i, double ad[])
        throws MatrixIndexException, InvalidMatrixException;

    public abstract double getEntry(int i, int j)
        throws MatrixIndexException;

    public abstract void setEntry(int i, int j, double d)
        throws MatrixIndexException;

    public abstract void addToEntry(int i, int j, double d)
        throws MatrixIndexException;

    public abstract void multiplyEntry(int i, int j, double d)
        throws MatrixIndexException;

    public abstract RealMatrix transpose();

    /**
     * @deprecated Method inverse is deprecated
     */

    public abstract RealMatrix inverse()
        throws InvalidMatrixException;

    /**
     * @deprecated Method getDeterminant is deprecated
     */

    public abstract double getDeterminant();

    /**
     * @deprecated Method isSingular is deprecated
     */

    public abstract boolean isSingular();

    public abstract double getTrace()
        throws NonSquareMatrixException;

    public abstract double[] operate(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector operate(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double[] preMultiply(double ad[])
        throws IllegalArgumentException;

    public abstract RealVector preMultiply(RealVector realvector)
        throws IllegalArgumentException;

    public abstract double walkInRowOrder(RealMatrixChangingVisitor realmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInRowOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInRowOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract double walkInRowOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract double walkInColumnOrder(RealMatrixChangingVisitor realmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInColumnOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInColumnOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract double walkInColumnOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract double walkInOptimizedOrder(RealMatrixChangingVisitor realmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInOptimizedOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract double walkInOptimizedOrder(RealMatrixChangingVisitor realmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract double walkInOptimizedOrder(RealMatrixPreservingVisitor realmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    /**
     * @deprecated Method solve is deprecated
     */

    public abstract double[] solve(double ad[])
        throws IllegalArgumentException, InvalidMatrixException;

    /**
     * @deprecated Method solve is deprecated
     */

    public abstract RealMatrix solve(RealMatrix realmatrix)
        throws IllegalArgumentException, InvalidMatrixException;
}
