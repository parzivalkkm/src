// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FirstOrderIntegrator.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.ode:
//            ODEIntegrator, FirstOrderDifferentialEquations

public interface FirstOrderIntegrator
    extends ODEIntegrator
{

    public abstract double integrate(FirstOrderDifferentialEquations firstorderdifferentialequations, double d, double ad[], double d1, double ad1[])
        throws DimensionMismatchException, NumberIsTooSmallException, MaxCountExceededException, NoBracketingException;
}
