// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.awt.Color;

// Referenced classes of package com.lowagie.text:
//            Rectangle

public class RectangleReadOnly extends Rectangle
{

    public RectangleReadOnly(float f, float f1, float f2, float f3)
    {
        super(f, f1, f2, f3);
    }

    public RectangleReadOnly(float f, float f1)
    {
        super(0.0F, 0.0F, f, f1);
    }

    public RectangleReadOnly(Rectangle rectangle)
    {
        super(rectangle.llx, rectangle.lly, rectangle.urx, rectangle.ury);
        super.cloneNonPositionParameters(rectangle);
    }

    private void throwReadOnlyError()
    {
        throw new UnsupportedOperationException("RectangleReadOnly: this Rectangle is read only.");
    }

    public void setLeft(float f)
    {
        throwReadOnlyError();
    }

    public void setRight(float f)
    {
        throwReadOnlyError();
    }

    public void setTop(float f)
    {
        throwReadOnlyError();
    }

    public void setBottom(float f)
    {
        throwReadOnlyError();
    }

    public void normalize()
    {
        throwReadOnlyError();
    }

    public void setBackgroundColor(Color color)
    {
        throwReadOnlyError();
    }

    public void setGrayFill(float f)
    {
        throwReadOnlyError();
    }

    public void setBorder(int i)
    {
        throwReadOnlyError();
    }

    public void setUseVariableBorders(boolean flag)
    {
        throwReadOnlyError();
    }

    public void enableBorderSide(int i)
    {
        throwReadOnlyError();
    }

    public void disableBorderSide(int i)
    {
        throwReadOnlyError();
    }

    public void setBorderWidth(float f)
    {
        throwReadOnlyError();
    }

    public void setBorderWidthLeft(float f)
    {
        throwReadOnlyError();
    }

    public void setBorderWidthRight(float f)
    {
        throwReadOnlyError();
    }

    public void setBorderWidthTop(float f)
    {
        throwReadOnlyError();
    }

    public void setBorderWidthBottom(float f)
    {
        throwReadOnlyError();
    }

    public void setBorderColor(Color color)
    {
        throwReadOnlyError();
    }

    public void setBorderColorLeft(Color color)
    {
        throwReadOnlyError();
    }

    public void setBorderColorRight(Color color)
    {
        throwReadOnlyError();
    }

    public void setBorderColorTop(Color color)
    {
        throwReadOnlyError();
    }

    public void setBorderColorBottom(Color color)
    {
        throwReadOnlyError();
    }

    public void cloneNonPositionParameters(Rectangle rectangle)
    {
        throwReadOnlyError();
    }

    public void softCloneNonPositionParameters(Rectangle rectangle)
    {
        throwReadOnlyError();
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer("RectangleReadOnly: ");
        stringbuffer.append(getWidth());
        stringbuffer.append('x');
        stringbuffer.append(getHeight());
        stringbuffer.append(" (rot: ");
        stringbuffer.append(rotation);
        stringbuffer.append(" degrees)");
        return stringbuffer.toString();
    }
}
