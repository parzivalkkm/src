// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PiePlot3D.java

package org.jfree.chart.plot;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Polygon;
import java.awt.Stroke;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ResourceBundle;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.entity.PieSectionEntity;
import org.jfree.chart.labels.PieToolTipGenerator;
import org.jfree.chart.urls.PieURLGenerator;
import org.jfree.chart.util.ShadowGenerator;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.general.PieDataset;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.Rotation;

// Referenced classes of package org.jfree.chart.plot:
//            PiePlot, PlotRenderingInfo, PiePlotState, PlotState

public class PiePlot3D extends PiePlot
    implements Serializable
{

    public PiePlot3D()
    {
        this(null);
    }

    public PiePlot3D(PieDataset dataset)
    {
        super(dataset);
        depthFactor = 0.12D;
        darkerSides = false;
        setCircular(false, false);
    }

    public double getDepthFactor()
    {
        return depthFactor;
    }

    public void setDepthFactor(double factor)
    {
        depthFactor = factor;
        fireChangeEvent();
    }

    public boolean getDarkerSides()
    {
        return darkerSides;
    }

    public void setDarkerSides(boolean darker)
    {
        darkerSides = darker;
        fireChangeEvent();
    }

    public void draw(Graphics2D g2, Rectangle2D plotArea, Point2D anchor, PlotState parentState, PlotRenderingInfo info)
    {
        RectangleInsets insets = getInsets();
        insets.trim(plotArea);
        Rectangle2D originalPlotArea = (Rectangle2D)plotArea.clone();
        if(info != null)
        {
            info.setPlotArea(plotArea);
            info.setDataArea(plotArea);
        }
        drawBackground(g2, plotArea);
        java.awt.Shape savedClip = g2.getClip();
        g2.clip(plotArea);
        Graphics2D savedG2 = g2;
        BufferedImage dataImage = null;
        if(getShadowGenerator() != null)
        {
            dataImage = new BufferedImage((int)plotArea.getWidth(), (int)plotArea.getHeight(), 2);
            g2 = dataImage.createGraphics();
            g2.translate(-plotArea.getX(), -plotArea.getY());
            g2.setRenderingHints(savedG2.getRenderingHints());
            originalPlotArea = (Rectangle2D)plotArea.clone();
        }
        double gapPercent = getInteriorGap();
        double labelPercent = 0.0D;
        if(getLabelGenerator() != null)
            labelPercent = getLabelGap() + getMaximumLabelWidth();
        double gapHorizontal = plotArea.getWidth() * (gapPercent + labelPercent) * 2D;
        double gapVertical = plotArea.getHeight() * gapPercent * 2D;
        double linkX = plotArea.getX() + gapHorizontal / 2D;
        double linkY = plotArea.getY() + gapVertical / 2D;
        double linkW = plotArea.getWidth() - gapHorizontal;
        double linkH = plotArea.getHeight() - gapVertical;
        if(isCircular())
        {
            double min = Math.min(linkW, linkH) / 2D;
            linkX = (linkX + linkX + linkW) / 2D - min;
            linkY = (linkY + linkY + linkH) / 2D - min;
            linkW = 2D * min;
            linkH = 2D * min;
        }
        PiePlotState state = initialise(g2, plotArea, this, null, info);
        Rectangle2D linkAreaXX = new java.awt.geom.Rectangle2D.Double(linkX, linkY, linkW, linkH * (1.0D - depthFactor));
        state.setLinkArea(linkAreaXX);
        double hh = linkW * getLabelLinkMargin();
        double vv = linkH * getLabelLinkMargin();
        Rectangle2D explodeArea = new java.awt.geom.Rectangle2D.Double(linkX + hh / 2D, linkY + vv / 2D, linkW - hh, linkH - vv);
        state.setExplodedPieArea(explodeArea);
        double maximumExplodePercent = getMaximumExplodePercent();
        double percent = maximumExplodePercent / (1.0D + maximumExplodePercent);
        double h1 = explodeArea.getWidth() * percent;
        double v1 = explodeArea.getHeight() * percent;
        Rectangle2D pieArea = new java.awt.geom.Rectangle2D.Double(explodeArea.getX() + h1 / 2D, explodeArea.getY() + v1 / 2D, explodeArea.getWidth() - h1, explodeArea.getHeight() - v1);
        int depth = (int)(pieArea.getHeight() * depthFactor);
        Rectangle2D linkArea = new java.awt.geom.Rectangle2D.Double(linkX, linkY, linkW, linkH - (double)depth);
        state.setLinkArea(linkArea);
        state.setPieArea(pieArea);
        state.setPieCenterX(pieArea.getCenterX());
        state.setPieCenterY(pieArea.getCenterY() - (double)depth / 2D);
        state.setPieWRadius(pieArea.getWidth() / 2D);
        state.setPieHRadius((pieArea.getHeight() - (double)depth) / 2D);
        PieDataset dataset = getDataset();
        if(DatasetUtilities.isEmptyOrNull(getDataset()))
        {
            drawNoDataMessage(g2, plotArea);
            g2.setClip(savedClip);
            drawOutline(g2, plotArea);
            return;
        }
        if((double)dataset.getKeys().size() > plotArea.getWidth())
        {
            String text = localizationResources.getString("Too_many_elements");
            Font sfont = new Font("dialog", 1, 10);
            g2.setFont(sfont);
            FontMetrics fm = g2.getFontMetrics(sfont);
            int stringWidth = fm.stringWidth(text);
            g2.drawString(text, (int)(plotArea.getX() + (plotArea.getWidth() - (double)stringWidth) / 2D), (int)(plotArea.getY() + plotArea.getHeight() / 2D));
            return;
        }
        if(isCircular())
        {
            double min = Math.min(plotArea.getWidth(), plotArea.getHeight()) / 2D;
            plotArea = new java.awt.geom.Rectangle2D.Double(plotArea.getCenterX() - min, plotArea.getCenterY() - min, 2D * min, 2D * min);
        }
        java.util.List sectionKeys = dataset.getKeys();
        if(sectionKeys.size() == 0)
            return;
        double arcX = pieArea.getX();
        double arcY = pieArea.getY();
        java.awt.Composite originalComposite = g2.getComposite();
        g2.setComposite(AlphaComposite.getInstance(3, getForegroundAlpha()));
        double totalValue = DatasetUtilities.calculatePieDatasetTotal(dataset);
        double runningTotal = 0.0D;
        if(depth < 0)
            return;
        ArrayList arcList = new ArrayList();
        for(Iterator iterator = sectionKeys.iterator(); iterator.hasNext();)
        {
            Comparable currentKey = (Comparable)iterator.next();
            Number dataValue = dataset.getValue(currentKey);
            if(dataValue == null)
            {
                arcList.add(null);
            } else
            {
                double value = dataValue.doubleValue();
                if(value <= 0.0D)
                {
                    arcList.add(null);
                } else
                {
                    double startAngle = getStartAngle();
                    double direction = getDirection().getFactor();
                    double angle1 = startAngle + (direction * (runningTotal * 360D)) / totalValue;
                    double angle2 = startAngle + (direction * (runningTotal + value) * 360D) / totalValue;
                    if(Math.abs(angle2 - angle1) > getMinimumArcAngleToDraw())
                        arcList.add(new java.awt.geom.Arc2D.Double(arcX, arcY + (double)depth, pieArea.getWidth(), pieArea.getHeight() - (double)depth, angle1, angle2 - angle1, 2));
                    else
                        arcList.add(null);
                    runningTotal += value;
                }
            }
        }

        java.awt.Shape oldClip = g2.getClip();
        Ellipse2D top = new java.awt.geom.Ellipse2D.Double(pieArea.getX(), pieArea.getY(), pieArea.getWidth(), pieArea.getHeight() - (double)depth);
        Ellipse2D bottom = new java.awt.geom.Ellipse2D.Double(pieArea.getX(), pieArea.getY() + (double)depth, pieArea.getWidth(), pieArea.getHeight() - (double)depth);
        Rectangle2D lower = new java.awt.geom.Rectangle2D.Double(top.getX(), top.getCenterY(), pieArea.getWidth(), bottom.getMaxY() - top.getCenterY());
        Rectangle2D upper = new java.awt.geom.Rectangle2D.Double(pieArea.getX(), top.getY(), pieArea.getWidth(), bottom.getCenterY() - top.getY());
        Area a = new Area(top);
        a.add(new Area(lower));
        Area b = new Area(bottom);
        b.add(new Area(upper));
        Area pie = new Area(a);
        pie.intersect(b);
        Area front = new Area(pie);
        front.subtract(new Area(top));
        Area back = new Area(pie);
        back.subtract(new Area(bottom));
        int categoryCount = arcList.size();
        for(int categoryIndex = 0; categoryIndex < categoryCount; categoryIndex++)
        {
            java.awt.geom.Arc2D.Double arc = (java.awt.geom.Arc2D.Double)arcList.get(categoryIndex);
            if(arc != null)
            {
                Comparable key = getSectionKey(categoryIndex);
                Paint paint = lookupSectionPaint(key);
                Paint outlinePaint = lookupSectionOutlinePaint(key);
                Stroke outlineStroke = lookupSectionOutlineStroke(key);
                g2.setPaint(paint);
                g2.fill(arc);
                g2.setPaint(outlinePaint);
                g2.setStroke(outlineStroke);
                g2.draw(arc);
                g2.setPaint(paint);
                Point2D p1 = arc.getStartPoint();
                int xs[] = {
                    (int)arc.getCenterX(), (int)arc.getCenterX(), (int)p1.getX(), (int)p1.getX()
                };
                int ys[] = {
                    (int)arc.getCenterY(), (int)arc.getCenterY() - depth, (int)p1.getY() - depth, (int)p1.getY()
                };
                Polygon polygon = new Polygon(xs, ys, 4);
                g2.setPaint(Color.lightGray);
                g2.fill(polygon);
                g2.setPaint(outlinePaint);
                g2.setStroke(outlineStroke);
                g2.draw(polygon);
                g2.setPaint(paint);
            }
        }

        g2.setPaint(Color.gray);
        g2.fill(back);
        g2.fill(front);
        int cat = 0;
        for(Iterator iterator = arcList.iterator(); iterator.hasNext();)
        {
            Arc2D segment = (Arc2D)iterator.next();
            if(segment != null)
            {
                Comparable key = getSectionKey(cat);
                Paint paint = lookupSectionPaint(key);
                Paint outlinePaint = lookupSectionOutlinePaint(key);
                Stroke outlineStroke = lookupSectionOutlineStroke(key);
                drawSide(g2, pieArea, segment, front, back, paint, outlinePaint, outlineStroke, false, true);
            }
            cat++;
        }

        cat = 0;
        for(Iterator iterator = arcList.iterator(); iterator.hasNext();)
        {
            Arc2D segment = (Arc2D)iterator.next();
            if(segment != null)
            {
                Comparable key = getSectionKey(cat);
                Paint paint = lookupSectionPaint(key);
                Paint outlinePaint = lookupSectionOutlinePaint(key);
                Stroke outlineStroke = lookupSectionOutlineStroke(key);
                drawSide(g2, pieArea, segment, front, back, paint, outlinePaint, outlineStroke, true, false);
            }
            cat++;
        }

        g2.setClip(oldClip);
        for(int sectionIndex = 0; sectionIndex < categoryCount; sectionIndex++)
        {
            java.awt.geom.Arc2D.Double arc = (java.awt.geom.Arc2D.Double)arcList.get(sectionIndex);
            if(arc == null)
                continue;
            Arc2D upperArc = new java.awt.geom.Arc2D.Double(arcX, arcY, pieArea.getWidth(), pieArea.getHeight() - (double)depth, arc.getAngleStart(), arc.getAngleExtent(), 2);
            Comparable currentKey = (Comparable)sectionKeys.get(sectionIndex);
            Paint paint = lookupSectionPaint(currentKey, true);
            Paint outlinePaint = lookupSectionOutlinePaint(currentKey);
            Stroke outlineStroke = lookupSectionOutlineStroke(currentKey);
            g2.setPaint(paint);
            g2.fill(upperArc);
            g2.setStroke(outlineStroke);
            g2.setPaint(outlinePaint);
            g2.draw(upperArc);
            if(info == null)
                continue;
            EntityCollection entities = info.getOwner().getEntityCollection();
            if(entities == null)
                continue;
            String tip = null;
            PieToolTipGenerator tipster = getToolTipGenerator();
            if(tipster != null)
                tip = tipster.generateToolTip(dataset, currentKey);
            String url = null;
            if(getURLGenerator() != null)
                url = getURLGenerator().generateURL(dataset, currentKey, getPieIndex());
            PieSectionEntity entity = new PieSectionEntity(upperArc, dataset, getPieIndex(), sectionIndex, currentKey, tip, url);
            entities.add(entity);
        }

        java.util.List keys = dataset.getKeys();
        Rectangle2D adjustedPlotArea = new java.awt.geom.Rectangle2D.Double(originalPlotArea.getX(), originalPlotArea.getY(), originalPlotArea.getWidth(), originalPlotArea.getHeight() - (double)depth);
        if(getSimpleLabels())
            drawSimpleLabels(g2, keys, totalValue, adjustedPlotArea, linkArea, state);
        else
            drawLabels(g2, keys, totalValue, adjustedPlotArea, linkArea, state);
        if(getShadowGenerator() != null)
        {
            BufferedImage shadowImage = getShadowGenerator().createDropShadow(dataImage);
            g2 = savedG2;
            g2.drawImage(shadowImage, (int)plotArea.getX() + getShadowGenerator().calculateOffsetX(), (int)plotArea.getY() + getShadowGenerator().calculateOffsetY(), null);
            g2.drawImage(dataImage, (int)plotArea.getX(), (int)plotArea.getY(), null);
        }
        g2.setClip(savedClip);
        g2.setComposite(originalComposite);
        drawOutline(g2, originalPlotArea);
    }

    protected void drawSide(Graphics2D g2, Rectangle2D plotArea, Arc2D arc, Area front, Area back, Paint paint, Paint outlinePaint, 
            Stroke outlineStroke, boolean drawFront, boolean drawBack)
    {
        if(getDarkerSides() && (paint instanceof Color))
        {
            Color c = (Color)paint;
            c = c.darker();
            paint = c;
        }
        double start = arc.getAngleStart();
        double extent = arc.getAngleExtent();
        double end = start + extent;
        g2.setStroke(outlineStroke);
        if(extent < 0.0D)
        {
            if(isAngleAtFront(start))
            {
                if(!isAngleAtBack(end))
                {
                    if(extent > -180D)
                    {
                        if(drawFront)
                        {
                            Area side = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), arc.getStartPoint().getX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                            side.intersect(front);
                            g2.setPaint(paint);
                            g2.fill(side);
                            g2.setPaint(outlinePaint);
                            g2.draw(side);
                        }
                    } else
                    {
                        Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getStartPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                        side1.intersect(front);
                        Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                        side2.intersect(front);
                        g2.setPaint(paint);
                        if(drawFront)
                        {
                            g2.fill(side1);
                            g2.fill(side2);
                        }
                        if(drawBack)
                            g2.fill(back);
                        g2.setPaint(outlinePaint);
                        if(drawFront)
                        {
                            g2.draw(side1);
                            g2.draw(side2);
                        }
                        if(drawBack)
                            g2.draw(back);
                    }
                } else
                {
                    if(drawBack)
                    {
                        Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getEndPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                        side2.intersect(back);
                        g2.setPaint(paint);
                        g2.fill(side2);
                        g2.setPaint(outlinePaint);
                        g2.draw(side2);
                    }
                    if(drawFront)
                    {
                        Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getStartPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                        side1.intersect(front);
                        g2.setPaint(paint);
                        g2.fill(side1);
                        g2.setPaint(outlinePaint);
                        g2.draw(side1);
                    }
                }
            } else
            if(!isAngleAtFront(end))
            {
                if(extent > -180D)
                {
                    if(drawBack)
                    {
                        Area side = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), arc.getEndPoint().getX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                        side.intersect(back);
                        g2.setPaint(paint);
                        g2.fill(side);
                        g2.setPaint(outlinePaint);
                        g2.draw(side);
                    }
                } else
                {
                    Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                    side1.intersect(back);
                    Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getEndPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                    side2.intersect(back);
                    g2.setPaint(paint);
                    if(drawBack)
                    {
                        g2.fill(side1);
                        g2.fill(side2);
                    }
                    if(drawFront)
                        g2.fill(front);
                    g2.setPaint(outlinePaint);
                    if(drawBack)
                    {
                        g2.draw(side1);
                        g2.draw(side2);
                    }
                    if(drawFront)
                        g2.draw(front);
                }
            } else
            {
                if(drawBack)
                {
                    Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                    side1.intersect(back);
                    g2.setPaint(paint);
                    g2.fill(side1);
                    g2.setPaint(outlinePaint);
                    g2.draw(side1);
                }
                if(drawFront)
                {
                    Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                    side2.intersect(front);
                    g2.setPaint(paint);
                    g2.fill(side2);
                    g2.setPaint(outlinePaint);
                    g2.draw(side2);
                }
            }
        } else
        if(extent > 0.0D)
            if(isAngleAtFront(start))
            {
                if(!isAngleAtBack(end))
                {
                    if(extent < 180D)
                    {
                        if(drawFront)
                        {
                            Area side = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), arc.getEndPoint().getX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                            side.intersect(front);
                            g2.setPaint(paint);
                            g2.fill(side);
                            g2.setPaint(outlinePaint);
                            g2.draw(side);
                        }
                    } else
                    {
                        Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                        side1.intersect(front);
                        Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getEndPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                        side2.intersect(front);
                        g2.setPaint(paint);
                        if(drawFront)
                        {
                            g2.fill(side1);
                            g2.fill(side2);
                        }
                        if(drawBack)
                            g2.fill(back);
                        g2.setPaint(outlinePaint);
                        if(drawFront)
                        {
                            g2.draw(side1);
                            g2.draw(side2);
                        }
                        if(drawBack)
                            g2.draw(back);
                    }
                } else
                {
                    if(drawBack)
                    {
                        Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                        side2.intersect(back);
                        g2.setPaint(paint);
                        g2.fill(side2);
                        g2.setPaint(outlinePaint);
                        g2.draw(side2);
                    }
                    if(drawFront)
                    {
                        Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                        side1.intersect(front);
                        g2.setPaint(paint);
                        g2.fill(side1);
                        g2.setPaint(outlinePaint);
                        g2.draw(side1);
                    }
                }
            } else
            if(!isAngleAtFront(end))
            {
                if(extent < 180D)
                {
                    if(drawBack)
                    {
                        Area side = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), arc.getStartPoint().getX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                        side.intersect(back);
                        g2.setPaint(paint);
                        g2.fill(side);
                        g2.setPaint(outlinePaint);
                        g2.draw(side);
                    }
                } else
                {
                    Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getStartPoint().getX(), plotArea.getY(), plotArea.getX() - arc.getStartPoint().getX(), plotArea.getHeight()));
                    side1.intersect(back);
                    Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(arc.getEndPoint().getX(), plotArea.getY(), plotArea.getMaxX() - arc.getEndPoint().getX(), plotArea.getHeight()));
                    side2.intersect(back);
                    g2.setPaint(paint);
                    if(drawBack)
                    {
                        g2.fill(side1);
                        g2.fill(side2);
                    }
                    if(drawFront)
                        g2.fill(front);
                    g2.setPaint(outlinePaint);
                    if(drawBack)
                    {
                        g2.draw(side1);
                        g2.draw(side2);
                    }
                    if(drawFront)
                        g2.draw(front);
                }
            } else
            {
                if(drawBack)
                {
                    Area side1 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getStartPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                    side1.intersect(back);
                    g2.setPaint(paint);
                    g2.fill(side1);
                    g2.setPaint(outlinePaint);
                    g2.draw(side1);
                }
                if(drawFront)
                {
                    Area side2 = new Area(new java.awt.geom.Rectangle2D.Double(plotArea.getX(), plotArea.getY(), arc.getEndPoint().getX() - plotArea.getX(), plotArea.getHeight()));
                    side2.intersect(front);
                    g2.setPaint(paint);
                    g2.fill(side2);
                    g2.setPaint(outlinePaint);
                    g2.draw(side2);
                }
            }
    }

    public String getPlotType()
    {
        return localizationResources.getString("Pie_3D_Plot");
    }

    private boolean isAngleAtFront(double angle)
    {
        return Math.sin(Math.toRadians(angle)) < 0.0D;
    }

    private boolean isAngleAtBack(double angle)
    {
        return Math.sin(Math.toRadians(angle)) > 0.0D;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PiePlot3D))
            return false;
        PiePlot3D that = (PiePlot3D)obj;
        if(depthFactor != that.depthFactor)
            return false;
        if(darkerSides != that.darkerSides)
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0x2f4f250eeaffdcd8L;
    private double depthFactor;
    private boolean darkerSides;
}
