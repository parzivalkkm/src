// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorPalette.java

package org.jfree.chart.plot;

import java.awt.Color;
import java.awt.Paint;
import java.io.Serializable;
import java.util.Arrays;
import org.jfree.chart.axis.ValueTick;

/**
 * @deprecated Class ColorPalette is deprecated
 */

public abstract class ColorPalette
    implements Cloneable, Serializable
{

    public ColorPalette()
    {
        minZ = -1D;
        maxZ = -1D;
        tickValues = null;
        logscale = false;
        inverse = false;
        paletteName = null;
        stepped = false;
    }

    public Paint getColor(double value)
    {
        int izV = (int)((253D * (value - minZ)) / (maxZ - minZ)) + 2;
        return new Color(r[izV], g[izV], b[izV]);
    }

    public Color getColor(int izV)
    {
        return new Color(r[izV], g[izV], b[izV]);
    }

    public Color getColorLinear(double value)
    {
        int izV = 0;
        if(stepped)
        {
            int index = Arrays.binarySearch(tickValues, value);
            if(index < 0)
                index = -1 * index - 2;
            if(index < 0)
                value = minZ;
            else
                value = tickValues[index];
        }
        izV = (int)((253D * (value - minZ)) / (maxZ - minZ)) + 2;
        izV = Math.min(izV, 255);
        izV = Math.max(izV, 2);
        return getColor(izV);
    }

    public Color getColorLog(double value)
    {
        int izV = 0;
        double minZtmp = minZ;
        double maxZtmp = maxZ;
        if(minZ <= 0.0D)
        {
            maxZ = (maxZtmp - minZtmp) + 1.0D;
            minZ = 1.0D;
            value = (value - minZtmp) + 1.0D;
        }
        double minZlog = Math.log(minZ) / log10;
        double maxZlog = Math.log(maxZ) / log10;
        value = Math.log(value) / log10;
        if(stepped)
        {
            int numSteps = tickValues.length;
            int steps = 256 / (numSteps - 1);
            izV = steps * (int)(((double)numSteps * (value - minZlog)) / (maxZlog - minZlog)) + 2;
        } else
        {
            izV = (int)((253D * (value - minZlog)) / (maxZlog - minZlog)) + 2;
        }
        izV = Math.min(izV, 255);
        izV = Math.max(izV, 2);
        minZ = minZtmp;
        maxZ = maxZtmp;
        return getColor(izV);
    }

    public double getMaxZ()
    {
        return maxZ;
    }

    public double getMinZ()
    {
        return minZ;
    }

    public Paint getPaint(double value)
    {
        if(isLogscale())
            return getColorLog(value);
        else
            return getColorLinear(value);
    }

    public String getPaletteName()
    {
        return paletteName;
    }

    public double[] getTickValues()
    {
        return tickValues;
    }

    public abstract void initialize();

    public void invertPalette()
    {
        int red[] = new int[256];
        int green[] = new int[256];
        int blue[] = new int[256];
        for(int i = 0; i < 256; i++)
        {
            red[i] = r[i];
            green[i] = g[i];
            blue[i] = b[i];
        }

        for(int i = 2; i < 256; i++)
        {
            r[i] = red[257 - i];
            g[i] = green[257 - i];
            b[i] = blue[257 - i];
        }

    }

    public boolean isInverse()
    {
        return inverse;
    }

    public boolean isLogscale()
    {
        return logscale;
    }

    public boolean isStepped()
    {
        return stepped;
    }

    public void setInverse(boolean inverse)
    {
        this.inverse = inverse;
        initialize();
        if(inverse)
            invertPalette();
    }

    public void setLogscale(boolean logscale)
    {
        this.logscale = logscale;
    }

    public void setMaxZ(double newMaxZ)
    {
        maxZ = newMaxZ;
    }

    public void setMinZ(double newMinZ)
    {
        minZ = newMinZ;
    }

    public void setPaletteName(String paletteName)
    {
        this.paletteName = paletteName;
    }

    public void setStepped(boolean stepped)
    {
        this.stepped = stepped;
    }

    public void setTickValues(double newTickValues[])
    {
        tickValues = newTickValues;
    }

    public void setTickValues(java.util.List ticks)
    {
        tickValues = new double[ticks.size()];
        for(int i = 0; i < tickValues.length; i++)
            tickValues[i] = ((ValueTick)ticks.get(i)).getValue();

    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof ColorPalette))
            return false;
        ColorPalette colorPalette = (ColorPalette)o;
        if(inverse != colorPalette.inverse)
            return false;
        if(logscale != colorPalette.logscale)
            return false;
        if(maxZ != colorPalette.maxZ)
            return false;
        if(minZ != colorPalette.minZ)
            return false;
        if(stepped != colorPalette.stepped)
            return false;
        if(!Arrays.equals(b, colorPalette.b))
            return false;
        if(!Arrays.equals(g, colorPalette.g))
            return false;
        if(paletteName == null ? colorPalette.paletteName != null : !paletteName.equals(colorPalette.paletteName))
            return false;
        if(!Arrays.equals(r, colorPalette.r))
            return false;
        return Arrays.equals(tickValues, colorPalette.tickValues);
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(minZ);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(maxZ);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        result = 29 * result + (logscale ? 1 : 0);
        result = 29 * result + (inverse ? 1 : 0);
        result = 29 * result + (paletteName == null ? 0 : paletteName.hashCode());
        result = 29 * result + (stepped ? 1 : 0);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        ColorPalette clone = (ColorPalette)super.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x82af581b6a8c2e5dL;
    protected double minZ;
    protected double maxZ;
    protected int r[];
    protected int g[];
    protected int b[];
    protected double tickValues[];
    protected boolean logscale;
    protected boolean inverse;
    protected String paletteName;
    protected boolean stepped;
    protected static final double log10 = Math.log(10D);

}
