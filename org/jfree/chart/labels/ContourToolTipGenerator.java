// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContourToolTipGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.contour.ContourDataset;

/**
 * @deprecated Interface ContourToolTipGenerator is deprecated
 */

public interface ContourToolTipGenerator
{

    public abstract String generateToolTip(ContourDataset contourdataset, int i);
}
