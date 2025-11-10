// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmpiricalDistribution.java

package org.apache.commons.math.random;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import org.apache.commons.math.stat.descriptive.StatisticalSummary;

public interface EmpiricalDistribution
{

    public abstract void load(double ad[]);

    public abstract void load(File file)
        throws IOException;

    public abstract void load(URL url)
        throws IOException;

    public abstract double getNextValue()
        throws IllegalStateException;

    public abstract StatisticalSummary getSampleStats()
        throws IllegalStateException;

    public abstract boolean isLoaded();

    public abstract int getBinCount();

    public abstract List getBinStats();

    public abstract double[] getUpperBounds();
}
