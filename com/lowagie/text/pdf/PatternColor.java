// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            ExtendedColor, PdfPatternPainter

public class PatternColor extends ExtendedColor
{

    public PatternColor(PdfPatternPainter pdfpatternpainter)
    {
        super(4, 0.5F, 0.5F, 0.5F);
        painter = pdfpatternpainter;
    }

    public PdfPatternPainter getPainter()
    {
        return painter;
    }

    public boolean equals(Object obj)
    {
        return this == obj;
    }

    public int hashCode()
    {
        return painter.hashCode();
    }

    private static final long serialVersionUID = 0xef8c70d26b3dfae4L;
    PdfPatternPainter painter;
}
