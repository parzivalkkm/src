// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMatrix.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            AnyMatrix, MatrixDimensionMismatchException, NonSquareMatrixException, FieldVector, 
//            FieldMatrixChangingVisitor, FieldMatrixPreservingVisitor

public interface FieldMatrix
    extends AnyMatrix
{

    public abstract Field getField();

    public abstract FieldMatrix createMatrix(int i, int j)
        throws NotStrictlyPositiveException;

    public abstract FieldMatrix copy();

    public abstract FieldMatrix add(FieldMatrix fieldmatrix)
        throws MatrixDimensionMismatchException;

    public abstract FieldMatrix subtract(FieldMatrix fieldmatrix)
        throws MatrixDimensionMismatchException;

    public abstract FieldMatrix scalarAdd(FieldElement fieldelement);

    public abstract FieldMatrix scalarMultiply(FieldElement fieldelement);

    public abstract FieldMatrix multiply(FieldMatrix fieldmatrix)
        throws DimensionMismatchException;

    public abstract FieldMatrix preMultiply(FieldMatrix fieldmatrix)
        throws DimensionMismatchException;

    public abstract FieldMatrix power(int i)
        throws NonSquareMatrixException, NotPositiveException;

    public abstract FieldElement[][] getData();

    public abstract FieldMatrix getSubMatrix(int i, int j, int k, int l)
        throws NumberIsTooSmallException, OutOfRangeException;

    public abstract FieldMatrix getSubMatrix(int ai[], int ai1[])
        throws NoDataException, NullArgumentException, OutOfRangeException;

    public abstract void copySubMatrix(int i, int j, int k, int l, FieldElement afieldelement[][])
        throws MatrixDimensionMismatchException, NumberIsTooSmallException, OutOfRangeException;

    public abstract void copySubMatrix(int ai[], int ai1[], FieldElement afieldelement[][])
        throws MatrixDimensionMismatchException, NoDataException, NullArgumentException, OutOfRangeException;

    public abstract void setSubMatrix(FieldElement afieldelement[][], int i, int j)
        throws DimensionMismatchException, OutOfRangeException, NoDataException, NullArgumentException;

    public abstract FieldMatrix getRowMatrix(int i)
        throws OutOfRangeException;

    public abstract void setRowMatrix(int i, FieldMatrix fieldmatrix)
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldMatrix getColumnMatrix(int i)
        throws OutOfRangeException;

    public abstract void setColumnMatrix(int i, FieldMatrix fieldmatrix)
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldVector getRowVector(int i)
        throws OutOfRangeException;

    public abstract void setRowVector(int i, FieldVector fieldvector)
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldVector getColumnVector(int i)
        throws OutOfRangeException;

    public abstract void setColumnVector(int i, FieldVector fieldvector)
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldElement[] getRow(int i)
        throws OutOfRangeException;

    public abstract void setRow(int i, FieldElement afieldelement[])
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldElement[] getColumn(int i)
        throws OutOfRangeException;

    public abstract void setColumn(int i, FieldElement afieldelement[])
        throws MatrixDimensionMismatchException, OutOfRangeException;

    public abstract FieldElement getEntry(int i, int j)
        throws OutOfRangeException;

    public abstract void setEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract void addToEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract void multiplyEntry(int i, int j, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract FieldMatrix transpose();

    public abstract FieldElement getTrace()
        throws NonSquareMatrixException;

    public abstract FieldElement[] operate(FieldElement afieldelement[])
        throws DimensionMismatchException;

    public abstract FieldVector operate(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldElement[] preMultiply(FieldElement afieldelement[])
        throws DimensionMismatchException;

    public abstract FieldVector preMultiply(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldElement walkInRowOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor);

    public abstract FieldElement walkInRowOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor);

    public abstract FieldElement walkInRowOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract FieldElement walkInRowOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws OutOfRangeException, NumberIsTooSmallException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor);

    public abstract FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor);

    public abstract FieldElement walkInColumnOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws NumberIsTooSmallException, OutOfRangeException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws NumberIsTooSmallException, OutOfRangeException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor);

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor);

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws NumberIsTooSmallException, OutOfRangeException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws NumberIsTooSmallException, OutOfRangeException;
}
