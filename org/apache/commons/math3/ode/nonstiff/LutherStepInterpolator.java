// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LutherStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class LutherStepInterpolator extends RungeKuttaStepInterpolator
{

    public LutherStepInterpolator()
    {
    }

    public LutherStepInterpolator(LutherStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new LutherStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double coeffDot1 = 1.0D + theta * (-10.800000000000001D + theta * (36D + theta * (-47D + theta * 21D)));
        double coeffDot2 = 0.0D;
        double coeffDot3 = theta * (-13.866666666666667D + theta * (106.66666666666667D + theta * (-202.66666666666666D + theta * 112D)));
        double coeffDot4 = theta * (12.960000000000001D + theta * (-97.200000000000003D + theta * (194.40000000000001D + (theta * -567D) / 5D)));
        double coeffDot5 = theta * ((833D + 343D * Q) / 150D + theta * ((-637D - 357D * Q) / 30D + theta * ((392D + 287D * Q) / 15D + (theta * (-49D - 49D * Q)) / 5D)));
        double coeffDot6 = theta * ((833D - 343D * Q) / 150D + theta * ((-637D + 357D * Q) / 30D + theta * ((392D - 287D * Q) / 15D + (theta * (-49D + 49D * Q)) / 5D)));
        double coeffDot7 = theta * (0.59999999999999998D + theta * (-3D + theta * 3D));
        if(previousState != null && theta <= 0.5D)
        {
            double coeff1 = 1.0D + theta * (-5.4000000000000004D + theta * (12D + theta * (-11.75D + (theta * 21D) / 5D)));
            double coeff2 = 0.0D;
            double coeff3 = theta * (-6.9333333333333336D + theta * (35.555555555555557D + theta * (-50.666666666666664D + (theta * 112D) / 5D)));
            double coeff4 = theta * (6.4800000000000004D + theta * (-32.399999999999999D + theta * (48.600000000000001D + (theta * -567D) / 25D)));
            double coeff5 = theta * ((833D + 343D * Q) / 300D + theta * ((-637D - 357D * Q) / 90D + theta * ((392D + 287D * Q) / 60D + (theta * (-49D - 49D * Q)) / 25D)));
            double coeff6 = theta * ((833D - 343D * Q) / 300D + theta * ((-637D + 357D * Q) / 90D + theta * ((392D - 287D * Q) / 60D + (theta * (-49D + 49D * Q)) / 25D)));
            double coeff7 = theta * (0.29999999999999999D + theta * (-1D + theta * 0.75D));
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                double yDot3 = yDotK[2][i];
                double yDot4 = yDotK[3][i];
                double yDot5 = yDotK[4][i];
                double yDot6 = yDotK[5][i];
                double yDot7 = yDotK[6][i];
                interpolatedState[i] = previousState[i] + theta * h * (coeff1 * yDot1 + 0.0D * yDot2 + coeff3 * yDot3 + coeff4 * yDot4 + coeff5 * yDot5 + coeff6 * yDot6 + coeff7 * yDot7);
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + 0.0D * yDot2 + coeffDot3 * yDot3 + coeffDot4 * yDot4 + coeffDot5 * yDot5 + coeffDot6 * yDot6 + coeffDot7 * yDot7;
            }

        } else
        {
            double coeff1 = -0.050000000000000003D + theta * (0.94999999999999996D + theta * (-4.4500000000000002D + theta * (7.5499999999999998D + (theta * -21D) / 5D)));
            double coeff2 = 0.0D;
            double coeff3 = -0.35555555555555557D + theta * (-0.35555555555555557D + theta * (-7.2888888888888888D + theta * (28.266666666666666D + (theta * -112D) / 5D)));
            double coeff4 = theta * (theta * (6.4800000000000004D + theta * (-25.920000000000002D + (theta * 567D) / 25D)));
            double coeff5 = -0.2722222222222222D + theta * (-0.2722222222222222D + theta * ((2254D + 1029D * Q) / 900D + theta * ((-1372D - 847D * Q) / 300D + (theta * (49D + 49D * Q)) / 25D)));
            double coeff6 = -0.2722222222222222D + theta * (-0.2722222222222222D + theta * ((2254D - 1029D * Q) / 900D + theta * ((-1372D + 847D * Q) / 300D + (theta * (49D - 49D * Q)) / 25D)));
            double coeff7 = -0.050000000000000003D + theta * (-0.050000000000000003D + theta * (0.25D + theta * -0.75D));
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                double yDot3 = yDotK[2][i];
                double yDot4 = yDotK[3][i];
                double yDot5 = yDotK[4][i];
                double yDot6 = yDotK[5][i];
                double yDot7 = yDotK[6][i];
                interpolatedState[i] = currentState[i] + oneMinusThetaH * (coeff1 * yDot1 + 0.0D * yDot2 + coeff3 * yDot3 + coeff4 * yDot4 + coeff5 * yDot5 + coeff6 * yDot6 + coeff7 * yDot7);
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + 0.0D * yDot2 + coeffDot3 * yDot3 + coeffDot4 * yDot4 + coeffDot5 * yDot5 + coeffDot6 * yDot6 + coeffDot7 * yDot7;
            }

        }
    }

    private static final long serialVersionUID = 0x1335180L;
    private static final double Q = FastMath.sqrt(21D);

}
