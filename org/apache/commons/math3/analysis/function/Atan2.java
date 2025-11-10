// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Atan2.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.util.FastMath;

public class Atan2
    implements BivariateFunction
{

    public Atan2()
    {
    }

    public double value(double x, double y)
    {
        return FastMath.atan2(x, y);
    }
}
