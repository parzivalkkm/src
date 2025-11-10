// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateDifferentiableVectorFunction.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure

public interface MultivariateDifferentiableVectorFunction
    extends MultivariateVectorFunction
{

    public abstract DerivativeStructure[] value(DerivativeStructure aderivativestructure[])
        throws MathIllegalArgumentException;
}
