// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoxAndWhiskerXYDataset.java

package org.jfree.data.statistics;

import java.util.List;
import org.jfree.data.xy.XYDataset;

public interface BoxAndWhiskerXYDataset
    extends XYDataset
{

    public abstract Number getMeanValue(int i, int j);

    public abstract Number getMedianValue(int i, int j);

    public abstract Number getQ1Value(int i, int j);

    public abstract Number getQ3Value(int i, int j);

    public abstract Number getMinRegularValue(int i, int j);

    public abstract Number getMaxRegularValue(int i, int j);

    public abstract Number getMinOutlier(int i, int j);

    public abstract Number getMaxOutlier(int i, int j);

    public abstract List getOutliers(int i, int j);

    public abstract double getOutlierCoefficient();

    public abstract double getFaroutCoefficient();
}
