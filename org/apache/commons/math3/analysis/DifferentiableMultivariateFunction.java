// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateFunction.java

package org.apache.commons.math3.analysis;


// Referenced classes of package org.apache.commons.math3.analysis:
//            MultivariateFunction, MultivariateVectorFunction

/**
 * @deprecated Interface DifferentiableMultivariateFunction is deprecated
 */

public interface DifferentiableMultivariateFunction
    extends MultivariateFunction
{

    public abstract MultivariateFunction partialDerivative(int i);

    public abstract MultivariateVectorFunction gradient();
}
