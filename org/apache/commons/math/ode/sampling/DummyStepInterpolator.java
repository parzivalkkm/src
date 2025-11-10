// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DummyStepInterpolator.java

package org.apache.commons.math.ode.sampling;

import java.io.*;
import org.apache.commons.math.ode.DerivativeException;

// Referenced classes of package org.apache.commons.math.ode.sampling:
//            AbstractStepInterpolator, StepInterpolator

public class DummyStepInterpolator extends AbstractStepInterpolator
{

    public DummyStepInterpolator()
    {
        currentDerivative = null;
    }

    public DummyStepInterpolator(double y[], double yDot[], boolean forward)
    {
        super(y, forward);
        currentDerivative = yDot;
    }

    public DummyStepInterpolator(DummyStepInterpolator interpolator)
    {
        super(interpolator);
        currentDerivative = (double[])interpolator.currentDerivative.clone();
    }

    protected StepInterpolator doCopy()
    {
        return new DummyStepInterpolator(this);
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
        throws DerivativeException
    {
        System.arraycopy(currentState, 0, interpolatedState, 0, currentState.length);
        System.arraycopy(currentDerivative, 0, interpolatedDerivatives, 0, currentDerivative.length);
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        writeBaseExternal(out);
        if(currentDerivative != null)
        {
            for(int i = 0; i < currentDerivative.length; i++)
                out.writeDouble(currentDerivative[i]);

        }
    }

    public void readExternal(ObjectInput in)
        throws IOException
    {
        double t = readBaseExternal(in);
        if(currentState == null)
        {
            currentDerivative = null;
        } else
        {
            currentDerivative = new double[currentState.length];
            for(int i = 0; i < currentDerivative.length; i++)
                currentDerivative[i] = in.readDouble();

        }
        setInterpolatedTime(t);
    }

    private static final long serialVersionUID = 0x17b41250bffaf600L;
    private double currentDerivative[];
}
