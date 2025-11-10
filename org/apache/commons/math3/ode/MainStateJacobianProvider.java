// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MainStateJacobianProvider.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode:
//            FirstOrderDifferentialEquations

public interface MainStateJacobianProvider
    extends FirstOrderDifferentialEquations
{

    public abstract void computeMainStateJacobian(double d, double ad[], double ad1[], double ad2[][])
        throws MaxCountExceededException, DimensionMismatchException;
}
