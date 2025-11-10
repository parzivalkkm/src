// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieSectionLabelGenerator.java

package org.jfree.chart.labels;

import java.text.AttributedString;
import org.jfree.data.general.PieDataset;

public interface PieSectionLabelGenerator
{

    public abstract String generateSectionLabel(PieDataset piedataset, Comparable comparable);

    public abstract AttributedString generateAttributedSectionLabel(PieDataset piedataset, Comparable comparable);
}
