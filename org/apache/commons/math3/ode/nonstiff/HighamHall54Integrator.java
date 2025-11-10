// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HighamHall54Integrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            EmbeddedRungeKuttaIntegrator, HighamHall54StepInterpolator

public class HighamHall54Integrator extends EmbeddedRungeKuttaIntegrator
{

    public HighamHall54Integrator(double minStep, double maxStep, double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super("Higham-Hall 5(4)", false, STATIC_C, STATIC_A, STATIC_B, new HighamHall54StepInterpolator(), minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public HighamHall54Integrator(double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super("Higham-Hall 5(4)", false, STATIC_C, STATIC_A, STATIC_B, new HighamHall54StepInterpolator(), minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
    }

    public int getOrder()
    {
        return 5;
    }

    protected double estimateError(double yDotK[][], double y0[], double y1[], double h)
    {
        double error = 0.0D;
        for(int j = 0; j < mainSetDimension; j++)
        {
            double errSum = STATIC_E[0] * yDotK[0][j];
            for(int l = 1; l < STATIC_E.length; l++)
                errSum += STATIC_E[l] * yDotK[l][j];

            double yScale = FastMath.max(FastMath.abs(y0[j]), FastMath.abs(y1[j]));
            double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[j] + vecRelativeTolerance[j] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
            double ratio = (h * errSum) / tol;
            error += ratio * ratio;
        }

        return FastMath.sqrt(error / (double)mainSetDimension);
    }

    private static final String METHOD_NAME = "Higham-Hall 5(4)";
    private static final double STATIC_C[] = {
        0.22222222222222221D, 0.33333333333333331D, 0.5D, 0.59999999999999998D, 1.0D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            0.22222222222222221D
        }, {
            0.083333333333333329D, 0.25D
        }, {
            0.125D, 0.0D, 0.375D
        }, {
            0.182D, -0.27000000000000002D, 0.624D, 0.064000000000000001D
        }, {
            -0.55000000000000004D, 1.3500000000000001D, 2.3999999999999999D, -7.2000000000000002D, 5D
        }, {
            0.083333333333333329D, 0.0D, 0.84375D, -1.3333333333333333D, 1.3020833333333333D, 0.10416666666666667D
        }
    };
    private static final double STATIC_B[] = {
        0.083333333333333329D, 0.0D, 0.84375D, -1.3333333333333333D, 1.3020833333333333D, 0.10416666666666667D, 0.0D
    };
    private static final double STATIC_E[] = {
        -0.050000000000000003D, 0.0D, 0.50624999999999998D, -1.2D, 0.78125D, 0.0625D, -0.10000000000000001D
    };

}
