// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterizedWrapper.java

package org.apache.commons.math3.ode;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode:
//            UnknownParameterException, ParameterizedODE, FirstOrderDifferentialEquations

class ParameterizedWrapper
    implements ParameterizedODE
{

    public ParameterizedWrapper(FirstOrderDifferentialEquations ode)
    {
        fode = ode;
    }

    public int getDimension()
    {
        return fode.getDimension();
    }

    public void computeDerivatives(double t, double y[], double yDot[])
        throws MaxCountExceededException, DimensionMismatchException
    {
        fode.computeDerivatives(t, y, yDot);
    }

    public Collection getParametersNames()
    {
        return new ArrayList();
    }

    public boolean isSupported(String name)
    {
        return false;
    }

    public double getParameter(String name)
        throws UnknownParameterException
    {
        if(!isSupported(name))
            throw new UnknownParameterException(name);
        else
            return (0.0D / 0.0D);
    }

    public void setParameter(String s, double d)
    {
    }

    private final FirstOrderDifferentialEquations fode;
}
