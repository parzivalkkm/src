// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultChartEditorFactory.java

package org.jfree.chart.editor;

import org.jfree.chart.JFreeChart;

// Referenced classes of package org.jfree.chart.editor:
//            DefaultChartEditor, ChartEditorFactory, ChartEditor

public class DefaultChartEditorFactory
    implements ChartEditorFactory
{

    public DefaultChartEditorFactory()
    {
    }

    public ChartEditor createEditor(JFreeChart chart)
    {
        return new DefaultChartEditor(chart);
    }
}
