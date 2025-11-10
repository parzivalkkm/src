// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolarChartPanel.java

package org.jfree.chart;

import java.awt.event.ActionEvent;
import java.util.ResourceBundle;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.PolarPlot;

// Referenced classes of package org.jfree.chart:
//            ChartPanel, JFreeChart

public class PolarChartPanel extends ChartPanel
{

    public PolarChartPanel(JFreeChart chart)
    {
        this(chart, true);
    }

    public PolarChartPanel(JFreeChart chart, boolean useBuffer)
    {
        super(chart, useBuffer);
        checkChart(chart);
        setMinimumDrawWidth(200);
        setMinimumDrawHeight(200);
        setMaximumDrawWidth(2000);
        setMaximumDrawHeight(2000);
    }

    public void setChart(JFreeChart chart)
    {
        checkChart(chart);
        super.setChart(chart);
    }

    protected JPopupMenu createPopupMenu(boolean properties, boolean save, boolean print, boolean zoom)
    {
        JPopupMenu result = super.createPopupMenu(properties, save, print, zoom);
        int zoomInIndex = getPopupMenuItem(result, localizationResources.getString("Zoom_In"));
        int zoomOutIndex = getPopupMenuItem(result, localizationResources.getString("Zoom_Out"));
        int autoIndex = getPopupMenuItem(result, localizationResources.getString("Auto_Range"));
        if(zoom)
        {
            JMenuItem zoomIn = new JMenuItem(localizationResources.getString("Zoom_In"));
            zoomIn.setActionCommand("Polar Zoom In");
            zoomIn.addActionListener(this);
            JMenuItem zoomOut = new JMenuItem(localizationResources.getString("Zoom_Out"));
            zoomOut.setActionCommand("Polar Zoom Out");
            zoomOut.addActionListener(this);
            JMenuItem auto = new JMenuItem(localizationResources.getString("Auto_Range"));
            auto.setActionCommand("Polar Auto Range");
            auto.addActionListener(this);
            if(zoomInIndex != -1)
                result.remove(zoomInIndex);
            else
                zoomInIndex = result.getComponentCount() - 1;
            result.add(zoomIn, zoomInIndex);
            if(zoomOutIndex != -1)
                result.remove(zoomOutIndex);
            else
                zoomOutIndex = zoomInIndex + 1;
            result.add(zoomOut, zoomOutIndex);
            if(autoIndex != -1)
                result.remove(autoIndex);
            else
                autoIndex = zoomOutIndex + 1;
            result.add(auto, autoIndex);
        }
        return result;
    }

    public void actionPerformed(ActionEvent event)
    {
        String command = event.getActionCommand();
        if(command.equals("Polar Zoom In"))
        {
            PolarPlot plot = (PolarPlot)getChart().getPlot();
            plot.zoom(0.5D);
        } else
        if(command.equals("Polar Zoom Out"))
        {
            PolarPlot plot = (PolarPlot)getChart().getPlot();
            plot.zoom(2D);
        } else
        if(command.equals("Polar Auto Range"))
        {
            PolarPlot plot = (PolarPlot)getChart().getPlot();
            plot.getAxis().setAutoRange(true);
        } else
        {
            super.actionPerformed(event);
        }
    }

    private void checkChart(JFreeChart chart)
    {
        org.jfree.chart.plot.Plot plot = chart.getPlot();
        if(!(plot instanceof PolarPlot))
            throw new IllegalArgumentException("plot is not a PolarPlot");
        else
            return;
    }

    private int getPopupMenuItem(JPopupMenu menu, String text)
    {
        int index = -1;
        for(int i = 0; index == -1 && i < menu.getComponentCount(); i++)
        {
            java.awt.Component comp = menu.getComponent(i);
            if(!(comp instanceof JMenuItem))
                continue;
            JMenuItem item = (JMenuItem)comp;
            if(text.equals(item.getText()))
                index = i;
        }

        return index;
    }

    private static final String POLAR_ZOOM_IN_ACTION_COMMAND = "Polar Zoom In";
    private static final String POLAR_ZOOM_OUT_ACTION_COMMAND = "Polar Zoom Out";
    private static final String POLAR_AUTO_RANGE_ACTION_COMMAND = "Polar Auto Range";
}
