// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphMetrics.java

package org.graphstream.ui.swingViewer.util;

import java.util.logging.Logger;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.graphicGraph.stylesheet.*;

public class GraphMetrics
{

    public GraphMetrics()
    {
        lo = new Point3();
        hi = new Point3();
        loVisible = new Point3();
        hiVisible = new Point3();
        size = new Vector3();
        diagonal = 1.0D;
        viewport = new double[4];
        setDefaults();
    }

    protected void setDefaults()
    {
        lo.set(-1D, -1D, -1D);
        hi.set(1.0D, 1.0D, 1.0D);
        size.set(2D, 2D, 2D);
        diagonal = 1.0D;
        ratioPx2Gu = 1.0D;
        px1 = 1.0D;
    }

    public double getDiagonal()
    {
        return diagonal;
    }

    public Vector3 getSize()
    {
        return size;
    }

    public Point3 getLowPoint()
    {
        return lo;
    }

    public Point3 getHighPoint()
    {
        return hi;
    }

    public double graphWidthGU()
    {
        return hi.x - lo.x;
    }

    public double graphHeightGU()
    {
        return hi.y - lo.y;
    }

    public double graphDepthGU()
    {
        return hi.z - lo.z;
    }

    public double lengthToGu(double value, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[units.ordinal()])
        {
        case 1: // '\001'
            return value / ratioPx2Gu;

        case 2: // '\002'
            return diagonal * value;

        case 3: // '\003'
        default:
            return value;
        }
    }

    public double lengthToGu(Value value)
    {
        return lengthToGu(value.value, value.units);
    }

    public double lengthToGu(Values values, int index)
    {
        return lengthToGu(values.get(index), values.units);
    }

    public double lengthToPx(double value, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
    {
        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[units.ordinal()])
        {
        case 3: // '\003'
            return value * ratioPx2Gu;

        case 2: // '\002'
            return diagonal * value * ratioPx2Gu;

        case 1: // '\001'
        default:
            return value;
        }
    }

    public double lengthToPx(Value value)
    {
        return lengthToPx(value.value, value.units);
    }

    public double lengthToPx(Values values, int index)
    {
        return lengthToPx(values.get(index), values.units);
    }

    public double positionPixelToGu(int pixels, int index)
    {
        double l = lengthToGu(pixels, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX);
        switch(index)
        {
        case 0: // '\0'
            l -= graphWidthGU() / 2D;
            l = (hi.x + lo.x) / 2D + l;
            break;

        case 1: // '\001'
            l -= graphHeightGU() / 2D;
            l = (hi.y + lo.y) / 2D + l;
            break;

        default:
            throw new IllegalArgumentException();
        }
        logger.fine(String.format("%spixel[%d] %d --> %fgu", new Object[] {
            this, Integer.valueOf(index), Integer.valueOf(pixels), Double.valueOf(l)
        }));
        return l;
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder(String.format("Graph Metrics :%n", new Object[0]));
        builder.append(String.format("        lo         = %s%n", new Object[] {
            lo
        }));
        builder.append(String.format("        hi         = %s%n", new Object[] {
            hi
        }));
        builder.append(String.format("        visible lo = %s%n", new Object[] {
            loVisible
        }));
        builder.append(String.format("        visible hi = %s%n", new Object[] {
            hiVisible
        }));
        builder.append(String.format("        size       = %s%n", new Object[] {
            size
        }));
        builder.append(String.format("        diag       = %f%n", new Object[] {
            Double.valueOf(diagonal)
        }));
        builder.append(String.format("        viewport   = %s%n", new Object[] {
            viewport
        }));
        builder.append(String.format("        ratio      = %fpx = 1gu%n", new Object[] {
            Double.valueOf(ratioPx2Gu)
        }));
        return builder.toString();
    }

    public void setViewport(double viewportX, double viewportY, double viewportWidth, double viewportHeight)
    {
        viewport[0] = viewportX;
        viewport[1] = viewportY;
        viewport[2] = viewportWidth;
        viewport[3] = viewportHeight;
    }

    public void setRatioPx2Gu(double ratio)
    {
        if(ratio > 0.0D)
        {
            ratioPx2Gu = ratio;
            px1 = 0.94999998807907104D / ratioPx2Gu;
        } else
        {
            if(ratio == 0.0D)
                throw new RuntimeException("ratio PX to GU cannot be zero");
            if(ratio < 0.0D)
                throw new RuntimeException(String.format("ratio PX to GU cannot be negative (%f)", new Object[] {
                    Double.valueOf(ratio)
                }));
        }
    }

    public void setBounds(double minx, double miny, double minz, double maxx, double maxy, double maxz)
    {
        lo.x = minx;
        lo.y = miny;
        lo.z = minz;
        hi.x = maxx;
        hi.y = maxy;
        hi.z = maxz;
        size.data[0] = hi.x - lo.x;
        size.data[1] = hi.y - lo.y;
        size.data[2] = hi.z - lo.z;
        diagonal = Math.sqrt(size.data[0] * size.data[0] + size.data[1] * size.data[1] + size.data[2] * size.data[2]);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/swingViewer/util/GraphMetrics.getSimpleName());
    public Point3 lo;
    public Point3 hi;
    public Point3 loVisible;
    public Point3 hiVisible;
    public Vector3 size;
    public double diagonal;
    public double viewport[];
    public double ratioPx2Gu;
    public double px1;

}
