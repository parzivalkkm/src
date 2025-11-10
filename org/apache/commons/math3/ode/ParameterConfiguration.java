// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterConfiguration.java

package org.apache.commons.math3.ode;

import java.io.Serializable;

class ParameterConfiguration
    implements Serializable
{

    public ParameterConfiguration(String parameterName, double hP)
    {
        this.parameterName = parameterName;
        this.hP = hP;
    }

    public String getParameterName()
    {
        return parameterName;
    }

    public double getHP()
    {
        return hP;
    }

    public void setHP(double hParam)
    {
        hP = hParam;
    }

    private static final long serialVersionUID = 0x1f30ca7c420ea6a3L;
    private String parameterName;
    private double hP;
}
