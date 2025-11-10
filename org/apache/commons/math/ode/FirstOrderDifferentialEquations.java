// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FirstOrderDifferentialEquations.java

package org.apache.commons.math.ode;


// Referenced classes of package org.apache.commons.math.ode:
//            DerivativeException

public interface FirstOrderDifferentialEquations
{

    public abstract int getDimension();

    public abstract void computeDerivatives(double d, double ad[], double ad1[])
        throws DerivativeException;
}
