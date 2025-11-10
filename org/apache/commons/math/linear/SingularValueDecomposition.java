// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularValueDecomposition.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            RealMatrix, DecompositionSolver

public interface SingularValueDecomposition
{

    public abstract RealMatrix getU();

    public abstract RealMatrix getUT();

    public abstract RealMatrix getS();

    public abstract double[] getSingularValues();

    public abstract RealMatrix getV();

    public abstract RealMatrix getVT();

    public abstract RealMatrix getCovariance(double d)
        throws IllegalArgumentException;

    public abstract double getNorm();

    public abstract double getConditionNumber();

    public abstract int getRank();

    public abstract DecompositionSolver getSolver();
}
