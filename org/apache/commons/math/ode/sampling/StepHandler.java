// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepHandler.java

package org.apache.commons.math.ode.sampling;

import org.apache.commons.math.ode.DerivativeException;

// Referenced classes of package org.apache.commons.math.ode.sampling:
//            StepInterpolator

public interface StepHandler
{

    public abstract boolean requiresDenseOutput();

    public abstract void reset();

    public abstract void handleStep(StepInterpolator stepinterpolator, boolean flag)
        throws DerivativeException;
}
