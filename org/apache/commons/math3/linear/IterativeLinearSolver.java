// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterativeLinearSolver.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.IterationManager;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            NonSquareOperatorException, ArrayRealVector, RealLinearOperator, RealVector

public abstract class IterativeLinearSolver
{

    public IterativeLinearSolver(int maxIterations)
    {
        manager = new IterationManager(maxIterations);
    }

    public IterativeLinearSolver(IterationManager manager)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(manager);
        this.manager = manager;
    }

    protected static void checkParameters(RealLinearOperator a, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException
    {
        MathUtils.checkNotNull(a);
        MathUtils.checkNotNull(b);
        MathUtils.checkNotNull(x0);
        if(a.getRowDimension() != a.getColumnDimension())
            throw new NonSquareOperatorException(a.getRowDimension(), a.getColumnDimension());
        if(b.getDimension() != a.getRowDimension())
            throw new DimensionMismatchException(b.getDimension(), a.getRowDimension());
        if(x0.getDimension() != a.getColumnDimension())
            throw new DimensionMismatchException(x0.getDimension(), a.getColumnDimension());
        else
            return;
    }

    public IterationManager getIterationManager()
    {
        return manager;
    }

    public RealVector solve(RealLinearOperator a, RealVector b)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        x.set(0.0D);
        return solveInPlace(a, b, x);
    }

    public RealVector solve(RealLinearOperator a, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(x0);
        return solveInPlace(a, b, x0.copy());
    }

    public abstract RealVector solveInPlace(RealLinearOperator reallinearoperator, RealVector realvector, RealVector realvector1)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException;

    private final IterationManager manager;
}
