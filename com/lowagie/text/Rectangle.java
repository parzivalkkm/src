// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.GrayColor;
import java.awt.Color;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            DocumentException, Element, ElementListener

public class Rectangle
    implements Element
{

    public Rectangle(float f, float f1, float f2, float f3)
    {
        rotation = 0;
        backgroundColor = null;
        border = -1;
        useVariableBorders = false;
        borderWidth = -1F;
        borderWidthLeft = -1F;
        borderWidthRight = -1F;
        borderWidthTop = -1F;
        borderWidthBottom = -1F;
        borderColor = null;
        borderColorLeft = null;
        borderColorRight = null;
        borderColorTop = null;
        borderColorBottom = null;
        llx = f;
        lly = f1;
        urx = f2;
        ury = f3;
    }

    public Rectangle(float f, float f1)
    {
        this(0.0F, 0.0F, f, f1);
    }

    public Rectangle(Rectangle rectangle1)
    {
        this(rectangle1.llx, rectangle1.lly, rectangle1.urx, rectangle1.ury);
        cloneNonPositionParameters(rectangle1);
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            return elementlistener.add(this);
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 30;
    }

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return false;
    }

    public void setLeft(float f)
    {
        llx = f;
    }

    public float getLeft()
    {
        return llx;
    }

    public float getLeft(float f)
    {
        return llx + f;
    }

    public void setRight(float f)
    {
        urx = f;
    }

    public float getRight()
    {
        return urx;
    }

    public float getRight(float f)
    {
        return urx - f;
    }

    public float getWidth()
    {
        return urx - llx;
    }

    public void setTop(float f)
    {
        ury = f;
    }

    public float getTop()
    {
        return ury;
    }

    public float getTop(float f)
    {
        return ury - f;
    }

    public void setBottom(float f)
    {
        lly = f;
    }

    public float getBottom()
    {
        return lly;
    }

    public float getBottom(float f)
    {
        return lly + f;
    }

    public float getHeight()
    {
        return ury - lly;
    }

    public void normalize()
    {
        if(llx > urx)
        {
            float f = llx;
            llx = urx;
            urx = f;
        }
        if(lly > ury)
        {
            float f1 = lly;
            lly = ury;
            ury = f1;
        }
    }

    public int getRotation()
    {
        return rotation;
    }

    public Rectangle rotate()
    {
        Rectangle rectangle1 = new Rectangle(lly, llx, ury, urx);
        rectangle1.rotation = rotation + 90;
        rectangle1.rotation %= 360;
        return rectangle1;
    }

    public Color getBackgroundColor()
    {
        return backgroundColor;
    }

    public void setBackgroundColor(Color color)
    {
        backgroundColor = color;
    }

    public float getGrayFill()
    {
        if(backgroundColor instanceof GrayColor)
            return ((GrayColor)backgroundColor).getGray();
        else
            return 0.0F;
    }

    public void setGrayFill(float f)
    {
        backgroundColor = new GrayColor(f);
    }

    public int getBorder()
    {
        return border;
    }

    public boolean hasBorders()
    {
        switch(border)
        {
        case -1: 
        case 0: // '\0'
            return false;
        }
        return borderWidth > 0.0F || borderWidthLeft > 0.0F || borderWidthRight > 0.0F || borderWidthTop > 0.0F || borderWidthBottom > 0.0F;
    }

    public boolean hasBorder(int i)
    {
        if(border == -1)
            return false;
        else
            return (border & i) == i;
    }

    public void setBorder(int i)
    {
        border = i;
    }

    public boolean isUseVariableBorders()
    {
        return useVariableBorders;
    }

    public void setUseVariableBorders(boolean flag)
    {
        useVariableBorders = flag;
    }

    public void enableBorderSide(int i)
    {
        if(border == -1)
            border = 0;
        border |= i;
    }

    public void disableBorderSide(int i)
    {
        if(border == -1)
            border = 0;
        border &= ~i;
    }

    public float getBorderWidth()
    {
        return borderWidth;
    }

    public void setBorderWidth(float f)
    {
        borderWidth = f;
    }

    private float getVariableBorderWidth(float f, int i)
    {
        if((border & i) != 0)
            return f == -1F ? borderWidth : f;
        else
            return 0.0F;
    }

    private void updateBorderBasedOnWidth(float f, int i)
    {
        useVariableBorders = true;
        if(f > 0.0F)
            enableBorderSide(i);
        else
            disableBorderSide(i);
    }

    public float getBorderWidthLeft()
    {
        return getVariableBorderWidth(borderWidthLeft, 4);
    }

    public void setBorderWidthLeft(float f)
    {
        borderWidthLeft = f;
        updateBorderBasedOnWidth(f, 4);
    }

    public float getBorderWidthRight()
    {
        return getVariableBorderWidth(borderWidthRight, 8);
    }

    public void setBorderWidthRight(float f)
    {
        borderWidthRight = f;
        updateBorderBasedOnWidth(f, 8);
    }

    public float getBorderWidthTop()
    {
        return getVariableBorderWidth(borderWidthTop, 1);
    }

    public void setBorderWidthTop(float f)
    {
        borderWidthTop = f;
        updateBorderBasedOnWidth(f, 1);
    }

    public float getBorderWidthBottom()
    {
        return getVariableBorderWidth(borderWidthBottom, 2);
    }

    public void setBorderWidthBottom(float f)
    {
        borderWidthBottom = f;
        updateBorderBasedOnWidth(f, 2);
    }

    public Color getBorderColor()
    {
        return borderColor;
    }

    public void setBorderColor(Color color)
    {
        borderColor = color;
    }

    public Color getBorderColorLeft()
    {
        if(borderColorLeft == null)
            return borderColor;
        else
            return borderColorLeft;
    }

    public void setBorderColorLeft(Color color)
    {
        borderColorLeft = color;
    }

    public Color getBorderColorRight()
    {
        if(borderColorRight == null)
            return borderColor;
        else
            return borderColorRight;
    }

    public void setBorderColorRight(Color color)
    {
        borderColorRight = color;
    }

    public Color getBorderColorTop()
    {
        if(borderColorTop == null)
            return borderColor;
        else
            return borderColorTop;
    }

    public void setBorderColorTop(Color color)
    {
        borderColorTop = color;
    }

    public Color getBorderColorBottom()
    {
        if(borderColorBottom == null)
            return borderColor;
        else
            return borderColorBottom;
    }

    public void setBorderColorBottom(Color color)
    {
        borderColorBottom = color;
    }

    public Rectangle rectangle(float f, float f1)
    {
        Rectangle rectangle1 = new Rectangle(this);
        if(getTop() > f)
        {
            rectangle1.setTop(f);
            rectangle1.disableBorderSide(1);
        }
        if(getBottom() < f1)
        {
            rectangle1.setBottom(f1);
            rectangle1.disableBorderSide(2);
        }
        return rectangle1;
    }

    public void cloneNonPositionParameters(Rectangle rectangle1)
    {
        rotation = rectangle1.rotation;
        backgroundColor = rectangle1.backgroundColor;
        border = rectangle1.border;
        useVariableBorders = rectangle1.useVariableBorders;
        borderWidth = rectangle1.borderWidth;
        borderWidthLeft = rectangle1.borderWidthLeft;
        borderWidthRight = rectangle1.borderWidthRight;
        borderWidthTop = rectangle1.borderWidthTop;
        borderWidthBottom = rectangle1.borderWidthBottom;
        borderColor = rectangle1.borderColor;
        borderColorLeft = rectangle1.borderColorLeft;
        borderColorRight = rectangle1.borderColorRight;
        borderColorTop = rectangle1.borderColorTop;
        borderColorBottom = rectangle1.borderColorBottom;
    }

    public void softCloneNonPositionParameters(Rectangle rectangle1)
    {
        if(rectangle1.rotation != 0)
            rotation = rectangle1.rotation;
        if(rectangle1.backgroundColor != null)
            backgroundColor = rectangle1.backgroundColor;
        if(rectangle1.border != -1)
            border = rectangle1.border;
        if(useVariableBorders)
            useVariableBorders = rectangle1.useVariableBorders;
        if(rectangle1.borderWidth != -1F)
            borderWidth = rectangle1.borderWidth;
        if(rectangle1.borderWidthLeft != -1F)
            borderWidthLeft = rectangle1.borderWidthLeft;
        if(rectangle1.borderWidthRight != -1F)
            borderWidthRight = rectangle1.borderWidthRight;
        if(rectangle1.borderWidthTop != -1F)
            borderWidthTop = rectangle1.borderWidthTop;
        if(rectangle1.borderWidthBottom != -1F)
            borderWidthBottom = rectangle1.borderWidthBottom;
        if(rectangle1.borderColor != null)
            borderColor = rectangle1.borderColor;
        if(rectangle1.borderColorLeft != null)
            borderColorLeft = rectangle1.borderColorLeft;
        if(rectangle1.borderColorRight != null)
            borderColorRight = rectangle1.borderColorRight;
        if(rectangle1.borderColorTop != null)
            borderColorTop = rectangle1.borderColorTop;
        if(rectangle1.borderColorBottom != null)
            borderColorBottom = rectangle1.borderColorBottom;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer("Rectangle: ");
        stringbuffer.append(getWidth());
        stringbuffer.append('x');
        stringbuffer.append(getHeight());
        stringbuffer.append(" (rot: ");
        stringbuffer.append(rotation);
        stringbuffer.append(" degrees)");
        return stringbuffer.toString();
    }

    public static final int UNDEFINED = -1;
    public static final int TOP = 1;
    public static final int BOTTOM = 2;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int NO_BORDER = 0;
    public static final int BOX = 15;
    protected float llx;
    protected float lly;
    protected float urx;
    protected float ury;
    protected int rotation;
    protected Color backgroundColor;
    protected int border;
    protected boolean useVariableBorders;
    protected float borderWidth;
    protected float borderWidthLeft;
    protected float borderWidthRight;
    protected float borderWidthTop;
    protected float borderWidthBottom;
    protected Color borderColor;
    protected Color borderColorLeft;
    protected Color borderColorRight;
    protected Color borderColorTop;
    protected Color borderColorBottom;
}
