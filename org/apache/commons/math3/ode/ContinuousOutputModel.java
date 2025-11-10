// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContinuousOutputModel.java

package org.apache.commons.math3.ode;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.ode.sampling.StepHandler;
import org.apache.commons.math3.ode.sampling.StepInterpolator;
import org.apache.commons.math3.util.FastMath;

public class ContinuousOutputModel
    implements StepHandler, Serializable
{

    public ContinuousOutputModel()
    {
        steps = new ArrayList();
        initialTime = (0.0D / 0.0D);
        finalTime = (0.0D / 0.0D);
        forward = true;
        index = 0;
    }

    public void append(ContinuousOutputModel model)
        throws MathIllegalArgumentException, MaxCountExceededException
    {
        if(model.steps.size() == 0)
            return;
        if(steps.size() == 0)
        {
            initialTime = model.initialTime;
            forward = model.forward;
        } else
        {
            if(getInterpolatedState().length != model.getInterpolatedState().length)
                throw new DimensionMismatchException(model.getInterpolatedState().length, getInterpolatedState().length);
            if(forward ^ model.forward)
                throw new MathIllegalArgumentException(LocalizedFormats.PROPAGATION_DIRECTION_MISMATCH, new Object[0]);
            StepInterpolator lastInterpolator = (StepInterpolator)steps.get(index);
            double current = lastInterpolator.getCurrentTime();
            double previous = lastInterpolator.getPreviousTime();
            double step = current - previous;
            double gap = model.getInitialTime() - current;
            if(FastMath.abs(gap) > 0.001D * FastMath.abs(step))
                throw new MathIllegalArgumentException(LocalizedFormats.HOLE_BETWEEN_MODELS_TIME_RANGES, new Object[] {
                    Double.valueOf(FastMath.abs(gap))
                });
        }
        StepInterpolator interpolator;
        for(Iterator i$ = model.steps.iterator(); i$.hasNext(); steps.add(interpolator.copy()))
            interpolator = (StepInterpolator)i$.next();

        index = steps.size() - 1;
        finalTime = ((StepInterpolator)steps.get(index)).getCurrentTime();
    }

    public void init(double t0, double y0[], double t)
    {
        initialTime = (0.0D / 0.0D);
        finalTime = (0.0D / 0.0D);
        forward = true;
        index = 0;
        steps.clear();
    }

    public void handleStep(StepInterpolator interpolator, boolean isLast)
        throws MaxCountExceededException
    {
        if(steps.size() == 0)
        {
            initialTime = interpolator.getPreviousTime();
            forward = interpolator.isForward();
        }
        steps.add(interpolator.copy());
        if(isLast)
        {
            finalTime = interpolator.getCurrentTime();
            index = steps.size() - 1;
        }
    }

    public double getInitialTime()
    {
        return initialTime;
    }

    public double getFinalTime()
    {
        return finalTime;
    }

    public double getInterpolatedTime()
    {
        return ((StepInterpolator)steps.get(index)).getInterpolatedTime();
    }

    public void setInterpolatedTime(double time)
    {
        int iMin = 0;
        StepInterpolator sMin = (StepInterpolator)steps.get(iMin);
        double tMin = 0.5D * (sMin.getPreviousTime() + sMin.getCurrentTime());
        int iMax = steps.size() - 1;
        StepInterpolator sMax = (StepInterpolator)steps.get(iMax);
        double tMax = 0.5D * (sMax.getPreviousTime() + sMax.getCurrentTime());
        if(locatePoint(time, sMin) <= 0)
        {
            index = iMin;
            sMin.setInterpolatedTime(time);
            return;
        }
        if(locatePoint(time, sMax) >= 0)
        {
            index = iMax;
            sMax.setInterpolatedTime(time);
            return;
        }
        do
        {
            if(iMax - iMin <= 5)
                break;
            StepInterpolator si = (StepInterpolator)steps.get(index);
            int location = locatePoint(time, si);
            if(location < 0)
            {
                iMax = index;
                tMax = 0.5D * (si.getPreviousTime() + si.getCurrentTime());
            } else
            if(location > 0)
            {
                iMin = index;
                tMin = 0.5D * (si.getPreviousTime() + si.getCurrentTime());
            } else
            {
                si.setInterpolatedTime(time);
                return;
            }
            int iMed = (iMin + iMax) / 2;
            StepInterpolator sMed = (StepInterpolator)steps.get(iMed);
            double tMed = 0.5D * (sMed.getPreviousTime() + sMed.getCurrentTime());
            if(FastMath.abs(tMed - tMin) < 9.9999999999999995E-007D || FastMath.abs(tMax - tMed) < 9.9999999999999995E-007D)
            {
                index = iMed;
            } else
            {
                double d12 = tMax - tMed;
                double d23 = tMed - tMin;
                double d13 = tMax - tMin;
                double dt1 = time - tMax;
                double dt2 = time - tMed;
                double dt3 = time - tMin;
                double iLagrange = ((dt2 * dt3 * d23 * (double)iMax - dt1 * dt3 * d13 * (double)iMed) + dt1 * dt2 * d12 * (double)iMin) / (d12 * d23 * d13);
                index = (int)FastMath.rint(iLagrange);
            }
            int low = FastMath.max(iMin + 1, (9 * iMin + iMax) / 10);
            int high = FastMath.min(iMax - 1, (iMin + 9 * iMax) / 10);
            if(index < low)
                index = low;
            else
            if(index > high)
                index = high;
        } while(true);
        for(index = iMin; index <= iMax && locatePoint(time, (StepInterpolator)steps.get(index)) > 0; index++);
        ((StepInterpolator)steps.get(index)).setInterpolatedTime(time);
    }

    public double[] getInterpolatedState()
        throws MaxCountExceededException
    {
        return ((StepInterpolator)steps.get(index)).getInterpolatedState();
    }

    public double[] getInterpolatedDerivatives()
        throws MaxCountExceededException
    {
        return ((StepInterpolator)steps.get(index)).getInterpolatedDerivatives();
    }

    public double[] getInterpolatedSecondaryState(int secondaryStateIndex)
        throws MaxCountExceededException
    {
        return ((StepInterpolator)steps.get(index)).getInterpolatedSecondaryState(secondaryStateIndex);
    }

    public double[] getInterpolatedSecondaryDerivatives(int secondaryStateIndex)
        throws MaxCountExceededException
    {
        return ((StepInterpolator)steps.get(index)).getInterpolatedSecondaryDerivatives(secondaryStateIndex);
    }

    private int locatePoint(double time, StepInterpolator interval)
    {
        if(forward)
        {
            if(time < interval.getPreviousTime())
                return -1;
            return time <= interval.getCurrentTime() ? 0 : 1;
        }
        if(time > interval.getPreviousTime())
            return -1;
        return time >= interval.getCurrentTime() ? 0 : 1;
    }

    private static final long serialVersionUID = 0xec52606b22e5cf4aL;
    private double initialTime;
    private double finalTime;
    private boolean forward;
    private int index;
    private List steps;
}
