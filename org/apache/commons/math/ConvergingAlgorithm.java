// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvergingAlgorithm.java

package org.apache.commons.math;


public interface ConvergingAlgorithm
{

    public abstract void setMaximalIterationCount(int i);

    public abstract int getMaximalIterationCount();

    public abstract void resetMaximalIterationCount();

    public abstract void setAbsoluteAccuracy(double d);

    public abstract double getAbsoluteAccuracy();

    public abstract void resetAbsoluteAccuracy();

    public abstract void setRelativeAccuracy(double d);

    public abstract double getRelativeAccuracy();

    public abstract void resetRelativeAccuracy();

    public abstract int getIterationCount();
}
