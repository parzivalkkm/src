// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDecompositionSolver.java

package org.apache.commons.math.linear;

import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            InvalidMatrixException, FieldVector, FieldMatrix

public interface FieldDecompositionSolver
{

    public abstract FieldElement[] solve(FieldElement afieldelement[])
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract FieldVector solve(FieldVector fieldvector)
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract FieldMatrix solve(FieldMatrix fieldmatrix)
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract boolean isNonSingular();

    public abstract FieldMatrix getInverse()
        throws InvalidMatrixException;
}
