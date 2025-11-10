// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreconditionedIterativeLinearSolver.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.IterationManager;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.linear:
//            IterativeLinearSolver, ArrayRealVector, NonSquareOperatorException, RealVector, 
//            RealLinearOperator

public abstract class PreconditionedIterativeLinearSolver extends IterativeLinearSolver
{

    public PreconditionedIterativeLinearSolver(int maxIterations)
    {
        super(maxIterations);
    }

    public PreconditionedIterativeLinearSolver(IterationManager manager)
        throws NullArgumentException
    {
        super(manager);
    }

    public RealVector solve(RealLinearOperator a, RealLinearOperator m, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(x0);
        return solveInPlace(a, m, b, x0.copy());
    }

    public RealVector solve(RealLinearOperator a, RealVector b)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        x.set(0.0D);
        return solveInPlace(a, null, b, x);
    }

    public RealVector solve(RealLinearOperator a, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(x0);
        return solveInPlace(a, null, b, x0.copy());
    }

    protected static void checkParameters(RealLinearOperator a, RealLinearOperator m, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException
    {
        checkParameters(a, b, x0);
        if(m != null)
        {
            if(m.getColumnDimension() != m.getRowDimension())
                throw new NonSquareOperatorException(m.getColumnDimension(), m.getRowDimension());
            if(m.getRowDimension() != a.getRowDimension())
                throw new DimensionMismatchException(m.getRowDimension(), a.getRowDimension());
        }
    }

    public RealVector solve(RealLinearOperator a, RealLinearOperator m, RealVector b)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        MathUtils.checkNotNull(a);
        RealVector x = new ArrayRealVector(a.getColumnDimension());
        return solveInPlace(a, m, b, x);
    }

    public abstract RealVector solveInPlace(RealLinearOperator reallinearoperator, RealLinearOperator reallinearoperator1, RealVector realvector, RealVector realvector1)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException;

    public RealVector solveInPlace(RealLinearOperator a, RealVector b, RealVector x0)
        throws NullArgumentException, NonSquareOperatorException, DimensionMismatchException, MaxCountExceededException
    {
        return solveInPlace(a, null, b, x0);
    }
}
