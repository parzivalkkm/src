// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterJacobianProvider.java

package org.apache.commons.math3.ode;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode:
//            Parameterizable, UnknownParameterException

public interface ParameterJacobianProvider
    extends Parameterizable
{

    public abstract void computeParameterJacobian(double d, double ad[], double ad1[], String s, double ad2[])
        throws DimensionMismatchException, MaxCountExceededException, UnknownParameterException;
}
