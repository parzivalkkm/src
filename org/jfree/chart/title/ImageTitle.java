// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageTitle.java

package org.jfree.chart.title;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.block.RectangleConstraint;
import org.jfree.chart.event.TitleChangeEvent;
import org.jfree.ui.*;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.title:
//            Title

public class ImageTitle extends Title
{

    public ImageTitle(Image image)
    {
        this(image, image.getHeight(null), image.getWidth(null), Title.DEFAULT_POSITION, Title.DEFAULT_HORIZONTAL_ALIGNMENT, Title.DEFAULT_VERTICAL_ALIGNMENT, Title.DEFAULT_PADDING);
    }

    public ImageTitle(Image image, RectangleEdge position, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment)
    {
        this(image, image.getHeight(null), image.getWidth(null), position, horizontalAlignment, verticalAlignment, Title.DEFAULT_PADDING);
    }

    public ImageTitle(Image image, int height, int width, RectangleEdge position, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, RectangleInsets padding)
    {
        super(position, horizontalAlignment, verticalAlignment, padding);
        if(image == null)
        {
            throw new NullPointerException("Null 'image' argument.");
        } else
        {
            this.image = image;
            setHeight(height);
            setWidth(width);
            return;
        }
    }

    public Image getImage()
    {
        return image;
    }

    public void setImage(Image image)
    {
        if(image == null)
        {
            throw new NullPointerException("Null 'image' argument.");
        } else
        {
            this.image = image;
            notifyListeners(new TitleChangeEvent(this));
            return;
        }
    }

    public Size2D arrange(Graphics2D g2, RectangleConstraint constraint)
    {
        Size2D s = new Size2D(image.getWidth(null), image.getHeight(null));
        return new Size2D(calculateTotalWidth(s.getWidth()), calculateTotalHeight(s.getHeight()));
    }

    public void draw(Graphics2D g2, Rectangle2D area)
    {
        RectangleEdge position = getPosition();
        if(position == RectangleEdge.TOP || position == RectangleEdge.BOTTOM)
            drawHorizontal(g2, area);
        else
        if(position == RectangleEdge.LEFT || position == RectangleEdge.RIGHT)
            drawVertical(g2, area);
        else
            throw new RuntimeException("Invalid title position.");
    }

    protected Size2D drawHorizontal(Graphics2D g2, Rectangle2D chartArea)
    {
        double startY = 0.0D;
        double topSpace = 0.0D;
        double bottomSpace = 0.0D;
        double leftSpace = 0.0D;
        double rightSpace = 0.0D;
        double w = getWidth();
        double h = getHeight();
        RectangleInsets padding = getPadding();
        topSpace = padding.calculateTopOutset(h);
        bottomSpace = padding.calculateBottomOutset(h);
        leftSpace = padding.calculateLeftOutset(w);
        rightSpace = padding.calculateRightOutset(w);
        if(getPosition() == RectangleEdge.TOP)
            startY = chartArea.getY() + topSpace;
        else
            startY = (chartArea.getY() + chartArea.getHeight()) - bottomSpace - h;
        HorizontalAlignment horizontalAlignment = getHorizontalAlignment();
        double startX = 0.0D;
        if(horizontalAlignment == HorizontalAlignment.CENTER)
            startX = (chartArea.getX() + leftSpace + chartArea.getWidth() / 2D) - w / 2D;
        else
        if(horizontalAlignment == HorizontalAlignment.LEFT)
            startX = chartArea.getX() + leftSpace;
        else
        if(horizontalAlignment == HorizontalAlignment.RIGHT)
            startX = (chartArea.getX() + chartArea.getWidth()) - rightSpace - w;
        g2.drawImage(image, (int)startX, (int)startY, (int)w, (int)h, null);
        return new Size2D(chartArea.getWidth() + leftSpace + rightSpace, h + topSpace + bottomSpace);
    }

    protected Size2D drawVertical(Graphics2D g2, Rectangle2D chartArea)
    {
        double startX = 0.0D;
        double topSpace = 0.0D;
        double bottomSpace = 0.0D;
        double leftSpace = 0.0D;
        double rightSpace = 0.0D;
        double w = getWidth();
        double h = getHeight();
        RectangleInsets padding = getPadding();
        if(padding != null)
        {
            topSpace = padding.calculateTopOutset(h);
            bottomSpace = padding.calculateBottomOutset(h);
            leftSpace = padding.calculateLeftOutset(w);
            rightSpace = padding.calculateRightOutset(w);
        }
        if(getPosition() == RectangleEdge.LEFT)
            startX = chartArea.getX() + leftSpace;
        else
            startX = chartArea.getMaxX() - rightSpace - w;
        VerticalAlignment alignment = getVerticalAlignment();
        double startY = 0.0D;
        if(alignment == VerticalAlignment.CENTER)
            startY = (chartArea.getMinY() + topSpace + chartArea.getHeight() / 2D) - h / 2D;
        else
        if(alignment == VerticalAlignment.TOP)
            startY = chartArea.getMinY() + topSpace;
        else
        if(alignment == VerticalAlignment.BOTTOM)
            startY = chartArea.getMaxY() - bottomSpace - h;
        g2.drawImage(image, (int)startX, (int)startY, (int)w, (int)h, null);
        return new Size2D(chartArea.getWidth() + leftSpace + rightSpace, h + topSpace + bottomSpace);
    }

    public Object draw(Graphics2D g2, Rectangle2D area, Object params)
    {
        draw(g2, area);
        return null;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ImageTitle))
            return false;
        ImageTitle that = (ImageTitle)obj;
        if(!ObjectUtilities.equal(image, that.image))
            return false;
        else
            return super.equals(obj);
    }

    private Image image;
}
