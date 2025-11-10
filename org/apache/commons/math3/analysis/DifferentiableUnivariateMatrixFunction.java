// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableUnivariateMatrixFunction.java

package org.apache.commons.math3.analysis;


// Referenced classes of package org.apache.commons.math3.analysis:
//            UnivariateMatrixFunction

/**
 * @deprecated Interface DifferentiableUnivariateMatrixFunction is deprecated
 */

public interface DifferentiableUnivariateMatrixFunction
    extends UnivariateMatrixFunction
{

    public abstract UnivariateMatrixFunction derivative();
}
