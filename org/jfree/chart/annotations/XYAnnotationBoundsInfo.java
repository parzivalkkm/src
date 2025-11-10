// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYAnnotationBoundsInfo.java

package org.jfree.chart.annotations;

import org.jfree.data.Range;

public interface XYAnnotationBoundsInfo
{

    public abstract boolean getIncludeInDataBounds();

    public abstract Range getXRange();

    public abstract Range getYRange();
}
