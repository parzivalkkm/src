// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStepInterpolator.java

package org.apache.commons.math.ode.sampling;

import java.io.*;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.ode.DerivativeException;

// Referenced classes of package org.apache.commons.math.ode.sampling:
//            StepInterpolator

public abstract class AbstractStepInterpolator
    implements StepInterpolator
{

    protected AbstractStepInterpolator()
    {
        previousTime = (0.0D / 0.0D);
        currentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = null;
        interpolatedState = null;
        interpolatedDerivatives = null;
        finalized = false;
        forward = true;
        dirtyState = true;
    }

    protected AbstractStepInterpolator(double y[], boolean forward)
    {
        previousTime = (0.0D / 0.0D);
        currentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = y;
        interpolatedState = new double[y.length];
        interpolatedDerivatives = new double[y.length];
        finalized = false;
        this.forward = forward;
        dirtyState = true;
    }

    protected AbstractStepInterpolator(AbstractStepInterpolator interpolator)
    {
        previousTime = interpolator.previousTime;
        currentTime = interpolator.currentTime;
        h = interpolator.h;
        interpolatedTime = interpolator.interpolatedTime;
        if(interpolator.currentState != null)
        {
            currentState = (double[])interpolator.currentState.clone();
            interpolatedState = (double[])interpolator.interpolatedState.clone();
            interpolatedDerivatives = (double[])interpolator.interpolatedDerivatives.clone();
        } else
        {
            currentState = null;
            interpolatedState = null;
            interpolatedDerivatives = null;
        }
        finalized = interpolator.finalized;
        forward = interpolator.forward;
        dirtyState = interpolator.dirtyState;
    }

    protected void reinitialize(double y[], boolean isForward)
    {
        previousTime = (0.0D / 0.0D);
        currentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = y;
        interpolatedState = new double[y.length];
        interpolatedDerivatives = new double[y.length];
        finalized = false;
        forward = isForward;
        dirtyState = true;
    }

    public StepInterpolator copy()
        throws DerivativeException
    {
        finalizeStep();
        return doCopy();
    }

    protected abstract StepInterpolator doCopy();

    public void shift()
    {
        previousTime = currentTime;
    }

    public void storeTime(double t)
    {
        currentTime = t;
        h = currentTime - previousTime;
        setInterpolatedTime(t);
        finalized = false;
    }

    public double getPreviousTime()
    {
        return previousTime;
    }

    public double getCurrentTime()
    {
        return currentTime;
    }

    public double getInterpolatedTime()
    {
        return interpolatedTime;
    }

    public void setInterpolatedTime(double time)
    {
        interpolatedTime = time;
        dirtyState = true;
    }

    public boolean isForward()
    {
        return forward;
    }

    protected abstract void computeInterpolatedStateAndDerivatives(double d, double d1)
        throws DerivativeException;

    public double[] getInterpolatedState()
        throws DerivativeException
    {
        if(dirtyState)
        {
            double oneMinusThetaH = currentTime - interpolatedTime;
            double theta = h != 0.0D ? (h - oneMinusThetaH) / h : 0.0D;
            computeInterpolatedStateAndDerivatives(theta, oneMinusThetaH);
            dirtyState = false;
        }
        return interpolatedState;
    }

    public double[] getInterpolatedDerivatives()
        throws DerivativeException
    {
        if(dirtyState)
        {
            double oneMinusThetaH = currentTime - interpolatedTime;
            double theta = h != 0.0D ? (h - oneMinusThetaH) / h : 0.0D;
            computeInterpolatedStateAndDerivatives(theta, oneMinusThetaH);
            dirtyState = false;
        }
        return interpolatedDerivatives;
    }

    public final void finalizeStep()
        throws DerivativeException
    {
        if(!finalized)
        {
            doFinalize();
            finalized = true;
        }
    }

    protected void doFinalize()
        throws DerivativeException
    {
    }

    public abstract void writeExternal(ObjectOutput objectoutput)
        throws IOException;

    public abstract void readExternal(ObjectInput objectinput)
        throws IOException, ClassNotFoundException;

    protected void writeBaseExternal(ObjectOutput out)
        throws IOException
    {
        if(currentState == null)
            out.writeInt(-1);
        else
            out.writeInt(currentState.length);
        out.writeDouble(previousTime);
        out.writeDouble(currentTime);
        out.writeDouble(h);
        out.writeBoolean(forward);
        if(currentState != null)
        {
            for(int i = 0; i < currentState.length; i++)
                out.writeDouble(currentState[i]);

        }
        out.writeDouble(interpolatedTime);
        try
        {
            finalizeStep();
        }
        catch(DerivativeException e)
        {
            throw MathRuntimeException.createIOException(e);
        }
    }

    protected double readBaseExternal(ObjectInput in)
        throws IOException
    {
        int dimension = in.readInt();
        previousTime = in.readDouble();
        currentTime = in.readDouble();
        h = in.readDouble();
        forward = in.readBoolean();
        dirtyState = true;
        if(dimension < 0)
        {
            currentState = null;
        } else
        {
            currentState = new double[dimension];
            for(int i = 0; i < currentState.length; i++)
                currentState[i] = in.readDouble();

        }
        interpolatedTime = (0.0D / 0.0D);
        interpolatedState = dimension >= 0 ? new double[dimension] : null;
        interpolatedDerivatives = dimension >= 0 ? new double[dimension] : null;
        finalized = true;
        return in.readDouble();
    }

    protected double previousTime;
    protected double currentTime;
    protected double h;
    protected double currentState[];
    protected double interpolatedTime;
    protected double interpolatedState[];
    protected double interpolatedDerivatives[];
    private boolean finalized;
    private boolean forward;
    private boolean dirtyState;
}
