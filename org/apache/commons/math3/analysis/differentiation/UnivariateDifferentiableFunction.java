// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateDifferentiableFunction.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure

public interface UnivariateDifferentiableFunction
    extends UnivariateFunction
{

    public abstract DerivativeStructure value(DerivativeStructure derivativestructure)
        throws DimensionMismatchException;
}
