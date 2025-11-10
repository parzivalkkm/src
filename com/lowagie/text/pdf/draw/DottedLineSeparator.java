// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.draw;

import com.lowagie.text.pdf.PdfContentByte;

// Referenced classes of package com.lowagie.text.pdf.draw:
//            LineSeparator

public class DottedLineSeparator extends LineSeparator
{

    public DottedLineSeparator()
    {
        gap = 5F;
    }

    public void draw(PdfContentByte pdfcontentbyte, float f, float f1, float f2, float f3, float f4)
    {
        pdfcontentbyte.saveState();
        pdfcontentbyte.setLineWidth(lineWidth);
        pdfcontentbyte.setLineCap(1);
        pdfcontentbyte.setLineDash(0.0F, gap, gap / 2.0F);
        drawLine(pdfcontentbyte, f, f2, f4);
        pdfcontentbyte.restoreState();
    }

    public float getGap()
    {
        return gap;
    }

    public void setGap(float f)
    {
        gap = f;
    }

    protected float gap;
}
