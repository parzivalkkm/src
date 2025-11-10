// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariatePointValuePair.java

package org.apache.commons.math3.optimization.univariate;

import java.io.Serializable;

/**
 * @deprecated Class UnivariatePointValuePair is deprecated
 */

public class UnivariatePointValuePair
    implements Serializable
{

    public UnivariatePointValuePair(double point, double value)
    {
        this.point = point;
        this.value = value;
    }

    public double getPoint()
    {
        return point;
    }

    public double getValue()
    {
        return value;
    }

    private static final long serialVersionUID = 0xdee872d75051531L;
    private final double point;
    private final double value;
}
