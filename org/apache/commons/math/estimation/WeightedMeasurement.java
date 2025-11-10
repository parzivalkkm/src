// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedMeasurement.java

package org.apache.commons.math.estimation;

import java.io.Serializable;

// Referenced classes of package org.apache.commons.math.estimation:
//            EstimatedParameter

/**
 * @deprecated Class WeightedMeasurement is deprecated
 */

public abstract class WeightedMeasurement
    implements Serializable
{

    public WeightedMeasurement(double weight, double measuredValue)
    {
        this.weight = weight;
        this.measuredValue = measuredValue;
        ignored = false;
    }

    public WeightedMeasurement(double weight, double measuredValue, boolean ignored)
    {
        this.weight = weight;
        this.measuredValue = measuredValue;
        this.ignored = ignored;
    }

    public double getWeight()
    {
        return weight;
    }

    public double getMeasuredValue()
    {
        return measuredValue;
    }

    public double getResidual()
    {
        return measuredValue - getTheoreticalValue();
    }

    public abstract double getTheoreticalValue();

    public abstract double getPartial(EstimatedParameter estimatedparameter);

    public void setIgnored(boolean ignored)
    {
        this.ignored = ignored;
    }

    public boolean isIgnored()
    {
        return ignored;
    }

    private static final long serialVersionUID = 0x3c81ff1445355235L;
    private final double weight;
    private final double measuredValue;
    private boolean ignored;
}
