// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateDifferentiableMatrixFunction.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.UnivariateMatrixFunction;
import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure

public interface UnivariateDifferentiableMatrixFunction
    extends UnivariateMatrixFunction
{

    public abstract DerivativeStructure[][] value(DerivativeStructure derivativestructure)
        throws MathIllegalArgumentException;
}
