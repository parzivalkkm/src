// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleEstimationProblem.java

package org.apache.commons.math.estimation;

import java.util.*;

// Referenced classes of package org.apache.commons.math.estimation:
//            EstimatedParameter, WeightedMeasurement, EstimationProblem

/**
 * @deprecated Class SimpleEstimationProblem is deprecated
 */

public class SimpleEstimationProblem
    implements EstimationProblem
{

    public SimpleEstimationProblem()
    {
    }

    public EstimatedParameter[] getAllParameters()
    {
        return (EstimatedParameter[])parameters.toArray(new EstimatedParameter[parameters.size()]);
    }

    public EstimatedParameter[] getUnboundParameters()
    {
        List unbound = new ArrayList(parameters.size());
        Iterator i$ = parameters.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            EstimatedParameter p = (EstimatedParameter)i$.next();
            if(!p.isBound())
                unbound.add(p);
        } while(true);
        return (EstimatedParameter[])unbound.toArray(new EstimatedParameter[unbound.size()]);
    }

    public WeightedMeasurement[] getMeasurements()
    {
        return (WeightedMeasurement[])measurements.toArray(new WeightedMeasurement[measurements.size()]);
    }

    protected void addParameter(EstimatedParameter p)
    {
        parameters.add(p);
    }

    protected void addMeasurement(WeightedMeasurement m)
    {
        measurements.add(m);
    }

    private final List parameters = new ArrayList();
    private final List measurements = new ArrayList();
}
