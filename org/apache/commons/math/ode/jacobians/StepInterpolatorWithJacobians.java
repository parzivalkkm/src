// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepInterpolatorWithJacobians.java

package org.apache.commons.math.ode.jacobians;

import java.io.Externalizable;
import org.apache.commons.math.ode.DerivativeException;

public interface StepInterpolatorWithJacobians
    extends Externalizable
{

    public abstract double getPreviousTime();

    public abstract double getCurrentTime();

    public abstract double getInterpolatedTime();

    public abstract void setInterpolatedTime(double d);

    public abstract double[] getInterpolatedY()
        throws DerivativeException;

    public abstract double[][] getInterpolatedDyDy0()
        throws DerivativeException;

    public abstract double[][] getInterpolatedDyDp()
        throws DerivativeException;

    public abstract double[] getInterpolatedYDot()
        throws DerivativeException;

    public abstract double[][] getInterpolatedDyDy0Dot()
        throws DerivativeException;

    public abstract double[][] getInterpolatedDyDpDot()
        throws DerivativeException;

    public abstract boolean isForward();

    public abstract StepInterpolatorWithJacobians copy()
        throws DerivativeException;
}
