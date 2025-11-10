// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueAndJacobianFunction.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            MultivariateJacobianFunction

public interface ValueAndJacobianFunction
    extends MultivariateJacobianFunction
{

    public abstract RealVector computeValue(double ad[]);

    public abstract RealMatrix computeJacobian(double ad[]);
}
