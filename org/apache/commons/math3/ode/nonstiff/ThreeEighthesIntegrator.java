// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreeEighthesIntegrator.java

package org.apache.commons.math3.ode.nonstiff;


// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, ThreeEighthesStepInterpolator

public class ThreeEighthesIntegrator extends RungeKuttaIntegrator
{

    public ThreeEighthesIntegrator(double step)
    {
        super("3/8", STATIC_C, STATIC_A, STATIC_B, new ThreeEighthesStepInterpolator(), step);
    }

    private static final double STATIC_C[] = {
        0.33333333333333331D, 0.66666666666666663D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            0.33333333333333331D
        }, {
            -0.33333333333333331D, 1.0D
        }, {
            1.0D, -1D, 1.0D
        }
    };
    private static final double STATIC_B[] = {
        0.125D, 0.375D, 0.375D, 0.125D
    };

}
