// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryMarker.java

package org.jfree.chart.plot;

import java.awt.*;
import java.io.Serializable;
import org.jfree.chart.event.MarkerChangeEvent;
import org.jfree.ui.LengthAdjustmentType;

// Referenced classes of package org.jfree.chart.plot:
//            Marker

public class CategoryMarker extends Marker
    implements Cloneable, Serializable
{

    public CategoryMarker(Comparable key)
    {
        this(key, ((Paint) (Color.gray)), ((Stroke) (new BasicStroke(1.0F))));
    }

    public CategoryMarker(Comparable key, Paint paint, Stroke stroke)
    {
        this(key, paint, stroke, paint, stroke, 1.0F);
    }

    public CategoryMarker(Comparable key, Paint paint, Stroke stroke, Paint outlinePaint, Stroke outlineStroke, float alpha)
    {
        super(paint, stroke, outlinePaint, outlineStroke, alpha);
        drawAsLine = false;
        this.key = key;
        setLabelOffsetType(LengthAdjustmentType.EXPAND);
    }

    public Comparable getKey()
    {
        return key;
    }

    public void setKey(Comparable key)
    {
        if(key == null)
        {
            throw new IllegalArgumentException("Null 'key' argument.");
        } else
        {
            this.key = key;
            notifyListeners(new MarkerChangeEvent(this));
            return;
        }
    }

    public boolean getDrawAsLine()
    {
        return drawAsLine;
    }

    public void setDrawAsLine(boolean drawAsLine)
    {
        this.drawAsLine = drawAsLine;
        notifyListeners(new MarkerChangeEvent(this));
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(!(obj instanceof CategoryMarker))
            return false;
        if(!super.equals(obj))
            return false;
        CategoryMarker that = (CategoryMarker)obj;
        if(!key.equals(that.key))
            return false;
        return drawAsLine == that.drawAsLine;
    }

    private Comparable key;
    private boolean drawAsLine;
}
