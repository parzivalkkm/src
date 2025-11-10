// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaintScaleLegend.java

package org.jfree.chart.title;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.axis.*;
import org.jfree.chart.block.*;
import org.jfree.chart.event.*;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.PaintScale;
import org.jfree.data.Range;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.*;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.title:
//            Title

public class PaintScaleLegend extends Title
    implements AxisChangeListener, PublicCloneable
{

    public PaintScaleLegend(PaintScale scale, ValueAxis axis)
    {
        if(axis == null)
        {
            throw new IllegalArgumentException("Null 'axis' argument.");
        } else
        {
            this.scale = scale;
            this.axis = axis;
            this.axis.addChangeListener(this);
            axisLocation = AxisLocation.BOTTOM_OR_LEFT;
            axisOffset = 0.0D;
            this.axis.setRange(scale.getLowerBound(), scale.getUpperBound());
            stripWidth = 15D;
            stripOutlineVisible = true;
            stripOutlinePaint = Color.gray;
            stripOutlineStroke = new BasicStroke(0.5F);
            backgroundPaint = Color.white;
            subdivisions = 100;
            return;
        }
    }

    public PaintScale getScale()
    {
        return scale;
    }

    public void setScale(PaintScale scale)
    {
        if(scale == null)
        {
            throw new IllegalArgumentException("Null 'scale' argument.");
        } else
        {
            this.scale = scale;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public ValueAxis getAxis()
    {
        return axis;
    }

    public void setAxis(ValueAxis axis)
    {
        if(axis == null)
        {
            throw new IllegalArgumentException("Null 'axis' argument.");
        } else
        {
            this.axis.removeChangeListener(this);
            this.axis = axis;
            this.axis.addChangeListener(this);
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public AxisLocation getAxisLocation()
    {
        return axisLocation;
    }

    public void setAxisLocation(AxisLocation location)
    {
        if(location == null)
        {
            throw new IllegalArgumentException("Null 'location' argument.");
        } else
        {
            axisLocation = location;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public double getAxisOffset()
    {
        return axisOffset;
    }

    public void setAxisOffset(double offset)
    {
        axisOffset = offset;
        notifyListeners(new TitleChangeEvent(this));
    }

    public double getStripWidth()
    {
        return stripWidth;
    }

    public void setStripWidth(double width)
    {
        stripWidth = width;
        notifyListeners(new TitleChangeEvent(this));
    }

    public boolean isStripOutlineVisible()
    {
        return stripOutlineVisible;
    }

    public void setStripOutlineVisible(boolean visible)
    {
        stripOutlineVisible = visible;
        notifyListeners(new TitleChangeEvent(this));
    }

    public Paint getStripOutlinePaint()
    {
        return stripOutlinePaint;
    }

    public void setStripOutlinePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            stripOutlinePaint = paint;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public Stroke getStripOutlineStroke()
    {
        return stripOutlineStroke;
    }

    public void setStripOutlineStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            stripOutlineStroke = stroke;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        backgroundPaint = paint;
        notifyListeners(new TitleChangeEvent(this));
    }

    public int getSubdivisionCount()
    {
        return subdivisions;
    }

    public void setSubdivisionCount(int count)
    {
        if(count <= 0)
        {
            throw new IllegalArgumentException("Requires 'count' > 0.");
        } else
        {
            subdivisions = count;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public void axisChanged(AxisChangeEvent event)
    {
        if(axis == event.getAxis())
            notifyListeners(new TitleChangeEvent(this));
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        RectangleConstraint cc = toContentConstraint(constraint);
        LengthConstraintType w = cc.getWidthConstraintType();
        LengthConstraintType h = cc.getHeightConstraintType();
        Size2D contentSize = null;
        if(w == LengthConstraintType.NONE)
        {
            if(h == LengthConstraintType.NONE)
            {
                contentSize = new Size2D(getWidth(), getHeight());
            } else
            {
                if(h == LengthConstraintType.RANGE)
                    throw new RuntimeException("Not yet implemented.");
                if(h == LengthConstraintType.FIXED)
                    throw new RuntimeException("Not yet implemented.");
            }
        } else
        if(w == LengthConstraintType.RANGE)
        {
            if(h == LengthConstraintType.NONE)
                throw new RuntimeException("Not yet implemented.");
            if(h == LengthConstraintType.RANGE)
                contentSize = arrangeRR(g2, cc.getWidthRange(), cc.getHeightRange());
            else
            if(h == LengthConstraintType.FIXED)
                throw new RuntimeException("Not yet implemented.");
        } else
        if(w == LengthConstraintType.FIXED)
        {
            if(h == LengthConstraintType.NONE)
                throw new RuntimeException("Not yet implemented.");
            if(h == LengthConstraintType.RANGE)
                throw new RuntimeException("Not yet implemented.");
            if(h == LengthConstraintType.FIXED)
                throw new RuntimeException("Not yet implemented.");
        }
        return new Size2D(calculateTotalWidth(contentSize.getWidth()), calculateTotalHeight(contentSize.getHeight()));
    }

    protected Size2D arrangeRR(Graphics2D g2, Range widthRange, Range heightRange)
    {
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP || position == RectangleEdge.BOTTOM)
        {
            float maxWidth = (float)widthRange.getUpperBound();
            AxisSpace space = axis.reserveSpace(g2, null, new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, maxWidth, 100D), RectangleEdge.BOTTOM, null);
            return new Size2D(maxWidth, stripWidth + axisOffset + space.getTop() + space.getBottom());
        }
        if(position == RectangleEdge.LEFT || position == RectangleEdge.RIGHT)
        {
            float maxHeight = (float)heightRange.getUpperBound();
            AxisSpace space = axis.reserveSpace(g2, null, new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, 100D, maxHeight), RectangleEdge.RIGHT, null);
            return new Size2D(stripWidth + axisOffset + space.getLeft() + space.getRight(), maxHeight);
        } else
        {
            throw new RuntimeException("Unrecognised position.");
        }
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        draw(g2, area, null);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        Rectangle2D target = (Rectangle2D)area.clone();
        target = trimMargin(target);
        if(backgroundPaint != null)
        {
            g2.setPaint(backgroundPaint);
            g2.fill(target);
        }
        getFrame().draw(g2, target);
        getFrame().getInsets().trim(target);
        target = trimPadding(target);
        double base = axis.getLowerBound();
        double increment = axis.getRange().getLength() / (double)subdivisions;
        Rectangle2D r = new java.awt.geom.Rectangle2D.Double();
        if(RectangleEdge.isTopOrBottom(getPosition()))
        {
            RectangleEdge axisEdge = Plot.resolveRangeAxisLocation(axisLocation, PlotOrientation.HORIZONTAL);
            if(axisEdge == RectangleEdge.TOP)
            {
                for(int i = 0; i < subdivisions; i++)
                {
                    double v = base + (double)i * increment;
                    Paint p = scale.getPaint(v);
                    double vv0 = axis.valueToJava2D(v, target, RectangleEdge.TOP);
                    double vv1 = axis.valueToJava2D(v + increment, target, RectangleEdge.TOP);
                    double ww = Math.abs(vv1 - vv0) + 1.0D;
                    r.setRect(Math.min(vv0, vv1), target.getMaxY() - stripWidth, ww, stripWidth);
                    g2.setPaint(p);
                    g2.fill(r);
                }

                if(isStripOutlineVisible())
                {
                    g2.setPaint(stripOutlinePaint);
                    g2.setStroke(stripOutlineStroke);
                    g2.draw(new java.awt.geom.Rectangle2D.Double(target.getMinX(), target.getMaxY() - stripWidth, target.getWidth(), stripWidth));
                }
                axis.draw(g2, target.getMaxY() - stripWidth - axisOffset, target, target, RectangleEdge.TOP, null);
            } else
            if(axisEdge == RectangleEdge.BOTTOM)
            {
                for(int i = 0; i < subdivisions; i++)
                {
                    double v = base + (double)i * increment;
                    Paint p = scale.getPaint(v);
                    double vv0 = axis.valueToJava2D(v, target, RectangleEdge.BOTTOM);
                    double vv1 = axis.valueToJava2D(v + increment, target, RectangleEdge.BOTTOM);
                    double ww = Math.abs(vv1 - vv0) + 1.0D;
                    r.setRect(Math.min(vv0, vv1), target.getMinY(), ww, stripWidth);
                    g2.setPaint(p);
                    g2.fill(r);
                }

                if(isStripOutlineVisible())
                {
                    g2.setPaint(stripOutlinePaint);
                    g2.setStroke(stripOutlineStroke);
                    g2.draw(new java.awt.geom.Rectangle2D.Double(target.getMinX(), target.getMinY(), target.getWidth(), stripWidth));
                }
                axis.draw(g2, target.getMinY() + stripWidth + axisOffset, target, target, RectangleEdge.BOTTOM, null);
            }
        } else
        {
            RectangleEdge axisEdge = Plot.resolveRangeAxisLocation(axisLocation, PlotOrientation.VERTICAL);
            if(axisEdge == RectangleEdge.LEFT)
            {
                for(int i = 0; i < subdivisions; i++)
                {
                    double v = base + (double)i * increment;
                    Paint p = scale.getPaint(v);
                    double vv0 = axis.valueToJava2D(v, target, RectangleEdge.LEFT);
                    double vv1 = axis.valueToJava2D(v + increment, target, RectangleEdge.LEFT);
                    double hh = Math.abs(vv1 - vv0) + 1.0D;
                    r.setRect(target.getMaxX() - stripWidth, Math.min(vv0, vv1), stripWidth, hh);
                    g2.setPaint(p);
                    g2.fill(r);
                }

                if(isStripOutlineVisible())
                {
                    g2.setPaint(stripOutlinePaint);
                    g2.setStroke(stripOutlineStroke);
                    g2.draw(new java.awt.geom.Rectangle2D.Double(target.getMaxX() - stripWidth, target.getMinY(), stripWidth, target.getHeight()));
                }
                axis.draw(g2, target.getMaxX() - stripWidth - axisOffset, target, target, RectangleEdge.LEFT, null);
            } else
            if(axisEdge == RectangleEdge.RIGHT)
            {
                for(int i = 0; i < subdivisions; i++)
                {
                    double v = base + (double)i * increment;
                    Paint p = scale.getPaint(v);
                    double vv0 = axis.valueToJava2D(v, target, RectangleEdge.LEFT);
                    double vv1 = axis.valueToJava2D(v + increment, target, RectangleEdge.LEFT);
                    double hh = Math.abs(vv1 - vv0) + 1.0D;
                    r.setRect(target.getMinX(), Math.min(vv0, vv1), stripWidth, hh);
                    g2.setPaint(p);
                    g2.fill(r);
                }

                if(isStripOutlineVisible())
                {
                    g2.setPaint(stripOutlinePaint);
                    g2.setStroke(stripOutlineStroke);
                    g2.draw(new java.awt.geom.Rectangle2D.Double(target.getMinX(), target.getMinY(), stripWidth, target.getHeight()));
                }
                axis.draw(g2, target.getMinX() + stripWidth + axisOffset, target, target, RectangleEdge.RIGHT, null);
            }
        }
        return null;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof PaintScaleLegend))
            return false;
        PaintScaleLegend that = (PaintScaleLegend)obj;
        if(!scale.equals(that.scale))
            return false;
        if(!axis.equals(that.axis))
            return false;
        if(!axisLocation.equals(that.axisLocation))
            return false;
        if(axisOffset != that.axisOffset)
            return false;
        if(stripWidth != that.stripWidth)
            return false;
        if(stripOutlineVisible != that.stripOutlineVisible)
            return false;
        if(!PaintUtilities.equal(stripOutlinePaint, that.stripOutlinePaint))
            return false;
        if(!stripOutlineStroke.equals(that.stripOutlineStroke))
            return false;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(subdivisions != that.subdivisions)
            return false;
        else
            return super.equals(obj);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(backgroundPaint, stream);
        SerialUtilities.writePaint(stripOutlinePaint, stream);
        SerialUtilities.writeStroke(stripOutlineStroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        backgroundPaint = SerialUtilities.readPaint(stream);
        stripOutlinePaint = SerialUtilities.readPaint(stream);
        stripOutlineStroke = SerialUtilities.readStroke(stream);
    }

    static final long serialVersionUID = 0xed0e067fd1fa4911L;
    private PaintScale scale;
    private ValueAxis axis;
    private AxisLocation axisLocation;
    private double axisOffset;
    private double stripWidth;
    private boolean stripOutlineVisible;
    private transient Paint stripOutlinePaint;
    private transient Stroke stripOutlineStroke;
    private transient Paint backgroundPaint;
    private int subdivisions;
}
