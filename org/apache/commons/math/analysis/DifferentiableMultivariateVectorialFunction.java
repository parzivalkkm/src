// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateVectorialFunction.java

package org.apache.commons.math.analysis;


// Referenced classes of package org.apache.commons.math.analysis:
//            MultivariateVectorialFunction, MultivariateMatrixFunction

public interface DifferentiableMultivariateVectorialFunction
    extends MultivariateVectorialFunction
{

    public abstract MultivariateMatrixFunction jacobian();
}
