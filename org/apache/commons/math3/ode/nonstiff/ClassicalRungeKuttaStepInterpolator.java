// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicalRungeKuttaStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class ClassicalRungeKuttaStepInterpolator extends RungeKuttaStepInterpolator
{

    public ClassicalRungeKuttaStepInterpolator()
    {
    }

    public ClassicalRungeKuttaStepInterpolator(ClassicalRungeKuttaStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new ClassicalRungeKuttaStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double oneMinusTheta = 1.0D - theta;
        double oneMinus2Theta = 1.0D - 2D * theta;
        double coeffDot1 = oneMinusTheta * oneMinus2Theta;
        double coeffDot23 = 2D * theta * oneMinusTheta;
        double coeffDot4 = -theta * oneMinus2Theta;
        if(previousState != null && theta <= 0.5D)
        {
            double fourTheta2 = 4D * theta * theta;
            double s = (theta * h) / 6D;
            double coeff1 = s * ((6D - 9D * theta) + fourTheta2);
            double coeff23 = s * (6D * theta - fourTheta2);
            double coeff4 = s * (-3D * theta + fourTheta2);
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot23 = yDotK[1][i] + yDotK[2][i];
                double yDot4 = yDotK[3][i];
                interpolatedState[i] = previousState[i] + coeff1 * yDot1 + coeff23 * yDot23 + coeff4 * yDot4;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot23 * yDot23 + coeffDot4 * yDot4;
            }

        } else
        {
            double fourTheta = 4D * theta;
            double s = oneMinusThetaH / 6D;
            double coeff1 = s * ((-fourTheta + 5D) * theta - 1.0D);
            double coeff23 = s * ((fourTheta - 2D) * theta - 2D);
            double coeff4 = s * ((-fourTheta - 1.0D) * theta - 1.0D);
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot23 = yDotK[1][i] + yDotK[2][i];
                double yDot4 = yDotK[3][i];
                interpolatedState[i] = currentState[i] + coeff1 * yDot1 + coeff23 * yDot23 + coeff4 * yDot4;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot23 * yDot23 + coeffDot4 * yDot4;
            }

        }
    }

    private static final long serialVersionUID = 0x132df10L;
}
