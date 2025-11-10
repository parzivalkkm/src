// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RingPlot.java

package org.jfree.chart.plot;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.entity.PieSectionEntity;
import org.jfree.chart.labels.PieToolTipGenerator;
import org.jfree.chart.urls.PieURLGenerator;
import org.jfree.data.general.PieDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.plot:
//            PiePlot, PiePlotState, PlotRenderingInfo

public class RingPlot extends PiePlot
    implements Cloneable, Serializable
{

    public RingPlot()
    {
        this(null);
    }

    public RingPlot(PieDataset dataset)
    {
        super(dataset);
        separatorsVisible = true;
        separatorStroke = new BasicStroke(0.5F);
        separatorPaint = Color.gray;
        innerSeparatorExtension = 0.20000000000000001D;
        outerSeparatorExtension = 0.20000000000000001D;
        sectionDepth = 0.20000000000000001D;
    }

    public boolean getSeparatorsVisible()
    {
        return separatorsVisible;
    }

    public void setSeparatorsVisible(boolean visible)
    {
        separatorsVisible = visible;
        fireChangeEvent();
    }

    public Stroke getSeparatorStroke()
    {
        return separatorStroke;
    }

    public void setSeparatorStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            separatorStroke = stroke;
            fireChangeEvent();
            return;
        }
    }

    public Paint getSeparatorPaint()
    {
        return separatorPaint;
    }

    public void setSeparatorPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            separatorPaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public double getInnerSeparatorExtension()
    {
        return innerSeparatorExtension;
    }

    public void setInnerSeparatorExtension(double percent)
    {
        innerSeparatorExtension = percent;
        fireChangeEvent();
    }

    public double getOuterSeparatorExtension()
    {
        return outerSeparatorExtension;
    }

    public void setOuterSeparatorExtension(double percent)
    {
        outerSeparatorExtension = percent;
        fireChangeEvent();
    }

    public double getSectionDepth()
    {
        return sectionDepth;
    }

    public void setSectionDepth(double sectionDepth)
    {
        this.sectionDepth = sectionDepth;
        fireChangeEvent();
    }

    public PiePlotState initialise(Graphics2D g2, Rectangle2D plotArea, PiePlot plot, Integer index, PlotRenderingInfo info)
    {
        PiePlotState state = super.initialise(g2, plotArea, plot, index, info);
        state.setPassesRequired(3);
        return state;
    }

    protected void drawItem(Graphics2D g2, int section, Rectangle2D dataArea, PiePlotState state, int currentPass)
    {
        PieDataset dataset = getDataset();
        Number n = dataset.getValue(section);
        if(n == null)
            return;
        double value = n.doubleValue();
        double angle1 = 0.0D;
        double angle2 = 0.0D;
        Rotation direction = getDirection();
        if(direction == Rotation.CLOCKWISE)
        {
            angle1 = state.getLatestAngle();
            angle2 = angle1 - (value / state.getTotal()) * 360D;
        } else
        if(direction == Rotation.ANTICLOCKWISE)
        {
            angle1 = state.getLatestAngle();
            angle2 = angle1 + (value / state.getTotal()) * 360D;
        } else
        {
            throw new IllegalStateException("Rotation type not recognised.");
        }
        double angle = angle2 - angle1;
        if(Math.abs(angle) > getMinimumArcAngleToDraw())
        {
            Comparable key = getSectionKey(section);
            double ep = 0.0D;
            double mep = getMaximumExplodePercent();
            if(mep > 0.0D)
                ep = getExplodePercent(key) / mep;
            Rectangle2D arcBounds = getArcBounds(state.getPieArea(), state.getExplodedPieArea(), angle1, angle, ep);
            java.awt.geom.Arc2D.Double arc = new java.awt.geom.Arc2D.Double(arcBounds, angle1, angle, 0);
            double depth = sectionDepth / 2D;
            RectangleInsets s = new RectangleInsets(UnitType.RELATIVE, depth, depth, depth, depth);
            Rectangle2D innerArcBounds = new java.awt.geom.Rectangle2D.Double();
            innerArcBounds.setRect(arcBounds);
            s.trim(innerArcBounds);
            java.awt.geom.Arc2D.Double arc2 = new java.awt.geom.Arc2D.Double(innerArcBounds, angle1 + angle, -angle, 0);
            GeneralPath path = new GeneralPath();
            path.moveTo((float)arc.getStartPoint().getX(), (float)arc.getStartPoint().getY());
            path.append(arc.getPathIterator(null), false);
            path.append(arc2.getPathIterator(null), true);
            path.closePath();
            Line2D separator = new java.awt.geom.Line2D.Double(arc2.getEndPoint(), arc.getStartPoint());
            if(currentPass == 0)
            {
                Paint shadowPaint = getShadowPaint();
                double shadowXOffset = getShadowXOffset();
                double shadowYOffset = getShadowYOffset();
                if(shadowPaint != null && getShadowGenerator() == null)
                {
                    java.awt.Shape shadowArc = ShapeUtilities.createTranslatedShape(path, (float)shadowXOffset, (float)shadowYOffset);
                    g2.setPaint(shadowPaint);
                    g2.fill(shadowArc);
                }
            } else
            if(currentPass == 1)
            {
                Paint paint = lookupSectionPaint(key);
                g2.setPaint(paint);
                g2.fill(path);
                Paint outlinePaint = lookupSectionOutlinePaint(key);
                Stroke outlineStroke = lookupSectionOutlineStroke(key);
                if(getSectionOutlinesVisible() && outlinePaint != null && outlineStroke != null)
                {
                    g2.setPaint(outlinePaint);
                    g2.setStroke(outlineStroke);
                    g2.draw(path);
                }
                if(state.getInfo() != null)
                {
                    EntityCollection entities = state.getEntityCollection();
                    if(entities != null)
                    {
                        String tip = null;
                        PieToolTipGenerator toolTipGenerator = getToolTipGenerator();
                        if(toolTipGenerator != null)
                            tip = toolTipGenerator.generateToolTip(dataset, key);
                        String url = null;
                        PieURLGenerator urlGenerator = getURLGenerator();
                        if(urlGenerator != null)
                            url = urlGenerator.generateURL(dataset, key, getPieIndex());
                        PieSectionEntity entity = new PieSectionEntity(path, dataset, getPieIndex(), section, key, tip, url);
                        entities.add(entity);
                    }
                }
            } else
            if(currentPass == 2 && separatorsVisible)
            {
                Line2D extendedSeparator = extendLine(separator, innerSeparatorExtension, outerSeparatorExtension);
                g2.setStroke(separatorStroke);
                g2.setPaint(separatorPaint);
                g2.draw(extendedSeparator);
            }
        }
        state.setLatestAngle(angle2);
    }

    protected double getLabelLinkDepth()
    {
        return Math.min(super.getLabelLinkDepth(), getSectionDepth() / 2D);
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof RingPlot))
            return false;
        RingPlot that = (RingPlot)obj;
        if(separatorsVisible != that.separatorsVisible)
            return false;
        if(!ObjectUtilities.equal(separatorStroke, that.separatorStroke))
            return false;
        if(!PaintUtilities.equal(separatorPaint, that.separatorPaint))
            return false;
        if(innerSeparatorExtension != that.innerSeparatorExtension)
            return false;
        if(outerSeparatorExtension != that.outerSeparatorExtension)
            return false;
        if(sectionDepth != that.sectionDepth)
            return false;
        else
            return super.equals(obj);
    }

    private Line2D extendLine(Line2D line, double startPercent, double endPercent)
    {
        if(line == null)
        {
            throw new IllegalArgumentException("Null 'line' argument.");
        } else
        {
            double x1 = line.getX1();
            double x2 = line.getX2();
            double deltaX = x2 - x1;
            double y1 = line.getY1();
            double y2 = line.getY2();
            double deltaY = y2 - y1;
            x1 -= startPercent * deltaX;
            y1 -= startPercent * deltaY;
            x2 += endPercent * deltaX;
            y2 += endPercent * deltaY;
            return new java.awt.geom.Line2D.Double(x1, y1, x2, y2);
        }
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeStroke(separatorStroke, stream);
        SerialUtilities.writePaint(separatorPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        separatorStroke = SerialUtilities.readStroke(stream);
        separatorPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x159840ad418b554cL;
    private boolean separatorsVisible;
    private transient Stroke separatorStroke;
    private transient Paint separatorPaint;
    private double innerSeparatorExtension;
    private double outerSeparatorExtension;
    private double sectionDepth;
}
