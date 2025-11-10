// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecondOrderDifferentialEquations.java

package org.apache.commons.math.ode;


// Referenced classes of package org.apache.commons.math.ode:
//            DerivativeException

public interface SecondOrderDifferentialEquations
{

    public abstract int getDimension();

    public abstract void computeSecondDerivatives(double d, double ad[], double ad1[], double ad2[])
        throws DerivativeException;
}
