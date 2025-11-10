// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CholeskyDecomposition.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            RealMatrix, DecompositionSolver

public interface CholeskyDecomposition
{

    public abstract RealMatrix getL();

    public abstract RealMatrix getLT();

    public abstract double getDeterminant();

    public abstract DecompositionSolver getSolver();
}
