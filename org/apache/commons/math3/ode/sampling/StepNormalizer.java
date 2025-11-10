// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepNormalizer.java

package org.apache.commons.math3.ode.sampling;

import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.ode.sampling:
//            StepHandler, StepNormalizerMode, StepNormalizerBounds, FixedStepHandler, 
//            StepInterpolator

public class StepNormalizer
    implements StepHandler
{

    public StepNormalizer(double h, FixedStepHandler handler)
    {
        this(h, handler, StepNormalizerMode.INCREMENT, StepNormalizerBounds.FIRST);
    }

    public StepNormalizer(double h, FixedStepHandler handler, StepNormalizerMode mode)
    {
        this(h, handler, mode, StepNormalizerBounds.FIRST);
    }

    public StepNormalizer(double h, FixedStepHandler handler, StepNormalizerBounds bounds)
    {
        this(h, handler, StepNormalizerMode.INCREMENT, bounds);
    }

    public StepNormalizer(double h, FixedStepHandler handler, StepNormalizerMode mode, StepNormalizerBounds bounds)
    {
        this.h = FastMath.abs(h);
        this.handler = handler;
        this.mode = mode;
        this.bounds = bounds;
        firstTime = (0.0D / 0.0D);
        lastTime = (0.0D / 0.0D);
        lastState = null;
        lastDerivatives = null;
        forward = true;
    }

    public void init(double t0, double y0[], double t)
    {
        firstTime = (0.0D / 0.0D);
        lastTime = (0.0D / 0.0D);
        lastState = null;
        lastDerivatives = null;
        forward = true;
        handler.init(t0, y0, t);
    }

    public void handleStep(StepInterpolator interpolator, boolean isLast)
        throws MaxCountExceededException
    {
        if(lastState == null)
        {
            firstTime = interpolator.getPreviousTime();
            lastTime = interpolator.getPreviousTime();
            interpolator.setInterpolatedTime(lastTime);
            lastState = (double[])interpolator.getInterpolatedState().clone();
            lastDerivatives = (double[])interpolator.getInterpolatedDerivatives().clone();
            forward = interpolator.getCurrentTime() >= lastTime;
            if(!forward)
                h = -h;
        }
        double nextTime = mode != StepNormalizerMode.INCREMENT ? (FastMath.floor(lastTime / h) + 1.0D) * h : lastTime + h;
        if(mode == StepNormalizerMode.MULTIPLES && Precision.equals(nextTime, lastTime, 1))
            nextTime += h;
        for(boolean nextInStep = isNextInStep(nextTime, interpolator); nextInStep; nextInStep = isNextInStep(nextTime, interpolator))
        {
            doNormalizedStep(false);
            storeStep(interpolator, nextTime);
            nextTime += h;
        }

        if(isLast)
        {
            boolean addLast = bounds.lastIncluded() && lastTime != interpolator.getCurrentTime();
            doNormalizedStep(!addLast);
            if(addLast)
            {
                storeStep(interpolator, interpolator.getCurrentTime());
                doNormalizedStep(true);
            }
        }
    }

    private boolean isNextInStep(double nextTime, StepInterpolator interpolator)
    {
        return forward ? nextTime <= interpolator.getCurrentTime() : nextTime >= interpolator.getCurrentTime();
    }

    private void doNormalizedStep(boolean isLast)
    {
        if(!bounds.firstIncluded() && firstTime == lastTime)
        {
            return;
        } else
        {
            handler.handleStep(lastTime, lastState, lastDerivatives, isLast);
            return;
        }
    }

    private void storeStep(StepInterpolator interpolator, double t)
        throws MaxCountExceededException
    {
        lastTime = t;
        interpolator.setInterpolatedTime(lastTime);
        System.arraycopy(interpolator.getInterpolatedState(), 0, lastState, 0, lastState.length);
        System.arraycopy(interpolator.getInterpolatedDerivatives(), 0, lastDerivatives, 0, lastDerivatives.length);
    }

    private double h;
    private final FixedStepHandler handler;
    private double firstTime;
    private double lastTime;
    private double lastState[];
    private double lastDerivatives[];
    private boolean forward;
    private final StepNormalizerBounds bounds;
    private final StepNormalizerMode mode;
}
