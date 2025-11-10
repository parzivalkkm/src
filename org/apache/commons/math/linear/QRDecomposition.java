// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QRDecomposition.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            RealMatrix, DecompositionSolver

public interface QRDecomposition
{

    public abstract RealMatrix getR();

    public abstract RealMatrix getQ();

    public abstract RealMatrix getQT();

    public abstract RealMatrix getH();

    public abstract DecompositionSolver getSolver();
}
