// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.draw;

import com.lowagie.text.pdf.PdfContentByte;
import java.awt.Color;

// Referenced classes of package com.lowagie.text.pdf.draw:
//            VerticalPositionMark

public class LineSeparator extends VerticalPositionMark
{

    public LineSeparator(float f, float f1, Color color, int i, float f2)
    {
        lineWidth = 1.0F;
        percentage = 100F;
        alignment = 1;
        lineWidth = f;
        percentage = f1;
        lineColor = color;
        alignment = i;
        offset = f2;
    }

    public LineSeparator()
    {
        lineWidth = 1.0F;
        percentage = 100F;
        alignment = 1;
    }

    public void draw(PdfContentByte pdfcontentbyte, float f, float f1, float f2, float f3, float f4)
    {
        pdfcontentbyte.saveState();
        drawLine(pdfcontentbyte, f, f2, f4);
        pdfcontentbyte.restoreState();
    }

    public void drawLine(PdfContentByte pdfcontentbyte, float f, float f1, float f2)
    {
        float f3;
        if(getPercentage() < 0.0F)
            f3 = -getPercentage();
        else
            f3 = ((f1 - f) * getPercentage()) / 100F;
        float f4;
        switch(getAlignment())
        {
        case 0: // '\0'
            f4 = 0.0F;
            break;

        case 2: // '\002'
            f4 = f1 - f - f3;
            break;

        default:
            f4 = (f1 - f - f3) / 2.0F;
            break;
        }
        pdfcontentbyte.setLineWidth(getLineWidth());
        if(getLineColor() != null)
            pdfcontentbyte.setColorStroke(getLineColor());
        pdfcontentbyte.moveTo(f4 + f, f2 + offset);
        pdfcontentbyte.lineTo(f4 + f3 + f, f2 + offset);
        pdfcontentbyte.stroke();
    }

    public float getLineWidth()
    {
        return lineWidth;
    }

    public void setLineWidth(float f)
    {
        lineWidth = f;
    }

    public float getPercentage()
    {
        return percentage;
    }

    public void setPercentage(float f)
    {
        percentage = f;
    }

    public Color getLineColor()
    {
        return lineColor;
    }

    public void setLineColor(Color color)
    {
        lineColor = color;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    protected float lineWidth;
    protected float percentage;
    protected Color lineColor;
    protected int alignment;
}
