// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LutherIntegrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaIntegrator, LutherStepInterpolator

public class LutherIntegrator extends RungeKuttaIntegrator
{

    public LutherIntegrator(double step)
    {
        super("Luther", STATIC_C, STATIC_A, STATIC_B, new LutherStepInterpolator(), step);
    }

    private static final double Q;
    private static final double STATIC_C[];
    private static final double STATIC_A[][];
    private static final double STATIC_B[] = {
        0.050000000000000003D, 0.0D, 0.35555555555555557D, 0.0D, 0.2722222222222222D, 0.2722222222222222D, 0.050000000000000003D
    };

    static 
    {
        Q = FastMath.sqrt(21D);
        STATIC_C = (new double[] {
            1.0D, 0.5D, 0.66666666666666663D, (7D - Q) / 14D, (7D + Q) / 14D, 1.0D
        });
        STATIC_A = (new double[][] {
            new double[] {
                1.0D
            }, new double[] {
                0.375D, 0.125D
            }, new double[] {
                0.29629629629629628D, 0.07407407407407407D, 0.29629629629629628D
            }, new double[] {
                (-21D + 9D * Q) / 392D, (-56D + 8D * Q) / 392D, (336D - 48D * Q) / 392D, (-63D + 3D * Q) / 392D
            }, new double[] {
                (-1155D - 255D * Q) / 1960D, (-280D - 40D * Q) / 1960D, (0.0D - 320D * Q) / 1960D, (63D + 363D * Q) / 1960D, (2352D + 392D * Q) / 1960D
            }, new double[] {
                (330D + 105D * Q) / 180D, (120D + 0.0D * Q) / 180D, (-200D + 280D * Q) / 180D, (126D - 189D * Q) / 180D, (-686D - 126D * Q) / 180D, (490D - 70D * Q) / 180D
            }
        });
    }
}
