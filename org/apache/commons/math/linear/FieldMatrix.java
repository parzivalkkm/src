// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMatrix.java

package org.apache.commons.math.linear;

import org.apache.commons.math.Field;
import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            AnyMatrix, MatrixIndexException, InvalidMatrixException, NonSquareMatrixException, 
//            MatrixVisitorException, FieldVector, FieldMatrixChangingVisitor, FieldMatrixPreservingVisitor

public interface FieldMatrix
    extends AnyMatrix
{

    public abstract Field getField();

    public abstract FieldMatrix createMatrix(int i, int j);

    public abstract FieldMatrix copy();

    public abstract FieldMatrix add(FieldMatrix fieldmatrix)
        throws IllegalArgumentException;

    public abstract FieldMatrix subtract(FieldMatrix fieldmatrix)
        throws IllegalArgumentException;

    public abstract FieldMatrix scalarAdd(FieldElement fieldelement);

    public abstract FieldMatrix scalarMultiply(FieldElement fieldelement);

    public abstract FieldMatrix multiply(FieldMatrix fieldmatrix)
        throws IllegalArgumentException;

    public abstract FieldMatrix preMultiply(FieldMatrix fieldmatrix)
        throws IllegalArgumentException;

    public abstract FieldElement[][] getData();

    public abstract FieldMatrix getSubMatrix(int i, int j, int k, int l)
        throws MatrixIndexException;

    public abstract FieldMatrix getSubMatrix(int ai[], int ai1[])
        throws MatrixIndexException;

    public abstract void copySubMatrix(int i, int j, int k, int l, FieldElement afieldelement[][])
        throws MatrixIndexException, IllegalArgumentException;

    public abstract void copySubMatrix(int ai[], int ai1[], FieldElement afieldelement[][])
        throws MatrixIndexException, IllegalArgumentException;

    public abstract void setSubMatrix(FieldElement afieldelement[][], int i, int j)
        throws MatrixIndexException;

    public abstract FieldMatrix getRowMatrix(int i)
        throws MatrixIndexException;

    public abstract void setRowMatrix(int i, FieldMatrix fieldmatrix)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldMatrix getColumnMatrix(int i)
        throws MatrixIndexException;

    public abstract void setColumnMatrix(int i, FieldMatrix fieldmatrix)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldVector getRowVector(int i)
        throws MatrixIndexException;

    public abstract void setRowVector(int i, FieldVector fieldvector)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldVector getColumnVector(int i)
        throws MatrixIndexException;

    public abstract void setColumnVector(int i, FieldVector fieldvector)
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldElement[] getRow(int i)
        throws MatrixIndexException;

    public abstract void setRow(int i, FieldElement afieldelement[])
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldElement[] getColumn(int i)
        throws MatrixIndexException;

    public abstract void setColumn(int i, FieldElement afieldelement[])
        throws MatrixIndexException, InvalidMatrixException;

    public abstract FieldElement getEntry(int i, int j)
        throws MatrixIndexException;

    public abstract void setEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract void addToEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract void multiplyEntry(int i, int j, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract FieldMatrix transpose();

    public abstract FieldElement getTrace()
        throws NonSquareMatrixException;

    public abstract FieldElement[] operate(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector operate(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldElement[] preMultiply(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector preMultiply(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldElement walkInRowOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInRowOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInRowOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract FieldElement walkInRowOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract FieldElement walkInColumnOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor)
        throws MatrixVisitorException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixChangingVisitor fieldmatrixchangingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;

    public abstract FieldElement walkInOptimizedOrder(FieldMatrixPreservingVisitor fieldmatrixpreservingvisitor, int i, int j, int k, int l)
        throws MatrixIndexException, MatrixVisitorException;
}
