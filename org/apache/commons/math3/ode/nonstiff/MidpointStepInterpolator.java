// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MidpointStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class MidpointStepInterpolator extends RungeKuttaStepInterpolator
{

    public MidpointStepInterpolator()
    {
    }

    public MidpointStepInterpolator(MidpointStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new MidpointStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        double coeffDot2 = 2D * theta;
        double coeffDot1 = 1.0D - coeffDot2;
        if(previousState != null && theta <= 0.5D)
        {
            double coeff1 = theta * oneMinusThetaH;
            double coeff2 = theta * theta * h;
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                interpolatedState[i] = previousState[i] + coeff1 * yDot1 + coeff2 * yDot2;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot2 * yDot2;
            }

        } else
        {
            double coeff1 = oneMinusThetaH * theta;
            double coeff2 = oneMinusThetaH * (1.0D + theta);
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot2 = yDotK[1][i];
                interpolatedState[i] = (currentState[i] + coeff1 * yDot1) - coeff2 * yDot2;
                interpolatedDerivatives[i] = coeffDot1 * yDot1 + coeffDot2 * yDot2;
            }

        }
    }

    private static final long serialVersionUID = 0x132df10L;
}
