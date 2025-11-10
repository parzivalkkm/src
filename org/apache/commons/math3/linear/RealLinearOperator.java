// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealLinearOperator.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.DimensionMismatchException;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealVector

public abstract class RealLinearOperator
{

    public RealLinearOperator()
    {
    }

    public abstract int getRowDimension();

    public abstract int getColumnDimension();

    public abstract RealVector operate(RealVector realvector)
        throws DimensionMismatchException;

    public RealVector operateTranspose(RealVector x)
        throws DimensionMismatchException, UnsupportedOperationException
    {
        throw new UnsupportedOperationException();
    }

    public boolean isTransposable()
    {
        return false;
    }
}
