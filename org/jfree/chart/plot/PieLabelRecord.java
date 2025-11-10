// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieLabelRecord.java

package org.jfree.chart.plot;

import java.io.Serializable;
import org.jfree.text.TextBox;

public class PieLabelRecord
    implements Comparable, Serializable
{

    public PieLabelRecord(Comparable key, double angle, double baseY, TextBox label, double labelHeight, double gap, double linkPercent)
    {
        this.key = key;
        this.angle = angle;
        this.baseY = baseY;
        allocatedY = baseY;
        this.label = label;
        this.labelHeight = labelHeight;
        this.gap = gap;
        this.linkPercent = linkPercent;
    }

    public double getBaseY()
    {
        return baseY;
    }

    public void setBaseY(double base)
    {
        baseY = base;
    }

    public double getLowerY()
    {
        return allocatedY - labelHeight / 2D;
    }

    public double getUpperY()
    {
        return allocatedY + labelHeight / 2D;
    }

    public double getAngle()
    {
        return angle;
    }

    public Comparable getKey()
    {
        return key;
    }

    public TextBox getLabel()
    {
        return label;
    }

    public double getLabelHeight()
    {
        return labelHeight;
    }

    public double getAllocatedY()
    {
        return allocatedY;
    }

    public void setAllocatedY(double y)
    {
        allocatedY = y;
    }

    public double getGap()
    {
        return gap;
    }

    public double getLinkPercent()
    {
        return linkPercent;
    }

    public int compareTo(Object obj)
    {
        int result = 0;
        if(obj instanceof PieLabelRecord)
        {
            PieLabelRecord plr = (PieLabelRecord)obj;
            if(baseY < plr.baseY)
                result = -1;
            else
            if(baseY > plr.baseY)
                result = 1;
        }
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PieLabelRecord))
            return false;
        PieLabelRecord that = (PieLabelRecord)obj;
        if(!key.equals(that.key))
            return false;
        if(angle != that.angle)
            return false;
        if(gap != that.gap)
            return false;
        if(allocatedY != that.allocatedY)
            return false;
        if(baseY != that.baseY)
            return false;
        if(labelHeight != that.labelHeight)
            return false;
        if(linkPercent != that.linkPercent)
            return false;
        return label.equals(that.label);
    }

    public String toString()
    {
        return baseY + ", " + key.toString();
    }

    private Comparable key;
    private double angle;
    private double baseY;
    private double allocatedY;
    private TextBox label;
    private double labelHeight;
    private double gap;
    private double linkPercent;
}
