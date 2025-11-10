// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateRealFunction.java

package org.apache.commons.math.analysis;


// Referenced classes of package org.apache.commons.math.analysis:
//            MultivariateRealFunction, MultivariateVectorialFunction

public interface DifferentiableMultivariateRealFunction
    extends MultivariateRealFunction
{

    public abstract MultivariateRealFunction partialDerivative(int i);

    public abstract MultivariateVectorialFunction gradient();
}
