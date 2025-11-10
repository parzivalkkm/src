// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EulerStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class EulerStepInterpolator extends RungeKuttaStepInterpolator
{

    public EulerStepInterpolator()
    {
    }

    public EulerStepInterpolator(EulerStepInterpolator interpolator)
    {
        super(interpolator);
    }

    protected StepInterpolator doCopy()
    {
        return new EulerStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
    {
        if(previousState != null && theta <= 0.5D)
        {
            for(int i = 0; i < interpolatedState.length; i++)
                interpolatedState[i] = previousState[i] + theta * h * yDotK[0][i];

            System.arraycopy(yDotK[0], 0, interpolatedDerivatives, 0, interpolatedDerivatives.length);
        } else
        {
            for(int i = 0; i < interpolatedState.length; i++)
                interpolatedState[i] = currentState[i] - oneMinusThetaH * yDotK[0][i];

            System.arraycopy(yDotK[0], 0, interpolatedDerivatives, 0, interpolatedDerivatives.length);
        }
    }

    private static final long serialVersionUID = 0x132df10L;
}
