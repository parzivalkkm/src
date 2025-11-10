// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedObservedPoint.java

package org.apache.commons.math3.optimization.fitting;

import java.io.Serializable;

/**
 * @deprecated Class WeightedObservedPoint is deprecated
 */

public class WeightedObservedPoint
    implements Serializable
{

    public WeightedObservedPoint(double weight, double x, double y)
    {
        this.weight = weight;
        this.x = x;
        this.y = y;
    }

    public double getWeight()
    {
        return weight;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    private static final long serialVersionUID = 0x49a5cea5cb791ffdL;
    private final double weight;
    private final double x;
    private final double y;
}
