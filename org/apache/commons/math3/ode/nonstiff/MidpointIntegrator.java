// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MidpointIntegrator.java

package org.apache.commons.math3.ode.nonstiff;


// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, MidpointStepInterpolator

public class MidpointIntegrator extends RungeKuttaIntegrator
{

    public MidpointIntegrator(double step)
    {
        super("midpoint", STATIC_C, STATIC_A, STATIC_B, new MidpointStepInterpolator(), step);
    }

    private static final double STATIC_C[] = {
        0.5D
    };
    private static final double STATIC_A[][] = {
        {
            0.5D
        }
    };
    private static final double STATIC_B[] = {
        0.0D, 1.0D
    };

}
