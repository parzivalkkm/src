// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterizedODE.java

package org.apache.commons.math.ode.jacobians;

import org.apache.commons.math.ode.FirstOrderDifferentialEquations;

public interface ParameterizedODE
    extends FirstOrderDifferentialEquations
{

    public abstract int getParametersDimension();

    public abstract void setParameter(int i, double d);
}
