// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EigenDecomposition.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            RealMatrix, RealVector, DecompositionSolver

public interface EigenDecomposition
{

    public abstract RealMatrix getV();

    public abstract RealMatrix getD();

    public abstract RealMatrix getVT();

    public abstract double[] getRealEigenvalues();

    public abstract double getRealEigenvalue(int i);

    public abstract double[] getImagEigenvalues();

    public abstract double getImagEigenvalue(int i);

    public abstract RealVector getEigenvector(int i);

    public abstract double getDeterminant();

    public abstract DecompositionSolver getSolver();
}
