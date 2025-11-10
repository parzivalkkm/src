// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorialPointValuePair.java

package org.apache.commons.math.optimization;

import java.io.Serializable;

public class VectorialPointValuePair
    implements Serializable
{

    public VectorialPointValuePair(double point[], double value[])
    {
        this.point = (double[])point.clone();
        this.value = (double[])value.clone();
    }

    public VectorialPointValuePair(double point[], double value[], boolean copyArray)
    {
        this.point = copyArray ? (double[])point.clone() : point;
        this.value = copyArray ? (double[])value.clone() : value;
    }

    public double[] getPoint()
    {
        return (double[])point.clone();
    }

    public double[] getPointRef()
    {
        return point;
    }

    public double[] getValue()
    {
        return (double[])value.clone();
    }

    public double[] getValueRef()
    {
        return value;
    }

    private static final long serialVersionUID = 0xdee872d75051531L;
    private final double point[];
    private final double value[];
}
