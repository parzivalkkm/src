// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HighamHall54StepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class HighamHall54StepInterpolator extends RungeKuttaStepInterpolator
{

    public HighamHall54StepInterpolator()
    {
    }

    public HighamHall54StepInterpolator(HighamHall54StepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new HighamHall54StepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double bDot0 = 1.0D + theta * (-7.5D + theta * (16D - 10D * theta));
        double bDot2 = theta * (28.6875D + theta * (-91.125D + 67.5D * theta));
        double bDot3 = theta * (-44D + theta * (152D - 120D * theta));
        double bDot4 = theta * (23.4375D + theta * (-78.125D + 62.5D * theta));
        double bDot5 = ((theta * 5D) / 8D) * (2D * theta - 1.0D);
        if(previousState != null && theta <= 0.5D)
        {
            double hTheta = h * theta;
            double b0 = hTheta * (1.0D + theta * (-3.75D + theta * (5.333333333333333D - 2.5D * theta)));
            double b2 = hTheta * (theta * (14.34375D + theta * (-30.375D + (theta * 135D) / 8D)));
            double b3 = hTheta * (theta * (-22D + theta * (50.666666666666664D + theta * -30D)));
            double b4 = hTheta * (theta * (11.71875D + theta * (-26.041666666666668D + (theta * 125D) / 8D)));
            double b5 = hTheta * (theta * (-0.3125D + (theta * 5D) / 12D));
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot0 = yDotK[0][i];
                double yDot2 = yDotK[2][i];
                double yDot3 = yDotK[3][i];
                double yDot4 = yDotK[4][i];
                double yDot5 = yDotK[5][i];
                interpolatedState[i] = previousState[i] + b0 * yDot0 + b2 * yDot2 + b3 * yDot3 + b4 * yDot4 + b5 * yDot5;
                interpolatedDerivatives[i] = bDot0 * yDot0 + bDot2 * yDot2 + bDot3 * yDot3 + bDot4 * yDot4 + bDot5 * yDot5;
            }

        } else
        {
            double theta2 = theta * theta;
            double b0 = h * (-0.083333333333333329D + theta * (1.0D + theta * (-3.75D + theta * (5.333333333333333D + (theta * -5D) / 2D))));
            double b2 = h * (-0.84375D + theta2 * (14.34375D + theta * (-30.375D + (theta * 135D) / 8D)));
            double b3 = h * (1.3333333333333333D + theta2 * (-22D + theta * (50.666666666666664D + theta * -30D)));
            double b4 = h * (-1.3020833333333333D + theta2 * (11.71875D + theta * (-26.041666666666668D + (theta * 125D) / 8D)));
            double b5 = h * (-0.10416666666666667D + theta2 * (-0.3125D + (theta * 5D) / 12D));
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot0 = yDotK[0][i];
                double yDot2 = yDotK[2][i];
                double yDot3 = yDotK[3][i];
                double yDot4 = yDotK[4][i];
                double yDot5 = yDotK[5][i];
                interpolatedState[i] = currentState[i] + b0 * yDot0 + b2 * yDot2 + b3 * yDot3 + b4 * yDot4 + b5 * yDot5;
                interpolatedDerivatives[i] = bDot0 * yDot0 + bDot2 * yDot2 + bDot3 * yDot3 + bDot4 * yDot4 + bDot5 * yDot5;
            }

        }
    }

    private static final long serialVersionUID = 0x132df10L;
}
