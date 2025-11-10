// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalMarker.java

package org.jfree.chart.plot;

import java.awt.*;
import java.io.Serializable;
import org.jfree.chart.event.MarkerChangeEvent;
import org.jfree.ui.GradientPaintTransformer;
import org.jfree.ui.LengthAdjustmentType;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.plot:
//            Marker

public class IntervalMarker extends Marker
    implements Cloneable, Serializable
{

    public IntervalMarker(double start, double end)
    {
        this(start, end, ((Paint) (Color.gray)), ((Stroke) (new BasicStroke(0.5F))), ((Paint) (Color.gray)), ((Stroke) (new BasicStroke(0.5F))), 0.8F);
    }

    public IntervalMarker(double start, double end, Paint paint)
    {
        this(start, end, paint, ((Stroke) (new BasicStroke(0.5F))), null, null, 0.8F);
    }

    public IntervalMarker(double start, double end, Paint paint, Stroke stroke, Paint outlinePaint, 
            Stroke outlineStroke, float alpha)
    {
        super(paint, stroke, outlinePaint, outlineStroke, alpha);
        startValue = start;
        endValue = end;
        gradientPaintTransformer = null;
        setLabelOffsetType(LengthAdjustmentType.CONTRACT);
    }

    public double getStartValue()
    {
        return startValue;
    }

    public void setStartValue(double value)
    {
        startValue = value;
        notifyListeners(new MarkerChangeEvent(this));
    }

    public double getEndValue()
    {
        return endValue;
    }

    public void setEndValue(double value)
    {
        endValue = value;
        notifyListeners(new MarkerChangeEvent(this));
    }

    public GradientPaintTransformer getGradientPaintTransformer()
    {
        return gradientPaintTransformer;
    }

    public void setGradientPaintTransformer(GradientPaintTransformer transformer)
    {
        gradientPaintTransformer = transformer;
        notifyListeners(new MarkerChangeEvent(this));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof IntervalMarker))
            return false;
        if(!super.equals(obj))
            return false;
        IntervalMarker that = (IntervalMarker)obj;
        if(startValue != that.startValue)
            return false;
        if(endValue != that.endValue)
            return false;
        return ObjectUtilities.equal(gradientPaintTransformer, that.gradientPaintTransformer);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xe78ae4c3a2684c74L;
    private double startValue;
    private double endValue;
    private GradientPaintTransformer gradientPaintTransformer;
}
