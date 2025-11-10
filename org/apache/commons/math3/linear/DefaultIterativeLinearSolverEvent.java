// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIterativeLinearSolverEvent.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathUnsupportedOperationException;

// Referenced classes of package org.apache.commons.math3.linear:
//            IterativeLinearSolverEvent, RealVector

public class DefaultIterativeLinearSolverEvent extends IterativeLinearSolverEvent
{

    public DefaultIterativeLinearSolverEvent(Object source, int iterations, RealVector x, RealVector b, RealVector r, double rnorm)
    {
        super(source, iterations);
        this.x = x;
        this.b = b;
        this.r = r;
        this.rnorm = rnorm;
    }

    public DefaultIterativeLinearSolverEvent(Object source, int iterations, RealVector x, RealVector b, double rnorm)
    {
        super(source, iterations);
        this.x = x;
        this.b = b;
        r = null;
        this.rnorm = rnorm;
    }

    public double getNormOfResidual()
    {
        return rnorm;
    }

    public RealVector getResidual()
    {
        if(r != null)
            return r;
        else
            throw new MathUnsupportedOperationException();
    }

    public RealVector getRightHandSideVector()
    {
        return b;
    }

    public RealVector getSolution()
    {
        return x;
    }

    public boolean providesResidual()
    {
        return r != null;
    }

    private static final long serialVersionUID = 0x1330241L;
    private final RealVector b;
    private final RealVector r;
    private final double rnorm;
    private final RealVector x;
}
