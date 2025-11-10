// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecondOrderIntegrator.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.MathIllegalStateException;

// Referenced classes of package org.apache.commons.math3.ode:
//            ODEIntegrator, SecondOrderDifferentialEquations

public interface SecondOrderIntegrator
    extends ODEIntegrator
{

    public abstract void integrate(SecondOrderDifferentialEquations secondorderdifferentialequations, double d, double ad[], double ad1[], double d1, 
            double ad2[], double ad3[])
        throws MathIllegalStateException, MathIllegalArgumentException;
}
