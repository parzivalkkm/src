// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RectangleInsets.java

package org.jfree.ui;

import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.util.UnitType;

// Referenced classes of package org.jfree.ui:
//            LengthAdjustmentType

public class RectangleInsets
    implements Serializable
{

    public RectangleInsets()
    {
        this(1.0D, 1.0D, 1.0D, 1.0D);
    }

    public RectangleInsets(double top, double left, double bottom, double right)
    {
        this(UnitType.ABSOLUTE, top, left, bottom, right);
    }

    public RectangleInsets(UnitType unitType, double top, double left, double bottom, 
            double right)
    {
        if(unitType == null)
        {
            throw new IllegalArgumentException("Null 'unitType' argument.");
        } else
        {
            this.unitType = unitType;
            this.top = top;
            this.bottom = bottom;
            this.left = left;
            this.right = right;
            return;
        }
    }

    public UnitType getUnitType()
    {
        return unitType;
    }

    public double getTop()
    {
        return top;
    }

    public double getBottom()
    {
        return bottom;
    }

    public double getLeft()
    {
        return left;
    }

    public double getRight()
    {
        return right;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof RectangleInsets))
            return false;
        RectangleInsets that = (RectangleInsets)obj;
        if(that.unitType != unitType)
            return false;
        if(left != that.left)
            return false;
        if(right != that.right)
            return false;
        if(top != that.top)
            return false;
        return bottom == that.bottom;
    }

    public int hashCode()
    {
        int result = unitType == null ? 0 : unitType.hashCode();
        long temp = top == 0.0D ? 0L : java.lang.Double.doubleToLongBits(top);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = bottom == 0.0D ? 0L : java.lang.Double.doubleToLongBits(bottom);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = left == 0.0D ? 0L : java.lang.Double.doubleToLongBits(left);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = right == 0.0D ? 0L : java.lang.Double.doubleToLongBits(right);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public String toString()
    {
        return "RectangleInsets[t=" + top + ",l=" + left + ",b=" + bottom + ",r=" + right + "]";
    }

    public Rectangle2D createAdjustedRectangle(Rectangle2D base, LengthAdjustmentType horizontal, LengthAdjustmentType vertical)
    {
        if(base == null)
            throw new IllegalArgumentException("Null 'base' argument.");
        double x = base.getX();
        double y = base.getY();
        double w = base.getWidth();
        double h = base.getHeight();
        if(horizontal == LengthAdjustmentType.EXPAND)
        {
            double leftOutset = calculateLeftOutset(w);
            x -= leftOutset;
            w = w + leftOutset + calculateRightOutset(w);
        } else
        if(horizontal == LengthAdjustmentType.CONTRACT)
        {
            double leftMargin = calculateLeftInset(w);
            x += leftMargin;
            w = w - leftMargin - calculateRightInset(w);
        }
        if(vertical == LengthAdjustmentType.EXPAND)
        {
            double topMargin = calculateTopOutset(h);
            y -= topMargin;
            h = h + topMargin + calculateBottomOutset(h);
        } else
        if(vertical == LengthAdjustmentType.CONTRACT)
        {
            double topMargin = calculateTopInset(h);
            y += topMargin;
            h = h - topMargin - calculateBottomInset(h);
        }
        return new java.awt.geom.Rectangle2D.Double(x, y, w, h);
    }

    public Rectangle2D createInsetRectangle(Rectangle2D base)
    {
        return createInsetRectangle(base, true, true);
    }

    public Rectangle2D createInsetRectangle(Rectangle2D base, boolean horizontal, boolean vertical)
    {
        if(base == null)
            throw new IllegalArgumentException("Null 'base' argument.");
        double topMargin = 0.0D;
        double bottomMargin = 0.0D;
        if(vertical)
        {
            topMargin = calculateTopInset(base.getHeight());
            bottomMargin = calculateBottomInset(base.getHeight());
        }
        double leftMargin = 0.0D;
        double rightMargin = 0.0D;
        if(horizontal)
        {
            leftMargin = calculateLeftInset(base.getWidth());
            rightMargin = calculateRightInset(base.getWidth());
        }
        return new java.awt.geom.Rectangle2D.Double(base.getX() + leftMargin, base.getY() + topMargin, base.getWidth() - leftMargin - rightMargin, base.getHeight() - topMargin - bottomMargin);
    }

    public Rectangle2D createOutsetRectangle(Rectangle2D base)
    {
        return createOutsetRectangle(base, true, true);
    }

    public Rectangle2D createOutsetRectangle(Rectangle2D base, boolean horizontal, boolean vertical)
    {
        if(base == null)
            throw new IllegalArgumentException("Null 'base' argument.");
        double topMargin = 0.0D;
        double bottomMargin = 0.0D;
        if(vertical)
        {
            topMargin = calculateTopOutset(base.getHeight());
            bottomMargin = calculateBottomOutset(base.getHeight());
        }
        double leftMargin = 0.0D;
        double rightMargin = 0.0D;
        if(horizontal)
        {
            leftMargin = calculateLeftOutset(base.getWidth());
            rightMargin = calculateRightOutset(base.getWidth());
        }
        return new java.awt.geom.Rectangle2D.Double(base.getX() - leftMargin, base.getY() - topMargin, base.getWidth() + leftMargin + rightMargin, base.getHeight() + topMargin + bottomMargin);
    }

    public double calculateTopInset(double height)
    {
        double result = top;
        if(unitType == UnitType.RELATIVE)
            result = top * height;
        return result;
    }

    public double calculateTopOutset(double height)
    {
        double result = top;
        if(unitType == UnitType.RELATIVE)
            result = (height / (1.0D - top - bottom)) * top;
        return result;
    }

    public double calculateBottomInset(double height)
    {
        double result = bottom;
        if(unitType == UnitType.RELATIVE)
            result = bottom * height;
        return result;
    }

    public double calculateBottomOutset(double height)
    {
        double result = bottom;
        if(unitType == UnitType.RELATIVE)
            result = (height / (1.0D - top - bottom)) * bottom;
        return result;
    }

    public double calculateLeftInset(double width)
    {
        double result = left;
        if(unitType == UnitType.RELATIVE)
            result = left * width;
        return result;
    }

    public double calculateLeftOutset(double width)
    {
        double result = left;
        if(unitType == UnitType.RELATIVE)
            result = (width / (1.0D - left - right)) * left;
        return result;
    }

    public double calculateRightInset(double width)
    {
        double result = right;
        if(unitType == UnitType.RELATIVE)
            result = right * width;
        return result;
    }

    public double calculateRightOutset(double width)
    {
        double result = right;
        if(unitType == UnitType.RELATIVE)
            result = (width / (1.0D - left - right)) * right;
        return result;
    }

    public double trimWidth(double width)
    {
        return width - calculateLeftInset(width) - calculateRightInset(width);
    }

    public double extendWidth(double width)
    {
        return width + calculateLeftOutset(width) + calculateRightOutset(width);
    }

    public double trimHeight(double height)
    {
        return height - calculateTopInset(height) - calculateBottomInset(height);
    }

    public double extendHeight(double height)
    {
        return height + calculateTopOutset(height) + calculateBottomOutset(height);
    }

    public void trim(Rectangle2D area)
    {
        double w = area.getWidth();
        double h = area.getHeight();
        double l = calculateLeftInset(w);
        double r = calculateRightInset(w);
        double t = calculateTopInset(h);
        double b = calculateBottomInset(h);
        area.setRect(area.getX() + l, area.getY() + t, w - l - r, h - t - b);
    }

    private static final long serialVersionUID = 0x1a663b675250f1bcL;
    public static final RectangleInsets ZERO_INSETS;
    private UnitType unitType;
    private double top;
    private double left;
    private double bottom;
    private double right;

    static 
    {
        ZERO_INSETS = new RectangleInsets(UnitType.ABSOLUTE, 0.0D, 0.0D, 0.0D, 0.0D);
    }
}
