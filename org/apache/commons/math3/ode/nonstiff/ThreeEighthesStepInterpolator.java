// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreeEighthesStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class ThreeEighthesStepInterpolator extends RungeKuttaStepInterpolator
{

    public ThreeEighthesStepInterpolator()
    {
    }

    public ThreeEighthesStepInterpolator(ThreeEighthesStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new ThreeEighthesStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double coeffDot3 = 0.75D * theta;
        double coeffDot1 = coeffDot3 * (4D * theta - 5D) + 1.0D;
        double coeffDot2 = coeffDot3 * (5D - 6D * theta);
        double coeffDot4 = coeffDot3 * (2D * theta - 1.0D);
        if(previousState != null && theta <= 0.5D)
        {
            double s = (theta * h) / 8D;
            double fourTheta2 = 4D * theta * theta;
            double coeff1 = s * ((8D - 15D * theta) + 2D * fourTheta2);
            double coeff2 = 3D * s * (5D * theta - fourTheta2);
            double coeff3 = 3D * s * theta;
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
            double s = oneMinusThetaH / 8D;
            double fourTheta2 = 4D * theta * theta;
            double coeff1 = s * ((1.0D - 7D * theta) + 2D * fourTheta2);
            double coeff2 = 3D * s * ((1.0D + theta) - fourTheta2);
            double coeff3 = 3D * s * (1.0D + theta);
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

    private static final long serialVersionUID = 0x132df10L;
}
