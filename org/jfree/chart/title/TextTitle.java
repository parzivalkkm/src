// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextTitle.java

package org.jfree.chart.title;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.block.*;
import org.jfree.chart.entity.StandardEntityCollection;
import org.jfree.chart.entity.TitleEntity;
import org.jfree.chart.event.TitleChangeEvent;
import org.jfree.data.Range;
import org.jfree.io.SerialUtilities;
import org.jfree.text.*;
import org.jfree.ui.*;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.title:
//            Title

public class TextTitle extends Title
    implements Serializable, Cloneable, PublicCloneable
{

    public TextTitle()
    {
        this("");
    }

    public TextTitle(String text)
    {
        this(text, DEFAULT_FONT, DEFAULT_TEXT_PAINT, Title.DEFAULT_POSITION, Title.DEFAULT_HORIZONTAL_ALIGNMENT, Title.DEFAULT_VERTICAL_ALIGNMENT, Title.DEFAULT_PADDING);
    }

    public TextTitle(String text, Font font)
    {
        this(text, font, DEFAULT_TEXT_PAINT, Title.DEFAULT_POSITION, Title.DEFAULT_HORIZONTAL_ALIGNMENT, Title.DEFAULT_VERTICAL_ALIGNMENT, Title.DEFAULT_PADDING);
    }

    public TextTitle(String text, Font font, Paint paint, RectangleEdge position, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, RectangleInsets padding)
    {
        super(position, horizontalAlignment, verticalAlignment, padding);
        expandToFitSpace = false;
        maximumLinesToDisplay = 0x7fffffff;
        if(text == null)
            throw new NullPointerException("Null 'text' argument.");
        if(font == null)
            throw new NullPointerException("Null 'font' argument.");
        if(paint == null)
        {
            throw new NullPointerException("Null 'paint' argument.");
        } else
        {
            this.text = text;
            this.font = font;
            this.paint = paint;
            textAlignment = horizontalAlignment;
            backgroundPaint = null;
            content = null;
            toolTipText = null;
            urlText = null;
            return;
        }
    }

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        if(text == null)
            throw new IllegalArgumentException("Null 'text' argument.");
        if(!this.text.equals(text))
        {
            this.text = text;
            notifyListeners(new TitleChangeEvent(this));
        }
    }

    public HorizontalAlignment getTextAlignment()
    {
        return textAlignment;
    }

    public void setTextAlignment(HorizontalAlignment alignment)
    {
        if(alignment == null)
        {
            throw new IllegalArgumentException("Null 'alignment' argument.");
        } else
        {
            textAlignment = alignment;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public Font getFont()
    {
        return font;
    }

    public void setFont(Font font)
    {
        if(font == null)
            throw new IllegalArgumentException("Null 'font' argument.");
        if(!this.font.equals(font))
        {
            this.font = font;
            notifyListeners(new TitleChangeEvent(this));
        }
    }

    public Paint getPaint()
    {
        return paint;
    }

    public void setPaint(Paint paint)
    {
        if(paint == null)
            throw new IllegalArgumentException("Null 'paint' argument.");
        if(!this.paint.equals(paint))
        {
            this.paint = paint;
            notifyListeners(new TitleChangeEvent(this));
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

    public String getToolTipText()
    {
        return toolTipText;
    }

    public void setToolTipText(String text)
    {
        toolTipText = text;
        notifyListeners(new TitleChangeEvent(this));
    }

    public String getURLText()
    {
        return urlText;
    }

    public void setURLText(String text)
    {
        urlText = text;
        notifyListeners(new TitleChangeEvent(this));
    }

    public boolean getExpandToFitSpace()
    {
        return expandToFitSpace;
    }

    public void setExpandToFitSpace(boolean expand)
    {
        expandToFitSpace = expand;
        notifyListeners(new TitleChangeEvent(this));
    }

    public int getMaximumLinesToDisplay()
    {
        return maximumLinesToDisplay;
    }

    public void setMaximumLinesToDisplay(int max)
    {
        maximumLinesToDisplay = max;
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
                contentSize = arrangeNN(g2);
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
                contentSize = arrangeRN(g2, cc.getWidthRange());
            else
            if(h == LengthConstraintType.RANGE)
                contentSize = arrangeRR(g2, cc.getWidthRange(), cc.getHeightRange());
            else
            if(h == LengthConstraintType.FIXED)
                throw new RuntimeException("Not yet implemented.");
        } else
        if(w == LengthConstraintType.FIXED)
            if(h == LengthConstraintType.NONE)
            {
                contentSize = arrangeFN(g2, cc.getWidth());
            } else
            {
                if(h == LengthConstraintType.RANGE)
                    throw new RuntimeException("Not yet implemented.");
                if(h == LengthConstraintType.FIXED)
                    throw new RuntimeException("Not yet implemented.");
            }
        return new Size2D(calculateTotalWidth(contentSize.getWidth()), calculateTotalHeight(contentSize.getHeight()));
    }

    protected Size2D arrangeNN(Graphics2D g2)
    {
        Range max = new Range(0.0D, 3.4028234663852886E+038D);
        return arrangeRR(g2, max, max);
    }

    protected Size2D arrangeFN(Graphics2D g2, double w)
    {
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP || position == RectangleEdge.BOTTOM)
        {
            float maxWidth = (float)w;
            g2.setFont(font);
            content = TextUtilities.createTextBlock(text, font, paint, maxWidth, maximumLinesToDisplay, new G2TextMeasurer(g2));
            content.setLineAlignment(textAlignment);
            Size2D contentSize = content.calculateDimensions(g2);
            if(expandToFitSpace)
                return new Size2D(maxWidth, contentSize.getHeight());
            else
                return contentSize;
        }
        if(position == RectangleEdge.LEFT || position == RectangleEdge.RIGHT)
        {
            float maxWidth = 3.402823E+038F;
            g2.setFont(font);
            content = TextUtilities.createTextBlock(text, font, paint, maxWidth, maximumLinesToDisplay, new G2TextMeasurer(g2));
            content.setLineAlignment(textAlignment);
            Size2D contentSize = content.calculateDimensions(g2);
            if(expandToFitSpace)
                return new Size2D(contentSize.getHeight(), maxWidth);
            else
                return new Size2D(contentSize.height, contentSize.width);
        } else
        {
            throw new RuntimeException("Unrecognised exception.");
        }
    }

    protected Size2D arrangeRN(Graphics2D g2, Range widthRange)
    {
        Size2D s = arrangeNN(g2);
        if(widthRange.contains(s.getWidth()))
        {
            return s;
        } else
        {
            double ww = widthRange.constrain(s.getWidth());
            return arrangeFN(g2, ww);
        }
    }

    protected Size2D arrangeRR(Graphics2D g2, Range widthRange, Range heightRange)
    {
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP || position == RectangleEdge.BOTTOM)
        {
            float maxWidth = (float)widthRange.getUpperBound();
            g2.setFont(font);
            content = TextUtilities.createTextBlock(text, font, paint, maxWidth, maximumLinesToDisplay, new G2TextMeasurer(g2));
            content.setLineAlignment(textAlignment);
            Size2D contentSize = content.calculateDimensions(g2);
            if(expandToFitSpace)
                return new Size2D(maxWidth, contentSize.getHeight());
            else
                return contentSize;
        }
        if(position == RectangleEdge.LEFT || position == RectangleEdge.RIGHT)
        {
            float maxWidth = (float)heightRange.getUpperBound();
            g2.setFont(font);
            content = TextUtilities.createTextBlock(text, font, paint, maxWidth, maximumLinesToDisplay, new G2TextMeasurer(g2));
            content.setLineAlignment(textAlignment);
            Size2D contentSize = content.calculateDimensions(g2);
            if(expandToFitSpace)
                return new Size2D(contentSize.getHeight(), maxWidth);
            else
                return new Size2D(contentSize.height, contentSize.width);
        } else
        {
            throw new RuntimeException("Unrecognised exception.");
        }
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        draw(g2, area, null);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        if(content == null)
            return null;
        area = trimMargin(area);
        drawBorder(g2, area);
        if(text.equals(""))
            return null;
        org.jfree.chart.entity.ChartEntity entity = null;
        if(params instanceof EntityBlockParams)
        {
            EntityBlockParams p = (EntityBlockParams)params;
            if(p.getGenerateEntities())
                entity = new TitleEntity(area, this, toolTipText, urlText);
        }
        area = trimBorder(area);
        if(backgroundPaint != null)
        {
            g2.setPaint(backgroundPaint);
            g2.fill(area);
        }
        area = trimPadding(area);
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP || position == RectangleEdge.BOTTOM)
            drawHorizontal(g2, area);
        else
        if(position == RectangleEdge.LEFT || position == RectangleEdge.RIGHT)
            drawVertical(g2, area);
        BlockResult result = new BlockResult();
        if(entity != null)
        {
            StandardEntityCollection sec = new StandardEntityCollection();
            sec.add(entity);
            result.setEntityCollection(sec);
        }
        return result;
    }

    protected void drawHorizontal(Graphics2D g2, Rectangle2D area)
    {
        Rectangle2D titleArea = (Rectangle2D)area.clone();
        g2.setFont(font);
        g2.setPaint(paint);
        TextBlockAnchor anchor = null;
        float x = 0.0F;
        HorizontalAlignment horizontalAlignment = getHorizontalAlignment();
        if(horizontalAlignment == HorizontalAlignment.LEFT)
        {
            x = (float)titleArea.getX();
            anchor = TextBlockAnchor.TOP_LEFT;
        } else
        if(horizontalAlignment == HorizontalAlignment.RIGHT)
        {
            x = (float)titleArea.getMaxX();
            anchor = TextBlockAnchor.TOP_RIGHT;
        } else
        if(horizontalAlignment == HorizontalAlignment.CENTER)
        {
            x = (float)titleArea.getCenterX();
            anchor = TextBlockAnchor.TOP_CENTER;
        }
        float y = 0.0F;
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP)
            y = (float)titleArea.getY();
        else
        if(position == RectangleEdge.BOTTOM)
        {
            y = (float)titleArea.getMaxY();
            if(horizontalAlignment == HorizontalAlignment.LEFT)
                anchor = TextBlockAnchor.BOTTOM_LEFT;
            else
            if(horizontalAlignment == HorizontalAlignment.CENTER)
                anchor = TextBlockAnchor.BOTTOM_CENTER;
            else
            if(horizontalAlignment == HorizontalAlignment.RIGHT)
                anchor = TextBlockAnchor.BOTTOM_RIGHT;
        }
        content.draw(g2, x, y, anchor);
    }

    protected void drawVertical(Graphics2D g2, Rectangle2D area)
    {
        Rectangle2D titleArea = (Rectangle2D)area.clone();
        g2.setFont(font);
        g2.setPaint(paint);
        TextBlockAnchor anchor = null;
        float y = 0.0F;
        VerticalAlignment verticalAlignment = getVerticalAlignment();
        if(verticalAlignment == VerticalAlignment.TOP)
        {
            y = (float)titleArea.getY();
            anchor = TextBlockAnchor.TOP_RIGHT;
        } else
        if(verticalAlignment == VerticalAlignment.BOTTOM)
        {
            y = (float)titleArea.getMaxY();
            anchor = TextBlockAnchor.TOP_LEFT;
        } else
        if(verticalAlignment == VerticalAlignment.CENTER)
        {
            y = (float)titleArea.getCenterY();
            anchor = TextBlockAnchor.TOP_CENTER;
        }
        float x = 0.0F;
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.LEFT)
            x = (float)titleArea.getX();
        else
        if(position == RectangleEdge.RIGHT)
        {
            x = (float)titleArea.getMaxX();
            if(verticalAlignment == VerticalAlignment.TOP)
                anchor = TextBlockAnchor.BOTTOM_RIGHT;
            else
            if(verticalAlignment == VerticalAlignment.CENTER)
                anchor = TextBlockAnchor.BOTTOM_CENTER;
            else
            if(verticalAlignment == VerticalAlignment.BOTTOM)
                anchor = TextBlockAnchor.BOTTOM_LEFT;
        }
        content.draw(g2, x, y, anchor, x, y, -1.5707963267948966D);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TextTitle))
            return false;
        TextTitle that = (TextTitle)obj;
        if(!ObjectUtilities.equal(text, that.text))
            return false;
        if(!ObjectUtilities.equal(font, that.font))
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(textAlignment != that.textAlignment)
            return false;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(maximumLinesToDisplay != that.maximumLinesToDisplay)
            return false;
        if(expandToFitSpace != that.expandToFitSpace)
            return false;
        if(!ObjectUtilities.equal(toolTipText, that.toolTipText))
            return false;
        if(!ObjectUtilities.equal(urlText, that.urlText))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = 29 * result + (text == null ? 0 : text.hashCode());
        result = 29 * result + (font == null ? 0 : font.hashCode());
        result = 29 * result + (paint == null ? 0 : paint.hashCode());
        result = 29 * result + (backgroundPaint == null ? 0 : backgroundPaint.hashCode());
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
        SerialUtilities.writePaint(paint, stream);
        SerialUtilities.writePaint(backgroundPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        paint = SerialUtilities.readPaint(stream);
        backgroundPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x742f598c76bdaec3L;
    public static final Font DEFAULT_FONT = new Font("SansSerif", 1, 12);
    public static final Paint DEFAULT_TEXT_PAINT;
    private String text;
    private Font font;
    private HorizontalAlignment textAlignment;
    private transient Paint paint;
    private transient Paint backgroundPaint;
    private String toolTipText;
    private String urlText;
    private TextBlock content;
    private boolean expandToFitSpace;
    private int maximumLinesToDisplay;

    static 
    {
        DEFAULT_TEXT_PAINT = Color.black;
    }
}
