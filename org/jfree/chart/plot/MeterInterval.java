// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MeterInterval.java

package org.jfree.chart.plot;

import java.awt.*;
import java.io.*;
import org.jfree.data.Range;
import org.jfree.io.SerialUtilities;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PaintUtilities;

public class MeterInterval
    implements Serializable
{

    public MeterInterval(String label, Range range)
    {
        this(label, range, ((Paint) (Color.yellow)), ((Stroke) (new BasicStroke(2.0F))), null);
    }

    public MeterInterval(String label, Range range, Paint outlinePaint, Stroke outlineStroke, Paint backgroundPaint)
    {
        if(label == null)
            throw new IllegalArgumentException("Null 'label' argument.");
        if(range == null)
        {
            throw new IllegalArgumentException("Null 'range' argument.");
        } else
        {
            this.label = label;
            this.range = range;
            this.outlinePaint = outlinePaint;
            this.outlineStroke = outlineStroke;
            this.backgroundPaint = backgroundPaint;
            return;
        }
    }

    public String getLabel()
    {
        return label;
    }

    public Range getRange()
    {
        return range;
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public Paint getOutlinePaint()
    {
        return outlinePaint;
    }

    public Stroke getOutlineStroke()
    {
        return outlineStroke;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MeterInterval))
            return false;
        MeterInterval that = (MeterInterval)obj;
        if(!label.equals(that.label))
            return false;
        if(!range.equals(that.range))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if(!ObjectUtilities.equal(outlineStroke, that.outlineStroke))
            return false;
        return PaintUtilities.equal(backgroundPaint, that.backgroundPaint);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writeStroke(outlineStroke, stream);
        SerialUtilities.writePaint(backgroundPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        outlinePaint = SerialUtilities.readPaint(stream);
        outlineStroke = SerialUtilities.readStroke(stream);
        backgroundPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x153f24199509cec1L;
    private String label;
    private Range range;
    private transient Paint outlinePaint;
    private transient Stroke outlineStroke;
    private transient Paint backgroundPaint;
}
