// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegendItem.java

package org.jfree.chart;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.*;
import java.text.AttributedString;
import java.text.CharacterIterator;
import org.jfree.data.general.Dataset;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.GradientPaintTransformer;
import org.jfree.ui.StandardGradientPaintTransformer;
import org.jfree.util.*;

public class LegendItem
    implements Cloneable, Serializable
{

    public LegendItem(String label)
    {
        this(label, ((Paint) (Color.black)));
    }

    public LegendItem(String label, Paint paint)
    {
        this(label, null, null, null, ((Shape) (new java.awt.geom.Rectangle2D.Double(-4D, -4D, 8D, 8D))), paint);
    }

    public LegendItem(String label, String description, String toolTipText, String urlText, Shape shape, Paint fillPaint)
    {
        this(label, description, toolTipText, urlText, true, shape, true, fillPaint, false, ((Paint) (Color.black)), UNUSED_STROKE, false, UNUSED_SHAPE, UNUSED_STROKE, ((Paint) (Color.black)));
    }

    public LegendItem(String label, String description, String toolTipText, String urlText, Shape shape, Paint fillPaint, Stroke outlineStroke, 
            Paint outlinePaint)
    {
        this(label, description, toolTipText, urlText, true, shape, true, fillPaint, true, outlinePaint, outlineStroke, false, UNUSED_SHAPE, UNUSED_STROKE, ((Paint) (Color.black)));
    }

    public LegendItem(String label, String description, String toolTipText, String urlText, Shape line, Stroke lineStroke, Paint linePaint)
    {
        this(label, description, toolTipText, urlText, false, UNUSED_SHAPE, false, ((Paint) (Color.black)), false, ((Paint) (Color.black)), UNUSED_STROKE, true, line, lineStroke, linePaint);
    }

    public LegendItem(String label, String description, String toolTipText, String urlText, boolean shapeVisible, Shape shape, boolean shapeFilled, 
            Paint fillPaint, boolean shapeOutlineVisible, Paint outlinePaint, Stroke outlineStroke, boolean lineVisible, Shape line, Stroke lineStroke, 
            Paint linePaint)
    {
        if(label == null)
            throw new IllegalArgumentException("Null 'label' argument.");
        if(fillPaint == null)
            throw new IllegalArgumentException("Null 'fillPaint' argument.");
        if(lineStroke == null)
            throw new IllegalArgumentException("Null 'lineStroke' argument.");
        if(outlinePaint == null)
            throw new IllegalArgumentException("Null 'outlinePaint' argument.");
        if(outlineStroke == null)
        {
            throw new IllegalArgumentException("Null 'outlineStroke' argument.");
        } else
        {
            this.label = label;
            labelPaint = null;
            attributedLabel = null;
            this.description = description;
            this.shapeVisible = shapeVisible;
            this.shape = shape;
            this.shapeFilled = shapeFilled;
            this.fillPaint = fillPaint;
            fillPaintTransformer = new StandardGradientPaintTransformer();
            this.shapeOutlineVisible = shapeOutlineVisible;
            this.outlinePaint = outlinePaint;
            this.outlineStroke = outlineStroke;
            this.lineVisible = lineVisible;
            this.line = line;
            this.lineStroke = lineStroke;
            this.linePaint = linePaint;
            this.toolTipText = toolTipText;
            this.urlText = urlText;
            return;
        }
    }

    public LegendItem(AttributedString label, String description, String toolTipText, String urlText, Shape shape, Paint fillPaint)
    {
        this(label, description, toolTipText, urlText, true, shape, true, fillPaint, false, ((Paint) (Color.black)), UNUSED_STROKE, false, UNUSED_SHAPE, UNUSED_STROKE, ((Paint) (Color.black)));
    }

    public LegendItem(AttributedString label, String description, String toolTipText, String urlText, Shape shape, Paint fillPaint, Stroke outlineStroke, 
            Paint outlinePaint)
    {
        this(label, description, toolTipText, urlText, true, shape, true, fillPaint, true, outlinePaint, outlineStroke, false, UNUSED_SHAPE, UNUSED_STROKE, ((Paint) (Color.black)));
    }

    public LegendItem(AttributedString label, String description, String toolTipText, String urlText, Shape line, Stroke lineStroke, Paint linePaint)
    {
        this(label, description, toolTipText, urlText, false, UNUSED_SHAPE, false, ((Paint) (Color.black)), false, ((Paint) (Color.black)), UNUSED_STROKE, true, line, lineStroke, linePaint);
    }

    public LegendItem(AttributedString label, String description, String toolTipText, String urlText, boolean shapeVisible, Shape shape, boolean shapeFilled, 
            Paint fillPaint, boolean shapeOutlineVisible, Paint outlinePaint, Stroke outlineStroke, boolean lineVisible, Shape line, Stroke lineStroke, 
            Paint linePaint)
    {
        if(label == null)
            throw new IllegalArgumentException("Null 'label' argument.");
        if(fillPaint == null)
            throw new IllegalArgumentException("Null 'fillPaint' argument.");
        if(lineStroke == null)
            throw new IllegalArgumentException("Null 'lineStroke' argument.");
        if(line == null)
            throw new IllegalArgumentException("Null 'line' argument.");
        if(linePaint == null)
            throw new IllegalArgumentException("Null 'linePaint' argument.");
        if(outlinePaint == null)
            throw new IllegalArgumentException("Null 'outlinePaint' argument.");
        if(outlineStroke == null)
        {
            throw new IllegalArgumentException("Null 'outlineStroke' argument.");
        } else
        {
            this.label = characterIteratorToString(label.getIterator());
            attributedLabel = label;
            this.description = description;
            this.shapeVisible = shapeVisible;
            this.shape = shape;
            this.shapeFilled = shapeFilled;
            this.fillPaint = fillPaint;
            fillPaintTransformer = new StandardGradientPaintTransformer();
            this.shapeOutlineVisible = shapeOutlineVisible;
            this.outlinePaint = outlinePaint;
            this.outlineStroke = outlineStroke;
            this.lineVisible = lineVisible;
            this.line = line;
            this.lineStroke = lineStroke;
            this.linePaint = linePaint;
            this.toolTipText = toolTipText;
            this.urlText = urlText;
            return;
        }
    }

    private String characterIteratorToString(CharacterIterator iterator)
    {
        int endIndex = iterator.getEndIndex();
        int beginIndex = iterator.getBeginIndex();
        int count = endIndex - beginIndex;
        if(count <= 0)
            return "";
        char chars[] = new char[count];
        int i = 0;
        for(char c = iterator.first(); c != '\uFFFF'; c = iterator.next())
        {
            chars[i] = c;
            i++;
        }

        return new String(chars);
    }

    public Dataset getDataset()
    {
        return dataset;
    }

    public void setDataset(Dataset dataset)
    {
        this.dataset = dataset;
    }

    public int getDatasetIndex()
    {
        return datasetIndex;
    }

    public void setDatasetIndex(int index)
    {
        datasetIndex = index;
    }

    public Comparable getSeriesKey()
    {
        return seriesKey;
    }

    public void setSeriesKey(Comparable key)
    {
        seriesKey = key;
    }

    public int getSeriesIndex()
    {
        return series;
    }

    public void setSeriesIndex(int index)
    {
        series = index;
    }

    public String getLabel()
    {
        return label;
    }

    public Font getLabelFont()
    {
        return labelFont;
    }

    public void setLabelFont(Font font)
    {
        labelFont = font;
    }

    public Paint getLabelPaint()
    {
        return labelPaint;
    }

    public void setLabelPaint(Paint paint)
    {
        labelPaint = paint;
    }

    public AttributedString getAttributedLabel()
    {
        return attributedLabel;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String text)
    {
        description = text;
    }

    public String getToolTipText()
    {
        return toolTipText;
    }

    public void setToolTipText(String text)
    {
        toolTipText = text;
    }

    public String getURLText()
    {
        return urlText;
    }

    public void setURLText(String text)
    {
        urlText = text;
    }

    public boolean isShapeVisible()
    {
        return shapeVisible;
    }

    public void setShapeVisible(boolean visible)
    {
        shapeVisible = visible;
    }

    public Shape getShape()
    {
        return shape;
    }

    public void setShape(Shape shape)
    {
        if(shape == null)
        {
            throw new IllegalArgumentException("Null 'shape' argument.");
        } else
        {
            this.shape = shape;
            return;
        }
    }

    public boolean isShapeFilled()
    {
        return shapeFilled;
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
            return;
        }
    }

    public boolean isShapeOutlineVisible()
    {
        return shapeOutlineVisible;
    }

    public Stroke getLineStroke()
    {
        return lineStroke;
    }

    public Paint getLinePaint()
    {
        return linePaint;
    }

    public void setLinePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            linePaint = paint;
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
            return;
        }
    }

    public Stroke getOutlineStroke()
    {
        return outlineStroke;
    }

    public void setOutlineStroke(Stroke stroke)
    {
        outlineStroke = stroke;
    }

    public boolean isLineVisible()
    {
        return lineVisible;
    }

    public void setLineVisible(boolean visible)
    {
        lineVisible = visible;
    }

    public Shape getLine()
    {
        return line;
    }

    public void setLine(Shape line)
    {
        if(line == null)
        {
            throw new IllegalArgumentException("Null 'line' argument.");
        } else
        {
            this.line = line;
            return;
        }
    }

    public GradientPaintTransformer getFillPaintTransformer()
    {
        return fillPaintTransformer;
    }

    public void setFillPaintTransformer(GradientPaintTransformer transformer)
    {
        if(transformer == null)
        {
            throw new IllegalArgumentException("Null 'transformer' attribute.");
        } else
        {
            fillPaintTransformer = transformer;
            return;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LegendItem))
            return false;
        LegendItem that = (LegendItem)obj;
        if(datasetIndex != that.datasetIndex)
            return false;
        if(series != that.series)
            return false;
        if(!label.equals(that.label))
            return false;
        if(!AttributedStringUtilities.equal(attributedLabel, that.attributedLabel))
            return false;
        if(!ObjectUtilities.equal(description, that.description))
            return false;
        if(shapeVisible != that.shapeVisible)
            return false;
        if(!ShapeUtilities.equal(shape, that.shape))
            return false;
        if(shapeFilled != that.shapeFilled)
            return false;
        if(!PaintUtilities.equal(fillPaint, that.fillPaint))
            return false;
        if(!ObjectUtilities.equal(fillPaintTransformer, that.fillPaintTransformer))
            return false;
        if(shapeOutlineVisible != that.shapeOutlineVisible)
            return false;
        if(!outlineStroke.equals(that.outlineStroke))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if((!lineVisible) == that.lineVisible)
            return false;
        if(!ShapeUtilities.equal(line, that.line))
            return false;
        if(!lineStroke.equals(that.lineStroke))
            return false;
        if(!PaintUtilities.equal(linePaint, that.linePaint))
            return false;
        if(!ObjectUtilities.equal(labelFont, that.labelFont))
            return false;
        return PaintUtilities.equal(labelPaint, that.labelPaint);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        LegendItem clone = (LegendItem)super.clone();
        if(seriesKey instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)seriesKey;
            clone.seriesKey = (Comparable)pc.clone();
        }
        clone.shape = ShapeUtilities.clone(shape);
        if(fillPaintTransformer instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)fillPaintTransformer;
            clone.fillPaintTransformer = (GradientPaintTransformer)pc.clone();
        }
        clone.line = ShapeUtilities.clone(line);
        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeAttributedString(attributedLabel, stream);
        SerialUtilities.writeShape(shape, stream);
        SerialUtilities.writePaint(fillPaint, stream);
        SerialUtilities.writeStroke(outlineStroke, stream);
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writeShape(line, stream);
        SerialUtilities.writeStroke(lineStroke, stream);
        SerialUtilities.writePaint(linePaint, stream);
        SerialUtilities.writePaint(labelPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        attributedLabel = SerialUtilities.readAttributedString(stream);
        shape = SerialUtilities.readShape(stream);
        fillPaint = SerialUtilities.readPaint(stream);
        outlineStroke = SerialUtilities.readStroke(stream);
        outlinePaint = SerialUtilities.readPaint(stream);
        line = SerialUtilities.readShape(stream);
        lineStroke = SerialUtilities.readStroke(stream);
        linePaint = SerialUtilities.readPaint(stream);
        labelPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0xf4efb98f8592eff8L;
    private Dataset dataset;
    private Comparable seriesKey;
    private int datasetIndex;
    private int series;
    private String label;
    private Font labelFont;
    private transient Paint labelPaint;
    private transient AttributedString attributedLabel;
    private String description;
    private String toolTipText;
    private String urlText;
    private boolean shapeVisible;
    private transient Shape shape;
    private boolean shapeFilled;
    private transient Paint fillPaint;
    private GradientPaintTransformer fillPaintTransformer;
    private boolean shapeOutlineVisible;
    private transient Paint outlinePaint;
    private transient Stroke outlineStroke;
    private boolean lineVisible;
    private transient Shape line;
    private transient Stroke lineStroke;
    private transient Paint linePaint;
    private static final Shape UNUSED_SHAPE = new java.awt.geom.Line2D.Float();
    private static final Stroke UNUSED_STROKE = new BasicStroke(0.0F);

}
