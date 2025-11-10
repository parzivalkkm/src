// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYSplineRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import java.util.Vector;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.xy.XYDataset;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            XYLineAndShapeRenderer, XYItemRendererState

public class XYSplineRenderer extends XYLineAndShapeRenderer
{
    class ControlPoint
    {

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof ControlPoint))
                return false;
            ControlPoint that = (ControlPoint)obj;
            return x == that.x;
        }

        public float x;
        public float y;

        public ControlPoint(float x, float y)
        {
            this.x = x;
            this.y = y;
        }
    }


    public XYSplineRenderer()
    {
        this(5);
    }

    public XYSplineRenderer(int precision)
    {
        if(precision <= 0)
        {
            throw new IllegalArgumentException("Requires precision > 0.");
        } else
        {
            this.precision = precision;
            return;
        }
    }

    public int getPrecision()
    {
        return precision;
    }

    public void setPrecision(int p)
    {
        if(p <= 0)
        {
            throw new IllegalArgumentException("Requires p > 0.");
        } else
        {
            precision = p;
            fireChangeEvent();
            return;
        }
    }

    public XYItemRendererState initialise(Graphics2D g2, Rectangle2D dataArea, XYPlot plot, XYDataset data, PlotRenderingInfo info)
    {
        XYLineAndShapeRenderer.State state = (XYLineAndShapeRenderer.State)super.initialise(g2, dataArea, plot, data, info);
        state.setProcessVisibleItemsOnly(false);
        points = new Vector();
        setDrawSeriesLineAsPath(true);
        return state;
    }

    protected void drawPrimaryLineAsPath(XYItemRendererState state, Graphics2D g2, XYPlot plot, XYDataset dataset, int pass, int series, int item, 
            ValueAxis domainAxis, ValueAxis rangeAxis, Rectangle2D dataArea)
    {
        org.jfree.ui.RectangleEdge xAxisLocation = plot.getDomainAxisEdge();
        org.jfree.ui.RectangleEdge yAxisLocation = plot.getRangeAxisEdge();
        double x1 = dataset.getXValue(series, item);
        double y1 = dataset.getYValue(series, item);
        double transX1 = domainAxis.valueToJava2D(x1, dataArea, xAxisLocation);
        double transY1 = rangeAxis.valueToJava2D(y1, dataArea, yAxisLocation);
        if(!Double.isNaN(transX1) && !Double.isNaN(transY1))
        {
            ControlPoint p = new ControlPoint(plot.getOrientation() != PlotOrientation.HORIZONTAL ? (float)transX1 : (float)transY1, plot.getOrientation() != PlotOrientation.HORIZONTAL ? (float)transY1 : (float)transX1);
            if(!points.contains(p))
                points.add(p);
        }
        if(item == dataset.getItemCount(series) - 1)
        {
            XYLineAndShapeRenderer.State s = (XYLineAndShapeRenderer.State)state;
            if(points.size() > 1)
            {
                ControlPoint cp0 = (ControlPoint)points.get(0);
                s.seriesPath.moveTo(cp0.x, cp0.y);
                if(points.size() == 2)
                {
                    ControlPoint cp1 = (ControlPoint)points.get(1);
                    s.seriesPath.lineTo(cp1.x, cp1.y);
                } else
                {
                    int np = points.size();
                    float d[] = new float[np];
                    float x[] = new float[np];
                    float oldy = 0.0F;
                    float oldt = 0.0F;
                    float a[] = new float[np];
                    float h[] = new float[np];
                    for(int i = 0; i < np; i++)
                    {
                        ControlPoint cpi = (ControlPoint)points.get(i);
                        x[i] = cpi.x;
                        d[i] = cpi.y;
                    }

                    for(int i = 1; i <= np - 1; i++)
                        h[i] = x[i] - x[i - 1];

                    float sub[] = new float[np - 1];
                    float diag[] = new float[np - 1];
                    float sup[] = new float[np - 1];
                    for(int i = 1; i <= np - 2; i++)
                    {
                        diag[i] = (h[i] + h[i + 1]) / 3F;
                        sup[i] = h[i + 1] / 6F;
                        sub[i] = h[i] / 6F;
                        a[i] = (d[i + 1] - d[i]) / h[i + 1] - (d[i] - d[i - 1]) / h[i];
                    }

                    solveTridiag(sub, diag, sup, a, np - 2);
                    oldt = x[0];
                    oldy = d[0];
                    s.seriesPath.moveTo(oldt, oldy);
                    for(int i = 1; i <= np - 1; i++)
                    {
                        for(int j = 1; j <= precision; j++)
                        {
                            float t1 = (h[i] * (float)j) / (float)precision;
                            float t2 = h[i] - t1;
                            float y = (((-a[i - 1] / 6F) * (t2 + h[i]) * t1 + d[i - 1]) * t2 + ((-a[i] / 6F) * (t1 + h[i]) * t2 + d[i]) * t1) / h[i];
                            float t = x[i - 1] + t1;
                            s.seriesPath.lineTo(t, y);
                        }

                    }

                }
                drawFirstPassShape(g2, pass, series, item, s.seriesPath);
            }
            points = new Vector();
        }
    }

    private void solveTridiag(float sub[], float diag[], float sup[], float b[], int n)
    {
        for(int i = 2; i <= n; i++)
        {
            sub[i] = sub[i] / diag[i - 1];
            diag[i] = diag[i] - sub[i] * sup[i - 1];
            b[i] = b[i] - sub[i] * b[i - 1];
        }

        b[n] = b[n] / diag[n];
        for(int i = n - 1; i >= 1; i--)
            b[i] = (b[i] - sup[i] * b[i + 1]) / diag[i];

    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYSplineRenderer))
            return false;
        XYSplineRenderer that = (XYSplineRenderer)obj;
        if(precision != that.precision)
            return false;
        else
            return super.equals(obj);
    }

    private Vector points;
    private int precision;
}
