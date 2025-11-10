// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryPointerAnnotation.java

package org.jfree.chart.annotations;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.category.CategoryDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.annotations:
//            CategoryTextAnnotation

public class CategoryPointerAnnotation extends CategoryTextAnnotation
    implements Cloneable, PublicCloneable, Serializable
{

    public CategoryPointerAnnotation(String label, Comparable key, double value, double angle)
    {
        super(label, key, value);
        this.angle = angle;
        tipRadius = 10D;
        baseRadius = 30D;
        arrowLength = 5D;
        arrowWidth = 3D;
        labelOffset = 3D;
        arrowStroke = new BasicStroke(1.0F);
        arrowPaint = Color.black;
    }

    public double getAngle()
    {
        return angle;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
        fireAnnotationChanged();
    }

    public double getTipRadius()
    {
        return tipRadius;
    }

    public void setTipRadius(double radius)
    {
        tipRadius = radius;
        fireAnnotationChanged();
    }

    public double getBaseRadius()
    {
        return baseRadius;
    }

    public void setBaseRadius(double radius)
    {
        baseRadius = radius;
        fireAnnotationChanged();
    }

    public double getLabelOffset()
    {
        return labelOffset;
    }

    public void setLabelOffset(double offset)
    {
        labelOffset = offset;
        fireAnnotationChanged();
    }

    public double getArrowLength()
    {
        return arrowLength;
    }

    public void setArrowLength(double length)
    {
        arrowLength = length;
        fireAnnotationChanged();
    }

    public double getArrowWidth()
    {
        return arrowWidth;
    }

    public void setArrowWidth(double width)
    {
        arrowWidth = width;
        fireAnnotationChanged();
    }

    public Stroke getArrowStroke()
    {
        return arrowStroke;
    }

    public void setArrowStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' not permitted.");
        } else
        {
            arrowStroke = stroke;
            fireAnnotationChanged();
            return;
        }
    }

    public Paint getArrowPaint()
    {
        return arrowPaint;
    }

    public void setArrowPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            arrowPaint = paint;
            fireAnnotationChanged();
            return;
        }
    }

    public void draw(Graphics2D g2, CategoryPlot plot, Rectangle2D dataArea, CategoryAxis domainAxis, ValueAxis rangeAxis)
    {
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge domainEdge = Plot.resolveDomainAxisLocation(plot.getDomainAxisLocation(), orientation);
        org.jfree.ui.RectangleEdge rangeEdge = Plot.resolveRangeAxisLocation(plot.getRangeAxisLocation(), orientation);
        CategoryDataset dataset = plot.getDataset();
        int catIndex = dataset.getColumnIndex(getCategory());
        int catCount = dataset.getColumnCount();
        double j2DX = domainAxis.getCategoryMiddle(catIndex, catCount, dataArea, domainEdge);
        double j2DY = rangeAxis.valueToJava2D(getValue(), dataArea, rangeEdge);
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            double temp = j2DX;
            j2DX = j2DY;
            j2DY = temp;
        }
        double startX = j2DX + Math.cos(angle) * baseRadius;
        double startY = j2DY + Math.sin(angle) * baseRadius;
        double endX = j2DX + Math.cos(angle) * tipRadius;
        double endY = j2DY + Math.sin(angle) * tipRadius;
        double arrowBaseX = endX + Math.cos(angle) * arrowLength;
        double arrowBaseY = endY + Math.sin(angle) * arrowLength;
        double arrowLeftX = arrowBaseX + Math.cos(angle + 1.5707963267948966D) * arrowWidth;
        double arrowLeftY = arrowBaseY + Math.sin(angle + 1.5707963267948966D) * arrowWidth;
        double arrowRightX = arrowBaseX - Math.cos(angle + 1.5707963267948966D) * arrowWidth;
        double arrowRightY = arrowBaseY - Math.sin(angle + 1.5707963267948966D) * arrowWidth;
        GeneralPath arrow = new GeneralPath();
        arrow.moveTo((float)endX, (float)endY);
        arrow.lineTo((float)arrowLeftX, (float)arrowLeftY);
        arrow.lineTo((float)arrowRightX, (float)arrowRightY);
        arrow.closePath();
        g2.setStroke(arrowStroke);
        g2.setPaint(arrowPaint);
        Line2D line = new java.awt.geom.Line2D.Double(startX, startY, arrowBaseX, arrowBaseY);
        g2.draw(line);
        g2.fill(arrow);
        g2.setFont(getFont());
        g2.setPaint(getPaint());
        double labelX = j2DX + Math.cos(angle) * (baseRadius + labelOffset);
        double labelY = j2DY + Math.sin(angle) * (baseRadius + labelOffset);
        TextUtilities.drawAlignedString(getText(), g2, (float)labelX, (float)labelY, getTextAnchor());
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CategoryPointerAnnotation))
            return false;
        if(!super.equals(obj))
            return false;
        CategoryPointerAnnotation that = (CategoryPointerAnnotation)obj;
        if(angle != that.angle)
            return false;
        if(tipRadius != that.tipRadius)
            return false;
        if(baseRadius != that.baseRadius)
            return false;
        if(arrowLength != that.arrowLength)
            return false;
        if(arrowWidth != that.arrowWidth)
            return false;
        if(!arrowPaint.equals(that.arrowPaint))
            return false;
        if(!ObjectUtilities.equal(arrowStroke, that.arrowStroke))
            return false;
        return labelOffset == that.labelOffset;
    }

    public int hashCode()
    {
        int result = 193;
        long temp = java.lang.Double.doubleToLongBits(angle);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(tipRadius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(baseRadius);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(arrowLength);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(arrowWidth);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        result = 37 * result + HashUtilities.hashCodeForPaint(arrowPaint);
        result = 37 * result + arrowStroke.hashCode();
        temp = java.lang.Double.doubleToLongBits(labelOffset);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(arrowPaint, stream);
        SerialUtilities.writeStroke(arrowStroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        arrowPaint = SerialUtilities.readPaint(stream);
        arrowStroke = SerialUtilities.readStroke(stream);
    }

    private static final long serialVersionUID = 0xc80e700615efe009L;
    public static final double DEFAULT_TIP_RADIUS = 10D;
    public static final double DEFAULT_BASE_RADIUS = 30D;
    public static final double DEFAULT_LABEL_OFFSET = 3D;
    public static final double DEFAULT_ARROW_LENGTH = 5D;
    public static final double DEFAULT_ARROW_WIDTH = 3D;
    private double angle;
    private double tipRadius;
    private double baseRadius;
    private double arrowLength;
    private double arrowWidth;
    private transient Stroke arrowStroke;
    private transient Paint arrowPaint;
    private double labelOffset;
}
