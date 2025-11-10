// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecompositionSolver.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            InvalidMatrixException, RealVector, RealMatrix

public interface DecompositionSolver
{

    public abstract double[] solve(double ad[])
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract RealVector solve(RealVector realvector)
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract RealMatrix solve(RealMatrix realmatrix)
        throws IllegalArgumentException, InvalidMatrixException;

    public abstract boolean isNonSingular();

    public abstract RealMatrix getInverse()
        throws InvalidMatrixException;
}
