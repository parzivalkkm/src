// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EstimatedParameter.java

package org.apache.commons.math.estimation;

import java.io.Serializable;

/**
 * @deprecated Class EstimatedParameter is deprecated
 */

public class EstimatedParameter
    implements Serializable
{

    public EstimatedParameter(String name, double firstEstimate)
    {
        this.name = name;
        estimate = firstEstimate;
        bound = false;
    }

    public EstimatedParameter(String name, double firstEstimate, boolean bound)
    {
        this.name = name;
        estimate = firstEstimate;
        this.bound = bound;
    }

    public EstimatedParameter(EstimatedParameter parameter)
    {
        name = parameter.name;
        estimate = parameter.estimate;
        bound = parameter.bound;
    }

    public void setEstimate(double estimate)
    {
        this.estimate = estimate;
    }

    public double getEstimate()
    {
        return estimate;
    }

    public String getName()
    {
        return name;
    }

    public void setBound(boolean bound)
    {
        this.bound = bound;
    }

    public boolean isBound()
    {
        return bound;
    }

    private static final long serialVersionUID = 0xf84aad88f985440bL;
    protected double estimate;
    private final String name;
    private boolean bound;
}
