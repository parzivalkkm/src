// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DormandPrince54Integrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            EmbeddedRungeKuttaIntegrator, DormandPrince54StepInterpolator

public class DormandPrince54Integrator extends EmbeddedRungeKuttaIntegrator
{

    public DormandPrince54Integrator(double minStep, double maxStep, double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super("Dormand-Prince 5(4)", true, STATIC_C, STATIC_A, STATIC_B, new DormandPrince54StepInterpolator(), minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public DormandPrince54Integrator(double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super("Dormand-Prince 5(4)", true, STATIC_C, STATIC_A, STATIC_B, new DormandPrince54StepInterpolator(), minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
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
            double errSum = 0.0012326388888888888D * yDotK[0][j] + -0.0042527702905061394D * yDotK[2][j] + 0.036979166666666667D * yDotK[3][j] + -0.05086379716981132D * yDotK[4][j] + 0.041904761904761903D * yDotK[5][j] + -0.025000000000000001D * yDotK[6][j];
            double yScale = FastMath.max(FastMath.abs(y0[j]), FastMath.abs(y1[j]));
            double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[j] + vecRelativeTolerance[j] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
            double ratio = (h * errSum) / tol;
            error += ratio * ratio;
        }

        return FastMath.sqrt(error / (double)mainSetDimension);
    }

    private static final String METHOD_NAME = "Dormand-Prince 5(4)";
    private static final double STATIC_C[] = {
        0.20000000000000001D, 0.29999999999999999D, 0.80000000000000004D, 0.88888888888888884D, 1.0D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            0.20000000000000001D
        }, {
            0.074999999999999997D, 0.22500000000000001D
        }, {
            0.97777777777777775D, -3.7333333333333334D, 3.5555555555555554D
        }, {
            2.9525986892242035D, -11.595793324188385D, 9.8228928516994358D, -0.29080932784636487D
        }, {
            2.8462752525252526D, -10.757575757575758D, 8.9064227177434727D, 0.27840909090909088D, -0.2735313036020583D
        }, {
            0.091145833333333329D, 0.0D, 0.44923629829290207D, 0.65104166666666663D, -0.322376179245283D, 0.13095238095238096D
        }
    };
    private static final double STATIC_B[] = {
        0.091145833333333329D, 0.0D, 0.44923629829290207D, 0.65104166666666663D, -0.322376179245283D, 0.13095238095238096D, 0.0D
    };
    private static final double E1 = 0.0012326388888888888D;
    private static final double E3 = -0.0042527702905061394D;
    private static final double E4 = 0.036979166666666667D;
    private static final double E5 = -0.05086379716981132D;
    private static final double E6 = 0.041904761904761903D;
    private static final double E7 = -0.025000000000000001D;

}
