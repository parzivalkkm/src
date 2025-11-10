// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ItemLabelPosition.java

package org.jfree.chart.labels;

import java.io.Serializable;
import org.jfree.ui.TextAnchor;

// Referenced classes of package org.jfree.chart.labels:
//            ItemLabelAnchor

public class ItemLabelPosition
    implements Serializable
{

    public ItemLabelPosition()
    {
        this(ItemLabelAnchor.OUTSIDE12, TextAnchor.BOTTOM_CENTER, TextAnchor.CENTER, 0.0D);
    }

    public ItemLabelPosition(ItemLabelAnchor itemLabelAnchor, TextAnchor textAnchor)
    {
        this(itemLabelAnchor, textAnchor, TextAnchor.CENTER, 0.0D);
    }

    public ItemLabelPosition(ItemLabelAnchor itemLabelAnchor, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        if(itemLabelAnchor == null)
            throw new IllegalArgumentException("Null 'itemLabelAnchor' argument.");
        if(textAnchor == null)
            throw new IllegalArgumentException("Null 'textAnchor' argument.");
        if(rotationAnchor == null)
        {
            throw new IllegalArgumentException("Null 'rotationAnchor' argument.");
        } else
        {
            this.itemLabelAnchor = itemLabelAnchor;
            this.textAnchor = textAnchor;
            this.rotationAnchor = rotationAnchor;
            this.angle = angle;
            return;
        }
    }

    public ItemLabelAnchor getItemLabelAnchor()
    {
        return itemLabelAnchor;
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
        if(obj == this)
            return true;
        if(!(obj instanceof ItemLabelPosition))
            return false;
        ItemLabelPosition that = (ItemLabelPosition)obj;
        if(!itemLabelAnchor.equals(that.itemLabelAnchor))
            return false;
        if(!textAnchor.equals(that.textAnchor))
            return false;
        if(!rotationAnchor.equals(that.rotationAnchor))
            return false;
        return angle == that.angle;
    }

    private static final long serialVersionUID = 0x511effced3e82403L;
    private ItemLabelAnchor itemLabelAnchor;
    private TextAnchor textAnchor;
    private TextAnchor rotationAnchor;
    private double angle;
}
