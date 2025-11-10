// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepHandler.java

package org.apache.commons.math3.ode.sampling;

import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode.sampling:
//            StepInterpolator

public interface StepHandler
{

    public abstract void init(double d, double ad[], double d1);

    public abstract void handleStep(StepInterpolator stepinterpolator, boolean flag)
        throws MaxCountExceededException;
}
