// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepInterpolator.java

package org.apache.commons.math.ode.sampling;

import java.io.Externalizable;
import org.apache.commons.math.ode.DerivativeException;

public interface StepInterpolator
    extends Externalizable
{

    public abstract double getPreviousTime();

    public abstract double getCurrentTime();

    public abstract double getInterpolatedTime();

    public abstract void setInterpolatedTime(double d);

    public abstract double[] getInterpolatedState()
        throws DerivativeException;

    public abstract double[] getInterpolatedDerivatives()
        throws DerivativeException;

    public abstract boolean isForward();

    public abstract StepInterpolator copy()
        throws DerivativeException;
}
