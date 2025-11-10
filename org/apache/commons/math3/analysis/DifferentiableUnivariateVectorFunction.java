// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableUnivariateVectorFunction.java

package org.apache.commons.math3.analysis;


// Referenced classes of package org.apache.commons.math3.analysis:
//            UnivariateVectorFunction

/**
 * @deprecated Interface DifferentiableUnivariateVectorFunction is deprecated
 */

public interface DifferentiableUnivariateVectorFunction
    extends UnivariateVectorFunction
{

    public abstract UnivariateVectorFunction derivative();
}
