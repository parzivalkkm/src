// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Averager.java

package soot.jimple.spark.ondemand.genericutil;


public class Averager
{

    public Averager()
    {
    }

    public void addSample(double sample)
    {
        curAverage = (curAverage * (double)numSamples + sample) / (double)(numSamples + 1L);
        numSamples++;
    }

    public double getCurAverage()
    {
        return curAverage;
    }

    public long getNumSamples()
    {
        return numSamples;
    }

    private double curAverage;
    private long numSamples;
}
