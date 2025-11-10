// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkerAxisBand.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jfree.chart.plot.IntervalMarker;
import org.jfree.data.Range;
import org.jfree.text.TextUtilities;
import org.jfree.ui.RectangleEdge;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            NumberAxis

public class MarkerAxisBand
    implements Serializable
{

    public MarkerAxisBand(NumberAxis axis, double topOuterGap, double topInnerGap, double bottomOuterGap, 
            double bottomInnerGap, java.awt.Font font)
    {
        this.axis = axis;
        this.topOuterGap = topOuterGap;
        this.topInnerGap = topInnerGap;
        this.bottomOuterGap = bottomOuterGap;
        this.bottomInnerGap = bottomInnerGap;
        this.font = font;
        markers = new ArrayList();
    }

    public void addMarker(IntervalMarker marker)
    {
        markers.add(marker);
    }

    public double getHeight(java.awt.Graphics2D g2)
    {
        double result = 0.0D;
        if(markers.size() > 0)
        {
            java.awt.font.LineMetrics metrics = font.getLineMetrics("123g", g2.getFontRenderContext());
            result = topOuterGap + topInnerGap + (double)metrics.getHeight() + bottomInnerGap + bottomOuterGap;
        }
        return result;
    }

    private void drawStringInRect(java.awt.Graphics2D g2, java.awt.geom.Rectangle2D bounds, java.awt.Font font, String text)
    {
        g2.setFont(font);
        java.awt.FontMetrics fm = g2.getFontMetrics(font);
        java.awt.geom.Rectangle2D r = TextUtilities.getTextBounds(text, g2, fm);
        double x = bounds.getX();
        if(r.getWidth() < bounds.getWidth())
            x += (bounds.getWidth() - r.getWidth()) / 2D;
        java.awt.font.LineMetrics metrics = font.getLineMetrics(text, g2.getFontRenderContext());
        g2.drawString(text, (float)x, (float)(bounds.getMaxY() - bottomInnerGap - (double)metrics.getDescent()));
    }

    public void draw(java.awt.Graphics2D g2, java.awt.geom.Rectangle2D plotArea, java.awt.geom.Rectangle2D dataArea, double x, double y)
    {
        double h = getHeight(g2);
        IntervalMarker marker;
        java.awt.geom.Rectangle2D r;
        for(Iterator iterator = markers.iterator(); iterator.hasNext(); drawStringInRect(g2, r, font, marker.getLabel()))
        {
            marker = (IntervalMarker)iterator.next();
            double start = Math.max(marker.getStartValue(), axis.getRange().getLowerBound());
            double end = Math.min(marker.getEndValue(), axis.getRange().getUpperBound());
            double s = axis.valueToJava2D(start, dataArea, RectangleEdge.BOTTOM);
            double e = axis.valueToJava2D(end, dataArea, RectangleEdge.BOTTOM);
            r = new java.awt.geom.Rectangle2D.Double(s, y + topOuterGap, e - s, h - topOuterGap - bottomOuterGap);
            java.awt.Composite originalComposite = g2.getComposite();
            g2.setComposite(java.awt.AlphaComposite.getInstance(3, marker.getAlpha()));
            g2.setPaint(marker.getPaint());
            g2.fill(r);
            g2.setPaint(marker.getOutlinePaint());
            g2.draw(r);
            g2.setComposite(originalComposite);
            g2.setPaint(java.awt.Color.black);
        }

    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof MarkerAxisBand))
            return false;
        MarkerAxisBand that = (MarkerAxisBand)obj;
        if(topOuterGap != that.topOuterGap)
            return false;
        if(topInnerGap != that.topInnerGap)
            return false;
        if(bottomInnerGap != that.bottomInnerGap)
            return false;
        if(bottomOuterGap != that.bottomOuterGap)
            return false;
        if(!ObjectUtilities.equal(font, that.font))
            return false;
        return ObjectUtilities.equal(markers, that.markers);
    }

    public int hashCode()
    {
        int result = 37;
        result = 19 * result + font.hashCode();
        result = 19 * result + markers.hashCode();
        return result;
    }

    private static final long serialVersionUID = 0xe7ffa4e863041e39L;
    private NumberAxis axis;
    private double topOuterGap;
    private double topInnerGap;
    private double bottomOuterGap;
    private double bottomInnerGap;
    private java.awt.Font font;
    private List markers;
}
