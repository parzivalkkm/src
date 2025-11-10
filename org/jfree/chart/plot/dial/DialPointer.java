// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialPointer.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot, 
//            DialScale

public abstract class DialPointer extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{
    public static class Pointer extends DialPointer
    {

        public double getWidthRadius()
        {
            return widthRadius;
        }

        public void setWidthRadius(double radius)
        {
            widthRadius = radius;
            notifyListeners(new DialLayerChangeEvent(this));
        }

        public Paint getFillPaint()
        {
            return fillPaint;
        }

        public void setFillPaint(Paint paint)
        {
            if(paint == null)
            {
                throw new IllegalArgumentException("Null 'paint' argument.");
            } else
            {
                fillPaint = paint;
                notifyListeners(new DialLayerChangeEvent(this));
                return;
            }
        }

        public Paint getOutlinePaint()
        {
            return outlinePaint;
        }

        public void setOutlinePaint(Paint paint)
        {
            if(paint == null)
            {
                throw new IllegalArgumentException("Null 'paint' argument.");
            } else
            {
                outlinePaint = paint;
                notifyListeners(new DialLayerChangeEvent(this));
                return;
            }
        }

        public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
        {
            g2.setPaint(Color.blue);
            g2.setStroke(new BasicStroke(1.0F));
            Rectangle2D lengthRect = DialPlot.rectangleByRadius(frame, radius, radius);
            Rectangle2D widthRect = DialPlot.rectangleByRadius(frame, widthRadius, widthRadius);
            double value = plot.getValue(datasetIndex);
            DialScale scale = plot.getScaleForDataset(datasetIndex);
            double angle = scale.valueToAngle(value);
            Arc2D arc1 = new java.awt.geom.Arc2D.Double(lengthRect, angle, 0.0D, 0);
            Point2D pt1 = arc1.getEndPoint();
            Arc2D arc2 = new java.awt.geom.Arc2D.Double(widthRect, angle - 90D, 180D, 0);
            Point2D pt2 = arc2.getStartPoint();
            Point2D pt3 = arc2.getEndPoint();
            Arc2D arc3 = new java.awt.geom.Arc2D.Double(widthRect, angle - 180D, 0.0D, 0);
            Point2D pt4 = arc3.getStartPoint();
            GeneralPath gp = new GeneralPath();
            gp.moveTo((float)pt1.getX(), (float)pt1.getY());
            gp.lineTo((float)pt2.getX(), (float)pt2.getY());
            gp.lineTo((float)pt4.getX(), (float)pt4.getY());
            gp.lineTo((float)pt3.getX(), (float)pt3.getY());
            gp.closePath();
            g2.setPaint(fillPaint);
            g2.fill(gp);
            g2.setPaint(outlinePaint);
            Line2D line = new java.awt.geom.Line2D.Double(frame.getCenterX(), frame.getCenterY(), pt1.getX(), pt1.getY());
            g2.draw(line);
            line.setLine(pt2, pt3);
            g2.draw(line);
            line.setLine(pt3, pt1);
            g2.draw(line);
            line.setLine(pt2, pt1);
            g2.draw(line);
            line.setLine(pt2, pt4);
            g2.draw(line);
            line.setLine(pt3, pt4);
            g2.draw(line);
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof Pointer))
                return false;
            Pointer that = (Pointer)obj;
            if(widthRadius != that.widthRadius)
                return false;
            if(!PaintUtilities.equal(fillPaint, that.fillPaint))
                return false;
            if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
                return false;
            else
                return equals(obj);
        }

        public int hashCode()
        {
            int result = hashCode();
            result = HashUtilities.hashCode(result, widthRadius);
            result = HashUtilities.hashCode(result, fillPaint);
            result = HashUtilities.hashCode(result, outlinePaint);
            return result;
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            SerialUtilities.writePaint(fillPaint, stream);
            SerialUtilities.writePaint(outlinePaint, stream);
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            fillPaint = SerialUtilities.readPaint(stream);
            outlinePaint = SerialUtilities.readPaint(stream);
        }

        static final long serialVersionUID = 0xc5fbe1636b6b2800L;
        private double widthRadius;
        private transient Paint fillPaint;
        private transient Paint outlinePaint;

        public Pointer()
        {
            this(0);
        }

        public Pointer(int datasetIndex)
        {
            super(datasetIndex);
            widthRadius = 0.050000000000000003D;
            fillPaint = Color.gray;
            outlinePaint = Color.black;
        }
    }

    public static class Pin extends DialPointer
    {

        public Paint getPaint()
        {
            return paint;
        }

        public void setPaint(Paint paint)
        {
            if(paint == null)
            {
                throw new IllegalArgumentException("Null 'paint' argument.");
            } else
            {
                this.paint = paint;
                notifyListeners(new DialLayerChangeEvent(this));
                return;
            }
        }

        public Stroke getStroke()
        {
            return stroke;
        }

        public void setStroke(Stroke stroke)
        {
            if(stroke == null)
            {
                throw new IllegalArgumentException("Null 'stroke' argument.");
            } else
            {
                this.stroke = stroke;
                notifyListeners(new DialLayerChangeEvent(this));
                return;
            }
        }

        public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
        {
            g2.setPaint(paint);
            g2.setStroke(stroke);
            Rectangle2D arcRect = DialPlot.rectangleByRadius(frame, radius, radius);
            double value = plot.getValue(datasetIndex);
            DialScale scale = plot.getScaleForDataset(datasetIndex);
            double angle = scale.valueToAngle(value);
            Arc2D arc = new java.awt.geom.Arc2D.Double(arcRect, angle, 0.0D, 0);
            Point2D pt = arc.getEndPoint();
            Line2D line = new java.awt.geom.Line2D.Double(frame.getCenterX(), frame.getCenterY(), pt.getX(), pt.getY());
            g2.draw(line);
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof Pin))
                return false;
            Pin that = (Pin)obj;
            if(!PaintUtilities.equal(paint, that.paint))
                return false;
            if(!stroke.equals(that.stroke))
                return false;
            else
                return equals(obj);
        }

        public int hashCode()
        {
            int result = hashCode();
            result = HashUtilities.hashCode(result, paint);
            result = HashUtilities.hashCode(result, stroke);
            return result;
        }

        private void writeObject(ObjectOutputStream stream)
            throws IOException
        {
            stream.defaultWriteObject();
            SerialUtilities.writePaint(paint, stream);
            SerialUtilities.writeStroke(stroke, stream);
        }

        private void readObject(ObjectInputStream stream)
            throws IOException, ClassNotFoundException
        {
            stream.defaultReadObject();
            paint = SerialUtilities.readPaint(stream);
            stroke = SerialUtilities.readStroke(stream);
        }

        static final long serialVersionUID = 0x8aca46a2fb268deaL;
        private transient Paint paint;
        private transient Stroke stroke;

        public Pin()
        {
            this(0);
        }

        public Pin(int datasetIndex)
        {
            super(datasetIndex);
            paint = Color.red;
            stroke = new BasicStroke(3F, 1, 2);
        }
    }


    protected DialPointer()
    {
        this(0);
    }

    protected DialPointer(int datasetIndex)
    {
        radius = 0.90000000000000002D;
        this.datasetIndex = datasetIndex;
    }

    public int getDatasetIndex()
    {
        return datasetIndex;
    }

    public void setDatasetIndex(int index)
    {
        datasetIndex = index;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        this.radius = radius;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public boolean isClippedToWindow()
    {
        return true;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DialPointer))
            return false;
        DialPointer that = (DialPointer)obj;
        if(datasetIndex != that.datasetIndex)
            return false;
        if(radius != that.radius)
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 23;
        result = HashUtilities.hashCode(result, radius);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    double radius;
    int datasetIndex;
}
