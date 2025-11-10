// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateFunctionDifferentiator.java

package org.apache.commons.math3.analysis.differentiation;

import org.apache.commons.math3.analysis.UnivariateFunction;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            UnivariateDifferentiableFunction

public interface UnivariateFunctionDifferentiator
{

    public abstract UnivariateDifferentiableFunction differentiate(UnivariateFunction univariatefunction);
}
