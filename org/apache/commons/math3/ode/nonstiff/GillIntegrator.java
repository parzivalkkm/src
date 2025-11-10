// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GillIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, GillStepInterpolator

public class GillIntegrator extends RungeKuttaIntegrator
{

    public GillIntegrator(double step)
    {
        super("Gill", STATIC_C, STATIC_A, STATIC_B, new GillStepInterpolator(), step);
    }

    private static final double STATIC_C[] = {
        0.5D, 0.5D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            0.5D
        }, {
            (FastMath.sqrt(2D) - 1.0D) / 2D, (2D - FastMath.sqrt(2D)) / 2D
        }, {
            0.0D, -FastMath.sqrt(2D) / 2D, (2D + FastMath.sqrt(2D)) / 2D
        }
    };
    private static final double STATIC_B[] = {
        0.16666666666666666D, (2D - FastMath.sqrt(2D)) / 6D, (2D + FastMath.sqrt(2D)) / 6D, 0.16666666666666666D
    };

}
