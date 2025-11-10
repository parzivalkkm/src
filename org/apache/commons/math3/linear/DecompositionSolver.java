// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecompositionSolver.java

package org.apache.commons.math3.linear;


// Referenced classes of package org.apache.commons.math3.linear:
//            SingularMatrixException, RealVector, RealMatrix

public interface DecompositionSolver
{

    public abstract RealVector solve(RealVector realvector)
        throws SingularMatrixException;

    public abstract RealMatrix solve(RealMatrix realmatrix)
        throws SingularMatrixException;

    public abstract boolean isNonSingular();

    public abstract RealMatrix getInverse()
        throws SingularMatrixException;
}
