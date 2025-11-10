// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartFrame.java

package org.jfree.chart;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

// Referenced classes of package org.jfree.chart:
//            ChartPanel, JFreeChart

public class ChartFrame extends JFrame
{

    public ChartFrame(String title, JFreeChart chart)
    {
        this(title, chart, false);
    }

    public ChartFrame(String title, JFreeChart chart, boolean scrollPane)
    {
        super(title);
        setDefaultCloseOperation(2);
        chartPanel = new ChartPanel(chart);
        if(scrollPane)
            setContentPane(new JScrollPane(chartPanel));
        else
            setContentPane(chartPanel);
    }

    public ChartPanel getChartPanel()
    {
        return chartPanel;
    }

    private ChartPanel chartPanel;
}
