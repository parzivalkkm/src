// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupPaintScale.java

package org.jfree.chart.renderer;

import java.awt.Color;
import java.awt.Paint;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer:
//            PaintScale

public class LookupPaintScale
    implements PaintScale, PublicCloneable, Serializable
{
    static class PaintItem
        implements Comparable, Serializable
    {

        public int compareTo(Object obj)
        {
            PaintItem that = (PaintItem)obj;
            double d1 = value;
            double d2 = that.value;
            if(d1 > d2)
                return 1;
            return d1 >= d2 ? 0 : -1;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof PaintItem))
                return false;
            PaintItem that = (PaintItem)obj;
            if(value != that.value)
                return false;
            return PaintUtilities.equal(paint, that.paint);
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            SerialUtilities.writePaint(paint, stream);
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            paint = SerialUtilities.readPaint(stream);
        }

        static final long serialVersionUID = 0x9b3109028709862L;
        double value;
        transient Paint paint;

        public PaintItem(double value, Paint paint)
        {
            this.value = value;
            this.paint = paint;
        }
    }


    public LookupPaintScale()
    {
        this(0.0D, 1.0D, ((Paint) (Color.lightGray)));
    }

    public LookupPaintScale(double lowerBound, double upperBound, Paint defaultPaint)
    {
        if(lowerBound >= upperBound)
            throw new IllegalArgumentException("Requires lowerBound < upperBound.");
        if(defaultPaint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
            this.defaultPaint = defaultPaint;
            lookupTable = new ArrayList();
            return;
        }
    }

    public Paint getDefaultPaint()
    {
        return defaultPaint;
    }

    public double getLowerBound()
    {
        return lowerBound;
    }

    public double getUpperBound()
    {
        return upperBound;
    }

    /**
     * @deprecated Method add is deprecated
     */

    public void add(Number value, Paint paint)
    {
        add(value.doubleValue(), paint);
    }

    public void add(double value, Paint paint)
    {
        PaintItem item = new PaintItem(value, paint);
        int index = Collections.binarySearch(lookupTable, item);
        if(index >= 0)
            lookupTable.set(index, item);
        else
            lookupTable.add(-(index + 1), item);
    }

    public Paint getPaint(double value)
    {
        if(value < lowerBound)
            return defaultPaint;
        if(value > upperBound)
            return defaultPaint;
        int count = lookupTable.size();
        if(count == 0)
            return defaultPaint;
        PaintItem item = (PaintItem)lookupTable.get(0);
        if(value < item.value)
            return defaultPaint;
        int low = 0;
        int high;
        for(high = lookupTable.size() - 1; high - low > 1;)
        {
            int current = (low + high) / 2;
            item = (PaintItem)lookupTable.get(current);
            if(value >= item.value)
                low = current;
            else
                high = current;
        }

        if(high > low)
        {
            item = (PaintItem)lookupTable.get(high);
            if(value < item.value)
                item = (PaintItem)lookupTable.get(low);
        }
        return item == null ? defaultPaint : item.paint;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LookupPaintScale))
            return false;
        LookupPaintScale that = (LookupPaintScale)obj;
        if(lowerBound != that.lowerBound)
            return false;
        if(upperBound != that.upperBound)
            return false;
        if(!PaintUtilities.equal(defaultPaint, that.defaultPaint))
            return false;
        return lookupTable.equals(that.lookupTable);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        LookupPaintScale clone = (LookupPaintScale)super.clone();
        clone.lookupTable = new ArrayList(lookupTable);
        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(defaultPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        defaultPaint = SerialUtilities.readPaint(stream);
    }

    static final long serialVersionUID = 0xb749f7c9986dcb2aL;
    private double lowerBound;
    private double upperBound;
    private transient Paint defaultPaint;
    private java.util.List lookupTable;
}
