// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterativeLinearSolverEvent.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.exception.MathUnsupportedOperationException;
import org.apache.commons.math3.util.IterationEvent;

// Referenced classes of package org.apache.commons.math3.linear:
//            RealVector

public abstract class IterativeLinearSolverEvent extends IterationEvent
{

    public IterativeLinearSolverEvent(Object source, int iterations)
    {
        super(source, iterations);
    }

    public abstract RealVector getRightHandSideVector();

    public abstract double getNormOfResidual();

    public RealVector getResidual()
    {
        throw new MathUnsupportedOperationException();
    }

    public abstract RealVector getSolution();

    public boolean providesResidual()
    {
        return false;
    }

    private static final long serialVersionUID = 0x1330241L;
}
