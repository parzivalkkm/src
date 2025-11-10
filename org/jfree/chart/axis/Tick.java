// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tick.java

package org.jfree.chart.axis;

import java.io.Serializable;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;

public abstract class Tick
    implements Serializable, Cloneable
{

    public Tick(String text, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        if(textAnchor == null)
            throw new IllegalArgumentException("Null 'textAnchor' argument.");
        if(rotationAnchor == null)
        {
            throw new IllegalArgumentException("Null 'rotationAnchor' argument.");
        } else
        {
            this.text = text;
            this.textAnchor = textAnchor;
            this.rotationAnchor = rotationAnchor;
            this.angle = angle;
            return;
        }
    }

    public String getText()
    {
        return text;
    }

    public TextAnchor getTextAnchor()
    {
        return textAnchor;
    }

    public TextAnchor getRotationAnchor()
    {
        return rotationAnchor;
    }

    public double getAngle()
    {
        return angle;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj instanceof Tick)
        {
            Tick t = (Tick)obj;
            if(!ObjectUtilities.equal(text, t.text))
                return false;
            if(!ObjectUtilities.equal(textAnchor, t.textAnchor))
                return false;
            if(!ObjectUtilities.equal(rotationAnchor, t.rotationAnchor))
                return false;
            return angle == t.angle;
        } else
        {
            return false;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        Tick clone = (Tick)super.clone();
        return clone;
    }

    public String toString()
    {
        return text;
    }

    private static final long serialVersionUID = 0x5c8a50344f584fcdL;
    private String text;
    private TextAnchor textAnchor;
    private TextAnchor rotationAnchor;
    private double angle;
}
