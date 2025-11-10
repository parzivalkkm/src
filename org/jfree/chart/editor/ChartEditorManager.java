// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartEditorManager.java

package org.jfree.chart.editor;

import org.jfree.chart.JFreeChart;

// Referenced classes of package org.jfree.chart.editor:
//            DefaultChartEditorFactory, ChartEditorFactory, ChartEditor

public class ChartEditorManager
{

    private ChartEditorManager()
    {
    }

    public static ChartEditorFactory getChartEditorFactory()
    {
        return factory;
    }

    public static void setChartEditorFactory(ChartEditorFactory f)
    {
        if(f == null)
        {
            throw new IllegalArgumentException("Null 'f' argument.");
        } else
        {
            factory = f;
            return;
        }
    }

    public static ChartEditor getChartEditor(JFreeChart chart)
    {
        return factory.createEditor(chart);
    }

    static ChartEditorFactory factory = new DefaultChartEditorFactory();

}
