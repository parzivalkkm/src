// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepInterpolator.java

package org.apache.commons.math3.ode.sampling;

import java.io.Externalizable;
import org.apache.commons.math3.exception.MaxCountExceededException;

public interface StepInterpolator
    extends Externalizable
{

    public abstract double getPreviousTime();

    public abstract double getCurrentTime();

    public abstract double getInterpolatedTime();

    public abstract void setInterpolatedTime(double d);

    public abstract double[] getInterpolatedState()
        throws MaxCountExceededException;

    public abstract double[] getInterpolatedDerivatives()
        throws MaxCountExceededException;

    public abstract double[] getInterpolatedSecondaryState(int i)
        throws MaxCountExceededException;

    public abstract double[] getInterpolatedSecondaryDerivatives(int i)
        throws MaxCountExceededException;

    public abstract boolean isForward();

    public abstract StepInterpolator copy()
        throws MaxCountExceededException;
}
