// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Distribution.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

public interface Distribution
{

    public abstract double cumulativeProbability(double d)
        throws MathException;

    public abstract double cumulativeProbability(double d, double d1)
        throws MathException;
}
