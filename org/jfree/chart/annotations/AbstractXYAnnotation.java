// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXYAnnotation.java

package org.jfree.chart.annotations;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.entity.XYAnnotationEntity;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.XYPlot;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractAnnotation, XYAnnotation

public abstract class AbstractXYAnnotation extends AbstractAnnotation
    implements XYAnnotation
{

    protected AbstractXYAnnotation()
    {
        toolTipText = null;
        url = null;
    }

    public String getToolTipText()
    {
        return toolTipText;
    }

    public void setToolTipText(String text)
    {
        toolTipText = text;
    }

    public String getURL()
    {
        return url;
    }

    public void setURL(String url)
    {
        this.url = url;
    }

    public abstract void draw(Graphics2D graphics2d, XYPlot xyplot, Rectangle2D rectangle2d, ValueAxis valueaxis, ValueAxis valueaxis1, int i, PlotRenderingInfo plotrenderinginfo);

    protected void addEntity(PlotRenderingInfo info, Shape hotspot, int rendererIndex, String toolTipText, String urlText)
    {
        if(info == null)
            return;
        EntityCollection entities = info.getOwner().getEntityCollection();
        if(entities == null)
        {
            return;
        } else
        {
            XYAnnotationEntity entity = new XYAnnotationEntity(hotspot, rendererIndex, toolTipText, urlText);
            entities.add(entity);
            return;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof AbstractXYAnnotation))
            return false;
        AbstractXYAnnotation that = (AbstractXYAnnotation)obj;
        if(!ObjectUtilities.equal(toolTipText, that.toolTipText))
            return false;
        return ObjectUtilities.equal(url, that.url);
    }

    public int hashCode()
    {
        int result = 193;
        if(toolTipText != null)
            result = 37 * result + toolTipText.hashCode();
        if(url != null)
            result = 37 * result + url.hashCode();
        return result;
    }

    private String toolTipText;
    private String url;
}
