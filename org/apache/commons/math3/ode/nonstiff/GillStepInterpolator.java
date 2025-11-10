// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GillStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class GillStepInterpolator extends RungeKuttaStepInterpolator
{

    public GillStepInterpolator()
    {
    }

    public GillStepInterpolator(GillStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new GillStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double twoTheta = 2D * theta;
        double fourTheta2 = twoTheta * twoTheta;
        double coeffDot1 = theta * (twoTheta - 3D) + 1.0D;
        double cDot23 = twoTheta * (1.0D - theta);
        double coeffDot2 = cDot23 * ONE_MINUS_INV_SQRT_2;
        double coeffDot3 = cDot23 * ONE_PLUS_INV_SQRT_2;
        double coeffDot4 = theta * (twoTheta - 1.0D);
        if(previousState != null && theta <= 0.5D)
        {
            double s = (theta * h) / 6D;
            double c23 = s * (6D * theta - fourTheta2);
            double coeff1 = s * ((6D - 9D * theta) + fourTheta2);
            double coeff2 = c23 * ONE_MINUS_INV_SQRT_2;
            double coeff3 = c23 * ONE_PLUS_INV_SQRT_2;
            double coeff4 = s * (-3D * theta + fourTheta2);
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                double yDot3 = yDotK[2][i];
                double yDot4 = yDotK[3][i];
                interpolatedState[i] = previousState[i] + coeff1 * yDot1 + coeff2 * yDot2 + coeff3 * yDot3 + coeff4 * yDot4;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot2 * yDot2 + coeffDot3 * yDot3 + coeffDot4 * yDot4;
            }

        } else
        {
            double s = oneMinusThetaH / 6D;
            double c23 = s * ((2D + twoTheta) - fourTheta2);
            double coeff1 = s * ((1.0D - 5D * theta) + fourTheta2);
            double coeff2 = c23 * ONE_MINUS_INV_SQRT_2;
            double coeff3 = c23 * ONE_PLUS_INV_SQRT_2;
            double coeff4 = s * (1.0D + theta + fourTheta2);
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                double yDot3 = yDotK[2][i];
                double yDot4 = yDotK[3][i];
                interpolatedState[i] = currentState[i] - coeff1 * yDot1 - coeff2 * yDot2 - coeff3 * yDot3 - coeff4 * yDot4;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot2 * yDot2 + coeffDot3 * yDot3 + coeffDot4 * yDot4;
            }

        }
    }

    private static final double ONE_MINUS_INV_SQRT_2 = 1.0D - FastMath.sqrt(0.5D);
    private static final double ONE_PLUS_INV_SQRT_2 = 1.0D + FastMath.sqrt(0.5D);
    private static final long serialVersionUID = 0x132df10L;

}
