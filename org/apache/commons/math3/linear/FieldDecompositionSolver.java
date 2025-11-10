// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDecompositionSolver.java

package org.apache.commons.math3.linear;


// Referenced classes of package org.apache.commons.math3.linear:
//            FieldVector, FieldMatrix

public interface FieldDecompositionSolver
{

    public abstract FieldVector solve(FieldVector fieldvector);

    public abstract FieldMatrix solve(FieldMatrix fieldmatrix);

    public abstract boolean isNonSingular();

    public abstract FieldMatrix getInverse();
}
