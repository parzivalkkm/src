// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldLUDecomposition.java

package org.apache.commons.math.linear;

import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            FieldMatrix, FieldDecompositionSolver

public interface FieldLUDecomposition
{

    public abstract FieldMatrix getL();

    public abstract FieldMatrix getU();

    public abstract FieldMatrix getP();

    public abstract int[] getPivot();

    public abstract FieldElement getDeterminant();

    public abstract FieldDecompositionSolver getSolver();
}
