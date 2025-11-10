// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardDialScale.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.ui.TextAnchor;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialScale, DialPlot

public class StandardDialScale extends AbstractDialLayer
    implements DialScale, Cloneable, PublicCloneable, Serializable
{

    public StandardDialScale()
    {
        this(0.0D, 100D, 175D, -170D, 10D, 4);
    }

    public StandardDialScale(double lowerBound, double upperBound, double startAngle, double extent, double majorTickIncrement, int minorTickCount)
    {
        if(majorTickIncrement <= 0.0D)
        {
            throw new IllegalArgumentException("Requires 'majorTickIncrement' > 0.");
        } else
        {
            this.startAngle = startAngle;
            this.extent = extent;
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
            tickRadius = 0.69999999999999996D;
            tickLabelsVisible = true;
            tickLabelFormatter = new DecimalFormat("0.0");
            firstTickLabelVisible = true;
            tickLabelFont = new Font("Dialog", 1, 16);
            tickLabelPaint = Color.blue;
            tickLabelOffset = 0.10000000000000001D;
            this.majorTickIncrement = majorTickIncrement;
            majorTickLength = 0.040000000000000001D;
            majorTickPaint = Color.black;
            majorTickStroke = new BasicStroke(3F);
            this.minorTickCount = minorTickCount;
            minorTickLength = 0.02D;
            minorTickPaint = Color.black;
            minorTickStroke = new BasicStroke(1.0F);
            return;
        }
    }

    public double getLowerBound()
    {
        return lowerBound;
    }

    public void setLowerBound(double lower)
    {
        lowerBound = lower;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getUpperBound()
    {
        return upperBound;
    }

    public void setUpperBound(double upper)
    {
        upperBound = upper;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getStartAngle()
    {
        return startAngle;
    }

    public void setStartAngle(double angle)
    {
        startAngle = angle;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getExtent()
    {
        return extent;
    }

    public void setExtent(double extent)
    {
        this.extent = extent;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getTickRadius()
    {
        return tickRadius;
    }

    public void setTickRadius(double radius)
    {
        if(radius <= 0.0D)
        {
            throw new IllegalArgumentException("The 'radius' must be positive.");
        } else
        {
            tickRadius = radius;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public double getMajorTickIncrement()
    {
        return majorTickIncrement;
    }

    public void setMajorTickIncrement(double increment)
    {
        if(increment <= 0.0D)
        {
            throw new IllegalArgumentException("The 'increment' must be positive.");
        } else
        {
            majorTickIncrement = increment;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public double getMajorTickLength()
    {
        return majorTickLength;
    }

    public void setMajorTickLength(double length)
    {
        if(length < 0.0D)
        {
            throw new IllegalArgumentException("Negative 'length' argument.");
        } else
        {
            majorTickLength = length;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getMajorTickPaint()
    {
        return majorTickPaint;
    }

    public void setMajorTickPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            majorTickPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Stroke getMajorTickStroke()
    {
        return majorTickStroke;
    }

    public void setMajorTickStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            majorTickStroke = stroke;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public int getMinorTickCount()
    {
        return minorTickCount;
    }

    public void setMinorTickCount(int count)
    {
        if(count < 0)
        {
            throw new IllegalArgumentException("The 'count' cannot be negative.");
        } else
        {
            minorTickCount = count;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public double getMinorTickLength()
    {
        return minorTickLength;
    }

    public void setMinorTickLength(double length)
    {
        if(length < 0.0D)
        {
            throw new IllegalArgumentException("Negative 'length' argument.");
        } else
        {
            minorTickLength = length;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getMinorTickPaint()
    {
        return minorTickPaint;
    }

    public void setMinorTickPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            minorTickPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Stroke getMinorTickStroke()
    {
        return minorTickStroke;
    }

    public void setMinorTickStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            minorTickStroke = stroke;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public double getTickLabelOffset()
    {
        return tickLabelOffset;
    }

    public void setTickLabelOffset(double offset)
    {
        tickLabelOffset = offset;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public Font getTickLabelFont()
    {
        return tickLabelFont;
    }

    public void setTickLabelFont(Font font)
    {
        if(font == null)
        {
            throw new IllegalArgumentException("Null 'font' argument.");
        } else
        {
            tickLabelFont = font;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getTickLabelPaint()
    {
        return tickLabelPaint;
    }

    public void setTickLabelPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            tickLabelPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public boolean getTickLabelsVisible()
    {
        return tickLabelsVisible;
    }

    public void setTickLabelsVisible(boolean visible)
    {
        tickLabelsVisible = visible;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public NumberFormat getTickLabelFormatter()
    {
        return tickLabelFormatter;
    }

    public void setTickLabelFormatter(NumberFormat formatter)
    {
        if(formatter == null)
        {
            throw new IllegalArgumentException("Null 'formatter' argument.");
        } else
        {
            tickLabelFormatter = formatter;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public boolean getFirstTickLabelVisible()
    {
        return firstTickLabelVisible;
    }

    public void setFirstTickLabelVisible(boolean visible)
    {
        firstTickLabelVisible = visible;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public boolean isClippedToWindow()
    {
        return true;
    }

    public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
    {
        Rectangle2D arcRect = DialPlot.rectangleByRadius(frame, tickRadius, tickRadius);
        Rectangle2D arcRectMajor = DialPlot.rectangleByRadius(frame, tickRadius - majorTickLength, tickRadius - majorTickLength);
        Rectangle2D arcRectMinor = arcRect;
        if(minorTickCount > 0 && minorTickLength > 0.0D)
            arcRectMinor = DialPlot.rectangleByRadius(frame, tickRadius - minorTickLength, tickRadius - minorTickLength);
        Rectangle2D arcRectForLabels = DialPlot.rectangleByRadius(frame, tickRadius - tickLabelOffset, tickRadius - tickLabelOffset);
        boolean firstLabel = true;
        Arc2D arc = new java.awt.geom.Arc2D.Double();
        Line2D workingLine = new java.awt.geom.Line2D.Double();
label0:
        for(double v = lowerBound; v <= upperBound; v += majorTickIncrement)
        {
            arc.setArc(arcRect, startAngle, valueToAngle(v) - startAngle, 0);
            Point2D pt0 = arc.getEndPoint();
            arc.setArc(arcRectMajor, startAngle, valueToAngle(v) - startAngle, 0);
            Point2D pt1 = arc.getEndPoint();
            g2.setPaint(majorTickPaint);
            g2.setStroke(majorTickStroke);
            workingLine.setLine(pt0, pt1);
            g2.draw(workingLine);
            arc.setArc(arcRectForLabels, startAngle, valueToAngle(v) - startAngle, 0);
            Point2D pt2 = arc.getEndPoint();
            if(tickLabelsVisible && (!firstLabel || firstTickLabelVisible))
            {
                g2.setFont(tickLabelFont);
                g2.setPaint(tickLabelPaint);
                TextUtilities.drawAlignedString(tickLabelFormatter.format(v), g2, (float)pt2.getX(), (float)pt2.getY(), TextAnchor.CENTER);
            }
            firstLabel = false;
            if(minorTickCount <= 0 || minorTickLength <= 0.0D)
                continue;
            double minorTickIncrement = majorTickIncrement / (double)(minorTickCount + 1);
            int i = 0;
            do
            {
                if(i >= minorTickCount)
                    continue label0;
                double vv = v + (double)(i + 1) * minorTickIncrement;
                if(vv >= upperBound)
                    continue label0;
                double angle = valueToAngle(vv);
                arc.setArc(arcRect, startAngle, angle - startAngle, 0);
                pt0 = arc.getEndPoint();
                arc.setArc(arcRectMinor, startAngle, angle - startAngle, 0);
                Point2D pt3 = arc.getEndPoint();
                g2.setStroke(minorTickStroke);
                g2.setPaint(minorTickPaint);
                workingLine.setLine(pt0, pt3);
                g2.draw(workingLine);
                i++;
            } while(true);
        }

    }

    public double valueToAngle(double value)
    {
        double range = upperBound - lowerBound;
        double unit = extent / range;
        return startAngle + unit * (value - lowerBound);
    }

    public double angleToValue(double angle)
    {
        return (0.0D / 0.0D);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardDialScale))
            return false;
        StandardDialScale that = (StandardDialScale)obj;
        if(lowerBound != that.lowerBound)
            return false;
        if(upperBound != that.upperBound)
            return false;
        if(startAngle != that.startAngle)
            return false;
        if(extent != that.extent)
            return false;
        if(tickRadius != that.tickRadius)
            return false;
        if(majorTickIncrement != that.majorTickIncrement)
            return false;
        if(majorTickLength != that.majorTickLength)
            return false;
        if(!PaintUtilities.equal(majorTickPaint, that.majorTickPaint))
            return false;
        if(!majorTickStroke.equals(that.majorTickStroke))
            return false;
        if(minorTickCount != that.minorTickCount)
            return false;
        if(minorTickLength != that.minorTickLength)
            return false;
        if(!PaintUtilities.equal(minorTickPaint, that.minorTickPaint))
            return false;
        if(!minorTickStroke.equals(that.minorTickStroke))
            return false;
        if(tickLabelsVisible != that.tickLabelsVisible)
            return false;
        if(tickLabelOffset != that.tickLabelOffset)
            return false;
        if(!tickLabelFont.equals(that.tickLabelFont))
            return false;
        if(!PaintUtilities.equal(tickLabelPaint, that.tickLabelPaint))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        long temp = java.lang.Double.doubleToLongBits(lowerBound);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(upperBound);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(startAngle);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(extent);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(tickRadius);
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
        SerialUtilities.writePaint(majorTickPaint, stream);
        SerialUtilities.writeStroke(majorTickStroke, stream);
        SerialUtilities.writePaint(minorTickPaint, stream);
        SerialUtilities.writeStroke(minorTickStroke, stream);
        SerialUtilities.writePaint(tickLabelPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        majorTickPaint = SerialUtilities.readPaint(stream);
        majorTickStroke = SerialUtilities.readStroke(stream);
        minorTickPaint = SerialUtilities.readPaint(stream);
        minorTickStroke = SerialUtilities.readStroke(stream);
        tickLabelPaint = SerialUtilities.readPaint(stream);
    }

    static final long serialVersionUID = 0x33909f1ab6d32e34L;
    private double lowerBound;
    private double upperBound;
    private double startAngle;
    private double extent;
    private double tickRadius;
    private double majorTickIncrement;
    private double majorTickLength;
    private transient Paint majorTickPaint;
    private transient Stroke majorTickStroke;
    private int minorTickCount;
    private double minorTickLength;
    private transient Paint minorTickPaint;
    private transient Stroke minorTickStroke;
    private double tickLabelOffset;
    private Font tickLabelFont;
    private boolean tickLabelsVisible;
    private NumberFormat tickLabelFormatter;
    private boolean firstTickLabelVisible;
    private transient Paint tickLabelPaint;
}
