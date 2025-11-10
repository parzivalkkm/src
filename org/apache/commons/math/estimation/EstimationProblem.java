// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EstimationProblem.java

package org.apache.commons.math.estimation;


// Referenced classes of package org.apache.commons.math.estimation:
//            WeightedMeasurement, EstimatedParameter

/**
 * @deprecated Interface EstimationProblem is deprecated
 */

public interface EstimationProblem
{

    public abstract WeightedMeasurement[] getMeasurements();

    public abstract EstimatedParameter[] getUnboundParameters();

    public abstract EstimatedParameter[] getAllParameters();
}
