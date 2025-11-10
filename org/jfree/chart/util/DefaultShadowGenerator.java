// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultShadowGenerator.java

package org.jfree.chart.util;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.*;
import java.io.Serializable;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.chart.util:
//            ShadowGenerator

public class DefaultShadowGenerator
    implements ShadowGenerator, Serializable
{

    public DefaultShadowGenerator()
    {
        this(5, Color.black, 0.5F, 5, -0.78539816339744828D);
    }

    public DefaultShadowGenerator(int size, Color color, float opacity, int distance, double angle)
    {
        if(color == null)
        {
            throw new IllegalArgumentException("Null 'color' argument.");
        } else
        {
            shadowSize = size;
            shadowColor = color;
            shadowOpacity = opacity;
            this.distance = distance;
            this.angle = angle;
            return;
        }
    }

    public int getShadowSize()
    {
        return shadowSize;
    }

    public Color getShadowColor()
    {
        return shadowColor;
    }

    public float getShadowOpacity()
    {
        return shadowOpacity;
    }

    public int getDistance()
    {
        return distance;
    }

    public double getAngle()
    {
        return angle;
    }

    public int calculateOffsetX()
    {
        return (int)(Math.cos(angle) * (double)distance) - shadowSize;
    }

    public int calculateOffsetY()
    {
        return -(int)(Math.sin(angle) * (double)distance) - shadowSize;
    }

    public BufferedImage createDropShadow(BufferedImage source)
    {
        BufferedImage subject = new BufferedImage(source.getWidth() + shadowSize * 2, source.getHeight() + shadowSize * 2, 2);
        Graphics2D g2 = subject.createGraphics();
        g2.drawImage(source, null, shadowSize, shadowSize);
        g2.dispose();
        applyShadow(subject);
        return subject;
    }

    protected void applyShadow(BufferedImage image)
    {
        int dstWidth = image.getWidth();
        int dstHeight = image.getHeight();
        int left = shadowSize - 1 >> 1;
        int right = shadowSize - left;
        int xStart = left;
        int xStop = dstWidth - right;
        int yStart = left;
        int yStop = dstHeight - right;
        int shadowRgb = shadowColor.getRGB() & 0xffffff;
        int aHistory[] = new int[shadowSize];
        int historyIdx = 0;
        int dataBuffer[] = ((DataBufferInt)image.getRaster().getDataBuffer()).getData();
        int lastPixelOffset = right * dstWidth;
        float sumDivider = shadowOpacity / (float)shadowSize;
        int y = 0;
        for(int bufferOffset = 0; y < dstHeight; bufferOffset = ++y * dstWidth)
        {
            int aSum = 0;
            historyIdx = 0;
            for(int x = 0; x < shadowSize;)
            {
                int a = dataBuffer[bufferOffset] >>> 24;
                aHistory[x] = a;
                aSum += a;
                x++;
                bufferOffset++;
            }

            bufferOffset -= right;
            for(int x = xStart; x < xStop;)
            {
                int a = (int)((float)aSum * sumDivider);
                dataBuffer[bufferOffset] = a << 24 | shadowRgb;
                aSum -= aHistory[historyIdx];
                a = dataBuffer[bufferOffset + right] >>> 24;
                aHistory[historyIdx] = a;
                aSum += a;
                if(++historyIdx >= shadowSize)
                    historyIdx -= shadowSize;
                x++;
                bufferOffset++;
            }

        }

        int x = 0;
        for(int bufferOffset = 0; x < dstWidth; bufferOffset = ++x)
        {
            int aSum = 0;
            historyIdx = 0;
            for(int y = 0; y < shadowSize;)
            {
                int a = dataBuffer[bufferOffset] >>> 24;
                aHistory[y] = a;
                aSum += a;
                y++;
                bufferOffset += dstWidth;
            }

            bufferOffset -= lastPixelOffset;
            for(int y = yStart; y < yStop;)
            {
                int a = (int)((float)aSum * sumDivider);
                dataBuffer[bufferOffset] = a << 24 | shadowRgb;
                aSum -= aHistory[historyIdx];
                a = dataBuffer[bufferOffset + lastPixelOffset] >>> 24;
                aHistory[historyIdx] = a;
                aSum += a;
                if(++historyIdx >= shadowSize)
                    historyIdx -= shadowSize;
                y++;
                bufferOffset += dstWidth;
            }

        }

    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultShadowGenerator))
            return false;
        DefaultShadowGenerator that = (DefaultShadowGenerator)obj;
        if(shadowSize != that.shadowSize)
            return false;
        if(!shadowColor.equals(that.shadowColor))
            return false;
        if(shadowOpacity != that.shadowOpacity)
            return false;
        if(distance != that.distance)
            return false;
        return angle == that.angle;
    }

    public int hashCode()
    {
        int hash = HashUtilities.hashCode(17, shadowSize);
        hash = HashUtilities.hashCode(hash, shadowColor);
        hash = HashUtilities.hashCode(hash, shadowOpacity);
        hash = HashUtilities.hashCode(hash, distance);
        hash = HashUtilities.hashCode(hash, angle);
        return hash;
    }

    private static final long serialVersionUID = 0x25ed8b757bfd37d0L;
    private int shadowSize;
    private Color shadowColor;
    private float shadowOpacity;
    private double angle;
    private int distance;
}
