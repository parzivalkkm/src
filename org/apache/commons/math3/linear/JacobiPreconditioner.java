// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JacobiPreconditioner.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.analysis.function.Sqrt;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealLinearOperator, ArrayRealVector, NonSquareOperatorException, AbstractRealMatrix, 
//            RealVector

public class JacobiPreconditioner extends RealLinearOperator
{

    public JacobiPreconditioner(double diag[], boolean deep)
    {
        this.diag = new ArrayRealVector(diag, deep);
    }

    public static JacobiPreconditioner create(RealLinearOperator a)
        throws NonSquareOperatorException
    {
        int n = a.getColumnDimension();
        if(a.getRowDimension() != n)
            throw new NonSquareOperatorException(a.getRowDimension(), n);
        double diag[] = new double[n];
        if(a instanceof AbstractRealMatrix)
        {
            AbstractRealMatrix m = (AbstractRealMatrix)a;
            for(int i = 0; i < n; i++)
                diag[i] = m.getEntry(i, i);

        } else
        {
            ArrayRealVector x = new ArrayRealVector(n);
            for(int i = 0; i < n; i++)
            {
                x.set(0.0D);
                x.setEntry(i, 1.0D);
                diag[i] = a.operate(x).getEntry(i);
            }

        }
        return new JacobiPreconditioner(diag, false);
    }

    public int getColumnDimension()
    {
        return diag.getDimension();
    }

    public int getRowDimension()
    {
        return diag.getDimension();
    }

    public RealVector operate(RealVector x)
    {
        return new ArrayRealVector(MathArrays.ebeDivide(x.toArray(), diag.toArray()), false);
    }

    public RealLinearOperator sqrt()
    {
        final RealVector sqrtDiag = diag.map(new Sqrt());
        return new RealLinearOperator() {

            public RealVector operate(RealVector x)
            {
                return new ArrayRealVector(MathArrays.ebeDivide(x.toArray(), sqrtDiag.toArray()), false);
            }

            public int getRowDimension()
            {
                return sqrtDiag.getDimension();
            }

            public int getColumnDimension()
            {
                return sqrtDiag.getDimension();
            }

            final RealVector val$sqrtDiag;
            final JacobiPreconditioner this$0;

            
            {
                this$0 = JacobiPreconditioner.this;
                sqrtDiag = realvector;
                super();
            }
        }
;
    }

    private final ArrayRealVector diag;
}
