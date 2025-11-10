// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableUnivariateRealFunction.java

package org.apache.commons.math.analysis;


// Referenced classes of package org.apache.commons.math.analysis:
//            UnivariateRealFunction

public interface DifferentiableUnivariateRealFunction
    extends UnivariateRealFunction
{

    public abstract UnivariateRealFunction derivative();
}
