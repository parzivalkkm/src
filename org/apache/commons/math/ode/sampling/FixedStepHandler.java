// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedStepHandler.java

package org.apache.commons.math.ode.sampling;

import org.apache.commons.math.ode.DerivativeException;

public interface FixedStepHandler
{

    public abstract void handleStep(double d, double ad[], double ad1[], boolean flag)
        throws DerivativeException;
}
