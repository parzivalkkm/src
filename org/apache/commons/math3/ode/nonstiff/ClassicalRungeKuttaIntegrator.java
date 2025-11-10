// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicalRungeKuttaIntegrator.java

package org.apache.commons.math3.ode.nonstiff;


// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, ClassicalRungeKuttaStepInterpolator

public class ClassicalRungeKuttaIntegrator extends RungeKuttaIntegrator
{

    public ClassicalRungeKuttaIntegrator(double step)
    {
        super("classical Runge-Kutta", STATIC_C, STATIC_A, STATIC_B, new ClassicalRungeKuttaStepInterpolator(), step);
    }

    private static final double STATIC_C[] = {
        0.5D, 0.5D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            0.5D
        }, {
            0.0D, 0.5D
        }, {
            0.0D, 0.0D, 1.0D
        }
    };
    private static final double STATIC_B[] = {
        0.16666666666666666D, 0.33333333333333331D, 0.33333333333333331D, 0.16666666666666666D
    };

}
