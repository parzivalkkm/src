// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartMeasure.java

package org.graphstream.algorithm.measure;

import java.io.File;
import java.io.IOException;
import javax.swing.JFrame;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;

public abstract class ChartMeasure
{
    public static class PlotParameters
    {

        public PlotType type;
        public PlotOutputType outputType;
        public String path;
        public String title;
        public String xAxisLabel;
        public String yAxisLabel;
        public PlotOrientation orientation;
        public boolean showLegend;
        public int width;
        public int height;

        public PlotParameters()
        {
            type = PlotType.LINE;
            outputType = PlotOutputType.SCREEN;
            path = null;
            title = "plot";
            xAxisLabel = "x-axis";
            yAxisLabel = "y-axis";
            orientation = PlotOrientation.VERTICAL;
            showLegend = true;
            width = 600;
            height = 300;
        }
    }

    public static class PlotException extends Exception
    {

        private static final long serialVersionUID = 0xefeacfcd6a1b8f7cL;

        public PlotException(String message)
        {
            super(message);
        }

        public PlotException(Throwable cause)
        {
            super(cause);
        }
    }

    public static final class PlotOutputType extends Enum
    {

        public static PlotOutputType[] values()
        {
            return (PlotOutputType[])$VALUES.clone();
        }

        public static PlotOutputType valueOf(String name)
        {
            return (PlotOutputType)Enum.valueOf(org/graphstream/algorithm/measure/ChartMeasure$PlotOutputType, name);
        }

        public static final PlotOutputType SCREEN;
        public static final PlotOutputType PNG;
        public static final PlotOutputType JPEG;
        private static final PlotOutputType $VALUES[];

        static 
        {
            SCREEN = new PlotOutputType("SCREEN", 0);
            PNG = new PlotOutputType("PNG", 1);
            JPEG = new PlotOutputType("JPEG", 2);
            $VALUES = (new PlotOutputType[] {
                SCREEN, PNG, JPEG
            });
        }

        private PlotOutputType(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class PlotType extends Enum
    {

        public static PlotType[] values()
        {
            return (PlotType[])$VALUES.clone();
        }

        public static PlotType valueOf(String name)
        {
            return (PlotType)Enum.valueOf(org/graphstream/algorithm/measure/ChartMeasure$PlotType, name);
        }

        public static final PlotType LINE;
        public static final PlotType BAR;
        public static final PlotType PIE;
        public static final PlotType SCATTER;
        private static final PlotType $VALUES[];

        static 
        {
            LINE = new PlotType("LINE", 0);
            BAR = new PlotType("BAR", 1);
            PIE = new PlotType("PIE", 2);
            SCATTER = new PlotType("SCATTER", 3);
            $VALUES = (new PlotType[] {
                LINE, BAR, PIE, SCATTER
            });
        }

        private PlotType(String s, int i)
        {
            super(s, i);
        }
    }


    protected ChartMeasure(String name)
    {
        this.name = name;
    }

    public void plot()
        throws PlotException
    {
        plot(getDefaultPlotParameters());
    }

    public abstract PlotParameters getDefaultPlotParameters();

    public abstract void plot(PlotParameters plotparameters)
        throws PlotException;

    public abstract JFreeChart createChart(PlotParameters plotparameters)
        throws PlotException;

    public static transient void outputPlot(PlotParameters params, ChartMeasure measures[])
        throws PlotException
    {
        if(measures == null || measures.length == 0)
            throw new PlotException("no measure");
        JFreeChart charts[] = new JFreeChart[measures.length];
        for(int i = 0; i < measures.length; i++)
            charts[i] = measures[i].createChart(params);

        outputPlot(params, charts);
    }

    public static transient void outputPlot(PlotParameters params, JFreeChart charts[])
        throws PlotException
    {
        if(charts == null || charts.length == 0)
            throw new PlotException("no chart");
        if(charts.length > 1)
            throw new PlotException("multiple charts not yet supported");
        JFreeChart chart = charts[0];
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotOutputType[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotOutputType = new int[PlotOutputType.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotOutputType[PlotOutputType.SCREEN.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotOutputType[PlotOutputType.JPEG.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$ChartMeasure$PlotOutputType[PlotOutputType.PNG.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.measure.ChartMeasure.PlotOutputType[params.outputType.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
            ChartPanel panel = new ChartPanel(chart, params.width, params.height, params.width, params.height, params.width + 50, params.height + 50, true, true, true, true, true, true);
            JFrame frame = new JFrame(params.title);
            frame.setDefaultCloseOperation(2);
            frame.setLocationRelativeTo(null);
            frame.add(panel);
            frame.pack();
            frame.setVisible(true);
            break;

        case 2: // '\002'
            try
            {
                ChartUtilities.saveChartAsJPEG(new File(params.path), chart, params.width, params.height);
            }
            catch(IOException e)
            {
                throw new PlotException(e);
            }
            break;

        case 3: // '\003'
            try
            {
                ChartUtilities.saveChartAsPNG(new File(params.path), chart, params.width, params.height);
            }
            catch(IOException e)
            {
                throw new PlotException(e);
            }
            break;
        }
    }

    protected String name;
}
