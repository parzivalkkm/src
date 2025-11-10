// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ODEWithJacobians.java

package org.apache.commons.math.ode.jacobians;

import org.apache.commons.math.ode.DerivativeException;
import org.apache.commons.math.ode.FirstOrderDifferentialEquations;

public interface ODEWithJacobians
    extends FirstOrderDifferentialEquations
{

    public abstract int getParametersDimension();

    public abstract void computeJacobians(double d, double ad[], double ad1[], double ad2[][], double ad3[][])
        throws DerivativeException;
}
