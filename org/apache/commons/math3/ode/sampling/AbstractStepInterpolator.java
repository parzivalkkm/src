// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStepInterpolator.java

package org.apache.commons.math3.ode.sampling;

import java.io.*;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.ode.EquationsMapper;

// Referenced classes of package org.apache.commons.math3.ode.sampling:
//            StepInterpolator

public abstract class AbstractStepInterpolator
    implements StepInterpolator
{

    protected AbstractStepInterpolator()
    {
        globalPreviousTime = (0.0D / 0.0D);
        globalCurrentTime = (0.0D / 0.0D);
        softPreviousTime = (0.0D / 0.0D);
        softCurrentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = null;
        finalized = false;
        forward = true;
        dirtyState = true;
        primaryMapper = null;
        secondaryMappers = null;
        allocateInterpolatedArrays(-1);
    }

    protected AbstractStepInterpolator(double y[], boolean forward, EquationsMapper primaryMapper, EquationsMapper secondaryMappers[])
    {
        globalPreviousTime = (0.0D / 0.0D);
        globalCurrentTime = (0.0D / 0.0D);
        softPreviousTime = (0.0D / 0.0D);
        softCurrentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = y;
        finalized = false;
        this.forward = forward;
        dirtyState = true;
        this.primaryMapper = primaryMapper;
        this.secondaryMappers = secondaryMappers != null ? (EquationsMapper[])secondaryMappers.clone() : null;
        allocateInterpolatedArrays(y.length);
    }

    protected AbstractStepInterpolator(AbstractStepInterpolator interpolator)
    {
        globalPreviousTime = interpolator.globalPreviousTime;
        globalCurrentTime = interpolator.globalCurrentTime;
        softPreviousTime = interpolator.softPreviousTime;
        softCurrentTime = interpolator.softCurrentTime;
        h = interpolator.h;
        interpolatedTime = interpolator.interpolatedTime;
        if(interpolator.currentState == null)
        {
            currentState = null;
            primaryMapper = null;
            secondaryMappers = null;
            allocateInterpolatedArrays(-1);
        } else
        {
            currentState = (double[])interpolator.currentState.clone();
            interpolatedState = (double[])interpolator.interpolatedState.clone();
            interpolatedDerivatives = (double[])interpolator.interpolatedDerivatives.clone();
            interpolatedPrimaryState = (double[])interpolator.interpolatedPrimaryState.clone();
            interpolatedPrimaryDerivatives = (double[])interpolator.interpolatedPrimaryDerivatives.clone();
            interpolatedSecondaryState = new double[interpolator.interpolatedSecondaryState.length][];
            interpolatedSecondaryDerivatives = new double[interpolator.interpolatedSecondaryDerivatives.length][];
            for(int i = 0; i < interpolatedSecondaryState.length; i++)
            {
                interpolatedSecondaryState[i] = (double[])interpolator.interpolatedSecondaryState[i].clone();
                interpolatedSecondaryDerivatives[i] = (double[])interpolator.interpolatedSecondaryDerivatives[i].clone();
            }

        }
        finalized = interpolator.finalized;
        forward = interpolator.forward;
        dirtyState = interpolator.dirtyState;
        primaryMapper = interpolator.primaryMapper;
        secondaryMappers = interpolator.secondaryMappers != null ? (EquationsMapper[])interpolator.secondaryMappers.clone() : null;
    }

    private void allocateInterpolatedArrays(int dimension)
    {
        if(dimension < 0)
        {
            interpolatedState = null;
            interpolatedDerivatives = null;
            interpolatedPrimaryState = null;
            interpolatedPrimaryDerivatives = null;
            interpolatedSecondaryState = (double[][])null;
            interpolatedSecondaryDerivatives = (double[][])null;
        } else
        {
            interpolatedState = new double[dimension];
            interpolatedDerivatives = new double[dimension];
            interpolatedPrimaryState = new double[primaryMapper.getDimension()];
            interpolatedPrimaryDerivatives = new double[primaryMapper.getDimension()];
            if(secondaryMappers == null)
            {
                interpolatedSecondaryState = (double[][])null;
                interpolatedSecondaryDerivatives = (double[][])null;
            } else
            {
                interpolatedSecondaryState = new double[secondaryMappers.length][];
                interpolatedSecondaryDerivatives = new double[secondaryMappers.length][];
                for(int i = 0; i < secondaryMappers.length; i++)
                {
                    interpolatedSecondaryState[i] = new double[secondaryMappers[i].getDimension()];
                    interpolatedSecondaryDerivatives[i] = new double[secondaryMappers[i].getDimension()];
                }

            }
        }
    }

    protected void reinitialize(double y[], boolean isForward, EquationsMapper primary, EquationsMapper secondary[])
    {
        globalPreviousTime = (0.0D / 0.0D);
        globalCurrentTime = (0.0D / 0.0D);
        softPreviousTime = (0.0D / 0.0D);
        softCurrentTime = (0.0D / 0.0D);
        h = (0.0D / 0.0D);
        interpolatedTime = (0.0D / 0.0D);
        currentState = y;
        finalized = false;
        forward = isForward;
        dirtyState = true;
        primaryMapper = primary;
        secondaryMappers = (EquationsMapper[])secondary.clone();
        allocateInterpolatedArrays(y.length);
    }

    public StepInterpolator copy()
        throws MaxCountExceededException
    {
        finalizeStep();
        return doCopy();
    }

    protected abstract StepInterpolator doCopy();

    public void shift()
    {
        globalPreviousTime = globalCurrentTime;
        softPreviousTime = globalPreviousTime;
        softCurrentTime = globalCurrentTime;
    }

    public void storeTime(double t)
    {
        globalCurrentTime = t;
        softCurrentTime = globalCurrentTime;
        h = globalCurrentTime - globalPreviousTime;
        setInterpolatedTime(t);
        finalized = false;
    }

    public void setSoftPreviousTime(double softPreviousTime)
    {
        this.softPreviousTime = softPreviousTime;
    }

    public void setSoftCurrentTime(double softCurrentTime)
    {
        this.softCurrentTime = softCurrentTime;
    }

    public double getGlobalPreviousTime()
    {
        return globalPreviousTime;
    }

    public double getGlobalCurrentTime()
    {
        return globalCurrentTime;
    }

    public double getPreviousTime()
    {
        return softPreviousTime;
    }

    public double getCurrentTime()
    {
        return softCurrentTime;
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
        throws MaxCountExceededException;

    private void evaluateCompleteInterpolatedState()
        throws MaxCountExceededException
    {
        if(dirtyState)
        {
            double oneMinusThetaH = globalCurrentTime - interpolatedTime;
            double theta = h != 0.0D ? (h - oneMinusThetaH) / h : 0.0D;
            computeInterpolatedStateAndDerivatives(theta, oneMinusThetaH);
            dirtyState = false;
        }
    }

    public double[] getInterpolatedState()
        throws MaxCountExceededException
    {
        evaluateCompleteInterpolatedState();
        primaryMapper.extractEquationData(interpolatedState, interpolatedPrimaryState);
        return interpolatedPrimaryState;
    }

    public double[] getInterpolatedDerivatives()
        throws MaxCountExceededException
    {
        evaluateCompleteInterpolatedState();
        primaryMapper.extractEquationData(interpolatedDerivatives, interpolatedPrimaryDerivatives);
        return interpolatedPrimaryDerivatives;
    }

    public double[] getInterpolatedSecondaryState(int index)
        throws MaxCountExceededException
    {
        evaluateCompleteInterpolatedState();
        secondaryMappers[index].extractEquationData(interpolatedState, interpolatedSecondaryState[index]);
        return interpolatedSecondaryState[index];
    }

    public double[] getInterpolatedSecondaryDerivatives(int index)
        throws MaxCountExceededException
    {
        evaluateCompleteInterpolatedState();
        secondaryMappers[index].extractEquationData(interpolatedDerivatives, interpolatedSecondaryDerivatives[index]);
        return interpolatedSecondaryDerivatives[index];
    }

    public final void finalizeStep()
        throws MaxCountExceededException
    {
        if(!finalized)
        {
            doFinalize();
            finalized = true;
        }
    }

    protected void doFinalize()
        throws MaxCountExceededException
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
        out.writeDouble(globalPreviousTime);
        out.writeDouble(globalCurrentTime);
        out.writeDouble(softPreviousTime);
        out.writeDouble(softCurrentTime);
        out.writeDouble(h);
        out.writeBoolean(forward);
        out.writeObject(primaryMapper);
        out.write(secondaryMappers.length);
        EquationsMapper arr$[] = secondaryMappers;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            EquationsMapper mapper = arr$[i$];
            out.writeObject(mapper);
        }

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
        catch(MaxCountExceededException mcee)
        {
            IOException ioe = new IOException(mcee.getLocalizedMessage());
            ioe.initCause(mcee);
            throw ioe;
        }
    }

    protected double readBaseExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        int dimension = in.readInt();
        globalPreviousTime = in.readDouble();
        globalCurrentTime = in.readDouble();
        softPreviousTime = in.readDouble();
        softCurrentTime = in.readDouble();
        h = in.readDouble();
        forward = in.readBoolean();
        primaryMapper = (EquationsMapper)in.readObject();
        secondaryMappers = new EquationsMapper[in.read()];
        for(int i = 0; i < secondaryMappers.length; i++)
            secondaryMappers[i] = (EquationsMapper)in.readObject();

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
        allocateInterpolatedArrays(dimension);
        finalized = true;
        return in.readDouble();
    }

    protected double h;
    protected double currentState[];
    protected double interpolatedTime;
    protected double interpolatedState[];
    protected double interpolatedDerivatives[];
    protected double interpolatedPrimaryState[];
    protected double interpolatedPrimaryDerivatives[];
    protected double interpolatedSecondaryState[][];
    protected double interpolatedSecondaryDerivatives[][];
    private double globalPreviousTime;
    private double globalCurrentTime;
    private double softPreviousTime;
    private double softCurrentTime;
    private boolean finalized;
    private boolean forward;
    private boolean dirtyState;
    private EquationsMapper primaryMapper;
    private EquationsMapper secondaryMappers[];
}
