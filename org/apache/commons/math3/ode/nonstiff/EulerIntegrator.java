// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EulerIntegrator.java

package org.apache.commons.math3.ode.nonstiff;


// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, EulerStepInterpolator

public class EulerIntegrator extends RungeKuttaIntegrator
{

    public EulerIntegrator(double step)
    {
        super("Euler", STATIC_C, STATIC_A, STATIC_B, new EulerStepInterpolator(), step);
    }

    private static final double STATIC_C[] = new double[0];
    private static final double STATIC_A[][] = new double[0][];
    private static final double STATIC_B[] = {
        1.0D
    };

}
