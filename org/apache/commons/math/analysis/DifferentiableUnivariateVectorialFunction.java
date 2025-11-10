// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableUnivariateVectorialFunction.java

package org.apache.commons.math.analysis;


// Referenced classes of package org.apache.commons.math.analysis:
//            UnivariateVectorialFunction

public interface DifferentiableUnivariateVectorialFunction
    extends UnivariateVectorialFunction
{

    public abstract UnivariateVectorialFunction derivative();
}
