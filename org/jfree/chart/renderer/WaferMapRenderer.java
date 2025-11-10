// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WaferMapRenderer.java

package org.jfree.chart.renderer;

import java.awt.Color;
import java.awt.Paint;
import java.awt.geom.Rectangle2D;
import java.util.*;
import org.jfree.chart.LegendItem;
import org.jfree.chart.LegendItemCollection;
import org.jfree.chart.plot.DrawingSupplier;
import org.jfree.chart.plot.WaferMapPlot;
import org.jfree.data.general.WaferMapDataset;

// Referenced classes of package org.jfree.chart.renderer:
//            AbstractRenderer

public class WaferMapRenderer extends AbstractRenderer
{

    public WaferMapRenderer()
    {
        this(((Integer) (null)), ((Integer) (null)));
    }

    public WaferMapRenderer(int paintLimit, int paintIndexMethod)
    {
        this(new Integer(paintLimit), new Integer(paintIndexMethod));
    }

    public WaferMapRenderer(Integer paintLimit, Integer paintIndexMethod)
    {
        paintIndex = new HashMap();
        if(paintLimit == null)
            this.paintLimit = 35;
        else
            this.paintLimit = paintLimit.intValue();
        this.paintIndexMethod = 1;
        if(paintIndexMethod != null && isMethodValid(paintIndexMethod.intValue()))
            this.paintIndexMethod = paintIndexMethod.intValue();
    }

    private boolean isMethodValid(int method)
    {
        switch(method)
        {
        case 0: // '\0'
            return true;

        case 1: // '\001'
            return true;
        }
        return false;
    }

    public DrawingSupplier getDrawingSupplier()
    {
        DrawingSupplier result = null;
        WaferMapPlot p = getPlot();
        if(p != null)
            result = p.getDrawingSupplier();
        return result;
    }

    public WaferMapPlot getPlot()
    {
        return plot;
    }

    public void setPlot(WaferMapPlot plot)
    {
        this.plot = plot;
        makePaintIndex();
    }

    public Paint getChipColor(Number value)
    {
        return getSeriesPaint(getPaintIndex(value));
    }

    private int getPaintIndex(Number value)
    {
        return ((Integer)paintIndex.get(value)).intValue();
    }

    private void makePaintIndex()
    {
        if(plot == null)
            return;
        WaferMapDataset data = plot.getDataset();
        Number dataMin = data.getMinValue();
        Number dataMax = data.getMaxValue();
        Set uniqueValues = data.getUniqueValues();
        if(uniqueValues.size() <= paintLimit)
        {
            int count = 0;
            for(Iterator i = uniqueValues.iterator(); i.hasNext(); paintIndex.put(i.next(), new Integer(count++)));
        } else
        {
            switch(paintIndexMethod)
            {
            case 0: // '\0'
                makePositionIndex(uniqueValues);
                break;

            case 1: // '\001'
                makeValueIndex(dataMax, dataMin, uniqueValues);
                break;
            }
        }
    }

    private void makePositionIndex(Set uniqueValues)
    {
        int valuesPerColor = (int)Math.ceil((double)uniqueValues.size() / (double)paintLimit);
        int count = 0;
        int paint = 0;
        Iterator i = uniqueValues.iterator();
        do
        {
            if(!i.hasNext())
                break;
            paintIndex.put(i.next(), new Integer(paint));
            if(++count % valuesPerColor == 0)
                paint++;
            if(paint > paintLimit)
                paint = paintLimit;
        } while(true);
    }

    private void makeValueIndex(Number max, Number min, Set uniqueValues)
    {
        double valueRange = max.doubleValue() - min.doubleValue();
        double valueStep = valueRange / (double)paintLimit;
        int paint = 0;
        double cutPoint = min.doubleValue() + valueStep;
        Number value;
label0:
        for(Iterator i = uniqueValues.iterator(); i.hasNext(); paintIndex.put(value, new Integer(paint)))
        {
            value = (Number)i.next();
            do
            {
                if(value.doubleValue() <= cutPoint)
                    continue label0;
                cutPoint += valueStep;
                if(++paint > paintLimit)
                    paint = paintLimit;
            } while(true);
        }

    }

    public LegendItemCollection getLegendCollection()
    {
        LegendItemCollection result = new LegendItemCollection();
        if(paintIndex != null && paintIndex.size() > 0)
            if(paintIndex.size() <= paintLimit)
            {
                String label;
                String description;
                java.awt.Shape shape;
                Paint paint;
                Paint outlinePaint;
                java.awt.Stroke outlineStroke;
                for(Iterator i = paintIndex.entrySet().iterator(); i.hasNext(); result.add(new LegendItem(label, description, null, null, shape, paint, outlineStroke, outlinePaint)))
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
                    label = entry.getKey().toString();
                    description = label;
                    shape = new java.awt.geom.Rectangle2D.Double(1.0D, 1.0D, 1.0D, 1.0D);
                    paint = lookupSeriesPaint(((Integer)entry.getValue()).intValue());
                    outlinePaint = Color.black;
                    outlineStroke = DEFAULT_STROKE;
                }

            } else
            {
                Set unique = new HashSet();
                Iterator i = paintIndex.entrySet().iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
                    if(unique.add(entry.getValue()))
                    {
                        String label = getMinPaintValue((Integer)entry.getValue()).toString() + " - " + getMaxPaintValue((Integer)entry.getValue()).toString();
                        String description = label;
                        java.awt.Shape shape = new java.awt.geom.Rectangle2D.Double(1.0D, 1.0D, 1.0D, 1.0D);
                        Paint paint = getSeriesPaint(((Integer)entry.getValue()).intValue());
                        Paint outlinePaint = Color.black;
                        java.awt.Stroke outlineStroke = DEFAULT_STROKE;
                        result.add(new LegendItem(label, description, null, null, shape, paint, outlineStroke, outlinePaint));
                    }
                } while(true);
            }
        return result;
    }

    private Number getMinPaintValue(Integer index)
    {
        double minValue = (1.0D / 0.0D);
        Iterator i = paintIndex.entrySet().iterator();
        do
        {
            if(!i.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
            if(((Integer)entry.getValue()).equals(index) && ((Number)entry.getKey()).doubleValue() < minValue)
                minValue = ((Number)entry.getKey()).doubleValue();
        } while(true);
        return new Double(minValue);
    }

    private Number getMaxPaintValue(Integer index)
    {
        double maxValue = (-1.0D / 0.0D);
        Iterator i = paintIndex.entrySet().iterator();
        do
        {
            if(!i.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)i.next();
            if(((Integer)entry.getValue()).equals(index) && ((Number)entry.getKey()).doubleValue() > maxValue)
                maxValue = ((Number)entry.getKey()).doubleValue();
        } while(true);
        return new Double(maxValue);
    }

    private Map paintIndex;
    private WaferMapPlot plot;
    private int paintLimit;
    private static final int DEFAULT_PAINT_LIMIT = 35;
    public static final int POSITION_INDEX = 0;
    public static final int VALUE_INDEX = 1;
    private int paintIndexMethod;
}
