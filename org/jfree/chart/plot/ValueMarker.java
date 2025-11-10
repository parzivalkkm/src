// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueMarker.java

package org.jfree.chart.plot;

import java.awt.Paint;
import java.awt.Stroke;
import org.jfree.chart.event.MarkerChangeEvent;

// Referenced classes of package org.jfree.chart.plot:
//            Marker

public class ValueMarker extends Marker
{

    public ValueMarker(double value)
    {
        this.value = value;
    }

    public ValueMarker(double value, Paint paint, Stroke stroke)
    {
        this(value, paint, stroke, paint, stroke, 1.0F);
    }

    public ValueMarker(double value, Paint paint, Stroke stroke, Paint outlinePaint, Stroke outlineStroke, float alpha)
    {
        super(paint, stroke, outlinePaint, outlineStroke, alpha);
        this.value = value;
    }

    public double getValue()
    {
        return value;
    }

    public void setValue(double value)
    {
        this.value = value;
        notifyListeners(new MarkerChangeEvent(this));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof ValueMarker))
            return false;
        ValueMarker that = (ValueMarker)obj;
        return value == that.value;
    }

    private double value;
}
