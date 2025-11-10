// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Add.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.BivariateFunction;

public class Add
    implements BivariateFunction
{

    public Add()
    {
    }

    public double value(double x, double y)
    {
        return x + y;
    }
}
