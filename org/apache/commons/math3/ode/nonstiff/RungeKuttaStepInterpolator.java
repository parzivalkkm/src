// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RungeKuttaStepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import java.io.*;
import org.apache.commons.math3.ode.AbstractIntegrator;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.sampling.AbstractStepInterpolator;

abstract class RungeKuttaStepInterpolator extends AbstractStepInterpolator
{

    protected RungeKuttaStepInterpolator()
    {
        previousState = null;
        yDotK = (double[][])null;
        integrator = null;
    }

    public RungeKuttaStepInterpolator(RungeKuttaStepInterpolator interpolator)
    {
        super(interpolator);
        if(interpolator.currentState != null)
        {
            previousState = (double[])interpolator.previousState.clone();
            yDotK = new double[interpolator.yDotK.length][];
            for(int k = 0; k < interpolator.yDotK.length; k++)
                yDotK[k] = (double[])interpolator.yDotK[k].clone();

        } else
        {
            previousState = null;
            yDotK = (double[][])null;
        }
        integrator = null;
    }

    public void reinitialize(AbstractIntegrator rkIntegrator, double y[], double yDotArray[][], boolean forward, EquationsMapper primaryMapper, EquationsMapper secondaryMappers[])
    {
        reinitialize(y, forward, primaryMapper, secondaryMappers);
        previousState = null;
        yDotK = yDotArray;
        integrator = rkIntegrator;
    }

    public void shift()
    {
        previousState = (double[])currentState.clone();
        super.shift();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        writeBaseExternal(out);
        int n = currentState != null ? currentState.length : -1;
        for(int i = 0; i < n; i++)
            out.writeDouble(previousState[i]);

        int kMax = yDotK != null ? yDotK.length : -1;
        out.writeInt(kMax);
        for(int k = 0; k < kMax; k++)
        {
            for(int i = 0; i < n; i++)
                out.writeDouble(yDotK[k][i]);

        }

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        double t = readBaseExternal(in);
        int n = currentState != null ? currentState.length : -1;
        if(n < 0)
        {
            previousState = null;
        } else
        {
            previousState = new double[n];
            for(int i = 0; i < n; i++)
                previousState[i] = in.readDouble();

        }
        int kMax = in.readInt();
        yDotK = kMax >= 0 ? new double[kMax][] : (double[][])null;
        for(int k = 0; k < kMax; k++)
        {
            yDotK[k] = n >= 0 ? new double[n] : null;
            for(int i = 0; i < n; i++)
                yDotK[k][i] = in.readDouble();

        }

        integrator = null;
        if(currentState != null)
            setInterpolatedTime(t);
        else
            interpolatedTime = t;
    }

    protected double previousState[];
    protected double yDotK[][];
    protected AbstractIntegrator integrator;
}
