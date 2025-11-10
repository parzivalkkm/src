// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateVectorFunctionDifferentiator.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.UnivariateVectorFunction;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            UnivariateDifferentiableVectorFunction

public interface UnivariateVectorFunctionDifferentiator
{

    public abstract UnivariateDifferentiableVectorFunction differentiate(UnivariateVectorFunction univariatevectorfunction);
}
