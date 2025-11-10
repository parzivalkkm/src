// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepNormalizer.java

package org.apache.commons.math.ode.sampling;

import org.apache.commons.math.ode.DerivativeException;

// Referenced classes of package org.apache.commons.math.ode.sampling:
//            StepHandler, StepInterpolator, FixedStepHandler

public class StepNormalizer
    implements StepHandler
{

    public StepNormalizer(double h, FixedStepHandler handler)
    {
        this.h = Math.abs(h);
        this.handler = handler;
        reset();
    }

    public boolean requiresDenseOutput()
    {
        return true;
    }

    public void reset()
    {
        lastTime = (0.0D / 0.0D);
        lastState = null;
        lastDerivatives = null;
        forward = true;
    }

    public void handleStep(StepInterpolator interpolator, boolean isLast)
        throws DerivativeException
    {
        if(lastState == null)
        {
            lastTime = interpolator.getPreviousTime();
            interpolator.setInterpolatedTime(lastTime);
            lastState = (double[])interpolator.getInterpolatedState().clone();
            lastDerivatives = (double[])interpolator.getInterpolatedDerivatives().clone();
            forward = interpolator.getCurrentTime() >= lastTime;
            if(!forward)
                h = -h;
        }
        double nextTime = lastTime + h;
        for(boolean nextInStep = forward ^ (nextTime > interpolator.getCurrentTime()); nextInStep; nextInStep = forward ^ (nextTime > interpolator.getCurrentTime()))
        {
            handler.handleStep(lastTime, lastState, lastDerivatives, false);
            lastTime = nextTime;
            interpolator.setInterpolatedTime(lastTime);
            System.arraycopy(interpolator.getInterpolatedState(), 0, lastState, 0, lastState.length);
            System.arraycopy(interpolator.getInterpolatedDerivatives(), 0, lastDerivatives, 0, lastDerivatives.length);
            nextTime += h;
        }

        if(isLast)
            handler.handleStep(lastTime, lastState, lastDerivatives, true);
    }

    private double h;
    private final FixedStepHandler handler;
    private double lastTime;
    private double lastState[];
    private double lastDerivatives[];
    private boolean forward;
}
